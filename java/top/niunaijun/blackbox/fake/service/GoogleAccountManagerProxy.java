package top.niunaijun.blackbox.fake.service;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Bundle;
import java.lang.reflect.Method;
import java.util.ArrayList;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class GoogleAccountManagerProxy extends ClassInvocationStub {
    public static final String TAG = "GoogleAccountManagerProxy";

    @ProxyMethod("addAccount")
    public static class AddAccount extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling addAccount call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: AddAccount error, returning mock result", e4);
                Bundle bundle = new Bundle();
                bundle.putString("authAccount", "mock@gmail.com");
                bundle.putString("accountType", "com.google");
                return bundle;
            }
        }
    }

    @ProxyMethod("getAccounts")
    public static class GetAccounts extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getAccounts call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null && (objInvoke instanceof Account[])) {
                    Account[] accountArr = (Account[]) objInvoke;
                    if (accountArr.length > 0) {
                        Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Found " + accountArr.length + " real accounts");
                        return objInvoke;
                    }
                }
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: No real accounts found, returning mock account");
                return GoogleAccountManagerProxy.createMockGoogleAccounts();
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetAccounts error, returning mock accounts", e4);
                return GoogleAccountManagerProxy.createMockGoogleAccounts();
            }
        }
    }

    @ProxyMethod("getAccountsByType")
    public static class GetAccountsByType extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getAccountsByType call");
                if (objArr != null && objArr.length > 0) {
                    String str = (String) objArr[0];
                    Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Requesting accounts of type: " + str);
                    if ("com.google".equals(str)) {
                        Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Returning mock Google accounts");
                        return GoogleAccountManagerProxy.createMockGoogleAccounts();
                    }
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetAccountsByType error, returning mock accounts", e4);
                return GoogleAccountManagerProxy.createMockGoogleAccounts();
            }
        }
    }

    @ProxyMethod("getAuthToken")
    public static class GetAuthToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getAuthToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetAuthToken error, returning mock token", e4);
                return "mock_google_auth_token_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("getAuthenticatorTypes")
    public static class GetAuthenticatorTypes extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getAuthenticatorTypes call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetAuthenticatorTypes error, returning mock types", e4);
                return new String[]{"com.google"};
            }
        }
    }

    @ProxyMethod("getPassword")
    public static class GetPassword extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getPassword call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetPassword error, returning mock password", e4);
                return "mock_google_password";
            }
        }
    }

    @ProxyMethod("getUserData")
    public static class GetUserData extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getUserData call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetUserData error, returning mock data", e4);
                return "mock_user_data";
            }
        }
    }

    @ProxyMethod("getUserData")
    public static class GetUserDataByKey extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling getUserData call with key");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: GetUserData error, returning mock data", e4);
                return "mock_user_data_value";
            }
        }
    }

    @ProxyMethod("hasFeatures")
    public static class HasFeatures extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling hasFeatures call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: HasFeatures error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("invalidateAuthToken")
    public static class InvalidateAuthToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling invalidateAuthToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: InvalidateAuthToken error, ignoring", e4);
                return null;
            }
        }
    }

    @ProxyMethod("isAccountPresent")
    public static class IsAccountPresent extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling isAccountPresent call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: IsAccountPresent error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("peekAuthToken")
    public static class PeekAuthToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling peekAuthToken call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: PeekAuthToken error, returning mock token", e4);
                return "mock_peek_token_" + System.currentTimeMillis();
            }
        }
    }

    @ProxyMethod("removeAccount")
    public static class RemoveAccount extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling removeAccount call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: RemoveAccount error, returning true", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("setPassword")
    public static class SetPassword extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling setPassword call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: SetPassword error, ignoring", e4);
                return null;
            }
        }
    }

    @ProxyMethod("setUserData")
    public static class SetUserData extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: Handling setUserData call");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(GoogleAccountManagerProxy.TAG, "GoogleAccountManager: SetUserData error, ignoring", e4);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Account[] createMockGoogleAccounts() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Account("mock.user@gmail.com", "com.google"));
            arrayList.add(new Account("virtual.user@gmail.com", "com.google"));
            Slog.d(TAG, "GoogleAccountManager: Created " + arrayList.size() + " mock Google accounts");
            return (Account[]) arrayList.toArray(new Account[0]);
        } catch (Exception e4) {
            Slog.e(TAG, "GoogleAccountManager: Failed to create mock accounts", e4);
            return new Account[0];
        }
    }

    private static boolean isGoogleApp() {
        String packageName;
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null || (packageName = context.getPackageName()) == null) {
                return false;
            }
            return packageName.startsWith("com.google.") || packageName.startsWith("com.android.") || packageName.contains("gms") || packageName.contains("google");
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to check if current package is Google app", e4);
        }
        return false;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        try {
            Context context = BlackBoxCore.getContext();
            if (context != null) {
                return AccountManager.get(context);
            }
            return null;
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to get AccountManager instance", e4);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
