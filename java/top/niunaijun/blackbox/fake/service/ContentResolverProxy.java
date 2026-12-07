package top.niunaijun.blackbox.fake.service;

import android.net.Uri;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ContentResolverProxy extends ClassInvocationStub {
    public static final String TAG = "ContentResolverProxy";

    @ProxyMethod("delete")
    public static class Delete extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Uri) {
                    String string = ((Uri) obj2).toString();
                    if (string.contains("audio") || string.contains("media")) {
                        Slog.d(ContentResolverProxy.TAG, "ContentResolver: delete called for audio URI: ".concat(string));
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("insert")
    public static class Insert extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Uri) {
                    String string = ((Uri) obj2).toString();
                    if (string.contains("audio") || string.contains("media")) {
                        Slog.d(ContentResolverProxy.TAG, "ContentResolver: insert called for audio URI: ".concat(string));
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("query")
    public static class Query extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Uri) {
                    String string = ((Uri) obj2).toString();
                    if (string.contains("audio") || string.contains("media") || string.contains("content://media/external/audio") || string.contains("content://media/internal/audio") || string.contains("content://media/external/file") || string.contains("content://media/internal/file")) {
                        Slog.d(ContentResolverProxy.TAG, "ContentResolver: Allowing audio query: ".concat(string));
                        return method.invoke(obj, objArr);
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("query")
    public static class QueryWithProjection extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Uri) {
                    String string = ((Uri) obj2).toString();
                    if (string.contains("audio") || string.contains("media") || string.contains("content://media/external/audio") || string.contains("content://media/internal/audio") || string.contains("content://media/external/file") || string.contains("content://media/internal/file")) {
                        Slog.d(ContentResolverProxy.TAG, "ContentResolver: Allowing audio query with projection: ".concat(string));
                        return method.invoke(obj, objArr);
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("update")
    public static class Update extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Uri) {
                    String string = ((Uri) obj2).toString();
                    if (string.contains("audio") || string.contains("media")) {
                        Slog.d(ContentResolverProxy.TAG, "ContentResolver: update called for audio URI: ".concat(string));
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BlackBoxCore.getContext().getContentResolver();
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
