package top.niunaijun.blackbox.fake.frameworks;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.IInjectHook;

/* JADX INFO: loaded from: classes.dex */
public class BResourcesManager implements IInjectHook {
    private static final String TAG = "BResourcesManager";

    public static Object createSafeResourceManager(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Object objNewInstance = cls.newInstance();
            try {
                Field declaredField = cls.getDeclaredField("mDisableOverlayLoading");
                declaredField.setAccessible(true);
                declaredField.setBoolean(objNewInstance, true);
            } catch (Exception e4) {
                Log.w(TAG, "Could not set overlay loading flag: " + e4.getMessage());
            }
            return objNewInstance;
        } catch (Exception e5) {
            Log.w(TAG, "Failed to create safe resource manager: " + e5.getMessage());
            return null;
        }
    }

    private static Object getPackageManager() {
        try {
            String str = BlackBoxCore.TAG;
            return BlackBoxCore.class.getMethod("getPackageManager", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e4) {
            Log.w(TAG, "Failed to get PackageManager: " + e4.getMessage());
            return null;
        }
    }

    private static String getPackageName(Object obj) {
        String packageNameSafely = getPackageNameSafely(obj);
        return packageNameSafely != null ? packageNameSafely : "";
    }

    private static String getPackageNameSafely(Object obj) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("packageName");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return obj2.toString();
            }
        } catch (Exception e4) {
            Log.w(TAG, "Failed to get package name via field: " + e4.getMessage());
        }
        try {
            Object objInvoke = obj.getClass().getMethod("getPackageName", new Class[0]).invoke(obj, new Object[0]);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
        } catch (Exception e5) {
            Log.w(TAG, "Failed to get package name via method: " + e5.getMessage());
        }
        try {
            String string = obj.toString();
            if (!string.contains("packageName=")) {
                return null;
            }
            int iIndexOf = string.indexOf("packageName=") + 12;
            int iIndexOf2 = string.indexOf(" ", iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = string.length();
            }
            return string.substring(iIndexOf, iIndexOf2);
        } catch (Exception e6) {
            Log.w(TAG, "Failed to get package name via toString: " + e6.getMessage());
            return null;
        }
    }

    public static boolean isProblematicOverlayPath(String str) {
        return str != null && str.contains("/data/resource-cache/") && str.contains(".frro");
    }

    public static Object safeLoadAppIcon(Object obj) {
        Object packageManager;
        if (obj == null) {
            return null;
        }
        try {
            Integer num = (Integer) obj.getClass().getMethod("getIcon", new Class[0]).invoke(obj, new Object[0]);
            if (num != null && num.intValue() != 0 && (packageManager = getPackageManager()) != null) {
                try {
                    Object objInvoke = packageManager.getClass().getMethod("getDrawable", String.class, Integer.TYPE, ApplicationInfo.class).invoke(packageManager, getPackageName(obj), num, obj);
                    if (objInvoke != null) {
                        return objInvoke;
                    }
                } catch (Exception e4) {
                    Log.w(TAG, "Failed to load icon via getDrawable: " + e4.getMessage());
                }
            }
            Method method = obj.getClass().getMethod("loadIcon", PackageManager.class);
            Object packageManager2 = getPackageManager();
            if (packageManager2 != null) {
                return method.invoke(obj, packageManager2);
            }
            return null;
        } catch (Exception e5) {
            Log.w(TAG, "Failed to load app icon: " + e5.getMessage());
            return null;
        }
    }

    public static String safeLoadAppLabel(Object obj) {
        Object objInvoke;
        Object packageManager;
        Object objInvoke2;
        if (obj == null) {
            return "Unknown App";
        }
        String packageNameSafely = getPackageNameSafely(obj);
        if (packageNameSafely != null && !packageNameSafely.isEmpty()) {
            return packageNameSafely;
        }
        try {
            Integer num = (Integer) obj.getClass().getMethod("getLabelRes", new Class[0]).invoke(obj, new Object[0]);
            if (num != null && num.intValue() != 0 && (packageManager = getPackageManager()) != null && (objInvoke2 = packageManager.getClass().getMethod("getText", String.class, Integer.TYPE, ApplicationInfo.class).invoke(packageManager, packageNameSafely, num, obj)) != null) {
                return objInvoke2.toString();
            }
            Method method = obj.getClass().getMethod("loadLabel", PackageManager.class);
            Object packageManager2 = getPackageManager();
            if (packageManager2 != null && (objInvoke = method.invoke(obj, packageManager2)) != null) {
                return objInvoke.toString();
            }
            return "Unknown App";
        } catch (Exception e4) {
            Log.w(TAG, "Failed to load app label: " + e4.getMessage());
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public void injectHook() {
        Log.d(TAG, "BResourcesManager hook initialized");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
