package top.niunaijun.blackbox.fake.frameworks;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.x;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Collections;
import java.util.List;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.pm.IBPackageManagerService;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.entity.pm.InstallResult;
import top.niunaijun.blackbox.entity.pm.InstalledPackage;
import top.niunaijun.blackbox.utils.TransactionThrottler;

/* JADX INFO: loaded from: classes.dex */
public class BPackageManager extends BlackManager<IBPackageManagerService> {
    private final TransactionThrottler transactionThrottler = new TransactionThrottler();
    private static final BPackageManager sPackageManager = new BPackageManager();
    private static volatile boolean sIsFindingApkPath = false;

    private void crash(Throwable th) {
        th.printStackTrace();
    }

    private ApplicationInfo createFallbackApplicationInfo(String str, int i4, int i5) throws Throwable {
        Log.w(BlackManager.TAG, "Creating fallback ApplicationInfo for " + str);
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.packageName = str;
        applicationInfo.flags = i4;
        applicationInfo.uid = 0;
        String strFindActualApkPath = findActualApkPath(str);
        if (strFindActualApkPath != null) {
            applicationInfo.sourceDir = strFindActualApkPath;
            applicationInfo.publicSourceDir = strFindActualApkPath;
        } else {
            Log.w(BlackManager.TAG, "No APK found for " + str + ", using null paths to prevent I/O errors");
            applicationInfo.sourceDir = null;
            applicationInfo.publicSourceDir = null;
        }
        applicationInfo.dataDir = "/data/data/" + str;
        applicationInfo.nativeLibraryDir = "/data/app-lib/" + str;
        applicationInfo.metaData = new Bundle();
        applicationInfo.splitNames = new String[0];
        applicationInfo.flags |= 4227072;
        return applicationInfo;
    }

    private Intent createFallbackLaunchIntent(String str) {
        try {
            Intent launchIntentForPackage = BlackBoxCore.getContext().getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                return launchIntentForPackage;
            }
        } catch (Exception e4) {
            Log.w(BlackManager.TAG, "Fallback launch intent failed for " + str, e4);
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        intent.setFlags(268435456);
        return intent;
    }

    private PackageInfo createFallbackPackageInfo(String str, int i4, int i5) {
        Log.w(BlackManager.TAG, "Creating fallback PackageInfo for " + str);
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = str;
        packageInfo.versionCode = 1;
        packageInfo.versionName = "1.0";
        packageInfo.applicationInfo = createFallbackApplicationInfo(str, i4, i5);
        packageInfo.firstInstallTime = System.currentTimeMillis();
        packageInfo.lastUpdateTime = System.currentTimeMillis();
        packageInfo.installLocation = 0;
        packageInfo.gids = new int[0];
        packageInfo.splitNames = new String[0];
        packageInfo.signatures = new Signature[0];
        return packageInfo;
    }

