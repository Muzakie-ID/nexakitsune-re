package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class BrowserEngineProxy extends ClassInvocationStub {
    public static final String TAG = "BrowserEngineProxy";

    @ProxyMethod("killProcess")
    public static class KillProcess extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Slog.d(BrowserEngineProxy.TAG, "Process.killProcess() called for PID: " + ((Integer) objArr[0]).intValue());
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("start")
    public static class ProcessStart extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Slog.d(BrowserEngineProxy.TAG, "Process.start() called with args count: " + objArr.length);
                }
                return objInvoke;
            } catch (Exception e4) {
                Slog.e(BrowserEngineProxy.TAG, "Process.start() failed: " + e4.getMessage(), e4);
                throw e4;
            }
        }
    }

    @ProxyMethod("setArgV0")
    public static class SetArgV0 extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Slog.d(BrowserEngineProxy.TAG, "Process.setArgV0() called: " + ((String) objArr[0]));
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
