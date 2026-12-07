package black.android.net;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIVpnManagerStub {
    public static IVpnManagerStubStatic get() {
        return (IVpnManagerStubStatic) BlackReflection.create(IVpnManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IVpnManagerStubContext.class);
    }

    public static IVpnManagerStubStatic getWithException() {
        return (IVpnManagerStubStatic) BlackReflection.create(IVpnManagerStubStatic.class, null, true);
    }

    public static IVpnManagerStubContext get(Object obj) {
        return (IVpnManagerStubContext) BlackReflection.create(IVpnManagerStubContext.class, obj, false);
    }

    public static IVpnManagerStubContext getWithException(Object obj) {
        return (IVpnManagerStubContext) BlackReflection.create(IVpnManagerStubContext.class, obj, true);
    }
}
