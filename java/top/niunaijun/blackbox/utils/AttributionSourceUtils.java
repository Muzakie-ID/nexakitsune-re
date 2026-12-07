package top.niunaijun.blackbox.utils;

import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class AttributionSourceUtils {
    private static final String TAG = "AttributionSourceUtils";

    public static Object createSafeAttributionSource() {
        try {
            Class<?> cls = Class.forName("android.content.AttributionSource");
            try {
                try {
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class);
                    declaredConstructor.setAccessible(true);
                    return declaredConstructor.newInstance(Integer.valueOf(BlackBoxCore.getHostUid()), BlackBoxCore.getHostPkg());
                } catch (Exception e4) {
                    Slog.w(TAG, "Could not create safe AttributionSource: " + e4.getMessage());
                    return null;
                }
            } catch (Exception unused) {
                Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor2.setAccessible(true);
                Object objNewInstance = declaredConstructor2.newInstance(new Object[0]);
                fixAttributionSourceUid(objNewInstance);
                return objNewInstance;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Error creating safe AttributionSource: "), TAG);
            return null;
        }
    }

    public static void fixAttributionSourceInArgs(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            if (obj != null && obj.getClass().getName().contains("AttributionSource")) {
                try {
                    fixAttributionSourceUid(obj);
                    Slog.d(TAG, "Fixed AttributionSource UID in method arguments");
                } catch (Exception e4) {
                    x.p(e4, new StringBuilder("Failed to fix AttributionSource in args: "), TAG);
                }
            }
        }
        for (Object obj2 : objArr) {
            if (obj2 != null && obj2.getClass().getName().contains("Bundle")) {
                try {
                    fixAttributionSourceInBundle(obj2);
                } catch (Exception e5) {
                    x.p(e5, new StringBuilder("Failed to fix AttributionSource in Bundle: "), TAG);
                }
            }
        }
    }

    public static void fixAttributionSourceInBundle(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            for (String str : (Set) obj.getClass().getMethod("keySet", new Class[0]).invoke(obj, new Object[0])) {
                try {
                    Object objInvoke = obj.getClass().getMethod("get", String.class).invoke(obj, str);
                    if (objInvoke != null && objInvoke.getClass().getName().contains("AttributionSource")) {
                        fixAttributionSourceUid(objInvoke);
                        Slog.d(TAG, "Fixed AttributionSource UID in Bundle key: " + str);
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error fixing AttributionSource in Bundle: "), TAG);
        }
    }

    public static void fixAttributionSourceUid(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Class<?> cls = obj.getClass();
            String[] strArr = {"mUid", "uid", "mCallingUid", "callingUid", "mSourceUid", "sourceUid"};
            for (int i4 = 0; i4 < 6; i4++) {
                String str = strArr[i4];
                try {
                    Field declaredField = cls.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    declaredField.set(obj, Integer.valueOf(BlackBoxCore.getHostUid()));
                    Slog.d(TAG, "Fixed AttributionSource UID via field: " + str);
                    break;
                } catch (NoSuchFieldException unused) {
                }
            }
            try {
                Method declaredMethod = cls.getDeclaredMethod("setUid", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, Integer.valueOf(BlackBoxCore.getHostUid()));
                Slog.d(TAG, "Fixed AttributionSource UID via setter method");
            } catch (Exception unused2) {
            }
            String[] strArr2 = {"mPackageName", "packageName", "mSourcePackage", "sourcePackage"};
            for (int i5 = 0; i5 < 4; i5++) {
                String str2 = strArr2[i5];
                try {
                    Field declaredField2 = cls.getDeclaredField(str2);
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, BlackBoxCore.getHostPkg());
                    Slog.d(TAG, "Fixed AttributionSource package name via field: " + str2);
                    return;
                } catch (NoSuchFieldException unused3) {
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error fixing AttributionSource UID: "), TAG);
        }
    }

    public static boolean validateAttributionSource(Object obj) {
        int iIntValue;
        if (obj == null) {
            return false;
        }
        try {
            Class<?> cls = obj.getClass();
            String[] strArr = {"mUid", "uid", "mCallingUid", "callingUid", "mSourceUid", "sourceUid"};
            for (int i4 = 0; i4 < 6; i4++) {
                try {
                    Field declaredField = cls.getDeclaredField(strArr[i4]);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if ((obj2 instanceof Integer) && (iIntValue = ((Integer) obj2).intValue()) > 0) {
                        Slog.d(TAG, "AttributionSource UID validation passed: " + iIntValue);
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            Slog.w(TAG, "AttributionSource validation failed, attempting to fix");
            fixAttributionSourceUid(obj);
            return true;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error validating AttributionSource: "), TAG);
            return false;
        }
    }
}
