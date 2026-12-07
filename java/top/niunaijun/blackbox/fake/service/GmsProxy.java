package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.GmsCore;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class GmsProxy extends BinderInvocationStub {
    public static final String TAG = "GmsProxy";

    @ProxyMethod("authenticate")
    public static class Authenticate extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GmsProxy.TAG, "GmsProxy: Handling authenticate call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GmsProxy.TAG, "GmsProxy: Authentication error, returning success", e4);
                return GmsProxy.createMockAuthResult();
            }
        }
    }

    @ProxyMethod("clearToken")
    public static class ClearToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GmsProxy.TAG, "GmsProxy: Handling clearToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GmsProxy.TAG, "GmsProxy: ClearToken error, ignoring", e4);
                return null;
            }
        }
    }

    @ProxyMethod("getAccount")
    public static class GetAccount extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GmsProxy.TAG, "GmsProxy: Handling getAccount call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GmsProxy.TAG, "GmsProxy: GetAccount error, returning null", e4);
                return null;
            }
        }
    }

    @ProxyMethod("getService")
    public static class GetService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && GmsCore.GMS_PKG.equals((String) objArr[0])) {
                        objArr[0] = BlackBoxCore.getHostPkg();
                        Slog.d(GmsProxy.TAG, "GmsProxy: Fixed calling package from com.google.android.gms to " + BlackBoxCore.getHostPkg());
                    }
                } catch (Exception e4) {
                    Slog.e(GmsProxy.TAG, "GmsProxy: Error in getService", e4);
                    return null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getServiceBroker")
    public static class GetServiceBroker extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.e(GmsProxy.TAG, "GmsProxy: Error in getServiceBroker", e4);
                return null;
            }
        }
    }

    @ProxyMethod("getToken")
    public static class GetToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GmsProxy.TAG, "GmsProxy: Handling getToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GmsProxy.TAG, "GmsProxy: GetToken error, returning mock token", e4);
                return "mock_gms_token_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("invalidateToken")
    public static class InvalidateToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GmsProxy.TAG, "GmsProxy: Handling invalidateToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GmsProxy.TAG, "GmsProxy: InvalidateToken error, ignoring", e4);
                return null;
            }
        }
    }

    public GmsProxy() {
        super(BRServiceManager.get().getService("gms"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createMockAuthResult() {
        try {
            return Class.forName("android.os.Bundle").newInstance();
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to create mock auth result", e4);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        IBinder service = BRServiceManager.get().getService("gms");
        if (service == null) {
            Slog.e(TAG, "Failed to get gms service binder");
            return null;
        }
        try {
            Object objInvoke = Class.forName("com.google.android.gms.common.api.internal.IGmsServiceBroker$Stub").getMethod("asInterface", IBinder.class).invoke(null, service);
            if (objInvoke != null) {
                Slog.d(TAG, "Successfully obtained IGmsServiceBroker interface");
                return objInvoke;
            }
            Slog.e(TAG, "Reflection succeeded but returned null interface");
            return null;
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to get IGmsServiceBroker interface", e4);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("gms");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
