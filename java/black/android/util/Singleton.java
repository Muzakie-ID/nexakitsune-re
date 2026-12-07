package black.android.util;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.util.Singleton")
public interface Singleton {
    @BMethod
    Object get();

    @BField
    Object mInstance();
}
