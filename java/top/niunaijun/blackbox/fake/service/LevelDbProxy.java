package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class LevelDbProxy extends ClassInvocationStub {
    public static final String TAG = "LevelDbProxy";

    @ProxyMethod("delete")
    public static class Delete extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (obj == null) {
                Slog.w(LevelDbProxy.TAG, "LevelDB delete called on null database, returning false");
                return Boolean.FALSE;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("LevelDB delete error, returning false: "), LevelDbProxy.TAG);
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("get")
    public static class Get extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (obj == null) {
                Slog.w(LevelDbProxy.TAG, "LevelDB get called on null database, returning null");
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("LevelDB get error, returning null: "), LevelDbProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("nativeOpen")
    public static class NativeOpen extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message == null || !(message.contains("lock") || message.contains("IO error"))) {
                    throw e4;
                }
                Slog.w(LevelDbProxy.TAG, "LevelDB native lock/IO error detected, returning null: ".concat(message));
                return null;
            }
        }
    }

    @ProxyMethod("open")
    public static class Open extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                String message = e4.getMessage();
                if (message != null && message.contains("lock") && message.contains("Try again")) {
                    Slog.w(LevelDbProxy.TAG, "LevelDB lock error detected, returning null: ".concat(message));
                    return null;
                }
                if (message == null || !message.contains("IO error")) {
                    throw e4;
                }
                Slog.w(LevelDbProxy.TAG, "LevelDB IO error detected, returning null: ".concat(message));
                return null;
            }
        }
    }

    @ProxyMethod("put")
    public static class Put extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (obj == null) {
                Slog.w(LevelDbProxy.TAG, "LevelDB put called on null database, returning false");
                return Boolean.FALSE;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("LevelDB put error, returning false: "), LevelDbProxy.TAG);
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
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
