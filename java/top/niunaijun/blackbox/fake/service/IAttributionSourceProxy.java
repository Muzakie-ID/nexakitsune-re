package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IAttributionSourceProxy extends ClassInvocationStub {
    public static final String TAG = "IAttributionSourceProxy";

    @ProxyMethod("AttributionSource")
    public static class AttributionSourceConstructor extends MethodHook {
        private Object createSafeAttributionSource(int i4, String str) {
            Constructor<?> declaredConstructor;
            try {
                Class<?> cls = Class.forName("android.content.AttributionSource");
                try {
                    try {
                        declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class, String.class);
                    } catch (NoSuchMethodException unused) {
                        declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                    }
                } catch (NoSuchMethodException unused2) {
                    declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class);
                }
                if (declaredConstructor == null) {
                    return null;
                }
                declaredConstructor.setAccessible(true);
                if (declaredConstructor.getParameterCount() == 3) {
                    return declaredConstructor.newInstance(Integer.valueOf(i4), str, null);
                }
                return declaredConstructor.getParameterCount() == 2 ? declaredConstructor.newInstance(Integer.valueOf(i4), str) : declaredConstructor.newInstance(new Object[0]);
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create safe AttributionSource: "), IAttributionSourceProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                int hostUid = BlackBoxCore.getHostUid();
                String hostPkg = BlackBoxCore.getHostPkg();
                Slog.d(IAttributionSourceProxy.TAG, "Creating AttributionSource with UID: " + hostUid + ", package: " + hostPkg);
                Object objCreateSafeAttributionSource = createSafeAttributionSource(hostUid, hostPkg);
                return objCreateSafeAttributionSource != null ? objCreateSafeAttributionSource : method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IAttributionSourceProxy.TAG, "Error creating AttributionSource, using fallback: " + e4.getMessage());
                return createSafeAttributionSource(BlackBoxCore.getHostUid(), BlackBoxCore.getHostPkg());
            }
        }
    }

    @ProxyMethod("enforceCallingUid")
    public static class EnforceCallingUid extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(IAttributionSourceProxy.TAG, "Intercepting enforceCallingUid to prevent UID mismatch crashes");
                return null;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in enforceCallingUid hook: "), IAttributionSourceProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("enforceCallingUidAndPid")
    public static class EnforceCallingUidAndPid extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(IAttributionSourceProxy.TAG, "Intercepting enforceCallingUidAndPid to prevent UID mismatch crashes");
                return null;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in enforceCallingUidAndPid hook: "), IAttributionSourceProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("fromParcel")
    public static class FromParcel extends MethodHook {
        private Object createSafeAttributionSource(int i4, String str) {
            try {
                Constructor<?> declaredConstructor = Class.forName("android.content.AttributionSource").getDeclaredConstructor(Integer.TYPE, String.class, String.class);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(Integer.valueOf(i4), str, null);
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create safe AttributionSource fallback: "), IAttributionSourceProxy.TAG);
                return null;
            }
        }

        private void fixAttributionSourceUid(Object obj) {
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod("setUid", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, Integer.valueOf(BlackBoxCore.getHostUid()));
                Slog.d(IAttributionSourceProxy.TAG, "Fixed AttributionSource UID to: " + BlackBoxCore.getHostUid());
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Could not fix AttributionSource UID: "), IAttributionSourceProxy.TAG);
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    return createSafeAttributionSource(BlackBoxCore.getHostUid(), BlackBoxCore.getHostPkg());
                }
                fixAttributionSourceUid(objInvoke);
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IAttributionSourceProxy.TAG, "Error in fromParcel, using fallback: " + e4.getMessage());
                return createSafeAttributionSource(BlackBoxCore.getHostUid(), BlackBoxCore.getHostPkg());
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Slog.d(TAG, "AttributionSource proxy initialized for UID mismatch prevention");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
