package top.niunaijun.blackbox.core.system.pm.installer;

import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.pm.BPackageSettings;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class CreateUserExecutor implements Executor {
    @Override // top.niunaijun.blackbox.core.system.pm.installer.Executor
    public int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i4) {
        String str = bPackageSettings.pkg.packageName;
        FileUtils.deleteDir(BEnvironment.getDataLibDir(str, i4));
        FileUtils.mkdirs(BEnvironment.getDataDir(str, i4));
        FileUtils.mkdirs(BEnvironment.getDataCacheDir(str, i4));
        FileUtils.mkdirs(BEnvironment.getDataFilesDir(str, i4));
        FileUtils.mkdirs(BEnvironment.getDataDatabasesDir(str, i4));
        FileUtils.mkdirs(BEnvironment.getDeDataDir(str, i4));
        return 0;
    }
}
