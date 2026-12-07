package top.niunaijun.blackbox.fake.frameworks;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.am.IBActivityManagerService;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.UnbindRecord;
import top.niunaijun.blackbox.entity.am.PendingResultData;
import top.niunaijun.blackbox.entity.am.RunningAppProcessInfo;
import top.niunaijun.blackbox.entity.am.RunningServiceInfo;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class BActivityManager extends BlackManager<IBActivityManagerService> {
    private static final String TAG = "BActivityManager";
    private static final BActivityManager sActivityManager = new BActivityManager();

    public static BActivityManager get() {
        return sActivityManager;
    }

    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.acquireContentProviderClient(providerInfo);
            }
            Slog.w(TAG, "ActivityManager service is null for acquireContentProviderClient");
            return null;
        } catch (DeadObjectException e4) {
            Slog.w(TAG, "ActivityManager service died during acquireContentProviderClient, clearing cache", e4);
            clearServiceCache();
            return null;
        } catch (RemoteException e5) {
            Slog.e(TAG, "RemoteException in acquireContentProviderClient", e5);
            return null;
        } catch (Exception e6) {
            Slog.e(TAG, "Unexpected error in acquireContentProviderClient", e6);
            return null;
        }
    }

    public Intent bindService(Intent intent, IBinder iBinder, String str, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.bindService(intent, iBinder, str, i4);
            }
            return null;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public void finishBroadcast(PendingResultData pendingResultData) {
        try {
            getService().finishBroadcast(pendingResultData);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public ComponentName getCallingActivity(IBinder iBinder, int i4) {
        try {
            return getService().getCallingActivity(iBinder, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public String getCallingPackage(IBinder iBinder, int i4) {
        try {
            return getService().getCallingPackage(iBinder, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public void getIntentSender(IBinder iBinder, String str, int i4) {
        try {
            getService().getIntentSender(iBinder, str, i4, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public String getPackageForIntentSender(IBinder iBinder) {
        try {
            return getService().getPackageForIntentSender(iBinder, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public RunningAppProcessInfo getRunningAppProcesses(String str, int i4) {
        try {
            return getService().getRunningAppProcesses(str, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public RunningServiceInfo getRunningServices(String str, int i4) {
        try {
            return getService().getRunningServices(str, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.frameworks.BlackManager
    public String getServiceName() {
        return ServiceManager.ACTIVITY_MANAGER;
    }

    public int getUidForIntentSender(IBinder iBinder) {
        try {
            return getService().getUidForIntentSender(iBinder, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return -1;
        }
    }

    public AppConfig initProcess(String str, String str2, int i4) {
        for (int i5 = 0; i5 < 3; i5++) {
            try {
                IBActivityManagerService service = getService();
                if (service != null) {
                    AppConfig appConfigInitProcess = service.initProcess(str, str2, i4);
                    if (appConfigInitProcess != null) {
                        return appConfigInitProcess;
                    }
                    Slog.w(TAG, "initProcess returned null for package: " + str + ", process: " + str2 + ", retry " + (i5 + 1) + "/3");
                } else {
                    Slog.w(TAG, "ActivityManager service is null for initProcess, retry " + (i5 + 1) + "/3");
                }
            } catch (DeadObjectException e4) {
                Slog.w(TAG, "ActivityManager service died during initProcess, clearing cache and retrying " + (i5 + 1) + "/3", e4);
                clearServiceCache();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } catch (RemoteException e5) {
                Slog.e(TAG, "RemoteException in initProcess", e5);
            } catch (Exception e6) {
                Slog.e(TAG, "Unexpected error in initProcess", e6);
            }
        }
        Slog.e(TAG, "Failed to initProcess after 3 retries for package: " + str + ", process: " + str2);
        return null;
    }

    public void onActivityCreated(int i4, IBinder iBinder, IBinder iBinder2) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onActivityCreated(i4, iBinder, iBinder2);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void onActivityDestroyed(IBinder iBinder) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onActivityDestroyed(iBinder);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void onActivityResumed(IBinder iBinder) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onActivityResumed(iBinder);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void onFinishActivity(IBinder iBinder) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onFinishActivity(iBinder);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void onServiceDestroy(Intent intent, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onServiceDestroy(intent, i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public UnbindRecord onServiceUnbind(Intent intent, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.onServiceUnbind(intent, i4);
            }
            return null;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public void onStartCommand(Intent intent, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.onStartCommand(intent, i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public IBinder peekService(Intent intent, String str, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.peekService(intent, str, i4);
            }
            return null;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public void restartProcess(String str, String str2, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.restartProcess(str, str2, i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i4) {
        getService().scheduleBroadcastReceiver(intent, pendingResultData, i4);
    }

    public Intent sendBroadcast(Intent intent, String str, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.sendBroadcast(intent, str, i4);
            }
            return null;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public int startActivities(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.startActivities(i4, intentArr, strArr, iBinder, bundle);
            }
            return -1;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return -1;
        }
    }

    public void startActivity(Intent intent, int i4) {
        for (int i5 = 0; i5 < 3; i5++) {
            try {
                IBActivityManagerService service = getService();
                if (service != null) {
                    service.startActivity(intent, i4);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("ActivityManager service is null, retry ");
                int i6 = i5 + 1;
                sb.append(i6);
                sb.append("/");
                sb.append(3);
                Slog.w(TAG, sb.toString());
                try {
                    Thread.sleep(i6 * 200);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } catch (DeadObjectException unused2) {
                Slog.w(TAG, "ActivityManager service died, clearing cache and retrying " + (i5 + 1) + "/3");
                clearServiceCache();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                }
            } catch (RemoteException e4) {
                Slog.e(TAG, "RemoteException in startActivity", e4);
            } catch (Exception e5) {
                Slog.e(TAG, "Unexpected error in startActivity", e5);
            }
        }
        Slog.e(TAG, "Failed to start activity after 3 retries");
    }

    public int startActivityAms(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle) {
        int iStartActivityAms = 0;
        while (iStartActivityAms < 3) {
            try {
                IBActivityManagerService service = getService();
                if (service != null) {
                    iStartActivityAms = service.startActivityAms(i4, intent, str, iBinder, str2, i5, i6, bundle);
                    return iStartActivityAms;
                }
                Slog.w(TAG, "ActivityManager service is null, retry " + (iStartActivityAms + 1) + "/3");
            } catch (DeadObjectException unused) {
                Slog.w(TAG, "ActivityManager service died, clearing cache and retrying " + (iStartActivityAms + 1) + "/3");
                clearServiceCache();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
            } catch (RemoteException e4) {
                Slog.e(TAG, "RemoteException in startActivityAms", e4);
            } catch (Exception e5) {
                Slog.e(TAG, "Unexpected error in startActivityAms", e5);
            }
            iStartActivityAms++;
        }
        Slog.e(TAG, "Failed to start activity AMS after 3 retries");
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.content.ComponentName] */
    public ComponentName startService(Intent intent, String str, boolean z3, int i4) {
        int i5 = 0;
        ?? StartService = intent;
        while (i5 < 3) {
            try {
                IBActivityManagerService service = getService();
                if (service != 0) {
                    StartService = service.startService(StartService, str, z3, i4);
                    return StartService;
                }
                Slog.w(TAG, "ActivityManager service is null, retry " + (i5 + 1) + "/3");
            } catch (DeadObjectException unused) {
                Slog.w(TAG, "ActivityManager service died, clearing cache and retrying " + (i5 + 1) + "/3");
                clearServiceCache();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
            } catch (RemoteException e4) {
                Slog.e(TAG, "RemoteException in startService", e4);
            } catch (Exception e5) {
                Slog.e(TAG, "Unexpected error in startService", e5);
            }
            i5++;
            StartService = StartService;
        }
        Slog.e(TAG, "Failed to start service after 3 retries");
        return null;
    }

    public int stopService(Intent intent, String str, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                return service.stopService(intent, str, i4);
            }
            return -1;
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return -1;
        }
    }

    public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.stopServiceToken(componentName, iBinder, i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void unbindService(IBinder iBinder, int i4) {
        try {
            IBActivityManagerService service = getService();
            if (service != null) {
                service.unbindService(iBinder, i4);
            }
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }
}
