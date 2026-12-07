package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.AttributionSourceUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IContentProviderProxy extends ClassInvocationStub {
    public static final String TAG = "IContentProviderProxy";

    @ProxyMethod("call")
    public static class Call extends MethodHook {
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
                Slog.w(IContentProviderProxy.TAG, "UID mismatch in call method, returning safe default: ".concat(message));
                return null;
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in call hook: "), IContentProviderProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("delete")
    public static class Delete extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IContentProviderProxy.TAG, "Error in delete hook: " + e4.getMessage());
                return 0;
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
                Slog.w(IContentProviderProxy.TAG, "UID mismatch in getString, returning safe default: ".concat(message));
                return "";
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in getString hook: "), IContentProviderProxy.TAG);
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
                Slog.w(IContentProviderProxy.TAG, "UID mismatch in getStringForUser, returning safe default: ".concat(message));
                return "";
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in getStringForUser hook: "), IContentProviderProxy.TAG);
                return "";
            }
        }
    }

    @ProxyMethod("insert")
    public static class Insert extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in insert hook: "), IContentProviderProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("query")
    public static class Query extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in query hook: "), IContentProviderProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("update")
    public static class Update extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IContentProviderProxy.TAG, "Error in update hook: " + e4.getMessage());
                return 0;
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Slog.d(TAG, "IContentProvider proxy initialized for UID mismatch prevention");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
