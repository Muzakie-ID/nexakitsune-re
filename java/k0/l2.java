package k0;

import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l2 {
    public static /* synthetic */ NetworkInfo b() {
        return new NetworkInfo(1, 0, "WIFI", "");
    }

    public static /* synthetic */ NetworkInfo c(int i4, int i5, String str, String str2) {
        return new NetworkInfo(i4, i5, str, str2);
    }

    public static /* synthetic */ NetworkInfo i() {
        return new NetworkInfo(0, 0, "MOBILE", "");
    }
}
