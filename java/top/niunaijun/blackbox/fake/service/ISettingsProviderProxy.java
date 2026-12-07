package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ISettingsProviderProxy extends ClassInvocationStub {
    public static final String TAG = "ISettingsProviderProxy";

    @ProxyMethod("getFloat")
    public static class GetFloat extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getFloat, returning safe default: ".concat(message));
                return Float.valueOf(1.0f);
            }
        }
    }

    @ProxyMethod("getFloatForUser")
    public static class GetFloatForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getFloatForUser, returning safe default: ".concat(message));
                return Float.valueOf(1.0f);
            }
        }
    }

    @ProxyMethod("getInt")
    public static class GetInt extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getInt, returning safe default: ".concat(message));
                return 1;
            }
        }
    }

    @ProxyMethod("getIntForUser")
    public static class GetIntForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getIntForUser, returning safe default: ".concat(message));
                return 1;
            }
        }
    }

    @ProxyMethod("getLong")
    public static class GetLong extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getLong, returning safe default: ".concat(message));
                return 1L;
            }
        }
    }

    @ProxyMethod("getLongForUser")
    public static class GetLongForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                    throw e4;
                }
                Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getLongForUser, returning safe default: ".concat(message));
                return 1L;
            }
        }
    }

    @ProxyMethod("getString")
    public static class GetString extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            String str;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (str = (String) objArr[0]) != null && str.contains("feature_flag")) {
                        Slog.d(ISettingsProviderProxy.TAG, "Intercepting feature flag query: " + str + ", returning safe default");
                        return "true";
                    }
                } catch (Exception e4) {
                    String message = e4.getMessage();
                    if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                        throw e4;
                    }
                    Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getString, returning safe default: ".concat(message));
                    return "true";
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getStringForUser")
    public static class GetStringForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            String str;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (str = (String) objArr[0]) != null && str.contains("feature_flag")) {
                        Slog.d(ISettingsProviderProxy.TAG, "Intercepting feature flag query: " + str + ", returning safe default");
                        return "true";
                    }
                } catch (Exception e4) {
                    String message = e4.getMessage();
                    if (message == null || !message.contains("Calling uid") || !message.contains("doesn't match source uid")) {
                        throw e4;
                    }
                    Slog.w(ISettingsProviderProxy.TAG, "UID mismatch in getStringForUser, returning safe default: ".concat(message));
                    return "true";
                }
            }
            return method.invoke(obj, objArr);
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
