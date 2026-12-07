package top.niunaijun.blackbox.core.system;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.IBActivityThread;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.notification.BNotificationManagerService;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.ApplicationThreadCompat;
import top.niunaijun.blackbox.utils.compat.BundleCompat;
import top.niunaijun.blackbox.utils.provider.ProviderCall;

/* JADX INFO: loaded from: classes.dex */
public class BProcessManagerService implements ISystemService {
    public static final String TAG = "BProcessManager";
    public static BProcessManagerService sBProcessManagerService = new BProcessManagerService();
    private final Map<Integer, Map<String, ProcessRecord>> mProcessMap = new HashMap();
    private final List<ProcessRecord> mPidsSelfLocked = new ArrayList();
    private final Object mProcessLock = new Object();

    private void attachClientL(final ProcessRecord processRecord, final IBinder iBinder) {
        IBActivityThread iBActivityThreadAsInterface = IBActivityThread.Stub.asInterface(iBinder);
        if (iBActivityThreadAsInterface == null) {
            processRecord.kill();
            return;
        }
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: top.niunaijun.blackbox.core.system.BProcessManagerService.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    Log.d(BProcessManagerService.TAG, "App Died: " + processRecord.processName);
                    iBinder.unlinkToDeath(this, 0);
                    BProcessManagerService.this.onProcessDie(processRecord);
                }
            }, 0);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
        processRecord.bActivityThread = iBActivityThreadAsInterface;
        try {
            processRecord.appThread = ApplicationThreadCompat.asInterface(iBActivityThreadAsInterface.getActivityThread());
        } catch (RemoteException e5) {
            e5.printStackTrace();
        }
        processRecord.initLock.open();
    }

    private static void createProc(ProcessRecord processRecord) throws Throwable {
        try {
            FileUtils.writeToFile(processRecord.processName.getBytes(), new File(BEnvironment.getProcDir(processRecord.bpid), "cmdline"));
        } catch (IOException unused) {
        }
    }

    public static BProcessManagerService get() {
        return sBProcessManagerService;
    }

    public static int getPid(Context context, String str) {
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo.pid;
                }
            }
            return -1;
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    private static String getProcessName(Context context, int i4) {
        String str;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i4) {
                str = runningAppProcessInfo.processName;
                if (str != null) {
                    return str;
                }
                throw new RuntimeException("processName = null");
            }
        }
        str = null;
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    private int getUsingBPidL() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) BlackBoxCore.getContext().getSystemService("activity")).getRunningAppProcesses();
        HashSet hashSet = new HashSet();
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(parseBPid(it.next().processName)));
        }
        for (int i4 = 0; i4 < 50; i4++) {
            if (!hashSet.contains(Integer.valueOf(i4))) {
                return i4;
            }
        }
        return -1;
    }

    private boolean initAppProcessL(ProcessRecord processRecord) throws Throwable {
        Log.d(TAG, "initProcess: " + processRecord.processName);
        AppConfig clientConfig = processRecord.getClientConfig();
        Bundle bundle = new Bundle();
        bundle.putParcelable(AppConfig.KEY, clientConfig);
        IBinder binder = BundleCompat.getBinder(ProviderCall.callSafely(processRecord.getProviderAuthority(), "_Black_|_init_process_", null, bundle), "_Black_|_client_");
        if (binder == null || !binder.isBinderAlive()) {
            return false;
        }
        attachClientL(processRecord, binder);
        createProc(processRecord);
        return true;
    }

    private int parseBPid(String str) {
        if (str == null) {
            return -1;
        }
        String str2 = BlackBoxCore.getHostPkg() + ":p";
        if (str.startsWith(str2)) {
            try {
                return Integer.parseInt(str.substring(str2.length()));
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    private static void removeProc(ProcessRecord processRecord) {
        FileUtils.deleteDir(BEnvironment.getProcDir(processRecord.bpid));
    }

    public ProcessRecord findProcessByPid(int i4) {
        synchronized (this.mPidsSelfLocked) {
            try {
                for (ProcessRecord processRecord : this.mPidsSelfLocked) {
                    if (processRecord.pid == i4) {
                        return processRecord;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ProcessRecord findProcessRecord(String str, String str2, int i4) {
        synchronized (this.mProcessMap) {
            try {
                Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(BUserHandle.getUid(i4, BPackageManagerService.get().getAppId(str))));
                if (map == null) {
                    return null;
                }
                return map.get(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getBUidByPidOrPackageName(int i4, String str) {
        ProcessRecord processRecordFindProcessByPid = findProcessByPid(i4);
        return processRecordFindProcessByPid == null ? BPackageManagerService.get().getAppId(str) : BUserHandle.getAppId(processRecordFindProcessByPid.buid);
    }

    public List<ProcessRecord> getPackageProcessAsUser(String str, int i4) {
        synchronized (this.mProcessMap) {
            try {
                Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(BUserHandle.getUid(i4, BPackageManagerService.get().getAppId(str))));
                if (map == null) {
                    return new ArrayList();
                }
                return new ArrayList(map.values());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getUserIdByCallingPid(int i4) {
        ProcessRecord processRecordFindProcessByPid = findProcessByPid(i4);
        if (processRecordFindProcessByPid == null) {
            return 0;
        }
        return processRecordFindProcessByPid.userId;
    }

    public void killAllByPackageName(String str) {
        synchronized (this.mProcessLock) {
            synchronized (this.mPidsSelfLocked) {
                try {
                    ArrayList arrayList = new ArrayList(this.mPidsSelfLocked);
                    int appId = BPackageManagerService.get().getAppId(str);
                    for (ProcessRecord processRecord : this.mPidsSelfLocked) {
                        if (appId == BUserHandle.getAppId(processRecord.buid)) {
                            this.mProcessMap.remove(Integer.valueOf(processRecord.buid));
                            arrayList.remove(processRecord);
                            processRecord.kill();
                        }
                    }
                    this.mPidsSelfLocked.clear();
                    this.mPidsSelfLocked.addAll(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void killPackageAsUser(String str, int i4) {
        synchronized (this.mProcessLock) {
            try {
                int uid = BUserHandle.getUid(i4, BPackageManagerService.get().getAppId(str));
                Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(uid));
                if (map == null) {
                    return;
                }
                for (ProcessRecord processRecord : map.values()) {
                    processRecord.kill();
                    this.mPidsSelfLocked.remove(processRecord);
                }
                this.mProcessMap.remove(Integer.valueOf(uid));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onProcessDie(ProcessRecord processRecord) {
        synchronized (this.mProcessLock) {
            try {
                processRecord.kill();
                Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(processRecord.buid));
                if (map != null) {
                    map.remove(processRecord.processName);
                    if (map.isEmpty()) {
                        this.mProcessMap.remove(Integer.valueOf(processRecord.buid));
                    }
                }
                this.mPidsSelfLocked.remove(processRecord);
                removeProc(processRecord);
                BNotificationManagerService.get().deletePackageNotification(processRecord.getPackageName(), processRecord.userId);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void restartAppProcess(String str, String str2, int i4) {
        synchronized (this.mProcessLock) {
            try {
                Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                if (findProcessByPid(callingPid) == null) {
                    startProcessLocked(str, str2, i4, parseBPid(getProcessName(BlackBoxCore.getContext(), callingPid)), callingPid);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ProcessRecord startProcessLocked(String str, String str2, int i4, int i5, int i6) {
        ApplicationInfo applicationInfo = BPackageManagerService.get().getApplicationInfo(str, 0, i4);
        ProcessRecord processRecord = null;
        if (applicationInfo == null) {
            return null;
        }
        int uid = BUserHandle.getUid(i4, BPackageManagerService.get().getAppId(str));
        synchronized (this.mProcessLock) {
            try {
                Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(uid));
                if (map == null) {
                    map = new HashMap<>();
                }
                if (i5 == -1) {
                    ProcessRecord processRecord2 = map.get(str2);
                    if (processRecord2 != null) {
                        ConditionVariable conditionVariable = processRecord2.initLock;
                        if (conditionVariable != null) {
                            conditionVariable.block();
                        }
                        if (processRecord2.bActivityThread != null) {
                            return processRecord2;
                        }
                    }
                    i5 = getUsingBPidL();
                    Slog.d(TAG, "init bUid = " + uid + ", bPid = " + i5);
                }
                if (i5 == -1) {
                    throw new RuntimeException("No processes available");
                }
                ProcessRecord processRecord3 = new ProcessRecord(applicationInfo, str2);
                processRecord3.uid = Process.myUid();
                processRecord3.bpid = i5;
                processRecord3.buid = BPackageManagerService.get().getAppId(str);
                processRecord3.callingBUid = getBUidByPidOrPackageName(i6, str);
                processRecord3.userId = i4;
                map.put(str2, processRecord3);
                this.mPidsSelfLocked.add(processRecord3);
                synchronized (this.mProcessMap) {
                    this.mProcessMap.put(Integer.valueOf(uid), map);
                }
                if (initAppProcessL(processRecord3)) {
                    processRecord3.pid = getPid(BlackBoxCore.getContext(), ProxyManifest.getProcessName(processRecord3.bpid));
                    processRecord = processRecord3;
                } else {
                    map.remove(str2);
                    this.mPidsSelfLocked.remove(processRecord3);
                }
                return processRecord;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
        FileUtils.deleteDir(BEnvironment.getProcDir());
    }
}
