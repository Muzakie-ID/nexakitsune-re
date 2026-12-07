package top.niunaijun.blackbox.core.system.pm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import black.android.content.pm.BRApplicationInfoL;
import black.android.content.pm.BRApplicationInfoN;
import black.android.content.pm.BRPackageParserSigningDetails;
import black.android.content.pm.BRSigningInfo;
import black.android.content.res.BRAssetManager;
import java.util.ArrayList;
import java.util.HashSet;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.AppSystemEnv;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.utils.ArrayUtils;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SdCardPath", "NewApi"})
public class PackageManagerCompat {
    private static boolean checkUseInstalledOrHidden(int i4, BPackageUserState bPackageUserState, ApplicationInfo applicationInfo) {
        return (AppSystemEnv.isBlackPackage(applicationInfo.packageName) || !bPackageUserState.installed || bPackageUserState.hidden) ? false : true;
    }

    private static void fixJar(ApplicationInfo applicationInfo) {
        HashSet hashSet = new HashSet();
        if (BuildCompat.isQ() && FileUtils.isExist("/system/framework/org.apache.http.legacy.jar")) {
            hashSet.add("/system/framework/org.apache.http.legacy.jar");
        } else {
            hashSet.add("/system/framework/org.apache.http.legacy.boot.jar");
        }
        applicationInfo.sharedLibraryFiles = (String[]) hashSet.toArray(new String[0]);
    }

    public static ActivityInfo generateActivityInfo(BPackage.Activity activity, int i4, BPackageUserState bPackageUserState, int i5) {
        if (!checkUseInstalledOrHidden(i4, bPackageUserState, activity.info.applicationInfo)) {
            return null;
        }
        ActivityInfo activityInfo = new ActivityInfo(activity.info);
        activityInfo.metaData = activity.metaData;
        activityInfo.processName = BPackageManagerService.fixProcessName(activityInfo.packageName, activityInfo.processName);
        activityInfo.applicationInfo = generateApplicationInfo(activity.owner, i4, bPackageUserState, i5);
        return activityInfo;
    }

