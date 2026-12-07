package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import android.util.Log;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class StubHelper {
    private static final String TAG = "StubHelper";

    public static Object getServiceInterface(String str, String str2, String str3) {
        Method method;
        try {
            Class<?> cls = Class.forName(str2);
            Object objInvoke = cls.getMethod("get", new Class[0]).invoke(null, new Object[0]);
            try {
                try {
                    method = cls.getMethod("asInterface", IBinder.class);
                } catch (NoSuchMethodException unused) {
                    Method[] methods = cls.getMethods();
                    int length = methods.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            method = null;
                            break;
                        }
                        Method method2 = methods[i4];
                        if (method2.getName().equals("asInterface") && method2.getParameterTypes().length == 1) {
                            method = method2;
                            break;
                        }
                        i4++;
                    }
                }
            } catch (NoSuchMethodException unused2) {
                method = cls.getMethod("asInterface", Object.class);
            }
            if (method != null) {
                return method.invoke(objInvoke, BRServiceManager.get().getService(str));
            }
            Log.w(TAG, "Could not find asInterface method in " + str2);
            try {
                return Class.forName(str3).getMethod("asInterface", IBinder.class).invoke(null, BRServiceManager.get().getService(str));
            } catch (Exception e4) {
                Log.e(TAG, "Failed to get service interface for: " + str, e4);
                return null;
            }
        } catch (Exception e5) {
            Log.w(TAG, "Failed to use generated stub class: " + str2, e5);
        }
    }

    public static Object getServiceInterface(String str, String str2, String str3, IBinder iBinder) {
        Method method;
        try {
            Class<?> cls = Class.forName(str2);
            Object objInvoke = cls.getMethod("get", new Class[0]).invoke(null, new Object[0]);
            try {
                try {
                    method = cls.getMethod("asInterface", IBinder.class);
                } catch (NoSuchMethodException unused) {
                    Method[] methods = cls.getMethods();
                    int length = methods.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            method = null;
                            break;
                        }
                        Method method2 = methods[i4];
                        if (method2.getName().equals("asInterface") && method2.getParameterTypes().length == 1) {
                            method = method2;
                            break;
                        }
                        i4++;
                    }
                }
            } catch (NoSuchMethodException unused2) {
                method = cls.getMethod("asInterface", Object.class);
            }
            if (method != null) {
                return method.invoke(objInvoke, iBinder != null ? iBinder : BRServiceManager.get().getService(str));
            }
            Log.w(TAG, "Could not find asInterface method in " + str2);
            if (iBinder == null) {
                try {
                    iBinder = BRServiceManager.get().getService(str);
                } catch (Exception e4) {
                    Log.e(TAG, "Failed to get service interface for: " + str, e4);
                    return null;
                }
            }
            return Class.forName(str3).getMethod("asInterface", IBinder.class).invoke(null, iBinder);
        } catch (Exception e5) {
            Log.w(TAG, "Failed to use generated stub class: " + str2, e5);
        }
    }
}
