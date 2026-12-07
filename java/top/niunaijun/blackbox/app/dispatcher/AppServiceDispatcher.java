package top.niunaijun.blackbox.app.dispatcher;

import a.d;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.ServiceRecord;
import top.niunaijun.blackbox.entity.UnbindRecord;
import top.niunaijun.blackbox.proxy.record.ProxyServiceRecord;

/* JADX INFO: loaded from: classes.dex */
public class AppServiceDispatcher {
    public static final String TAG = "AppServiceDispatcher";
    private static final AppServiceDispatcher sServiceDispatcher = new AppServiceDispatcher();
    private Map<Intent.FilterComparison, ServiceRecord> mService = new HashMap();
    private final Handler mHandler = BlackBoxCore.get().getHandler();

    private ServiceRecord findRecord(Intent intent) {
        return this.mService.get(new Intent.FilterComparison(intent));
    }

    public static AppServiceDispatcher get() {
        return sServiceDispatcher;
    }

    private Service getOrCreateService(ProxyServiceRecord proxyServiceRecord) {
        Intent intent = proxyServiceRecord.mServiceIntent;
        ServiceInfo serviceInfo = proxyServiceRecord.mServiceInfo;
        IBinder iBinder = proxyServiceRecord.mToken;
        ServiceRecord serviceRecordFindRecord = findRecord(intent);
        if (serviceRecordFindRecord != null && serviceRecordFindRecord.getService() != null) {
            return serviceRecordFindRecord.getService();
        }
        Service serviceCreateService = BlackBoxCore.currentActivityThread().createService(serviceInfo, iBinder);
        if (serviceCreateService == null) {
            return null;
        }
        ServiceRecord serviceRecord = new ServiceRecord();
        serviceRecord.setService(serviceCreateService);
        this.mService.put(new Intent.FilterComparison(intent), serviceRecord);
        return serviceCreateService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopService$0(ServiceRecord serviceRecord) {
        serviceRecord.getService().onDestroy();
    }

    public IBinder onBind(Intent intent) {
        Service orCreateService;
        ProxyServiceRecord proxyServiceRecordCreate = ProxyServiceRecord.create(intent);
        Intent intent2 = proxyServiceRecordCreate.mServiceIntent;
        ServiceInfo serviceInfo = proxyServiceRecordCreate.mServiceInfo;
        if (intent2 == null || serviceInfo == null || (orCreateService = getOrCreateService(proxyServiceRecordCreate)) == null) {
            return null;
        }
        intent2.setExtrasClassLoader(orCreateService.getClassLoader());
        ServiceRecord serviceRecordFindRecord = findRecord(intent2);
        serviceRecordFindRecord.incrementAndGetBindCount(intent2);
        if (serviceRecordFindRecord.hasBinder(intent2)) {
            if (serviceRecordFindRecord.isRebind()) {
                orCreateService.onRebind(intent2);
                serviceRecordFindRecord.setRebind(false);
            }
            return serviceRecordFindRecord.getBinder(intent2);
        }
        try {
            IBinder iBinderOnBind = orCreateService.onBind(intent2);
            serviceRecordFindRecord.addBinder(intent2, iBinderOnBind);
            return iBinderOnBind;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (this.mService.size() > 0) {
            Iterator<ServiceRecord> it = this.mService.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().getService().onConfigurationChanged(configuration);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public void onDestroy() {
        if (this.mService.size() > 0) {
            Iterator<ServiceRecord> it = this.mService.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().getService().onDestroy();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        this.mService.clear();
    }

    public void onLowMemory() {
        if (this.mService.size() > 0) {
            Iterator<ServiceRecord> it = this.mService.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().getService().onLowMemory();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public int onStartCommand(Intent intent, int i4, int i5) {
        Service orCreateService;
        ProxyServiceRecord proxyServiceRecordCreate = ProxyServiceRecord.create(intent);
        if (proxyServiceRecordCreate.mServiceIntent == null || proxyServiceRecordCreate.mServiceInfo == null || (orCreateService = getOrCreateService(proxyServiceRecordCreate)) == null) {
            return 2;
        }
        proxyServiceRecordCreate.mServiceIntent.setExtrasClassLoader(orCreateService.getClassLoader());
        findRecord(proxyServiceRecordCreate.mServiceIntent).setStartId(proxyServiceRecordCreate.mStartId);
        try {
            int iOnStartCommand = orCreateService.onStartCommand(proxyServiceRecordCreate.mServiceIntent, i4, proxyServiceRecordCreate.mStartId);
            BlackBoxCore.getBActivityManager().onStartCommand(intent, proxyServiceRecordCreate.mUserId);
            return iOnStartCommand;
        } catch (Throwable th) {
            th.printStackTrace();
            return 2;
        }
    }

    public void onTrimMemory(int i4) {
        if (this.mService.size() > 0) {
            Iterator<ServiceRecord> it = this.mService.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().getService().onTrimMemory(i4);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public boolean onUnbind(Intent intent) {
        Service orCreateService;
        ProxyServiceRecord proxyServiceRecordCreate = ProxyServiceRecord.create(intent);
        Intent intent2 = proxyServiceRecordCreate.mServiceIntent;
        if (intent2 != null && proxyServiceRecordCreate.mServiceInfo != null) {
            try {
                UnbindRecord unbindRecordOnServiceUnbind = BlackBoxCore.getBActivityManager().onServiceUnbind(intent, BlackBoxCore.getUserId());
                if (unbindRecordOnServiceUnbind == null || (orCreateService = getOrCreateService(proxyServiceRecordCreate)) == null) {
                    return false;
                }
                proxyServiceRecordCreate.mServiceIntent.setExtrasClassLoader(orCreateService.getClassLoader());
                ServiceRecord serviceRecordFindRecord = findRecord(intent2);
                boolean z3 = unbindRecordOnServiceUnbind.getStartId() == 0;
                if (z3 || serviceRecordFindRecord.decreaseConnectionCount(intent2)) {
                    orCreateService.onUnbind(intent2);
                    if (z3) {
                        orCreateService.onDestroy();
                        BlackBoxCore.getBActivityManager().onServiceDestroy(intent, BlackBoxCore.getUserId());
                        this.mService.remove(new Intent.FilterComparison(intent2));
                    }
                    serviceRecordFindRecord.setRebind(true);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public IBinder peekService(Intent intent) {
        ServiceRecord serviceRecordFindRecord = findRecord(intent);
        if (serviceRecordFindRecord == null) {
            return null;
        }
        return serviceRecordFindRecord.getBinder(intent);
    }

    public void stopService(Intent intent) {
        ServiceRecord serviceRecordFindRecord;
        if (intent == null || (serviceRecordFindRecord = findRecord(intent)) == null || serviceRecordFindRecord.getService() == null || serviceRecordFindRecord.getStartId() <= 0) {
            return;
        }
        try {
            this.mHandler.post(new d(22, serviceRecordFindRecord));
            BlackBoxCore.getBActivityManager().onServiceDestroy(intent, BlackBoxCore.getUserId());
            this.mService.remove(new Intent.FilterComparison(intent));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
