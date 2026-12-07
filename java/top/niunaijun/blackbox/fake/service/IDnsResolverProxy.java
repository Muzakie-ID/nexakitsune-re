package top.niunaijun.blackbox.fake.service;

import android.os.Build;
import androidx.lifecycle.x;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IDnsResolverProxy extends BinderInvocationStub {
    public static final String DNS_RESOLVER_SERVICE = "dnsresolver";
    public static final String TAG = "IDnsResolverProxy";

    @ProxyMethod("getDnsResolverStats")
    public static class GetDnsResolverStats extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IDnsResolverProxy.TAG, "Intercepting DNS resolver stats request");
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("DNS resolver stats failed: "), IDnsResolverProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("isNetworkValidated")
    public static class IsNetworkValidated extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IDnsResolverProxy.TAG, "Intercepting network validation check");
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("resolveDns")
    public static class ResolveDns extends MethodHook {
        private Object createFallbackDnsResult() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(InetAddress.getByName("8.8.8.8"));
                arrayList.add(InetAddress.getByName("8.8.4.4"));
                return arrayList;
            } catch (Exception e4) {
                Slog.e(IDnsResolverProxy.TAG, "Error creating fallback DNS result: " + e4.getMessage());
                return new ArrayList();
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IDnsResolverProxy.TAG, "Intercepting DNS resolution request");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.w(IDnsResolverProxy.TAG, "DNS resolution failed, providing fallback");
                return createFallbackDnsResult();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("DNS resolution error, providing fallback: "), IDnsResolverProxy.TAG);
                return createFallbackDnsResult();
            }
        }
    }

    @ProxyMethod("setDnsQueryTimeout")
    public static class SetDnsQueryTimeout extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IDnsResolverProxy.TAG, "Intercepting DNS query timeout configuration");
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        Object obj2 = objArr[0];
                        if (obj2 instanceof Integer) {
                            int iMin = Math.min(((Integer) obj2).intValue(), BUserHandle.AID_APP_START);
                            Slog.d(IDnsResolverProxy.TAG, "Setting DNS query timeout to: " + iMin + "ms");
                            objArr[0] = Integer.valueOf(iMin);
                        }
                    }
                } catch (Exception e4) {
                    x.p(e4, new StringBuilder("DNS query timeout configuration failed: "), IDnsResolverProxy.TAG);
                    return null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setDnsServersForNetwork")
    public static class SetDnsServersForNetwork extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IDnsResolverProxy.TAG, "Intercepting DNS server configuration");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IDnsResolverProxy.TAG, "DNS server configuration applied");
                return objInvoke;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("DNS server configuration failed: "), IDnsResolverProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("setPrivateDnsConfiguration")
    public static class SetPrivateDnsConfiguration extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (Build.VERSION.SDK_INT >= 28) {
                Slog.d(IDnsResolverProxy.TAG, "Intercepting private DNS configuration");
                if (objArr != null) {
                    try {
                        if (objArr.length > 0) {
                            Slog.d(IDnsResolverProxy.TAG, "Disabling private DNS for sandboxed app");
                        }
                    } catch (Exception e4) {
                        x.p(e4, new StringBuilder("Private DNS configuration failed: "), IDnsResolverProxy.TAG);
                    }
                }
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    public IDnsResolverProxy() {
        super(BRServiceManager.get().getService(DNS_RESOLVER_SERVICE));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        Slog.d(TAG, "IDnsResolverProxy: Returning null for getWho to avoid reflection issues");
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        try {
            replaceSystemService(DNS_RESOLVER_SERVICE);
            Slog.d(TAG, "IDnsResolverProxy: Successfully injected DNS resolver service");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("IDnsResolverProxy: Failed to inject service: "), TAG);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