    public static ApplicationInfo generateApplicationInfo(BPackage bPackage, int i4, BPackageUserState bPackageUserState, int i5) {
        if (!checkUseInstalledOrHidden(i4, bPackageUserState, bPackage.applicationInfo)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = BlackBoxCore.getPackageManager().getApplicationInfo(BlackBoxCore.getHostPkg(), i4);
            String str = bPackage.baseCodePath;
            if (bPackage.applicationInfo == null) {
                bPackage.applicationInfo = BlackBoxCore.getPackageManager().getPackageArchiveInfo(str, 0).applicationInfo;
            }
            ApplicationInfo applicationInfo2 = new ApplicationInfo(bPackage.applicationInfo);
            if ((i4 & 128) != 0) {
                applicationInfo2.metaData = bPackage.mAppMetaData;
            }
            applicationInfo2.dataDir = BEnvironment.getDataDir(applicationInfo2.packageName, i5).getAbsolutePath();
            if (!bPackage.installOption.isFlag(1)) {
                applicationInfo2.nativeLibraryDir = BEnvironment.getAppLibDir(applicationInfo2.packageName).getAbsolutePath();
            }
            applicationInfo2.processName = BPackageManagerService.fixProcessName(bPackage.packageName, applicationInfo2.packageName);
            applicationInfo2.publicSourceDir = str;
            applicationInfo2.sourceDir = str;
            applicationInfo2.uid = bPackage.mExtras.appId;
            if (BuildCompat.isL()) {
                BRApplicationInfoL.get(applicationInfo2)._set_primaryCpuAbi(Build.CPU_ABI);
                BRApplicationInfoL.get(applicationInfo2)._set_scanPublicSourceDir(BRApplicationInfoL.get(applicationInfo).scanPublicSourceDir());
                BRApplicationInfoL.get(applicationInfo2)._set_scanSourceDir(BRApplicationInfoL.get(applicationInfo).scanSourceDir());
            }
            if (BuildCompat.isN()) {
                applicationInfo2.deviceProtectedDataDir = BEnvironment.getDeDataDir(bPackage.packageName, i5).getAbsolutePath();
                if (BRApplicationInfoN.get(applicationInfo2)._check_deviceEncryptedDataDir() != null) {
                    BRApplicationInfoN.get(applicationInfo2)._set_deviceEncryptedDataDir(applicationInfo2.deviceProtectedDataDir);
                }
                if (BRApplicationInfoN.get(applicationInfo2)._check_credentialEncryptedDataDir() != null) {
                    BRApplicationInfoN.get(applicationInfo2)._set_credentialEncryptedDataDir(applicationInfo2.dataDir);
                }
                if (BRApplicationInfoN.get(applicationInfo2)._check_deviceProtectedDataDir() != null) {
                    BRApplicationInfoN.get(applicationInfo2)._set_deviceProtectedDataDir(applicationInfo2.deviceProtectedDataDir);
                }
                if (BRApplicationInfoN.get(applicationInfo2)._check_credentialProtectedDataDir() != null) {
                    BRApplicationInfoN.get(applicationInfo2)._set_credentialProtectedDataDir(applicationInfo2.dataDir);
                }
            }
            fixJar(applicationInfo2);
            return applicationInfo2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static InstrumentationInfo generateInstrumentationInfo(BPackage.Instrumentation instrumentation, int i4) {
        if (instrumentation == null) {
            return null;
        }
        if ((i4 & 128) == 0) {
            return instrumentation.info;
        }
        InstrumentationInfo instrumentationInfo = new InstrumentationInfo(instrumentation.info);
        instrumentationInfo.metaData = instrumentation.metaData;
        return instrumentationInfo;
    }

    public static PackageInfo generatePackageInfo(BPackageSettings bPackageSettings, int i4, BPackageUserState bPackageUserState, int i5) {
        BPackage bPackage;
        if (bPackageSettings == null || (bPackage = bPackageSettings.pkg) == null) {
            return null;
        }
        try {
            return generatePackageInfo(bPackage, i4, 0L, 0L, bPackageUserState, i5);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static PermissionInfo generatePermissionInfo(BPackage.Permission permission, int i4) {
        if (permission == null) {
            return null;
        }
        if ((i4 & 128) == 0) {
            return permission.info;
        }
        PermissionInfo permissionInfo = new PermissionInfo(permission.info);
        permissionInfo.metaData = permission.metaData;
        return permissionInfo;
    }

    public static ProviderInfo generateProviderInfo(BPackage.Provider provider, int i4, BPackageUserState bPackageUserState, int i5) {
        if (!checkUseInstalledOrHidden(i4, bPackageUserState, provider.info.applicationInfo)) {
            return null;
        }
        ProviderInfo providerInfo = new ProviderInfo(provider.info);
        if (providerInfo.authority == null) {
            return null;
        }
        providerInfo.metaData = provider.metaData;
        providerInfo.processName = BPackageManagerService.fixProcessName(providerInfo.packageName, providerInfo.processName);
        if ((i4 & FileUtils.FileMode.MODE_ISUID) == 0) {
            providerInfo.uriPermissionPatterns = null;
        }
        providerInfo.applicationInfo = generateApplicationInfo(provider.owner, i4, bPackageUserState, i5);
        return providerInfo;
    }

    public static ServiceInfo generateServiceInfo(BPackage.Service service, int i4, BPackageUserState bPackageUserState, int i5) {
        if (!checkUseInstalledOrHidden(i4, bPackageUserState, service.info.applicationInfo)) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo(service.info);
        serviceInfo.metaData = service.metaData;
        serviceInfo.processName = BPackageManagerService.fixProcessName(serviceInfo.packageName, serviceInfo.processName);
        serviceInfo.applicationInfo = generateApplicationInfo(service.owner, i4, bPackageUserState, i5);
        return serviceInfo;
    }

    public static Resources getResources(Context context, ApplicationInfo applicationInfo) {
        BPackageSettings bPackageSetting = BPackageManagerService.get().getBPackageSetting(applicationInfo.packageName);
        if (bPackageSetting == null) {
            return null;
        }
        AssetManager assetManager_new = BRAssetManager.get()._new();
        BRAssetManager.get(assetManager_new).addAssetPath(bPackageSetting.pkg.baseCodePath);
        Resources resources = context.getResources();
        return new Resources(assetManager_new, resources.getDisplayMetrics(), resources.getConfiguration());
    }

    public static PackageInfo generatePackageInfo(BPackage bPackage, int i4, long j4, long j5, BPackageUserState bPackageUserState, int i5) {
        PackageInfo packageInfo = null;
        if (!checkUseInstalledOrHidden(i4, bPackageUserState, bPackage.applicationInfo)) {
            return null;
        }
        PackageInfo packageInfo2 = new PackageInfo();
        packageInfo2.packageName = bPackage.packageName;
        packageInfo2.versionCode = bPackage.mVersionCode;
        packageInfo2.versionName = bPackage.mVersionName;
        packageInfo2.sharedUserId = bPackage.mSharedUserId;
        packageInfo2.sharedUserLabel = bPackage.mSharedUserLabel;
        packageInfo2.applicationInfo = generateApplicationInfo(bPackage, i4, bPackageUserState, i5);
        packageInfo2.firstInstallTime = j4;
        packageInfo2.lastUpdateTime = j5;
        if (!bPackage.requestedPermissions.isEmpty()) {
            String[] strArr = new String[bPackage.requestedPermissions.size()];
            bPackage.requestedPermissions.toArray(strArr);
            packageInfo2.requestedPermissions = strArr;
        }
        if ((i4 & 256) != 0) {
            packageInfo2.gids = new int[0];
        }
        if ((i4 & 16384) != 0) {
            ArrayList<ConfigurationInfo> arrayList = bPackage.configPreferences;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                ConfigurationInfo[] configurationInfoArr = new ConfigurationInfo[size];
                packageInfo2.configPreferences = configurationInfoArr;
                bPackage.configPreferences.toArray(configurationInfoArr);
            }
            ArrayList<FeatureInfo> arrayList2 = bPackage.reqFeatures;
            int size2 = arrayList2 != null ? arrayList2.size() : 0;
            if (size2 > 0) {
                FeatureInfo[] featureInfoArr = new FeatureInfo[size2];
                packageInfo2.reqFeatures = featureInfoArr;
                bPackage.reqFeatures.toArray(featureInfoArr);
            }
        }
        if ((i4 & 1) != 0) {
            packageInfo2.activities = null;
            int size3 = bPackage.activities.size();
            if (size3 > 0) {
                ActivityInfo[] activityInfoArr = new ActivityInfo[size3];
                int i6 = 0;
                int i7 = 0;
                while (i6 < size3) {
                    activityInfoArr[i7] = generateActivityInfo(bPackage.activities.get(i6), i4, bPackageUserState, i5);
                    i6++;
                    i7++;
                }
                packageInfo2.activities = (ActivityInfo[]) ArrayUtils.trimToSize(activityInfoArr, i7);
            }
        }
        if ((i4 & 2) != 0) {
            packageInfo2.receivers = null;
            int size4 = bPackage.receivers.size();
            if (size4 > 0) {
                ActivityInfo[] activityInfoArr2 = new ActivityInfo[size4];
                int i8 = 0;
                int i9 = 0;
                while (i8 < size4) {
                    activityInfoArr2[i9] = generateActivityInfo(bPackage.receivers.get(i8), i4, bPackageUserState, i5);
                    i8++;
                    i9++;
                }
                packageInfo2.receivers = (ActivityInfo[]) ArrayUtils.trimToSize(activityInfoArr2, i9);
            }
        }
        if ((i4 & 4) != 0) {
            packageInfo2.services = null;
            int size5 = bPackage.services.size();
            if (size5 > 0) {
                ServiceInfo[] serviceInfoArr = new ServiceInfo[size5];
                int i10 = 0;
                for (int i11 = 0; i11 < size5; i11++) {
                    ServiceInfo serviceInfoGenerateServiceInfo = generateServiceInfo(bPackage.services.get(i11), i4, bPackageUserState, i5);
                    if (serviceInfoGenerateServiceInfo != null && ((i4 & 128) == 0 || serviceInfoGenerateServiceInfo.metaData != null)) {
                        int i12 = i10 + 1;
                        serviceInfoArr[i10] = serviceInfoGenerateServiceInfo;
                        i10 = i12;
                    }
                }
                packageInfo2.services = (ServiceInfo[]) ArrayUtils.trimToSize(serviceInfoArr, i10);
            }
        }
        if ((i4 & 8) != 0) {
            packageInfo2.providers = null;
            int size6 = bPackage.providers.size();
            if (size6 > 0) {
                ProviderInfo[] providerInfoArr = new ProviderInfo[size6];
                int i13 = 0;
                for (int i14 = 0; i14 < size6; i14++) {
                    ProviderInfo providerInfoGenerateProviderInfo = generateProviderInfo(bPackage.providers.get(i14), i4, bPackageUserState, i5);
                    if (providerInfoGenerateProviderInfo != null) {
                        providerInfoArr[i13] = providerInfoGenerateProviderInfo;
                        i13++;
                    }
                }
                packageInfo2.providers = (ProviderInfo[]) ArrayUtils.trimToSize(providerInfoArr, i13);
            }
        }
        if ((i4 & 16) != 0) {
            packageInfo2.instrumentation = null;
            int size7 = bPackage.instrumentation.size();
            if (size7 > 0) {
                packageInfo2.instrumentation = new InstrumentationInfo[size7];
                for (int i15 = 0; i15 < size7; i15++) {
                    packageInfo2.instrumentation[i15] = generateInstrumentationInfo(bPackage.instrumentation.get(i15), i4);
                }
            }
        }
        if ((i4 & 4096) != 0) {
            packageInfo2.permissions = null;
            int size8 = bPackage.permissions.size();
            if (size8 > 0) {
                packageInfo2.permissions = new PermissionInfo[size8];
                for (int i16 = 0; i16 < size8; i16++) {
                    packageInfo2.permissions[i16] = generatePermissionInfo(bPackage.permissions.get(i16), i4);
                }
            }
            packageInfo2.requestedPermissions = null;
            int size9 = bPackage.requestedPermissions.size();
            if (size9 > 0) {
                packageInfo2.requestedPermissions = new String[size9];
                packageInfo2.requestedPermissionsFlags = new int[size9];
                for (int i17 = 0; i17 < size9; i17++) {
                    packageInfo2.requestedPermissions[i17] = bPackage.requestedPermissions.get(i17);
                }
            }
        }
        try {
            packageInfo = BlackBoxCore.getContext().getPackageManager().getPackageInfo(bPackage.packageName, i4);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if ((i4 & 64) != 0) {
            if (packageInfo == null) {
                packageInfo2.signatures = bPackage.mSignatures;
            } else {
                packageInfo2.signatures = packageInfo.signatures;
            }
        }
        if (BuildCompat.isPie() && (i4 & 134217728) != 0) {
            if (packageInfo != null) {
                packageInfo2.signingInfo = packageInfo.signingInfo;
            } else {
                PackageParser.SigningDetails signingDetails = PackageParser.SigningDetails.UNKNOWN;
                BRPackageParserSigningDetails.get(signingDetails)._set_signatures(bPackage.mSigningDetails.signatures);
                packageInfo2.signingInfo = BRSigningInfo.get()._new(signingDetails);
            }
        }
        return packageInfo2;
    }
}
