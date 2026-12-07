package black.android.net;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BConstructor;
import top.niunaijun.blackreflection.annotation.BField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.net.NetworkInfo")
public interface NetworkInfo {
    @BConstructor
    NetworkInfo _new(int i4);

    @BConstructor
    NetworkInfo _new(int i4, int i5, String str, String str2);

    @BField
    android.net.NetworkInfo.DetailedState mDetailedState();

    @BField
    boolean mIsAvailable();

    @BField
    int mNetworkType();

    @BField
    android.net.NetworkInfo.State mState();

    @BField
    String mTypeName();
}
