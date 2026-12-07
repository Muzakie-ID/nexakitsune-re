package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class AuthenticationProxy extends ClassInvocationStub {
    public static final String TAG = "AuthenticationProxy";

    @ProxyMethod("getAccessToken")
    public static class GetAccessToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling getAccessToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: GetAccessToken error, returning mock token", e4);
                return "mock_access_token_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("getCurrentUser")
    public static class GetCurrentUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling getCurrentUser call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: GetCurrentUser error, returning mock user", e4);
                return AuthenticationProxy.createMockUser();
            }
        }
    }

    @ProxyMethod("isLoggedIn")
    public static class IsLoggedIn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling isLoggedIn call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: IsLoggedIn error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("isSignedIn")
    public static class IsSignedIn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling isSignedIn call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: IsSignedIn error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("login")
    public static class Login extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling login call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: Login error, returning success", e4);
                return AuthenticationProxy.createMockLoginResult();
            }
        }
    }

    @ProxyMethod("logout")
    public static class Logout extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling logout call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: Logout error, returning success", e4);
                return null;
            }
        }
    }

    @ProxyMethod("refreshToken")
    public static class RefreshToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling refreshToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: RefreshToken error, returning mock token", e4);
                return "mock_refresh_token_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("signIn")
    public static class SignIn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling signIn call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: SignIn error, returning success", e4);
                return AuthenticationProxy.createMockSignInResult();
            }
        }
    }

    @ProxyMethod("signOut")
    public static class SignOut extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling signOut call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: SignOut error, returning success", e4);
                return null;
            }
        }
    }

    @ProxyMethod("validateToken")
    public static class ValidateToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AuthenticationProxy.TAG, "Authentication: Handling validateToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(AuthenticationProxy.TAG, "Authentication: ValidateToken error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createMockLoginResult() {
        try {
            return Class.forName("android.os.Bundle").newInstance();
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to create mock login result", e4);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createMockSignInResult() {
        try {
            return Class.forName("android.os.Bundle").newInstance();
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to create mock sign in result", e4);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createMockUser() {
        try {
            return Class.forName("android.os.Bundle").newInstance();
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to create mock user", e4);
            return null;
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
