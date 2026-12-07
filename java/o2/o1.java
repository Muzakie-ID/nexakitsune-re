package o2;

import android.content.Context;
import top.niunaijun.blackbox.app.configuration.ClientConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends ClientConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f3795a;

    public o1(Context context) {
        this.f3795a = context;
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public final String getHostPackageName() {
        Context context = this.f3795a;
        String packageName = context != null ? context.getPackageName() : null;
        return packageName == null ? "com.nexa_kitsune" : packageName;
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public final boolean isEnableDaemonService() {
        return true;
    }
}
