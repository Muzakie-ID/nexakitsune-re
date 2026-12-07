package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.AttributionSourceUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ISettingsSystemProxy extends ClassInvocationStub {
    public static final String TAG = "ISettingsSystemProxy";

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
                Slog.w(ISettingsSystemProxy.TAG, "UID mismatch in getString, returning safe default: ".concat(message));
                return "";
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in getString hook: "), ISettingsSystemProxy.TAG);
                return "";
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
                Slog.w(ISettingsSystemProxy.TAG, "UID mismatch in getStringForUser, returning safe default: ".concat(message));
                return "";
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in getStringForUser hook: "), ISettingsSystemProxy.TAG);
                return "";
            }
        }
    }

    @ProxyMethod("putString")
    public static class PutString extends MethodHook {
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
                Slog.w(ISettingsSystemProxy.TAG, "UID mismatch in putString, returning false: ".concat(message));
                return Boolean.FALSE;
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in putString hook: "), ISettingsSystemProxy.TAG);
                return Boolean.FALSE;
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Slog.d(TAG, "ISettingsSystem proxy initialized for UID mismatch prevention");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
