package top.niunaijun.blackbox.core.system.am;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.UnbindRecord;
import top.niunaijun.blackbox.entity.am.PendingResultData;
import top.niunaijun.blackbox.entity.am.ReceiverData;
import top.niunaijun.blackbox.entity.am.RunningAppProcessInfo;
import top.niunaijun.blackbox.entity.am.RunningServiceInfo;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class BActivityManagerService extends IBActivityManagerService.Stub implements ISystemService {
    public static final String TAG = "BActivityManagerService";
    private static final BActivityManagerService sService = new BActivityManagerService();
    private final BroadcastManager mBroadcastManager;
    private final BPackageManagerService mPms;
    private final Map<Integer, UserSpace> mUserSpace = new HashMap();

    public BActivityManagerService() {
        BPackageManagerService bPackageManagerService = BPackageManagerService.get();
        this.mPms = bPackageManagerService;
        this.mBroadcastManager = BroadcastManager.startSystem(this, bPackageManagerService);
    }

    public static BActivityManagerService get() {
        return sService;
    }

    private UserSpace getOrCreateSpaceLocked(int i4) {
        synchronized (this.mUserSpace) {
            try {
                UserSpace userSpace = this.mUserSpace.get(Integer.valueOf(i4));
                if (userSpace != null) {
                    return userSpace;
                }
                UserSpace userSpace2 = new UserSpace();
                this.mUserSpace.put(Integer.valueOf(i4), userSpace2);
                return userSpace2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(providerInfo.packageName, providerInfo.processName, BProcessManagerService.get().getUserIdByCallingPid(Binder.getCallingPid()), -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked == null) {
            throw new RuntimeException("Unable to create process " + providerInfo.name);
        }
        try {
            return processRecordStartProcessLocked.bActivityThread.acquireContentProviderClient(providerInfo);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public Intent bindService(Intent intent, IBinder iBinder, String str, int i4) {
        Intent intentBindService;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            intentBindService = orCreateSpaceLocked.mActiveServices.bindService(intent, iBinder, str, i4);
        }
        return intentBindService;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void finishBroadcast(PendingResultData pendingResultData) {
        this.mBroadcastManager.finishBroadcast(pendingResultData);
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public ComponentName getCallingActivity(IBinder iBinder, int i4) {
        ComponentName callingActivity;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mStack) {
            callingActivity = orCreateSpaceLocked.mStack.getCallingActivity(iBinder, i4);
        }
        return callingActivity;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public String getCallingPackage(IBinder iBinder, int i4) {
        String callingPackage;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mStack) {
            callingPackage = orCreateSpaceLocked.mStack.getCallingPackage(iBinder, i4);
        }
        return callingPackage;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void getIntentSender(IBinder iBinder, String str, int i4, int i5) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i5);
        synchronized (orCreateSpaceLocked.mIntentSenderRecords) {
            PendingIntentRecord pendingIntentRecord = new PendingIntentRecord();
            pendingIntentRecord.uid = i4;
            pendingIntentRecord.packageName = str;
            orCreateSpaceLocked.mIntentSenderRecords.put(iBinder, pendingIntentRecord);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public String getPackageForIntentSender(IBinder iBinder, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mIntentSenderRecords) {
            try {
                PendingIntentRecord pendingIntentRecord = orCreateSpaceLocked.mIntentSenderRecords.get(iBinder);
                if (pendingIntentRecord == null) {
                    return null;
                }
                return pendingIntentRecord.packageName;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public RunningAppProcessInfo getRunningAppProcesses(String str, int i4) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) BlackBoxCore.getContext().getSystemService("activity")).getRunningAppProcesses();
        HashMap map = new HashMap();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            map.put(Integer.valueOf(runningAppProcessInfo.pid), runningAppProcessInfo);
        }
        List<ProcessRecord> packageProcessAsUser = BProcessManagerService.get().getPackageProcessAsUser(str, i4);
        RunningAppProcessInfo runningAppProcessInfo2 = new RunningAppProcessInfo();
        for (ProcessRecord processRecord : packageProcessAsUser) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo3 = (ActivityManager.RunningAppProcessInfo) map.get(Integer.valueOf(processRecord.pid));
            if (runningAppProcessInfo3 != null) {
                runningAppProcessInfo3.processName = processRecord.processName;
                runningAppProcessInfo2.mAppProcessInfoList.add(runningAppProcessInfo3);
            }
        }
        return runningAppProcessInfo2;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public RunningServiceInfo getRunningServices(String str, int i4) {
        return getOrCreateSpaceLocked(i4).mActiveServices.getRunningServiceInfo(str, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public int getUidForIntentSender(IBinder iBinder, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mIntentSenderRecords) {
            try {
                PendingIntentRecord pendingIntentRecord = orCreateSpaceLocked.mIntentSenderRecords.get(iBinder);
                if (pendingIntentRecord == null) {
                    return -1;
                }
                return pendingIntentRecord.uid;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public AppConfig initProcess(String str, String str2, int i4) {
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(str, str2, i4, -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked == null) {
            return null;
        }
        return processRecordStartProcessLocked.getClientConfig();
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onActivityCreated(int i4, IBinder iBinder, IBinder iBinder2) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        ActivityRecord activityRecord = (ActivityRecord) iBinder2;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(processRecordFindProcessByPid.userId);
        synchronized (orCreateSpaceLocked.mStack) {
            orCreateSpaceLocked.mStack.onActivityCreated(processRecordFindProcessByPid, i4, iBinder, activityRecord);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onActivityDestroyed(IBinder iBinder) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(processRecordFindProcessByPid.userId);
        synchronized (orCreateSpaceLocked.mStack) {
            orCreateSpaceLocked.mStack.onActivityDestroyed(processRecordFindProcessByPid.userId, iBinder);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onActivityResumed(IBinder iBinder) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(processRecordFindProcessByPid.userId);
        synchronized (orCreateSpaceLocked.mStack) {
            orCreateSpaceLocked.mStack.onActivityResumed(processRecordFindProcessByPid.userId, iBinder);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onFinishActivity(IBinder iBinder) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(processRecordFindProcessByPid.userId);
        synchronized (orCreateSpaceLocked.mStack) {
            orCreateSpaceLocked.mStack.onFinishActivity(processRecordFindProcessByPid.userId, iBinder);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onServiceDestroy(Intent intent, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            orCreateSpaceLocked.mActiveServices.onServiceDestroy(intent, i4);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public UnbindRecord onServiceUnbind(Intent intent, int i4) {
        UnbindRecord unbindRecordOnServiceUnbind;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            unbindRecordOnServiceUnbind = orCreateSpaceLocked.mActiveServices.onServiceUnbind(intent, i4);
        }
        return unbindRecordOnServiceUnbind;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void onStartCommand(Intent intent, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            orCreateSpaceLocked.mActiveServices.onStartCommand(intent, i4);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public IBinder peekService(Intent intent, String str, int i4) {
        IBinder iBinderPeekService;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            iBinderPeekService = orCreateSpaceLocked.mActiveServices.peekService(intent, str, i4);
        }
        return iBinderPeekService;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void restartProcess(String str, String str2, int i4) {
        BProcessManagerService.get().restartAppProcess(str, str2, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i4) {
        List<ResolveInfo> listQueryBroadcastReceivers = BPackageManagerService.get().queryBroadcastReceivers(intent, 128, null, i4);
        if (listQueryBroadcastReceivers.isEmpty()) {
            pendingResultData.build().finish();
            Slog.d(TAG, "scheduleBroadcastReceiver empty");
            return;
        }
        this.mBroadcastManager.sendBroadcast(pendingResultData);
        for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
            BProcessManagerService bProcessManagerService = BProcessManagerService.get();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            ProcessRecord processRecordFindProcessRecord = bProcessManagerService.findProcessRecord(activityInfo.packageName, activityInfo.processName, i4);
            if (processRecordFindProcessRecord != null) {
                ReceiverData receiverData = new ReceiverData();
                receiverData.intent = intent;
                receiverData.activityInfo = resolveInfo.activityInfo;
                receiverData.data = pendingResultData;
                processRecordFindProcessRecord.bActivityThread.scheduleReceiver(receiverData);
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public Intent sendBroadcast(Intent intent, String str, int i4) {
        for (ResolveInfo resolveInfo : BPackageManagerService.get().queryBroadcastReceivers(intent, 128, str, i4)) {
            BProcessManagerService bProcessManagerService = BProcessManagerService.get();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            ProcessRecord processRecordFindProcessRecord = bProcessManagerService.findProcessRecord(activityInfo.packageName, activityInfo.processName, i4);
            if (processRecordFindProcessRecord != null) {
                try {
                    processRecordFindProcessRecord.bActivityThread.bindApplication();
                } catch (RemoteException e4) {
                    e4.printStackTrace();
                }
            }
        }
        Intent intent2 = new Intent();
        intent2.setPackage(BlackBoxCore.getHostPkg());
        intent2.setComponent(null);
        intent2.setAction(intent.getAction());
        return intent2;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public int startActivities(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        int iStartActivitiesLocked;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mStack) {
            iStartActivitiesLocked = orCreateSpaceLocked.mStack.startActivitiesLocked(i4, intentArr, strArr, iBinder, bundle);
        }
        return iStartActivitiesLocked;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void startActivity(Intent intent, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mStack) {
            orCreateSpaceLocked.mStack.startActivityLocked(i4, intent, null, null, null, -1, -1, null);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public int startActivityAms(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle) {
        int iStartActivityLocked;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mStack) {
            iStartActivityLocked = orCreateSpaceLocked.mStack.startActivityLocked(i4, intent, str, iBinder, str2, i5, i6, bundle);
        }
        return iStartActivityLocked;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public ComponentName startService(Intent intent, String str, boolean z3, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            orCreateSpaceLocked.mActiveServices.startService(intent, str, z3, i4);
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public int stopService(Intent intent, String str, int i4) {
        int iStopService;
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            iStopService = orCreateSpaceLocked.mActiveServices.stopService(intent, str, i4);
        }
        return iStopService;
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            orCreateSpaceLocked.mActiveServices.stopServiceToken(componentName, iBinder, i4);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
        this.mBroadcastManager.startup();
    }

    @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
    public void unbindService(IBinder iBinder, int i4) {
        UserSpace orCreateSpaceLocked = getOrCreateSpaceLocked(i4);
        synchronized (orCreateSpaceLocked.mActiveServices) {
            orCreateSpaceLocked.mActiveServices.unbindService(iBinder, i4);
        }
    }
}