    private String findActualApkPath(String str) throws Throwable {
        if (sIsFindingApkPath) {
            Log.w(BlackManager.TAG, "findActualApkPath called recursively, returning null to prevent infinite loop.");
            return null;
        }
        sIsFindingApkPath = true;
        try {
            Log.d(BlackManager.TAG, "Skipping PackageManager call to prevent recursion for " + str);
            String[] strArr = {"/data/app/~~*/" + str + "-*/base.apk", "/data/app/~~*/" + str + "*/base.apk", "/data/app/" + str + "-1/base.apk", "/data/app/" + str + "-2/base.apk", "/data/app/" + str + "/base.apk", "/system/app/" + str + ".apk", "/system/priv-app/" + str + ".apk", "/system_ext/app/" + str + ".apk", "/product/app/" + str + ".apk", "/vendor/app/" + str + ".apk"};
            for (int i4 = 0; i4 < 10; i4++) {
                String str2 = strArr[i4];
                try {
                    if (isValidApkPath(str2)) {
                        Log.d(BlackManager.TAG, "Found existing APK at: " + str2);
                        sIsFindingApkPath = false;
                        return str2;
                    }
                } catch (Throwable th) {
                    th = th;
                    sIsFindingApkPath = false;
                    throw th;
                }
            }
            String strFindHashBasedApkPath = findHashBasedApkPath(str);
            if (strFindHashBasedApkPath != null) {
                Log.d(BlackManager.TAG, "Found hash-based APK at: " + strFindHashBasedApkPath);
                sIsFindingApkPath = false;
                return strFindHashBasedApkPath;
            }
            Log.w(BlackManager.TAG, "No existing APK found for " + str + ", using null path");
            sIsFindingApkPath = false;
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String findHashBasedApkPath(final String str) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        try {
            File file = new File("/data/app");
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new a())) == null) {
                return null;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory() && (fileArrListFiles2 = file2.listFiles(new FilenameFilter() { // from class: top.niunaijun.blackbox.fake.frameworks.b
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file3, String str2) {
                        return BPackageManager.lambda$findHashBasedApkPath$1(str, file3, str2);
                    }
                })) != null) {
                    for (File file3 : fileArrListFiles2) {
                        if (file3.isDirectory()) {
                            File file4 = new File(file3, "base.apk");
                            if (isValidApkPath(file4.getAbsolutePath())) {
                                return file4.getAbsolutePath();
                            }
                        }
                    }
                }
            }
        } catch (Exception e4) {
            StringBuilder sbI = x.i("Error searching for hash-based APK path for ", str, ": ");
            sbI.append(e4.getMessage());
            Log.d(BlackManager.TAG, sbI.toString());
        }
        return null;
    }

    public static BPackageManager get() {
        return sPackageManager;
    }

    private boolean isInstalledFallback(String str) {
        try {
            BlackBoxCore.getContext().getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception unused) {
            Log.d(BlackManager.TAG, "Fallback isInstalled check failed for " + str + ", assuming not installed");
            if (str == null || !(str.equals("com.media.bestrecorder.audiorecorder") || str.startsWith("top.niunaijun.blackbox"))) {
                return false;
            }
            Log.w(BlackManager.TAG, "Returning true for known app " + str + " despite fallback failure");
            return true;
        }
    }

    private boolean isValidApkPath(String str) {
        try {
            if (str.contains("*")) {
                return false;
            }
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            if (!file.canRead()) {
                Log.d(BlackManager.TAG, "APK file not readable: ".concat(str));
                return false;
            }
            long length = file.length();
            if (length >= 1024) {
                return true;
            }
            Log.d(BlackManager.TAG, "APK file too small: " + str + " (size: " + length + ")");
            return false;
        } catch (Exception e4) {
            StringBuilder sbI = x.i("Error checking APK path ", str, ": ");
            sbI.append(e4.getMessage());
            Log.d(BlackManager.TAG, sbI.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findHashBasedApkPath$0(File file, String str) {
        return str.startsWith("~~") && str.endsWith("==");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findHashBasedApkPath$1(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    private boolean shouldUseFallbackMode() {
        return this.transactionThrottler.getFailureCount() >= 2 || !isServiceHealthy();
    }

    public void clearPackage(String str, int i4) {
        try {
            getService().clearPackage(str, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void forceReinitialize() {
        Log.d(BlackManager.TAG, "Force reinitializing PackageManager service");
        clearServiceCache();
        resetTransactionThrottler();
        try {
            if (getService() != null) {
                Log.d(BlackManager.TAG, "Successfully reinitialized PackageManager service");
            } else {
                Log.w(BlackManager.TAG, "Failed to reinitialize PackageManager service");
            }
        } catch (Exception e4) {
            Log.e(BlackManager.TAG, "Error during service reinitialization", e4);
        }
    }

    public ActivityInfo getActivityInfo(ComponentName componentName, int i4, int i5) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.getActivityInfo(componentName, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getActivityInfo, returning null");
            return null;
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getActivityInfo for " + componentName, e4);
            return null;
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getActivityInfo for " + componentName, e5);
            return null;
        }
    }

    public ApplicationInfo getApplicationInfo(String str, int i4, int i5) {
        try {
            IBPackageManagerService serviceWithFallback = getServiceWithFallback();
            if (serviceWithFallback != null) {
                return serviceWithFallback.getApplicationInfo(str, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getApplicationInfo, using fallback");
            return createFallbackApplicationInfo(str, i4, i5);
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getApplicationInfo for " + str, e4);
            return createFallbackApplicationInfo(str, i4, i5);
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getApplicationInfo for " + str, e5);
            return createFallbackApplicationInfo(str, i4, i5);
        }
    }

    public List<ApplicationInfo> getInstalledApplications(int i4, int i5) {
        try {
            return getService().getInstalledApplications(i4, i5);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<PackageInfo> getInstalledPackages(int i4, int i5) {
        try {
            return getService().getInstalledPackages(i4, i5);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<InstalledPackage> getInstalledPackagesAsUser(int i4) {
        try {
            return getService().getInstalledPackagesAsUser(i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return Collections.emptyList();
        }
    }

    public Intent getLaunchIntentForPackage(String str, int i4) {
        if (shouldUseFallbackMode()) {
            Log.w(BlackManager.TAG, "Using fallback launch intent for " + str + " due to service failures");
            return createFallbackLaunchIntent(str);
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.INFO");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = queryIntentActivities(intent, 0, intent.resolveTypeIfNeeded(BlackBoxCore.getContext().getContentResolver()), i4);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            intent.removeCategory("android.intent.category.INFO");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            listQueryIntentActivities = queryIntentActivities(intent, 0, intent.resolveTypeIfNeeded(BlackBoxCore.getContext().getContentResolver()), i4);
        }
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            return null;
        }
        Intent intent2 = new Intent(intent);
        intent2.setFlags(268435456);
        intent2.setClassName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name);
        return intent2;
    }

    public PackageInfo getPackageInfo(String str, int i4, int i5) {
        try {
            IBPackageManagerService serviceWithFallback = getServiceWithFallback();
            if (serviceWithFallback != null) {
                return serviceWithFallback.getPackageInfo(str, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getPackageInfo, using fallback");
            return createFallbackPackageInfo(str, i4, i5);
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getPackageInfo for " + str, e4);
            return createFallbackPackageInfo(str, i4, i5);
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getPackageInfo for " + str, e5);
            return createFallbackPackageInfo(str, i4, i5);
        }
    }

    public String[] getPackagesForUid(int i4) {
        try {
            return getService().getPackagesForUid(i4, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return new String[0];
        }
    }

    public ProviderInfo getProviderInfo(ComponentName componentName, int i4, int i5) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.getProviderInfo(componentName, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getProviderInfo, returning null");
            return null;
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getProviderInfo for " + componentName, e4);
            return null;
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getProviderInfo for " + componentName, e5);
            return null;
        }
    }

    public ActivityInfo getReceiverInfo(ComponentName componentName, int i4, int i5) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.getReceiverInfo(componentName, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getReceiverInfo, returning null");
            return null;
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getReceiverInfo for " + componentName, e4);
            return null;
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getReceiverInfo for " + componentName, e5);
            return null;
        }
    }

    public ServiceInfo getServiceInfo(ComponentName componentName, int i4, int i5) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.getServiceInfo(componentName, i4, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null for getServiceInfo, returning null");
            return null;
        } catch (RemoteException e4) {
            Log.e(BlackManager.TAG, "RemoteException in getServiceInfo for " + componentName, e4);
            return null;
        } catch (Exception e5) {
            Log.e(BlackManager.TAG, "Exception in getServiceInfo for " + componentName, e5);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.frameworks.BlackManager
    public String getServiceName() {
        return ServiceManager.PACKAGE_MANAGER;
    }

    public IBPackageManagerService getServiceWithFallback() {
        IBPackageManagerService service = getService();
        if (service != null) {
            return service;
        }
        Log.w(BlackManager.TAG, "PackageManager service is null, attempting reinitialization");
        forceReinitialize();
        return getService();
    }

    public InstallResult installPackageAsUser(String str, InstallOption installOption, int i4) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        PackageInfo packageArchiveInfo = BlackBoxCore.getPackageManager().getPackageArchiveInfo(str, 0);
                        if (packageArchiveInfo != null) {
                            String str2 = packageArchiveInfo.packageName;
                            if (str2.equals(BlackBoxCore.getHostPkg())) {
                                Log.w(BlackManager.TAG, "Attempt to install BlackBox app detected and blocked: ".concat(str2));
                                return new InstallResult().installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
                            }
                        }
                    } catch (Exception e4) {
                        Log.w(BlackManager.TAG, "Could not verify package info for: ".concat(str), e4);
                    }
                }
            } catch (RemoteException e5) {
                crash(e5);
                return null;
            }
        }
        return getService().installPackageAsUser(str, installOption, i4);
    }

    public boolean isInstalled(String str, int i4) {
        if (shouldUseFallbackMode()) {
            Log.w(BlackManager.TAG, "Using fallback isInstalled check for " + str + " due to service failures");
            return isInstalledFallback(str);
        }
        try {
            IBPackageManagerService service = getService();
            if (service == null) {
                Log.w(BlackManager.TAG, "PackageManager service is null, returning false for isInstalled check");
                return false;
            }
            boolean zIsInstalled = service.isInstalled(str, i4);
            this.transactionThrottler.reset();
            return zIsInstalled;
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during isInstalled check, clearing service and retrying", e4);
            this.transactionThrottler.recordFailure();
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 == null) {
                    return false;
                }
                boolean zIsInstalled2 = service2.isInstalled(str, i4);
                this.transactionThrottler.reset();
                return zIsInstalled2;
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for isInstalled check", e5);
                this.transactionThrottler.recordFailure();
                return false;
            }
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in isInstalled check", e6);
            this.transactionThrottler.recordFailure();
            return false;
        } catch (Exception e7) {
            Log.e(BlackManager.TAG, "Unexpected error in isInstalled check", e7);
            this.transactionThrottler.recordFailure();
            return false;
        }
    }

    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i4, String str, int i5) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.queryBroadcastReceivers(intent, i4, str, i5);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null, returning empty list for queryBroadcastReceivers");
            return Collections.emptyList();
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during queryBroadcastReceivers, clearing cache and retrying", e4);
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 != null) {
                    return service2.queryBroadcastReceivers(intent, i4, str, i5);
                }
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for queryBroadcastReceivers", e5);
            }
            return Collections.emptyList();
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in queryBroadcastReceivers", e6);
            crash(e6);
            return Collections.emptyList();
        }
    }

    public List<ProviderInfo> queryContentProviders(String str, int i4, int i5, int i6) {
        try {
            IBPackageManagerService service = getService();
            if (service != null) {
                return service.queryContentProviders(str, i4, i5, i6);
            }
            Log.w(BlackManager.TAG, "PackageManager service is null, returning empty list for queryContentProviders");
            return Collections.emptyList();
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during queryContentProviders, clearing cache and retrying", e4);
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 != null) {
                    return service2.queryContentProviders(str, i4, i5, i6);
                }
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for queryContentProviders", e5);
            }
            return Collections.emptyList();
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in queryContentProviders", e6);
            crash(e6);
            return Collections.emptyList();
        }
    }

    public List<ResolveInfo> queryIntentActivities(Intent intent, int i4, String str, int i5) {
        if (this.transactionThrottler.shouldThrottle()) {
            Log.w(BlackManager.TAG, "Throttling queryIntentActivities due to recent failures");
            return Collections.emptyList();
        }
        if (this.transactionThrottler.getFailureCount() >= 2) {
            Log.w(BlackManager.TAG, "Too many failures, returning empty list for queryIntentActivities");
            return Collections.emptyList();
        }
        try {
            IBPackageManagerService service = getService();
            if (service == null) {
                Log.w(BlackManager.TAG, "PackageManager service is null, returning empty list for queryIntentActivities");
                return Collections.emptyList();
            }
            List<ResolveInfo> listQueryIntentActivities = service.queryIntentActivities(intent, i4, str, i5);
            this.transactionThrottler.reset();
            return listQueryIntentActivities;
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during queryIntentActivities, clearing cache and retrying", e4);
            this.transactionThrottler.recordFailure();
            clearServiceCache();
            if (this.transactionThrottler.getFailureCount() < 3) {
                try {
                    IBPackageManagerService service2 = getService();
                    if (service2 != null) {
                        List<ResolveInfo> listQueryIntentActivities2 = service2.queryIntentActivities(intent, i4, str, i5);
                        this.transactionThrottler.reset();
                        return listQueryIntentActivities2;
                    }
                } catch (Exception e5) {
                    Log.e(BlackManager.TAG, "Retry failed for queryIntentActivities", e5);
                    this.transactionThrottler.recordFailure();
                }
            } else {
                Log.w(BlackManager.TAG, "Skipping retry due to too many failures");
            }
            return Collections.emptyList();
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in queryIntentActivities", e6);
            this.transactionThrottler.recordFailure();
            crash(e6);
            return Collections.emptyList();
        }
    }

    public void resetTransactionThrottler() {
        this.transactionThrottler.reset();
        Log.d(BlackManager.TAG, "Transaction throttler reset");
    }

    public ResolveInfo resolveActivity(Intent intent, int i4, String str, int i5) {
        if (this.transactionThrottler.shouldThrottle()) {
            Log.w(BlackManager.TAG, "Throttling resolveActivity due to recent failures");
            return null;
        }
        try {
            IBPackageManagerService service = getService();
            if (service == null) {
                Log.w(BlackManager.TAG, "PackageManager service is null, returning null for resolveActivity");
                return null;
            }
            ResolveInfo resolveInfoResolveActivity = service.resolveActivity(intent, i4, str, i5);
            this.transactionThrottler.reset();
            return resolveInfoResolveActivity;
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during resolveActivity, clearing service and retrying", e4);
            this.transactionThrottler.recordFailure();
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 != null) {
                    ResolveInfo resolveInfoResolveActivity2 = service2.resolveActivity(intent, i4, str, i5);
                    this.transactionThrottler.reset();
                    return resolveInfoResolveActivity2;
                }
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for resolveActivity", e5);
                this.transactionThrottler.recordFailure();
            }
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in resolveActivity", e6);
            this.transactionThrottler.recordFailure();
        } catch (Exception e7) {
            Log.e(BlackManager.TAG, "Unexpected error in resolveActivity", e7);
            this.transactionThrottler.recordFailure();
        }
    }

    public ProviderInfo resolveContentProvider(String str, int i4, int i5) {
        if (this.transactionThrottler.shouldThrottle()) {
            Log.w(BlackManager.TAG, "Throttling resolveContentProvider due to recent failures");
            return null;
        }
        try {
            IBPackageManagerService service = getService();
            if (service == null) {
                Log.w(BlackManager.TAG, "PackageManager service is null, returning null for resolveContentProvider");
                return null;
            }
            ProviderInfo providerInfoResolveContentProvider = service.resolveContentProvider(str, i4, i5);
            this.transactionThrottler.reset();
            return providerInfoResolveContentProvider;
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during resolveContentProvider, clearing service and retrying", e4);
            this.transactionThrottler.recordFailure();
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 != null) {
                    ProviderInfo providerInfoResolveContentProvider2 = service2.resolveContentProvider(str, i4, i5);
                    this.transactionThrottler.reset();
                    return providerInfoResolveContentProvider2;
                }
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for resolveContentProvider", e5);
                this.transactionThrottler.recordFailure();
            }
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in resolveContentProvider", e6);
            this.transactionThrottler.recordFailure();
        } catch (Exception e7) {
            Log.e(BlackManager.TAG, "Unexpected error in resolveContentProvider", e7);
            this.transactionThrottler.recordFailure();
        }
    }

    public ResolveInfo resolveIntent(Intent intent, String str, int i4, int i5) {
        try {
            return getService().resolveIntent(intent, str, i4, i5);
        } catch (RemoteException e4) {
            crash(e4);
            return null;
        }
    }

    public ResolveInfo resolveService(Intent intent, int i4, String str, int i5) {
        if (this.transactionThrottler.shouldThrottle()) {
            Log.w(BlackManager.TAG, "Throttling resolveService due to recent failures");
            return null;
        }
        try {
            IBPackageManagerService service = getService();
            if (service == null) {
                Log.w(BlackManager.TAG, "PackageManager service is null, returning null for resolveService");
                return null;
            }
            ResolveInfo resolveInfoResolveService = service.resolveService(intent, i4, str, i5);
            this.transactionThrottler.reset();
            return resolveInfoResolveService;
        } catch (DeadObjectException e4) {
            Log.w(BlackManager.TAG, "PackageManager service died during resolveService, clearing service and retrying", e4);
            this.transactionThrottler.recordFailure();
            clearServiceCache();
            try {
                IBPackageManagerService service2 = getService();
                if (service2 != null) {
                    ResolveInfo resolveInfoResolveService2 = service2.resolveService(intent, i4, str, i5);
                    this.transactionThrottler.reset();
                    return resolveInfoResolveService2;
                }
            } catch (Exception e5) {
                Log.e(BlackManager.TAG, "Retry failed for resolveService", e5);
                this.transactionThrottler.recordFailure();
            }
        } catch (RemoteException e6) {
            Log.e(BlackManager.TAG, "RemoteException in resolveService", e6);
            this.transactionThrottler.recordFailure();
        } catch (Exception e7) {
            Log.e(BlackManager.TAG, "Unexpected error in resolveService", e7);
            this.transactionThrottler.recordFailure();
        }
    }

    public void stopPackage(String str, int i4) {
        try {
            getService().stopPackage(str, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void uninstallPackage(String str) {
        try {
            getService().uninstallPackage(str);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    public void uninstallPackageAsUser(String str, int i4) {
        try {
            getService().uninstallPackageAsUser(str, i4);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }
}
