package top.niunaijun.blackbox.fake.service;

import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.util.XiaomiDeviceDetector;
import top.niunaijun.blackbox.utils.AttributionSourceUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IXiaomiMiuiServicesProxy extends ClassInvocationStub {
    public static final String TAG = "IXiaomiMiuiServicesProxy";

    @ProxyMethod("ForceDarkHelperStubImpl")
    public static class ForceDarkHelperStubImpl extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in Force Dark Helper Stub Implementation hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("HandWritingStubImpl")
    public static class HandWritingStubImpl extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in Hand Writing Stub Implementation hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("MiuiCameraCoveredManager")
    public static class MiuiCameraCoveredManager extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (NullPointerException e4) {
                String message = e4.getMessage();
                if (message == null || !message.contains("Attempt to invoke virtual method") || !message.contains("android.provider.MiuiSettings$SettingsCloudData$CloudData.getString")) {
                    throw e4;
                }
                Slog.w(IXiaomiMiuiServicesProxy.TAG, "MIUI Camera Manager NullPointerException on Xiaomi, creating safe fallback: ".concat(message));
                return IXiaomiMiuiServicesProxy.createSafeMiuiCameraManagerForXiaomi();
            } catch (SecurityException e5) {
                String message2 = e5.getMessage();
                if (message2 == null || !message2.contains("Calling uid") || !message2.contains("doesn't match source uid")) {
                    throw e5;
                }
                Slog.w(IXiaomiMiuiServicesProxy.TAG, "MIUI Camera Manager UID mismatch on Xiaomi, creating safe fallback: ".concat(message2));
                return IXiaomiMiuiServicesProxy.createSafeMiuiCameraManagerForXiaomi();
            } catch (Exception e6) {
                Slog.w(IXiaomiMiuiServicesProxy.TAG, "Error in MIUI Camera Manager hook: " + e6.getMessage());
                return IXiaomiMiuiServicesProxy.createSafeMiuiCameraManagerForXiaomi();
            }
        }
    }

    @ProxyMethod("MiuiDownscaleImpl")
    public static class MiuiDownscaleImpl extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in MIUI Downscale Implementation hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("MiuiForceDarkConfig")
    public static class MiuiForceDarkConfig extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in MIUI Force Dark Config hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("MiuiMonitorThread")
    public static class MiuiMonitorThread extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in MIUI Monitor Thread hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("OplusOverScrollerExtImpl")
    public static class OplusOverScrollerExtImpl extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in Oplus Over Scroller Extension Implementation hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("OplusScrollToTopManager")
    public static class OplusScrollToTopManager extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                AttributionSourceUtils.fixAttributionSourceInArgs(objArr);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in Oplus Scroll To Top Manager hook: "), IXiaomiMiuiServicesProxy.TAG);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createSafeMiuiCameraManagerForXiaomi() {
        try {
            try {
                Constructor<?> declaredConstructor = Class.forName("android.provider.MiuiSettings$SettingsCloudData$CloudData").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                Slog.d(TAG, "Created safe MiuiCameraManager for Xiaomi using default constructor");
                return objNewInstance;
            } catch (Exception e4) {
                Slog.w(TAG, "Could not create safe MiuiCameraManager for Xiaomi: " + e4.getMessage());
                return null;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Error creating safe MiuiCameraManager for Xiaomi: "), TAG);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        if (!XiaomiDeviceDetector.isXiaomiDevice()) {
            Slog.d(TAG, "IXiaomiMiuiServices proxy initialized for MIUI service crash prevention");
            return;
        }
        Slog.d(TAG, "IXiaomiMiuiServices proxy initialized for MIUI service crash prevention on " + XiaomiDeviceDetector.getDeviceModel() + " (MIUI " + XiaomiDeviceDetector.getMiuiVersion() + ")");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
