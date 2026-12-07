package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class SystemLibraryProxy extends ClassInvocationStub {
    public static final String TAG = "SystemLibraryProxy";

    @ProxyMethod("load")
    public static class Load extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    Slog.d(SystemLibraryProxy.TAG, "System: load called for: " + str);
                    if (str.contains("libc++_shared.so") || str.contains("c++_shared")) {
                        Slog.d(SystemLibraryProxy.TAG, "System: Intercepting libc++_shared.so load, returning success");
                        return null;
                    }
                    if (str.contains("flutter") || str.contains("meemo")) {
                        Slog.d(SystemLibraryProxy.TAG, "System: Intercepting Flutter/Meemo library load, returning success");
                        return null;
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("loadLibrary")
    public static class LoadLibrary extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Object obj2 = objArr[0];
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    Slog.d(SystemLibraryProxy.TAG, "System: loadLibrary called for: " + str);
                    if (str.equals("c++_shared") || str.contains("c++")) {
                        Slog.d(SystemLibraryProxy.TAG, "System: Intercepting c++ library load, returning success");
                        return null;
                    }
                    if (str.contains("flutter") || str.contains("meemo")) {
                        Slog.d(SystemLibraryProxy.TAG, "System: Intercepting Flutter/Meemo library load, returning success");
                        return null;
                    }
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
