package top.niunaijun.blackbox.core.system.pm;

/* JADX INFO: loaded from: classes.dex */
public interface PackageMonitor {
    void onPackageInstalled(String str, int i4);

    void onPackageUninstalled(String str, boolean z3, int i4);
}
