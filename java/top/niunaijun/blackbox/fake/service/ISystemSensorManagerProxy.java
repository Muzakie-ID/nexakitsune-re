package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Method;
import java.util.ArrayList;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.AttributionSourceUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ISystemSensorManagerProxy extends ClassInvocationStub {
    public static final String TAG = "ISystemSensorManagerProxy";

    @ProxyMethod("SystemSensorManager")
    public static class Constructor extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (SecurityException e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISystemSensorManagerProxy.TAG, "UID mismatch in SystemSensorManager constructor, creating safe fallback: ".concat(message));
                return ISystemSensorManagerProxy.createSafeSensorManager();
            } catch (Exception e5) {
                Slog.w(ISystemSensorManagerProxy.TAG, "Error in SystemSensorManager constructor hook: " + e5.getMessage());
                return ISystemSensorManagerProxy.createSafeSensorManager();
            }
        }
    }

    @ProxyMethod("parsePackageList")
    public static class ParsePackageList extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(ISystemSensorManagerProxy.TAG, "Error in parsePackageList hook: " + e4.getMessage());
                return new ArrayList();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createSafeSensorManager() {
        try {
            try {
                java.lang.reflect.Constructor<?> declaredConstructor = Class.forName("android.hardware.SystemSensorManager").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                Slog.d(TAG, "Created safe SystemSensorManager using default constructor");
                return objNewInstance;
            } catch (Exception e4) {
                Slog.w(TAG, "Could not create safe SystemSensorManager: " + e4.getMessage());
                return null;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Error creating safe SystemSensorManager: "), TAG);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Slog.d(TAG, "ISystemSensorManager proxy initialized for UID mismatch prevention");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
