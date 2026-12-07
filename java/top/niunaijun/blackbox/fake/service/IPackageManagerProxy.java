package top.niunaijun.blackbox.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import androidx.lifecycle.x;
import black.android.app.BRActivityThread;
import black.android.app.BRContextImpl;
import black.android.content.pm.BRPackageManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.GmsCore;
import top.niunaijun.blackbox.core.env.AppSystemEnv;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.fake.service.base.ValueMethodProxy;
import top.niunaijun.blackbox.utils.MethodParameterUtils;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;
import top.niunaijun.blackbox.utils.compat.ParceledListSliceCompat;

/* JADX INFO: loaded from: classes.dex */
public class IPackageManagerProxy extends BinderInvocationStub {
    public static final Set<String> HIDDEN_PACKAGES;
    public static final String TAG = "PackageManagerStub";

    @ProxyMethod("canRequestPackageInstalls")
    public static class CanRequestPackageInstalls extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkSelfPermission")
    public static class CheckSelfPermission extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            if (IPackageManagerProxy.isAudioPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "CheckSelfPermission: Granting audio permission: " + str + " to " + str2);
                return 0;
            }
            if (IPackageManagerProxy.isStorageOrMediaPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "CheckSelfPermission: Granting storage/media permission: " + str + " to " + str2);
                return 0;
            }
            if (!IPackageManagerProxy.isNotificationOrXiaomiPermission(str)) {
                return method.invoke(obj, objArr);
            }
            Slog.d(IPackageManagerProxy.TAG, "CheckSelfPermission: Granting notification/Xiaomi permission: " + str + " to " + str2);
            return 0;
        }
    }

    @ProxyMethod("checkUidPermission")
    public static class CheckUidPermission extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (IPackageManagerProxy.isStorageOrMediaPermission(str) || IPackageManagerProxy.isAudioPermission(str)) {
                            return 0;
                        }
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getDrawable")
    public static class DisableIconLoading extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IPackageManagerProxy.TAG, "Blocking icon loading to prevent resource errors");
            return null;
        }
    }

    @ProxyMethod("getActivityInfo")
    public static class GetActivityInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo activityInfo = BlackBoxCore.getBPackageManager().getActivityInfo(componentName, MethodParameterUtils.toInt(objArr[1]), BlackBoxCore.getUserId());
            if (activityInfo != null) {
                return activityInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getApplicationInfo")
    public static class GetApplicationInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (IPackageManagerProxy.isHiddenPackage(str)) {
                return null;
            }
            ApplicationInfo applicationInfo = BlackBoxCore.getBPackageManager().getApplicationInfo(str, MethodParameterUtils.toInt(objArr[1]), BlackBoxCore.getUserId());
            if (applicationInfo != null) {
                return applicationInfo;
            }
            if (IPackageManagerProxy.isGooglePlayServicesPackage(str) || AppSystemEnv.isOpenPackage(str)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getInstalledApplications")
    public static class GetInstalledApplications extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(BlackBoxCore.getBPackageManager().getInstalledApplications(MethodParameterUtils.toInt(objArr[0]), BlackBoxCore.getUserId()));
        }
    }

    @ProxyMethod("getInstalledPackages")
    public static class GetInstalledPackages extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(BlackBoxCore.getBPackageManager().getInstalledPackages(MethodParameterUtils.toInt(objArr[0]), BlackBoxCore.getUserId()));
        }
    }

    @ProxyMethod("getInstallerPackageName")
    public static class GetInstallerPackageName extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return GmsCore.VENDING_PKG;
        }
    }

    @ProxyMethod("getPackageInfo")
    public static class GetPackageInfo extends MethodHook {
        private PackageInfo createFakeGooglePlayServicesPackageInfo() {
            PackageInfo packageInfo = new PackageInfo();
            packageInfo.packageName = GmsCore.VENDING_PKG;
            packageInfo.versionName = "33.8.16-21";
            packageInfo.versionCode = 83381621;
            ApplicationInfo applicationInfo = new ApplicationInfo();
            applicationInfo.packageName = GmsCore.VENDING_PKG;
            applicationInfo.name = "Google Play Store";
            applicationInfo.flags = 1;
            applicationInfo.uid = 10001;
            packageInfo.applicationInfo = applicationInfo;
            Slog.d(IPackageManagerProxy.TAG, "GetPackageInfo: Providing fake Google Play Services info");
            return packageInfo;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int i4 = 0;
            String str = (String) objArr[0];
            int i5 = MethodParameterUtils.toInt(objArr[1]);
            if (IPackageManagerProxy.isHiddenPackage(str)) {
                return null;
            }
            if (GmsCore.VENDING_PKG.equals(str)) {
                return createFakeGooglePlayServicesPackageInfo();
            }
            PackageInfo packageInfo = BlackBoxCore.getBPackageManager().getPackageInfo(str, i5, BlackBoxCore.getUserId());
            if (packageInfo == null) {
                if (IPackageManagerProxy.isGooglePlayServicesPackage(str) || AppSystemEnv.isOpenPackage(str)) {
                    return method.invoke(obj, objArr);
                }
                return null;
            }
            if (packageInfo.requestedPermissions != null && packageInfo.requestedPermissionsFlags != null) {
                while (true) {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i4 >= strArr.length) {
                        break;
                    }
                    String str2 = strArr[i4];
                    if (str2 != null && (str2.equals("android.permission.RECORD_AUDIO") || str2.equals("android.permission.FOREGROUND_SERVICE_MICROPHONE") || str2.equals("android.permission.MODIFY_AUDIO_SETTINGS") || str2.equals("android.permission.CAPTURE_AUDIO_OUTPUT"))) {
                        int[] iArr = packageInfo.requestedPermissionsFlags;
                        iArr[i4] = iArr[i4] | 2;
                    }
                    i4++;
                }
            }
            return packageInfo;
        }
    }

    @ProxyMethod("getPackageUid")
    public static class GetPackageUid extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getPackagesForUid")
    public static class GetPackagesForUid extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int iIntValue = ((Integer) objArr[0]).intValue();
            if (iIntValue == BlackBoxCore.getHostUid()) {
                Integer numValueOf = Integer.valueOf(BActivityThread.getBUid());
                objArr[0] = numValueOf;
                iIntValue = numValueOf.intValue();
            }
            String[] packagesForUid = BlackBoxCore.getBPackageManager().getPackagesForUid(iIntValue);
            Slog.d(IPackageManagerProxy.TAG, objArr[0] + " , " + BActivityThread.getAppProcessName() + " GetPackagesForUid: " + Arrays.toString(packagesForUid));
            return packagesForUid;
        }
    }

    @ProxyMethod("getProviderInfo")
    public static class GetProviderInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ComponentName componentName = (ComponentName) objArr[0];
            ProviderInfo providerInfo = BlackBoxCore.getBPackageManager().getProviderInfo(componentName, MethodParameterUtils.toInt(objArr[1]), BlackBoxCore.getUserId());
            if (providerInfo != null) {
                return providerInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getReceiverInfo")
    public static class GetReceiverInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo receiverInfo = BlackBoxCore.getBPackageManager().getReceiverInfo(componentName, MethodParameterUtils.toInt(objArr[1]), BlackBoxCore.getUserId());
            if (receiverInfo != null) {
                return receiverInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getServiceInfo")
    public static class GetServiceInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ComponentName componentName = (ComponentName) objArr[0];
            ServiceInfo serviceInfo = BlackBoxCore.getBPackageManager().getServiceInfo(componentName, MethodParameterUtils.toInt(objArr[1]), BlackBoxCore.getUserId());
            if (serviceInfo != null) {
                return serviceInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getSharedLibraries")
    public static class GetSharedLibraries extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(new ArrayList());
        }
    }

    @ProxyMethod("queryIntentReceivers")
    public static class QueryBroadcastReceivers extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            List<ResolveInfo> listQueryBroadcastReceivers = BlackBoxCore.getBPackageManager().queryBroadcastReceivers((Intent) MethodParameterUtils.getFirstParam(objArr, Intent.class), ((Integer) MethodParameterUtils.getFirstParam(objArr, Integer.class)).intValue(), (String) MethodParameterUtils.getFirstParam(objArr, String.class), BActivityThread.getUserId());
            Slog.d(IPackageManagerProxy.TAG, "queryIntentReceivers: " + listQueryBroadcastReceivers);
            return BuildCompat.isN() ? ParceledListSliceCompat.create(listQueryBroadcastReceivers) : listQueryBroadcastReceivers;
        }
    }

    @ProxyMethod("queryContentProviders")
    public static class QueryContentProviders extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(BlackBoxCore.getBPackageManager().queryContentProviders(BlackBoxCore.getAppProcessName(), BlackBoxCore.getBUid(), MethodParameterUtils.toInt(objArr[2]), BlackBoxCore.getUserId()));
        }
    }

    @ProxyMethod("queryIntentActivities")
    public static class QueryIntentActivities extends MethodHook {
        private static List<ResolveInfo> castList(Object obj) {
            return (List) obj;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Intent intent = (Intent) MethodParameterUtils.getFirstParam(objArr, Intent.class);
            if (intent != null && IPackageManagerProxy.isHiddenPackage(intent.getPackage())) {
                ArrayList arrayList = new ArrayList();
                return BuildCompat.isN() ? ParceledListSliceCompat.create(arrayList) : arrayList;
            }
            Object objInvoke = method.invoke(obj, objArr);
            List<ResolveInfo> listCastList = null;
            if (objInvoke == null) {
                return null;
            }
            boolean z3 = false;
            if (objInvoke instanceof List) {
                listCastList = castList(objInvoke);
            } else {
                try {
                    Object objInvoke2 = objInvoke.getClass().getMethod("getList", new Class[0]).invoke(objInvoke, new Object[0]);
                    if (objInvoke2 instanceof List) {
                        listCastList = castList(objInvoke2);
                        z3 = true;
                    }
                } catch (Throwable th) {
                    Slog.w(IPackageManagerProxy.TAG, "QueryIntentActivities: unable to extract list: " + th.getMessage());
                }
            }
            if (listCastList == null) {
                return objInvoke;
            }
            ArrayList arrayList2 = new ArrayList(listCastList.size());
            for (ResolveInfo resolveInfo : listCastList) {
                if (!IPackageManagerProxy.isHiddenResolveInfo(resolveInfo)) {
                    arrayList2.add(resolveInfo);
                }
            }
            return z3 ? ParceledListSliceCompat.create(arrayList2) : arrayList2;
        }
    }

    @ProxyMethod("queryIntentServices")
    public static class QueryIntentServices extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (!IPackageManagerProxy.isCustomTabsIntent((Intent) MethodParameterUtils.getFirstParam(objArr, Intent.class))) {
                return method.invoke(obj, objArr);
            }
            ArrayList arrayList = new ArrayList();
            return BuildCompat.isN() ? ParceledListSliceCompat.create(arrayList) : arrayList;
        }
    }

    @ProxyMethod("requestPermissions")
    public static class RequestPermissions extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String[] strArr = (String[]) objArr[0];
            if (strArr != null) {
                Slog.d(IPackageManagerProxy.TAG, "RequestPermissions: Allowing permission request flow for: " + Arrays.toString(strArr));
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("resolveContentProvider")
    public static class ResolveContentProvider extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ProviderInfo providerInfoResolveContentProvider = BlackBoxCore.getBPackageManager().resolveContentProvider((String) objArr[0], MethodParameterUtils.toInt(objArr[1]), BActivityThread.getUserId());
            return providerInfoResolveContentProvider == null ? method.invoke(obj, objArr) : providerInfoResolveContentProvider;
        }
    }

    @ProxyMethod("resolveIntent")
    public static class ResolveIntent extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Intent intent = (Intent) objArr[0];
            if (intent != null && IPackageManagerProxy.isHiddenPackage(intent.getPackage())) {
                return null;
            }
            ResolveInfo resolveInfoResolveIntent = BlackBoxCore.getBPackageManager().resolveIntent(intent, (String) objArr[1], MethodParameterUtils.toInt(objArr[2]), BlackBoxCore.getUserId());
            if (resolveInfoResolveIntent != null) {
                return resolveInfoResolveIntent;
            }
            Object objInvoke = method.invoke(obj, objArr);
            if ((objInvoke instanceof ResolveInfo) && IPackageManagerProxy.isHiddenResolveInfo((ResolveInfo) objInvoke)) {
                return null;
            }
            return objInvoke;
        }
    }

    @ProxyMethod("resolveService")
    public static class ResolveService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Intent intent = (Intent) objArr[0];
            if (IPackageManagerProxy.isCustomTabsIntent(intent)) {
                return null;
            }
            ResolveInfo resolveInfoResolveService = BlackBoxCore.getBPackageManager().resolveService(intent, MethodParameterUtils.toInt(objArr[2]), (String) objArr[1], BlackBoxCore.getUserId());
            return resolveInfoResolveService != null ? resolveInfoResolveService : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setComponentEnabledSetting")
    public static class SetComponentEnabledSetting extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("setSplashScreenTheme")
    public static class SetSplashScreenTheme extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            Slog.d(IPackageManagerProxy.TAG, "SetSplashScreenTheme: Bypassing UID check for package: " + (objArr.length > 0 ? (String) objArr[0] : "unknown"));
            if (BuildCompat.isMIUI() || Build.MANUFACTURER.toLowerCase().contains("xiaomi") || Build.BRAND.toLowerCase().contains("xiaomi") || Build.DISPLAY.toLowerCase().contains("hyperos")) {
                Slog.d(IPackageManagerProxy.TAG, "SetSplashScreenTheme: Detected Xiaomi/HyperOS, using enhanced bypass");
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (SecurityException e4) {
                Slog.w(IPackageManagerProxy.TAG, "SetSplashScreenTheme: SecurityException caught, bypassing: " + e4.getMessage());
                return null;
            } catch (Exception e5) {
                if (!(e5.getCause() instanceof SecurityException)) {
                    throw e5;
                }
                Slog.w(IPackageManagerProxy.TAG, "SetSplashScreenTheme: SecurityException (wrapped) caught, bypassing: " + e5.getCause().getMessage());
                return null;
            }
        }
    }

    @ProxyMethod("shouldShowRequestPermissionRationale")
    public static class ShouldShowRequestPermissionRationale extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (IPackageManagerProxy.isAudioPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "ShouldShowRequestPermissionRationale: Not showing rationale for audio permission: " + str);
                return Boolean.FALSE;
            }
            if (IPackageManagerProxy.isStorageOrMediaPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "ShouldShowRequestPermissionRationale: Not showing rationale for storage/media permission: " + str);
                return Boolean.FALSE;
            }
            if (!IPackageManagerProxy.isNotificationOrXiaomiPermission(str)) {
                return method.invoke(obj, objArr);
            }
            Slog.d(IPackageManagerProxy.TAG, "ShouldShowRequestPermissionRationale: Not showing rationale for notification/Xiaomi permission: " + str);
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("checkPermission")
    public static class SimpleAudioPermissionHook extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            if (IPackageManagerProxy.isAudioPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "SimpleAudioPermissionHook: Granting audio permission: " + str + " to " + str2);
                return 0;
            }
            if (IPackageManagerProxy.isStorageOrMediaPermission(str)) {
                Slog.d(IPackageManagerProxy.TAG, "SimpleAudioPermissionHook: Granting storage/media permission: " + str + " to " + str2);
                return 0;
            }
            if (!IPackageManagerProxy.isNotificationOrXiaomiPermission(str)) {
                return method.invoke(obj, objArr);
            }
            Slog.d(IPackageManagerProxy.TAG, "SimpleAudioPermissionHook: Granting notification/Xiaomi permission: " + str + " to " + str2);
            return 0;
        }
    }

    public static class XiaomiSecurityBypass extends MethodHook {
        private static final String[] XIAOMI_SECURITY_METHODS = {"setApplicationEnabledSetting", "setComponentEnabledSetting", "setInstallLocation", "setInstallerPackageName", "setPackageStoppedState", "setSystemAppState", "setApplicationCategoryHint", "setApplicationHiddenSettingAsUser", "setBlockUninstallForUser", "setDefaultBrowserPackageNameAsUser", "setDistractingPackageRestrictionsAsUser", "setPackagesSuspendedAsUser", "setUpdateAvailable", "setRequiredForSystemUser", "setSystemAppHiddenUntilInstalled", "setHarmfulAppWarningEnabled", "setKeepUninstalledPackages", "verifyIntentFilter", "verifyPendingInstall", "extendVerificationTimeout", "setDefaultHomeActivity", "resetApplicationPreferences", "clearApplicationProfileData", "clearApplicationUserData", "deleteApplicationCacheFiles", "deleteApplicationCacheFilesAsUser", "freeStorageAndNotify", "freeStorage", "movePackage", "movePackageToSd", "movePrimaryStorage"};

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public String getMethodName() {
            return null;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            String name = method.getName();
            for (String str : XIAOMI_SECURITY_METHODS) {
                if (str.equals(name)) {
                    Slog.d(IPackageManagerProxy.TAG, "XiaomiSecurityBypass: Intercepting " + name + " on Xiaomi/HyperOS");
                    if (method.getReturnType() == Void.TYPE) {
                        return null;
                    }
                    if (method.getReturnType() == Boolean.TYPE) {
                        return Boolean.TRUE;
                    }
                    return method.getReturnType() == Integer.TYPE ? 0 : null;
                }
            }
            try {
                return method.invoke(obj, objArr);
            } catch (SecurityException e4) {
                StringBuilder sbI = x.i("XiaomiSecurityBypass: SecurityException in ", name, ", bypassing: ");
                sbI.append(e4.getMessage());
                Slog.w(IPackageManagerProxy.TAG, sbI.toString());
                if (method.getReturnType() == Boolean.TYPE) {
                    return Boolean.FALSE;
                }
                return method.getReturnType() == Integer.TYPE ? -1 : null;
            } catch (Exception e5) {
                if (!(e5.getCause() instanceof SecurityException)) {
                    throw e5;
                }
                StringBuilder sbI2 = x.i("XiaomiSecurityBypass: SecurityException (wrapped) in ", name, ", bypassing: ");
                sbI2.append(e5.getCause().getMessage());
                Slog.w(IPackageManagerProxy.TAG, sbI2.toString());
                if (method.getReturnType() == Boolean.TYPE) {
                    return Boolean.FALSE;
                }
                return method.getReturnType() == Integer.TYPE ? -1 : null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public boolean isEnable() {
            return BuildCompat.isMIUI() || Build.MANUFACTURER.toLowerCase().contains("xiaomi") || Build.BRAND.toLowerCase().contains("xiaomi") || Build.DISPLAY.toLowerCase().contains("hyperos");
        }
    }

    @ProxyMethod("getComponentEnabledSetting")
    public static class getComponentEnabledSetting extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            ComponentName componentName = (ComponentName) objArr[0];
            if (BlackBoxCore.getBPackageManager().getApplicationInfo(componentName.getPackageName(), 0, BActivityThread.getUserId()) != null) {
                return 0;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            throw new IllegalArgumentException();
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("com.facebook.katana");
        hashSet.add("com.facebook.lite");
        hashSet.add("com.facebook.orca");
        hashSet.add("com.ss.android.ugc.trill");
        hashSet.add("com.zhiliaoapp.musically");
        HIDDEN_PACKAGES = Collections.unmodifiableSet(hashSet);
    }

    public IPackageManagerProxy() {
        super(BRActivityThread.get().sPackageManager().asBinder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAudioPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.RECORD_AUDIO") || str.equals("android.permission.CAPTURE_AUDIO_OUTPUT") || str.equals("android.permission.MODIFY_AUDIO_SETTINGS") || str.equals("android.permission.FOREGROUND_SERVICE_MICROPHONE") || str.equals("android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION") || str.equals("android.permission.FOREGROUND_SERVICE_CAMERA") || str.equals("android.permission.FOREGROUND_SERVICE_LOCATION") || str.equals("android.permission.FOREGROUND_SERVICE_HEALTH") || str.equals("android.permission.FOREGROUND_SERVICE_DATA_SYNC") || str.equals("android.permission.FOREGROUND_SERVICE_SPECIAL_USE") || str.equals("android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED") || str.equals("android.permission.FOREGROUND_SERVICE_PHONE_CALL") || str.equals("android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isCustomTabsIntent(Intent intent) {
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        return "android.support.customtabs.action.CustomTabsService".equals(action) || "androidx.browser.customtabs.action.CustomTabsService".equals(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isGooglePlayServicesPackage(String str) {
        return GmsCore.GMS_PKG.equals(str) || GmsCore.GSF_PKG.equals(str);
    }

    public static boolean isHiddenPackage(String str) {
        return str != null && HIDDEN_PACKAGES.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isHiddenResolveInfo(ResolveInfo resolveInfo) {
        if (resolveInfo == null) {
            return false;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo != null && isHiddenPackage(activityInfo.packageName)) {
            return true;
        }
        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        return serviceInfo != null && isHiddenPackage(serviceInfo.packageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNotificationOrXiaomiPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.POST_NOTIFICATIONS") || str.equals("miui.permission.USE_INTERNAL_GENERAL_API") || str.equals("miui.permission.OPTIMIZE_POWER") || str.equals("miui.permission.RUN_IN_BACKGROUND") || str.equals("miui.permission.POST_NOTIFICATIONS") || str.equals("miui.permission.AUTO_START") || str.equals("miui.permission.BACKGROUND_POPUP_WINDOW") || str.equals("miui.permission.SHOW_WHEN_LOCKED") || str.equals("miui.permission.TURN_SCREEN_ON");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isStorageOrMediaPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.READ_EXTERNAL_STORAGE") || str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_MEDIA_AUDIO") || str.equals("android.permission.READ_MEDIA_VIDEO") || str.equals("android.permission.READ_MEDIA_IMAGES") || str.equals("android.permission.READ_MEDIA_VISUAL") || str.equals("android.permission.READ_MEDIA_AURAL") || str.equals("android.permission.ACCESS_MEDIA_LOCATION") || str.equals("android.permission.READ_MEDIA_AUDIO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VIDEO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_IMAGES_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AURAL_USER_SELECTED");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRActivityThread.get().sPackageManager();
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        BRActivityThread.get()._set_sPackageManager(obj2);
        replaceSystemService("package");
        Object systemContext = BRActivityThread.get(BlackBoxCore.mainThread()).getSystemContext();
        BRContextImpl.get(systemContext).getPackageManager();
        PackageManager packageManagerMPackageManager = BRContextImpl.get(systemContext).mPackageManager();
        if (packageManagerMPackageManager != null) {
            BRPackageManager.get().disableApplicationInfoCache();
            try {
                Reflector.on("android.app.ApplicationPackageManager").field("mPM").set(packageManagerMPackageManager, obj2);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // top.niunaijun.blackbox.fake.hook.BinderInvocationStub, top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new ValueMethodProxy("addOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("removeOnPermissionsChangeListener", 0));
        addMethodHook(new SimpleAudioPermissionHook());
        addMethodHook(new CheckSelfPermission());
        addMethodHook(new ShouldShowRequestPermissionRationale());
        addMethodHook(new RequestPermissions());
        addMethodHook(new DisableIconLoading());
        addMethodHook(new SetSplashScreenTheme());
        addMethodHook(new XiaomiSecurityBypass());
    }
}
