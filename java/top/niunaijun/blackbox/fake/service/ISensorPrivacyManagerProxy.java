package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import android.os.IInterface;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ISensorPrivacyManagerProxy extends BinderInvocationStub {
    public static final String TAG = "SensorPrivacyProxy";

    @ProxyMethod("isSensorPrivacyEnabled")
    public static class IsSensorPrivacyEnabled extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(ISensorPrivacyManagerProxy.TAG, "SensorPrivacy: isSensorPrivacyEnabled returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isSensorPrivacyEnabledForProfile")
    public static class IsSensorPrivacyEnabledForProfile extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(ISensorPrivacyManagerProxy.TAG, "SensorPrivacy: isSensorPrivacyEnabledForProfile returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isSensorPrivacyEnabledForUser")
    public static class IsSensorPrivacyEnabledForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(ISensorPrivacyManagerProxy.TAG, "SensorPrivacy: isSensorPrivacyEnabledForUser returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("setSensorPrivacy")
    public static class SetSensorPrivacy extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(ISensorPrivacyManagerProxy.TAG, "SensorPrivacy: setSensorPrivacy allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setSensorPrivacyForProfile")
    public static class SetSensorPrivacyForProfile extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(ISensorPrivacyManagerProxy.TAG, "SensorPrivacy: setSensorPrivacyForProfile allowing");
            return method.invoke(obj, objArr);
        }
    }

    public ISensorPrivacyManagerProxy() {
        super(BRServiceManager.get().getService("sensor_privacy"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        Object objInvoke;
        try {
            try {
                objInvoke = Reflector.on("android.hardware.ISensorPrivacyManager$Stub").call("asInterface", BRServiceManager.get().getService("sensor_privacy"));
            } catch (Exception e4) {
                Slog.d(TAG, "Failed Android 16+ path, trying alternative: " + e4.getMessage());
                try {
                    objInvoke = Reflector.on("android.hardware.ISensorPrivacyManager").call("asInterface", BRServiceManager.get().getService("sensor_privacy"));
                } catch (Exception e5) {
                    Slog.d(TAG, "Failed alternative path: " + e5.getMessage());
                    try {
                        objInvoke = Class.forName("android.hardware.ISensorPrivacyManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, BRServiceManager.get().getService("sensor_privacy"));
                    } catch (Exception e6) {
                        Slog.e(TAG, "All reflection paths failed for ISensorPrivacyManager", e6);
                        return null;
                    }
                }
            }
            if (objInvoke != null) {
                Slog.d(TAG, "Successfully obtained ISensorPrivacyManager interface");
                return (IInterface) objInvoke;
            }
            Slog.e(TAG, "Reflection succeeded but returned null interface");
            return null;
        } catch (Exception e7) {
            Slog.e(TAG, "Failed to get ISensorPrivacyManager interface", e7);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("sensor_privacy");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
