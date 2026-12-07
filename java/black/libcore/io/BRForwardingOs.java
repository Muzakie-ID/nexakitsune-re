package black.libcore.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRForwardingOs {
    public static ForwardingOsStatic get() {
        return (ForwardingOsStatic) BlackReflection.create(ForwardingOsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ForwardingOsContext.class);
    }

    public static ForwardingOsStatic getWithException() {
        return (ForwardingOsStatic) BlackReflection.create(ForwardingOsStatic.class, null, true);
    }

    public static ForwardingOsContext get(Object obj) {
        return (ForwardingOsContext) BlackReflection.create(ForwardingOsContext.class, obj, false);
    }

    public static ForwardingOsContext getWithException(Object obj) {
        return (ForwardingOsContext) BlackReflection.create(ForwardingOsContext.class, obj, true);
    }
}
