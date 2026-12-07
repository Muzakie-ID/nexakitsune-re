package top.niunaijun.blackbox.proxy;

import a0.o;
import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.dispatcher.AppServiceDispatcher;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class ProxyService extends Service {
    public static final String TAG = "StubService";

    public static class P0 extends ProxyService {
    }

    public static class P1 extends ProxyService {
    }

    public static class P10 extends ProxyService {
    }

    public static class P11 extends ProxyService {
    }

    public static class P12 extends ProxyService {
    }

    public static class P13 extends ProxyService {
    }

    public static class P14 extends ProxyService {
    }

    public static class P15 extends ProxyService {
    }

    public static class P16 extends ProxyService {
    }

    public static class P17 extends ProxyService {
    }

    public static class P18 extends ProxyService {
    }

    public static class P19 extends ProxyService {
    }

    public static class P2 extends ProxyService {
    }

    public static class P20 extends ProxyService {
    }

    public static class P21 extends ProxyService {
    }

    public static class P22 extends ProxyService {
    }

    public static class P23 extends ProxyService {
    }

    public static class P24 extends ProxyService {
    }

    public static class P25 extends ProxyService {
    }

    public static class P26 extends ProxyService {
    }

    public static class P27 extends ProxyService {
    }

    public static class P28 extends ProxyService {
    }

    public static class P29 extends ProxyService {
    }

    public static class P3 extends ProxyService {
    }

    public static class P30 extends ProxyService {
    }

    public static class P31 extends ProxyService {
    }

    public static class P32 extends ProxyService {
    }

    public static class P33 extends ProxyService {
    }

    public static class P34 extends ProxyService {
    }

    public static class P35 extends ProxyService {
    }

    public static class P36 extends ProxyService {
    }

    public static class P37 extends ProxyService {
    }

    public static class P38 extends ProxyService {
    }

    public static class P39 extends ProxyService {
    }

    public static class P4 extends ProxyService {
    }

    public static class P40 extends ProxyService {
    }

    public static class P41 extends ProxyService {
    }

    public static class P42 extends ProxyService {
    }

    public static class P43 extends ProxyService {
    }

    public static class P44 extends ProxyService {
    }

    public static class P45 extends ProxyService {
    }

    public static class P46 extends ProxyService {
    }

    public static class P47 extends ProxyService {
    }

    public static class P48 extends ProxyService {
    }

    public static class P49 extends ProxyService {
    }

    public static class P5 extends ProxyService {
    }

    public static class P6 extends ProxyService {
    }

    public static class P7 extends ProxyService {
    }

    public static class P8 extends ProxyService {
    }

    public static class P9 extends ProxyService {
    }

    private void showNotification() {
        o oVar = new o(getApplicationContext(), getPackageName() + ".blackbox_proxy");
        oVar.f103g = 2;
        if (BuildCompat.isOreo()) {
            startForeground(BlackBoxCore.getHostPkg().hashCode(), oVar.a());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return AppServiceDispatcher.get().onBind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AppServiceDispatcher.get().onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        AppServiceDispatcher.get().onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        AppServiceDispatcher.get().onLowMemory();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        AppServiceDispatcher.get().onStartCommand(intent, i4, i5);
        return 2;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        AppServiceDispatcher.get().onTrimMemory(i4);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        AppServiceDispatcher.get().onUnbind(intent);
        return false;
    }
}
