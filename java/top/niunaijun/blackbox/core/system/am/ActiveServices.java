package top.niunaijun.blackbox.core.system.am;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.IEmpty;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.entity.UnbindRecord;
import top.niunaijun.blackbox.entity.am.RunningServiceInfo;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.proxy.record.ProxyServiceRecord;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class ActiveServices {
    public static final String TAG = "ActiveServices";
    private final Map<Intent.FilterComparison, RunningServiceRecord> mRunningServiceRecords = new HashMap();
    private final Map<IBinder, RunningServiceRecord> mRunningTokens = new HashMap();
    private final Map<IBinder, ConnectedServiceRecord> mConnectedServices = new HashMap();

    public static class ConnectedServiceRecord {
        private IBinder mIBinder;
        private Intent mIntent;
    }

    public static class RunningServiceRecord extends IEmpty.Stub {
        private ConnectedServiceRecord mConnectedServiceRecord;
        private Intent mIntent;
        private ServiceInfo mServiceInfo;
        private final AtomicInteger mStartId = new AtomicInteger(1);
        private final AtomicInteger mBindCount = new AtomicInteger(0);

        public int decrementBindCountAndGet() {
            return this.mBindCount.decrementAndGet();
        }

        public int getAndIncrementStartId() {
            return this.mStartId.getAndIncrement();
        }

        public int incrementBindCountAndGet() {
            return this.mBindCount.incrementAndGet();
        }
    }

    private Intent createStubServiceIntent(Intent intent, ServiceInfo serviceInfo, ProcessRecord processRecord, RunningServiceRecord runningServiceRecord) {
        Intent intent2 = new Intent();
        intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyService(processRecord.bpid)));
        intent2.setAction(UUID.randomUUID().toString());
        ProxyServiceRecord.saveStub(intent2, intent, serviceInfo, runningServiceRecord, processRecord.userId, runningServiceRecord.mStartId.get());
        return intent2;
    }

    private RunningServiceRecord findRunningServiceByToken(IBinder iBinder) {
        return this.mRunningTokens.get(iBinder);
    }

    private RunningServiceRecord findRunningServiceRecord(Intent intent) {
        return this.mRunningServiceRecords.get(new Intent.FilterComparison(intent));
    }

    private RunningServiceRecord getOrCreateRunningServiceRecord(Intent intent) {
        RunningServiceRecord runningServiceRecordFindRunningServiceRecord = findRunningServiceRecord(intent);
        if (runningServiceRecordFindRunningServiceRecord != null) {
            return runningServiceRecordFindRunningServiceRecord;
        }
        RunningServiceRecord runningServiceRecord = new RunningServiceRecord();
        runningServiceRecord.mIntent = intent;
        this.mRunningServiceRecords.put(new Intent.FilterComparison(intent), runningServiceRecord);
        this.mRunningTokens.put(runningServiceRecord, runningServiceRecord);
        return runningServiceRecord;
    }

    private ResolveInfo resolveService(Intent intent, String str, int i4) {
        return BPackageManagerService.get().resolveService(intent, 0, str, i4);
    }

    public Intent bindService(Intent intent, final IBinder iBinder, String str, int i4) {
        RunningServiceRecord orCreateRunningServiceRecord;
        boolean z3;
        ResolveInfo resolveInfoResolveService = resolveService(intent, str, i4);
        if (resolveInfoResolveService == null) {
            return intent;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(serviceInfo.packageName, serviceInfo.processName, i4, -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked == null) {
            throw new RuntimeException("Unable to create " + serviceInfo.name);
        }
        synchronized (this.mRunningServiceRecords) {
            orCreateRunningServiceRecord = getOrCreateRunningServiceRecord(intent);
            orCreateRunningServiceRecord.mServiceInfo = serviceInfo;
            if (iBinder != null) {
                ConnectedServiceRecord connectedServiceRecord = this.mConnectedServices.get(iBinder);
                if (connectedServiceRecord != null) {
                    z3 = true;
                } else {
                    connectedServiceRecord = new ConnectedServiceRecord();
                    try {
                        iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: top.niunaijun.blackbox.core.system.am.ActiveServices.2
                            @Override // android.os.IBinder.DeathRecipient
                            public void binderDied() {
                                iBinder.unlinkToDeath(this, 0);
                                ActiveServices.this.mConnectedServices.remove(iBinder);
                            }
                        }, 0);
                    } catch (RemoteException e4) {
                        e4.printStackTrace();
                    }
                    connectedServiceRecord.mIBinder = iBinder;
                    connectedServiceRecord.mIntent = intent;
                    this.mConnectedServices.put(iBinder, connectedServiceRecord);
                    z3 = false;
                }
                if (!z3) {
                    orCreateRunningServiceRecord.incrementBindCountAndGet();
                }
                orCreateRunningServiceRecord.mConnectedServiceRecord = connectedServiceRecord;
            }
        }
        return createStubServiceIntent(intent, serviceInfo, processRecordStartProcessLocked, orCreateRunningServiceRecord);
    }

    public RunningServiceInfo getRunningServiceInfo(String str, int i4) {
        ActivityManager.RunningServiceInfo runningServiceInfo;
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) BlackBoxCore.getContext().getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
        HashMap map = new HashMap();
        for (ActivityManager.RunningServiceInfo runningServiceInfo2 : runningServices) {
            map.put(Integer.valueOf(runningServiceInfo2.pid), runningServiceInfo2);
        }
        RunningServiceInfo runningServiceInfo3 = new RunningServiceInfo();
        Iterator<RunningServiceRecord> it = this.mRunningServiceRecords.values().iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().mServiceInfo;
            ProcessRecord processRecordFindProcessRecord = BProcessManagerService.get().findProcessRecord(str, serviceInfo.processName, i4);
            if (processRecordFindProcessRecord != null && (runningServiceInfo = (ActivityManager.RunningServiceInfo) map.get(Integer.valueOf(processRecordFindProcessRecord.pid))) != null) {
                runningServiceInfo.process = processRecordFindProcessRecord.processName;
                runningServiceInfo.service = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                runningServiceInfo3.mRunningServiceInfoList.add(runningServiceInfo);
            }
        }
        return runningServiceInfo3;
    }

    public void onServiceDestroy(Intent intent, int i4) {
        if (intent == null) {
            return;
        }
        Intent intent2 = ProxyServiceRecord.create(intent).mServiceIntent;
        if (intent2 != null) {
            intent = intent2;
        }
        RunningServiceRecord runningServiceRecordRemove = this.mRunningServiceRecords.remove(new Intent.FilterComparison(intent));
        if (runningServiceRecordRemove != null) {
            this.mRunningTokens.remove(runningServiceRecordRemove);
        }
    }

    public UnbindRecord onServiceUnbind(Intent intent, int i4) {
        if (intent == null) {
            return null;
        }
        ProxyServiceRecord proxyServiceRecordCreate = ProxyServiceRecord.create(intent);
        ComponentName component = proxyServiceRecordCreate.mServiceIntent.getComponent();
        RunningServiceRecord runningServiceRecordFindRunningServiceRecord = findRunningServiceRecord(proxyServiceRecordCreate.mServiceIntent);
        if (runningServiceRecordFindRunningServiceRecord == null) {
            return null;
        }
        UnbindRecord unbindRecord = new UnbindRecord();
        unbindRecord.setComponentName(component);
        unbindRecord.setBindCount(runningServiceRecordFindRunningServiceRecord.mBindCount.get());
        unbindRecord.setStartId(runningServiceRecordFindRunningServiceRecord.mStartId.get());
        return unbindRecord;
    }

    public void onStartCommand(Intent intent, int i4) {
    }

    public IBinder peekService(Intent intent, String str, int i4) {
        ResolveInfo resolveInfoResolveService = resolveService(intent, str, i4);
        if (resolveInfoResolveService == null) {
            return null;
        }
        BProcessManagerService bProcessManagerService = BProcessManagerService.get();
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        ProcessRecord processRecordFindProcessRecord = bProcessManagerService.findProcessRecord(serviceInfo.packageName, serviceInfo.processName, i4);
        if (processRecordFindProcessRecord == null) {
            return null;
        }
        try {
            return processRecordFindProcessRecord.bActivityThread.peekService(intent);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public void startService(Intent intent, String str, boolean z3, int i4) {
        ResolveInfo resolveInfoResolveService = resolveService(intent, str, i4);
        if (resolveInfoResolveService == null) {
            return;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(serviceInfo.packageName, serviceInfo.processName, i4, -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked == null) {
            throw new RuntimeException("Unable to create " + serviceInfo.name);
        }
        RunningServiceRecord orCreateRunningServiceRecord = getOrCreateRunningServiceRecord(intent);
        orCreateRunningServiceRecord.mServiceInfo = serviceInfo;
        orCreateRunningServiceRecord.getAndIncrementStartId();
        final Intent intentCreateStubServiceIntent = createStubServiceIntent(intent, serviceInfo, processRecordStartProcessLocked, orCreateRunningServiceRecord);
        new Thread(new Runnable() { // from class: top.niunaijun.blackbox.core.system.am.ActiveServices.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BlackBoxCore.getContext().startService(intentCreateStubServiceIntent);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }).start();
    }

    public int stopService(Intent intent, String str, int i4) {
        synchronized (this.mRunningServiceRecords) {
            try {
                RunningServiceRecord runningServiceRecordFindRunningServiceRecord = findRunningServiceRecord(intent);
                if (runningServiceRecordFindRunningServiceRecord == null) {
                    return 0;
                }
                if (runningServiceRecordFindRunningServiceRecord.mBindCount.get() > 0) {
                    Log.d(TAG, "There are also connections");
                    return 0;
                }
                runningServiceRecordFindRunningServiceRecord.mStartId.set(0);
                ResolveInfo resolveInfoResolveService = resolveService(intent, str, i4);
                if (resolveInfoResolveService == null) {
                    return 0;
                }
                ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(serviceInfo.packageName, serviceInfo.processName, i4, -1, Binder.getCallingPid());
                if (processRecordStartProcessLocked == null) {
                    return 0;
                }
                try {
                    processRecordStartProcessLocked.bActivityThread.stopService(intent);
                } catch (RemoteException unused) {
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4) {
        RunningServiceRecord runningServiceRecordFindRunningServiceByToken = findRunningServiceByToken(iBinder);
        if (runningServiceRecordFindRunningServiceByToken != null) {
            stopService(runningServiceRecordFindRunningServiceByToken.mIntent, null, i4);
        }
    }

    public void unbindService(IBinder iBinder, int i4) {
        ConnectedServiceRecord connectedServiceRecord = this.mConnectedServices.get(iBinder);
        if (connectedServiceRecord == null) {
            return;
        }
        RunningServiceRecord orCreateRunningServiceRecord = getOrCreateRunningServiceRecord(connectedServiceRecord.mIntent);
        orCreateRunningServiceRecord.mConnectedServiceRecord = null;
        orCreateRunningServiceRecord.mBindCount.decrementAndGet();
        this.mConnectedServices.remove(iBinder);
    }
}
