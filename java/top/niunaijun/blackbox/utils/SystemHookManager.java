package top.niunaijun.blackbox.utils;

import android.app.Activity;
import android.app.ActivityThread;
import android.content.Intent;
import android.util.Log;
import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.List;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class SystemHookManager {
    private static final String TAG = "SystemHookManager";

    private static void ensureAllActivitiesHaveContext() {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null) {
                try {
                    for (Field field : objMainThread.getClass().getDeclaredFields()) {
                        if (field.getType().getName().contains("ArrayMap") || field.getType().getName().contains("HashMap")) {
                            field.setAccessible(true);
                            Object obj = field.get(objMainThread);
                            if (obj != null) {
                                try {
                                    Object objInvoke = obj.getClass().getMethod("values", new Class[0]).invoke(obj, new Object[0]);
                                    if (objInvoke instanceof Collection) {
                                        for (Object obj2 : (Collection) objInvoke) {
                                            if (obj2 != null) {
                                                try {
                                                    Field declaredField = obj2.getClass().getDeclaredField("activity");
                                                    declaredField.setAccessible(true);
                                                    Object obj3 = declaredField.get(obj2);
                                                    if (obj3 instanceof Activity) {
                                                        BlackBoxCore.ensureActivityContext((Activity) obj3);
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e4) {
                                    Log.w(TAG, "Could not iterate through activity records: " + e4.getMessage());
                                }
                            }
                        }
                    }
                } catch (Exception e5) {
                    Log.w(TAG, "Could not access activity records: " + e5.getMessage());
                }
            }
        } catch (Exception e6) {
            Log.w(TAG, "Error ensuring all activities have context: " + e6.getMessage());
        }
    }

    private static void hookActivityThread() {
        try {
            Log.d(TAG, "Found ActivityThread class");
            if (BlackBoxCore.mainThread() != null) {
                Log.d(TAG, "Found ActivityThread instance");
                try {
                    Class cls = Boolean.TYPE;
                    Method declaredMethod = ActivityThread.class.getDeclaredMethod("handleLaunchActivity", Object.class, Intent.class, Object.class, Object.class, Object.class, String.class, Object.class, Object.class, Object.class, List.class, List.class, cls, cls, Object.class);
                    if (declaredMethod != null) {
                        Log.d(TAG, "Found handleLaunchActivity method");
                        declaredMethod.setAccessible(true);
                    }
                } catch (Exception e4) {
                    Log.w(TAG, "Could not hook handleLaunchActivity: " + e4.getMessage());
                }
            }
        } catch (Exception e5) {
            Log.w(TAG, "Could not hook ActivityThread: " + e5.getMessage());
        }
    }

    private static void hookClientTransactionListenerController() {
        try {
            Class<?> cls = Class.forName("android.app.servertransaction.ClientTransactionListenerController");
            Log.d(TAG, "Found ClientTransactionListenerController class");
            replaceControllerInstance(cls, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new g(1)), "ClientTransactionListenerController");
        } catch (Exception e4) {
            Log.w(TAG, "Could not hook ClientTransactionListenerController: " + e4.getMessage());
        }
    }

    private static void hookConfigurationController() {
        try {
            Class<?> cls = Class.forName("android.app.ConfigurationController");
            Log.d(TAG, "Found ConfigurationController class");
            replaceControllerInstance(cls, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new g(0)), "ConfigurationController");
        } catch (Exception e4) {
            Log.w(TAG, "Could not hook ConfigurationController: " + e4.getMessage());
        }
    }

    public static void installAllHooks() {
        try {
            Log.d(TAG, "Installing system hooks...");
            hookClientTransactionListenerController();
            hookConfigurationController();
            hookActivityThread();
            Log.d(TAG, "System hooks installed successfully");
        } catch (Exception e4) {
            Log.e(TAG, "Failed to install system hooks: " + e4.getMessage(), e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hookClientTransactionListenerController$0(Object obj, Method method, Object[] objArr) {
        if (!"onContextConfigurationPreChanged".equals(method.getName())) {
            return method.invoke(obj, objArr);
        }
        try {
            ensureAllActivitiesHaveContext();
            if (objArr != null && objArr.length > 0) {
                return method.invoke(obj, objArr);
            }
            Log.w(TAG, "ClientTransactionListenerController called with null args, skipping");
            return null;
        } catch (Exception e4) {
            Log.w(TAG, "Error in ClientTransactionListenerController proxy: " + e4.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hookConfigurationController$1(Object obj, Method method, Object[] objArr) {
        if (!"handleConfigurationChanged".equals(method.getName())) {
            return method.invoke(obj, objArr);
        }
        try {
            ensureAllActivitiesHaveContext();
            if (objArr != null && objArr.length > 0) {
                return method.invoke(obj, objArr);
            }
            Log.w(TAG, "ConfigurationController called with null args, skipping");
            return null;
        } catch (Exception e4) {
            Log.w(TAG, "Error in ConfigurationController proxy: " + e4.getMessage());
            return null;
        }
    }

    private static void replaceControllerInstance(Class<?> cls, Object obj, String str) {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null) {
                for (Field field : objMainThread.getClass().getDeclaredFields()) {
                    if (field.getType().equals(cls)) {
                        field.setAccessible(true);
                        if (field.get(objMainThread) != null) {
                            field.set(objMainThread, obj);
                            Log.d(TAG, "Successfully replaced " + str + " instance");
                            return;
                        }
                    }
                }
                Log.w(TAG, "Could not find " + str + " field, trying to create new instance");
                try {
                    Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                    if (declaredConstructors.length > 0) {
                        declaredConstructors[0].setAccessible(true);
                        if (declaredConstructors[0].newInstance(new Object[0]) != null) {
                            Log.d(TAG, "Created new " + str + " instance");
                        }
                    }
                } catch (Exception e4) {
                    Log.w(TAG, "Could not create new " + str + " instance: " + e4.getMessage());
                }
            }
        } catch (Exception e5) {
            StringBuilder sbI = x.i("Could not replace ", str, " instance: ");
            sbI.append(e5.getMessage());
            Log.w(TAG, sbI.toString());
        }
    }
}
