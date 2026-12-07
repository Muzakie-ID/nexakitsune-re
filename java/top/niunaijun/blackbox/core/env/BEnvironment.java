package top.niunaijun.blackbox.core.env;

import android.content.Context;
import java.io.File;
import java.util.Locale;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class BEnvironment {
    private static final File sVirtualRoot = new File(BlackBoxCore.getContext().getCacheDir().getParent(), "blackbox");
    private static File sExternalVirtualRoot = BlackBoxCore.getContext().getExternalFilesDir("blackbox");
    public static File JUNIT_JAR = new File(getCacheDir(), "junit.apk");
    public static File EMPTY_JAR = new File(getCacheDir(), "empty.apk");

    public static File getAccountsConf() {
        return new File(getSystemDir(), "accounts.conf");
    }

    public static File getAppDir(String str) {
        return new File(sVirtualRoot, "data/app/" + str);
    }

    public static File getAppLibDir(String str) {
        return new File(getAppDir(str), "lib");
    }

    public static File getAppRootDir() {
        return getAppDir("");
    }

    public static File getBaseApkDir(String str) {
        return new File(sVirtualRoot, "data/app/" + str + "/base.apk");
    }

    public static File getCacheDir() {
        return new File(sVirtualRoot, "cache");
    }

    public static File getDataCacheDir(String str, int i4) {
        return new File(getDataDir(str, i4), "cache");
    }

    public static File getDataDatabasesDir(String str, int i4) {
        return new File(getDataDir(str, i4), "databases");
    }

    public static File getDataDir(String str, int i4) {
        return new File(sVirtualRoot, String.format(Locale.CHINA, "data/user/%d/%s", Integer.valueOf(i4), str));
    }

    public static File getDataFilesDir(String str, int i4) {
        return new File(getDataDir(str, i4), "files");
    }

    public static File getDataLibDir(String str, int i4) {
        return new File(getDataDir(str, i4), "lib");
    }

    public static File getDeDataDir(String str, int i4) {
        return new File(sVirtualRoot, String.format(Locale.CHINA, "data/user_de/%d/%s", Integer.valueOf(i4), str));
    }

    public static File getExternalDataCacheDir(String str, int i4) {
        return new File(getExternalDataDir(str, i4), "cache");
    }

    public static File getExternalDataDir(String str, int i4) {
        return new File(getExternalUserDir(i4), String.format(Locale.CHINA, "Android/data/%s", str));
    }

    public static File getExternalDataFilesDir(String str, int i4) {
        return new File(getExternalDataDir(str, i4), "files");
    }

    public static File getExternalObbDir(String str, int i4) {
        return new File(getExternalUserDir(i4), String.format(Locale.CHINA, "Android/obb/%s", str));
    }

    public static File getExternalUserDir(int i4) {
        File file = new File(getExternalVirtualRoot(), String.format(Locale.CHINA, "storage/emulated/%d/", Integer.valueOf(i4)));
        FileUtils.mkdirs(file);
        return file;
    }

    public static synchronized File getExternalVirtualRoot() {
        try {
            File file = sExternalVirtualRoot;
            if (file == null || !file.isAbsolute()) {
                Context context = BlackBoxCore.getContext();
                File externalFilesDir = context.getExternalFilesDir("blackbox");
                if (externalFilesDir == null) {
                    externalFilesDir = new File(context.getFilesDir(), "blackbox");
                }
                sExternalVirtualRoot = externalFilesDir;
            }
            FileUtils.mkdirs(sExternalVirtualRoot);
        } catch (Throwable th) {
            throw th;
        }
        return sExternalVirtualRoot;
    }

    public static File getFakeLocationConf() {
        return new File(getSystemDir(), "fake-location.conf");
    }

    public static File getPackageConf(String str) {
        return new File(getAppDir(str), "package.conf");
    }

    public static File getProcDir() {
        return new File(sVirtualRoot, "proc");
    }

    public static File getSharedUserConf() {
        return new File(getSystemDir(), "shared-user.conf");
    }

    public static File getSystemDir() {
        return new File(sVirtualRoot, "system");
    }

    public static File getUidConf() {
        return new File(getSystemDir(), "uid.conf");
    }

    public static File getUserDir(int i4) {
        return new File(sVirtualRoot, String.format(Locale.CHINA, "data/user/%d", Integer.valueOf(i4)));
    }

    public static File getUserInfoConf() {
        return new File(getSystemDir(), "user.conf");
    }

    public static File getVirtualRoot() {
        return sVirtualRoot;
    }

    public static File getXPModuleConf() {
        return new File(getSystemDir(), "xposed-module.conf");
    }

    public static File getXSharedPreferences(String str, String str2) {
        return new File(getDataDir(str, BlackBoxCore.getUserId()), "shared_prefs/" + str2 + ".xml");
    }

    public static void load() {
        FileUtils.mkdirs(sVirtualRoot);
        FileUtils.mkdirs(getExternalVirtualRoot());
        FileUtils.mkdirs(getSystemDir());
        FileUtils.mkdirs(getCacheDir());
        FileUtils.mkdirs(getProcDir());
    }

    public static File getProcDir(int i4) {
        File file = new File(getProcDir(), String.format(Locale.CHINA, "%d", Integer.valueOf(i4)));
        FileUtils.mkdirs(file);
        return file;
    }
}
