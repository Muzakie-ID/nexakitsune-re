package top.niunaijun.blackbox.fake.service;

import java.io.File;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class FileSystemProxy extends ClassInvocationStub {
    public static final String TAG = "FileSystemProxy";

    @ProxyMethod("isDirectory")
    public static class IsDirectory extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String absolutePath = ((File) obj).getAbsolutePath();
                if (!absolutePath.contains("Helium Crashpad") && !absolutePath.contains("HeliumCrashReporter")) {
                    return method.invoke(obj, objArr);
                }
                Slog.d(FileSystemProxy.TAG, "FileSystem: isDirectory called for Helium crash path: " + absolutePath + ", returning true");
                return Boolean.TRUE;
            } catch (Exception e4) {
                Slog.w(FileSystemProxy.TAG, "FileSystem: isDirectory failed, returning false", e4);
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("mkdir")
    public static class Mkdir extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String absolutePath = ((File) obj).getAbsolutePath();
                if (!absolutePath.contains("Helium Crashpad") && !absolutePath.contains("HeliumCrashReporter")) {
                    return method.invoke(obj, objArr);
                }
                Slog.d(FileSystemProxy.TAG, "FileSystem: mkdir called for Helium crash path: " + absolutePath + ", returning true");
                return Boolean.TRUE;
            } catch (Exception e4) {
                Slog.w(FileSystemProxy.TAG, "FileSystem: mkdir failed, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("mkdirs")
    public static class Mkdirs extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String absolutePath = ((File) obj).getAbsolutePath();
                if (!absolutePath.contains("Helium Crashpad") && !absolutePath.contains("HeliumCrashReporter")) {
                    return method.invoke(obj, objArr);
                }
                Slog.d(FileSystemProxy.TAG, "FileSystem: mkdirs called for Helium crash path: " + absolutePath + ", returning true");
                return Boolean.TRUE;
            } catch (Exception e4) {
                Slog.w(FileSystemProxy.TAG, "FileSystem: mkdirs failed, returning true", e4);
                return Boolean.TRUE;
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
