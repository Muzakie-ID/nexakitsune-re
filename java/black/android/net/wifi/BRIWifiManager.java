package black.android.net.wifi;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIWifiManager {
    public static IWifiManagerStatic get() {
        return (IWifiManagerStatic) BlackReflection.create(IWifiManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IWifiManagerContext.class);
    }

    public static IWifiManagerStatic getWithException() {
        return (IWifiManagerStatic) BlackReflection.create(IWifiManagerStatic.class, null, true);
    }

    public static IWifiManagerContext get(Object obj) {
        return (IWifiManagerContext) BlackReflection.create(IWifiManagerContext.class, obj, false);
    }

    public static IWifiManagerContext getWithException(Object obj) {
        return (IWifiManagerContext) BlackReflection.create(IWifiManagerContext.class, obj, true);
    }
}
