package top.niunaijun.blackbox.core.system.pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.os.Parcel;
import android.util.ArrayMap;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.PackageParserCompat;

/* JADX INFO: loaded from: classes.dex */
class Settings {
    public static final String TAG = "Settings";
    private final Map<String, Integer> mAppIds;
    private int mCurrUid;
    final ArrayMap<String, BPackageSettings> mPackages;
    private final Map<String, SharedUserSetting> mSharedUsers;

    public Settings() {
        ArrayMap<String, BPackageSettings> arrayMap = new ArrayMap<>();
        this.mPackages = arrayMap;
        this.mAppIds = new HashMap();
        this.mSharedUsers = SharedUserSetting.sSharedUsers;
        this.mCurrUid = 0;
        synchronized (arrayMap) {
            loadUidLP();
            SharedUserSetting.loadSharedUsers();
        }
    }

    private int acquireAndRegisterNewAppIdLPw(BPackageSettings bPackageSettings) {
        Integer num = this.mAppIds.get(bPackageSettings.pkg.packageName);
        if (num != null) {
            return num.intValue();
        }
        int i4 = this.mCurrUid;
        if (i4 >= 19999) {
            return -1;
        }
        int i5 = i4 + 1;
        this.mCurrUid = i5;
        this.mAppIds.put(bPackageSettings.pkg.packageName, Integer.valueOf(i5));
        return this.mCurrUid + BUserHandle.AID_APP_START;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void loadUidLP() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                try {
                    byte[] byteArray = FileUtils.toByteArray(BEnvironment.getUidConf());
                    if (byteArray != null && byteArray.length != 0) {
                        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                        parcelObtain.setDataPosition(0);
                        this.mCurrUid = parcelObtain.readInt();
                        HashMap hashMap = parcelObtain.readHashMap(HashMap.class.getClassLoader());
                        synchronized (this.mAppIds) {
                            this.mAppIds.clear();
                            this.mAppIds.putAll(hashMap);
                        }
                        parcelObtain.recycle();
                    }
                    parcelObtain.recycle();
                } catch (Exception unused) {
                    this.mCurrUid = 0;
                    synchronized (this.mAppIds) {
                        this.mAppIds.clear();
                    }
                }
            } catch (Exception unused2) {
                BEnvironment.getUidConf().delete();
                this.mCurrUid = 0;
                synchronized (this.mAppIds) {
                    this.mAppIds.clear();
                    parcelObtain.recycle();
                }
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    private PackageParser.Package parserApk(String str) {
        try {
            PackageParser packageParserCreateParser = PackageParserCompat.createParser(new File(str));
            PackageParser.Package r3 = PackageParserCompat.parsePackage(packageParserCreateParser, new File(str), 0);
            PackageParserCompat.collectCertificates(packageParserCreateParser, r3, 0);
            return r3;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private BPackageSettings reInstallBySystem(PackageInfo packageInfo, InstallOption installOption) {
        Slog.d(TAG, "reInstallBySystem: " + packageInfo.packageName);
        PackageParser.Package r4 = parserApk(packageInfo.applicationInfo.sourceDir);
        if (r4 == null) {
            throw new RuntimeException("parser apk error.");
        }
        r4.applicationInfo = BlackBoxCore.getPackageManager().getPackageInfo(r4.packageName, 0).applicationInfo;
        return getPackageLPw(r4.packageName, r4, installOption);
    }

    private void saveUidLP() {
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(BEnvironment.getUidConf());
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            try {
                Set<String> setKeySet = this.mPackages.keySet();
                for (String str : new HashSet(this.mAppIds.keySet())) {
                    if (!setKeySet.contains(str)) {
                        this.mAppIds.remove(str);
                    }
                }
                parcelObtain.writeInt(this.mCurrUid);
                parcelObtain.writeMap(this.mAppIds);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e4) {
                e4.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    private void updatePackageLP(File file) {
        String name = file.getName();
        Parcel parcelObtain = Parcel.obtain();
        try {
            byte[] byteArray = FileUtils.toByteArray(BEnvironment.getPackageConf(name));
            parcelObtain.unmarshall(byteArray, 0, byteArray.length);
            parcelObtain.setDataPosition(0);
            BPackageSettings bPackageSettings = new BPackageSettings(parcelObtain);
            bPackageSettings.pkg.mExtras = bPackageSettings;
            if (bPackageSettings.installOption.isFlag(1)) {
                PackageInfo packageInfo = BlackBoxCore.getPackageManager().getPackageInfo(name, 128);
                if (!packageInfo.applicationInfo.sourceDir.equals(bPackageSettings.pkg.baseCodePath)) {
                    BProcessManagerService.get().killAllByPackageName(bPackageSettings.pkg.packageName);
                    bPackageSettings.pkg = reInstallBySystem(packageInfo, bPackageSettings.installOption).pkg;
                }
            } else {
                BPackage bPackage = bPackageSettings.pkg;
                bPackage.applicationInfo = PackageManagerCompat.generateApplicationInfo(bPackage, 0, BPackageUserState.create(), 0);
            }
            bPackageSettings.save();
            this.mPackages.put(bPackageSettings.pkg.packageName, bPackageSettings);
            Slog.d(TAG, "loaded Package: " + name);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                FileUtils.deleteDir(file);
                removePackage(name);
                BProcessManagerService.get().killAllByPackageName(name);
                BPackageManagerService.get().onPackageUninstalled(name, true, -1);
                Slog.d(TAG, "bad Package: " + name);
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    public BPackageSettings getPackageLPw(String str, PackageParser.Package r4, InstallOption installOption) {
        BPackageSettings bPackageSettings = new BPackageSettings();
        BPackage bPackage = new BPackage(r4);
        bPackageSettings.pkg = bPackage;
        bPackage.installOption = installOption;
        bPackageSettings.installOption = installOption;
        bPackage.mExtras = bPackageSettings;
        bPackage.applicationInfo = PackageManagerCompat.generateApplicationInfo(bPackage, 0, BPackageUserState.create(), 0);
        synchronized (this.mPackages) {
            try {
                BPackageSettings bPackageSettings2 = this.mPackages.get(str);
                if (bPackageSettings2 != null) {
                    bPackageSettings.appId = bPackageSettings2.appId;
                    bPackageSettings.userState = bPackageSettings2.userState;
                } else if (!registerAppIdLPw(bPackageSettings)) {
                    throw new RuntimeException("registerAppIdLPw err.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bPackageSettings;
    }

    public boolean registerAppIdLPw(BPackageSettings bPackageSettings) {
        SharedUserSetting sharedUserSetting;
        String str = bPackageSettings.pkg.mSharedUserId;
        if (str != null) {
            sharedUserSetting = this.mSharedUsers.get(str);
            if (sharedUserSetting == null) {
                sharedUserSetting = new SharedUserSetting(str);
                sharedUserSetting.userId = acquireAndRegisterNewAppIdLPw(bPackageSettings);
                this.mSharedUsers.put(str, sharedUserSetting);
            }
        } else {
            sharedUserSetting = null;
        }
        if (sharedUserSetting != null) {
            bPackageSettings.appId = sharedUserSetting.userId;
            Slog.d(TAG, bPackageSettings.pkg.packageName + " sharedUserId = " + str + ", setAppId = " + bPackageSettings.appId);
        }
        if (bPackageSettings.appId == 0) {
            bPackageSettings.appId = acquireAndRegisterNewAppIdLPw(bPackageSettings);
        }
        boolean z3 = bPackageSettings.appId >= 0;
        saveUidLP();
        SharedUserSetting.saveSharedUsers();
        return z3;
    }

    public void removePackage(String str) {
        this.mPackages.remove(str);
    }

    public void scanPackage() {
        synchronized (this.mPackages) {
            try {
                File appRootDir = BEnvironment.getAppRootDir();
                FileUtils.mkdirs(appRootDir);
                for (File file : appRootDir.listFiles()) {
                    if (file.isDirectory()) {
                        scanPackage(file.getName());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void scanPackage(String str) {
        synchronized (this.mPackages) {
            updatePackageLP(BEnvironment.getAppDir(str));
        }
    }
}
