package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class DeviceIdProxy extends ClassInvocationStub {
    public static final String TAG = "DeviceIdProxy";

    @ProxyMethod("generateDeviceId")
    public static class GenerateDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(DeviceIdProxy.TAG, "GenerateDeviceId error, returning default device ID: " + e4.getMessage());
                return "generated_device_id_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("getDeviceId")
    public static class GetDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                if (obj != null) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(DeviceIdProxy.TAG, "GetDeviceId called on null object, returning default device ID");
                return "default_device_id";
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("GetDeviceId error, returning default device ID: "), DeviceIdProxy.TAG);
                return "default_device_id";
            }
        }
    }

    @ProxyMethod("isValidDeviceId")
    public static class IsValidDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                if (obj != null) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(DeviceIdProxy.TAG, "IsValidDeviceId called on null object, returning true");
                return Boolean.TRUE;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("IsValidDeviceId error, returning true: "), DeviceIdProxy.TAG);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("retrieveDeviceId")
    public static class RetrieveDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                if (obj != null) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(DeviceIdProxy.TAG, "RetrieveDeviceId called on null object, returning default device ID");
                return "retrieved_device_id";
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("RetrieveDeviceId error, returning default device ID: "), DeviceIdProxy.TAG);
                return "retrieved_device_id";
            }
        }
    }

    @ProxyMethod("setDeviceId")
    public static class SetDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                if (obj != null) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(DeviceIdProxy.TAG, "SetDeviceId called on null object, ignoring");
                return null;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("SetDeviceId error, ignoring: "), DeviceIdProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("storeDeviceId")
    public static class StoreDeviceId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                if (obj != null) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(DeviceIdProxy.TAG, "StoreDeviceId called on null object, ignoring");
                return null;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("StoreDeviceId error, ignoring: "), DeviceIdProxy.TAG);
                return null;
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
