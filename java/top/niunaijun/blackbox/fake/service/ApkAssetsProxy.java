package top.niunaijun.blackbox.fake.service;

import android.util.Log;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;

/* JADX INFO: loaded from: classes.dex */
public class ApkAssetsProxy extends ClassInvocationStub {
    private static final String APK_ASSETS_CLASS = "android.content.res.ApkAssets";
    public static final String TAG = "ApkAssetsProxy";

    @ProxyMethod("loadOverlayFromPath")
    public static class LoadOverlayFromPath extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (str == null || !(str.contains("resource-cache") || str.contains("@idmap") || str.contains(".frro") || str.contains("systemui") || str.contains("data@resource-cache@"))) {
                return method.invoke(obj, objArr);
            }
            Log.d(ApkAssetsProxy.TAG, "Blocking problematic overlay path: ".concat(str));
            throw new RuntimeException("Blocked problematic overlay path: ".concat(str));
        }
    }

    @ProxyMethod("nativeLoad")
    public static class NativeLoad extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (str == null || !(str.contains("resource-cache") || str.contains("@idmap") || str.contains(".frro") || str.contains("systemui") || str.contains("data@resource-cache@"))) {
                return method.invoke(obj, objArr);
            }
            Log.d(ApkAssetsProxy.TAG, "Blocking problematic native load path: ".concat(str));
            throw new RuntimeException("Blocked problematic native load path: ".concat(str));
        }
    }

    public ApkAssetsProxy() {
        try {
            Class.forName(APK_ASSETS_CLASS);
        } catch (ClassNotFoundException e4) {
            Log.w(TAG, "ApkAssets class not found: " + e4.getMessage());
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

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
    }
}
