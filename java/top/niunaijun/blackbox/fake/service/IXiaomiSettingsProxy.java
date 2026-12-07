package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.util.XiaomiDeviceDetector;
import top.niunaijun.blackbox.utils.AttributionSourceUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IXiaomiSettingsProxy extends ClassInvocationStub {
    public static final String TAG = "IXiaomiSettingsProxy";

    @ProxyMethod("getInt")
    public static class GetInt extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in getInt, returning safe default: ".concat(message));
                return Integer.valueOf(IXiaomiSettingsProxy.getSafeDefaultIntForXiaomiSettings());
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi getInt hook: " + e5.getMessage());
                return Integer.valueOf(IXiaomiSettingsProxy.getSafeDefaultIntForXiaomiSettings());
            }
        }
    }

    @ProxyMethod("getIntForUser")
    public static class GetIntForUser extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in getIntForUser, returning safe default: ".concat(message));
                return Integer.valueOf(IXiaomiSettingsProxy.getSafeDefaultIntForXiaomiSettings());
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi getIntForUser hook: " + e5.getMessage());
                return Integer.valueOf(IXiaomiSettingsProxy.getSafeDefaultIntForXiaomiSettings());
            }
        }
    }

    @ProxyMethod("getString")
    public static class GetString extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in getString, returning safe default: ".concat(message));
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi getString hook: " + e5.getMessage());
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            }
        }
    }

    @ProxyMethod("getStringForUser")
    public static class GetStringForUser extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in getStringForUser, returning safe default: ".concat(message));
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi getStringForUser hook: " + e5.getMessage());
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            }
        }
    }

    @ProxyMethod("getString")
    public static class GlobalGetString extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in Global.getString, returning safe default: ".concat(message));
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi Global.getString hook: " + e5.getMessage());
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            }
        }
    }

    @ProxyMethod("getStringForUser")
    public static class GlobalGetStringForUser extends MethodHook {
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
                Slog.w(IXiaomiSettingsProxy.TAG, "Xiaomi UID mismatch in Global.getStringForUser, returning safe default: ".concat(message));
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            } catch (Exception e5) {
                Slog.w(IXiaomiSettingsProxy.TAG, "Error in Xiaomi Global.getStringForUser hook: " + e5.getMessage());
                return IXiaomiSettingsProxy.getSafeDefaultForXiaomiSettings();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getSafeDefaultForXiaomiSettings() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getSafeDefaultIntForXiaomiSettings() {
        return 0;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        if (!XiaomiDeviceDetector.isXiaomiDevice()) {
            Slog.d(TAG, "IXiaomiSettings proxy initialized for MIUI Settings UID mismatch prevention");
            return;
        }
        Slog.d(TAG, "IXiaomiSettings proxy initialized for MIUI Settings UID mismatch prevention on " + XiaomiDeviceDetector.getDeviceModel() + " (MIUI " + XiaomiDeviceDetector.getMiuiVersion() + ")");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
