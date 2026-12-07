package top.niunaijun.blackbox.fake.service;

import android.content.pm.PackageInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IWebViewUpdateServiceProxy extends ClassInvocationStub {
    public static final String TAG = "IWebViewUpdateServiceProxy";

    @ProxyMethod("disableWebViewPackage")
    public static class DisableWebViewPackage extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: disableWebViewPackage called for: " + ((String) objArr[0]));
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to disable WebView package", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("enableWebViewPackage")
    public static class EnableWebViewPackage extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: enableWebViewPackage called for: " + ((String) objArr[0]));
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to enable WebView package", e4);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("getCurrentWebViewPackage")
    public static class GetCurrentWebViewPackage extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: getCurrentWebViewPackage called");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Successfully got current WebView package");
                    return objInvoke;
                }
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to get current WebView package", e4);
            }
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Returning null to use system default");
            return null;
        }
    }

    @ProxyMethod("getValidWebViewPackages")
    public static class GetValidWebViewPackages extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: getValidWebViewPackages called");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null && (objInvoke instanceof PackageInfo[])) {
                    PackageInfo[] packageInfoArr = (PackageInfo[]) objInvoke;
                    if (packageInfoArr.length > 0) {
                        Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Found " + packageInfoArr.length + " valid WebView packages");
                        return objInvoke;
                    }
                }
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to get valid WebView packages", e4);
            }
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Returning empty array to prevent conflicts");
            return new PackageInfo[0];
        }
    }

    @ProxyMethod("getWebViewPackages")
    public static class GetWebViewPackages extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: getWebViewPackages called");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Successfully got WebView packages");
                    return objInvoke;
                }
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to get WebView packages", e4);
            }
            return new ArrayList();
        }
    }

    @ProxyMethod("getWebViewProvider")
    public static class GetWebViewProvider extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: getWebViewProvider called");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    return null;
                }
                Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Successfully got WebView provider");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to get WebView provider", e4);
                return null;
            }
        }
    }

    @ProxyMethod("getWebViewProviderInfo")
    public static class GetWebViewProviderInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: getWebViewProviderInfo called");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    return null;
                }
                Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Successfully got WebView provider info");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to get WebView provider info", e4);
                return null;
            }
        }
    }

    @ProxyMethod("isMultiProcessEnabled")
    public static class IsMultiProcessEnabled extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: isMultiProcessEnabled called, returning false for single-process mode");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isWebViewPackage")
    public static class IsWebViewPackage extends MethodHook {
        private boolean isKnownWebViewPackage(String str) {
            if (str == null) {
                return false;
            }
            return str.equals("com.google.android.webview") || str.equals("com.google.android.webview.dev") || str.equals("com.google.android.webview.beta") || str.equals("com.google.android.webview.canary") || str.equals("com.android.webview") || str.equals("com.huawei.webview") || str.equals("com.samsung.android.webview") || str.equals("com.oneplus.webview");
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
                String str = (String) objArr[0];
                Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: isWebViewPackage called for: " + str);
                if (isKnownWebViewPackage(str)) {
                    Slog.d(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: " + str + " is a known WebView package");
                    return Boolean.TRUE;
                }
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IWebViewUpdateServiceProxy.TAG, "WebViewUpdateService: Failed to check WebView package", e4);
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
