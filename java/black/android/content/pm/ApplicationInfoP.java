package black.android.content.pm;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.content.pm.ApplicationInfo")
public interface ApplicationInfoP {
    @BMethod
    void setHiddenApiEnforcementPolicy(int i4);

    @BField
    String[] splitClassLoaderNames();
}
