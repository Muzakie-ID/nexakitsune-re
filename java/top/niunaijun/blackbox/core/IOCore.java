package top.niunaijun.blackbox.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.TrieTree;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SdCardPath"})
public class IOCore {
    public static final String TAG = "IOCore";
    private final Map<String, String> mRedirectMap = new LinkedHashMap();
    private static final IOCore sIOCore = new IOCore();
    private static final TrieTree mTrieTree = new TrieTree();
    private static final TrieTree sBlackTree = new TrieTree();
    private static final Map<String, Map<String, String>> sCachePackageRedirect = new HashMap();

    public static IOCore get() {
        return sIOCore;
    }

    private void hideRoot(Map<String, String> map) {
        map.put("/system/app/Superuser.apk", "/system/app/Superuser.apk-fake");
        map.put("/sbin/su", "/sbin/su-fake");
        map.put("/system/bin/su", "/system/bin/su-fake");
        map.put("/system/xbin/su", "/system/xbin/su-fake");
        map.put("/data/local/xbin/su", "/data/local/xbin/su-fake");
        map.put("/data/local/bin/su", "/data/local/bin/su-fake");
        map.put("/system/sd/xbin/su", "/system/sd/xbin/su-fake");
        map.put("/system/bin/failsafe/su", "/system/bin/failsafe/su-fake");
        map.put("/data/local/su", "/data/local/su-fake");
        map.put("/su/bin/su", "/su/bin/su-fake");
    }

    private void proc(Map<String, String> map) {
        int appPid = BlackBoxCore.getAppPid();
        String str = "/proc/" + Process.myPid() + "/";
        String absolutePath = new File(BEnvironment.getProcDir(appPid), "cmdline").getAbsolutePath();
        map.put(str + "cmdline", absolutePath);
        map.put("/proc/self/cmdline", absolutePath);
    }

    public void addBlackRedirect(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sBlackTree.add(str);
    }

    public void addRedirect(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.mRedirectMap.get(str) != null) {
            return;
        }
        mTrieTree.add(str);
        this.mRedirectMap.put(str, str2);
        if (!new File(str2).exists()) {
            FileUtils.mkdirs(str2);
        }
        NativeCore.addIORule(str, str2);
    }

    public void enableRedirect(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        String packageName = context.getPackageName();
        try {
            ApplicationInfo applicationInfo = BlackBoxCore.getBPackageManager().getApplicationInfo(packageName, 128, BlackBoxCore.getUserId());
            int hostUserId = BlackBoxCore.getHostUserId();
            linkedHashMap.put(String.format("/data/data/%s/lib", packageName), applicationInfo.nativeLibraryDir);
            linkedHashMap.put(String.format("/data/user/%d/%s/lib", Integer.valueOf(hostUserId), packageName), applicationInfo.nativeLibraryDir);
            linkedHashMap.put(String.format("/data/data/%s", packageName), applicationInfo.dataDir);
            linkedHashMap.put(String.format("/data/user/%d/%s", Integer.valueOf(hostUserId), packageName), applicationInfo.dataDir);
            File file = new File(BEnvironment.getVirtualRoot(), "profiles");
            FileUtils.mkdirs(file.getAbsolutePath());
            linkedHashMap.put("/data/misc/profiles", file.getAbsolutePath());
            File file2 = new File(file, String.format("cur/%d/%s", Integer.valueOf(BlackBoxCore.getUserId()), packageName));
            File file3 = new File(file, String.format("ref/%d/%s", Integer.valueOf(BlackBoxCore.getUserId()), packageName));
            FileUtils.mkdirs(file2.getAbsolutePath());
            FileUtils.mkdirs(file3.getAbsolutePath());
            linkedHashMap.put(String.format("/data/misc/profiles/cur/%d/%s", Integer.valueOf(BlackBoxCore.getUserId()), packageName), file2.getAbsolutePath());
            linkedHashMap.put(String.format("/data/misc/profiles/ref/%d/%s", Integer.valueOf(BlackBoxCore.getUserId()), packageName), file3.getAbsolutePath());
            File externalUserDir = BEnvironment.getExternalUserDir(BlackBoxCore.getUserId());
            String[] strArr = {"data", "obb", "media"};
            for (int i4 = 0; i4 < 3; i4++) {
                String str = strArr[i4];
                File file4 = new File(externalUserDir, String.format("Android/%s/%s", str, packageName));
                FileUtils.mkdirs(file4.getAbsolutePath());
                String absolutePath = file4.getAbsolutePath();
                linkedHashMap.put(String.format("/sdcard/Android/%s/%s", str, packageName), absolutePath);
                linkedHashMap.put(String.format("/storage/emulated/%d/Android/%s/%s", Integer.valueOf(hostUserId), str, packageName), absolutePath);
                linkedHashMap.put(String.format("/storage/self/primary/Android/%s/%s", str, packageName), absolutePath);
                linkedHashMap.put(String.format("/mnt/user/%d/primary/Android/%s/%s", Integer.valueOf(hostUserId), str, packageName), absolutePath);
                linkedHashMap.put(String.format("/data/media/%d/Android/%s/%s", Integer.valueOf(hostUserId), str, packageName), absolutePath);
            }
            if (BlackBoxCore.get().isHideRoot()) {
                hideRoot(linkedHashMap);
            }
            proc(linkedHashMap);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        for (String str2 : linkedHashMap.keySet()) {
            get().addRedirect(str2, (String) linkedHashMap.get(str2));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            get().addBlackRedirect((String) it.next());
        }
        NativeCore.enableIO();
    }

    public String redirectPath(String str) {
        if (TextUtils.isEmpty(str) || str.contains("/blackbox/") || !TextUtils.isEmpty(sBlackTree.search(str))) {
            return str;
        }
        String strSearch = mTrieTree.search(str);
        if (TextUtils.isEmpty(strSearch)) {
            return str;
        }
        String str2 = this.mRedirectMap.get(strSearch);
        Objects.requireNonNull(str2);
        return str.replace(strSearch, str2);
    }

    public File redirectPath(File file) {
        if (file == null) {
            return null;
        }
        return new File(redirectPath(file.getAbsolutePath()));
    }

    public String redirectPath(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strSearch = mTrieTree.search(str);
        if (TextUtils.isEmpty(strSearch)) {
            return str;
        }
        String str2 = map.get(strSearch);
        Objects.requireNonNull(str2);
        return str.replace(strSearch, str2);
    }

    public File redirectPath(File file, Map<String, String> map) {
        if (file == null) {
            return null;
        }
        return new File(redirectPath(file.getAbsolutePath(), map));
    }
}
