package black.android.net.wifi;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.net.wifi.WifiManager")
public interface WifiManager {
    @BField
    IInterface mService();

    @BStaticField
    IInterface sService();
}
