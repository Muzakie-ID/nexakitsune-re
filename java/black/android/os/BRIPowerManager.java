package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIPowerManager {
    public static IPowerManagerStatic get() {
        return (IPowerManagerStatic) BlackReflection.create(IPowerManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IPowerManagerContext.class);
    }

    public static IPowerManagerStatic getWithException() {
        return (IPowerManagerStatic) BlackReflection.create(IPowerManagerStatic.class, null, true);
    }

    public static IPowerManagerContext get(Object obj) {
        return (IPowerManagerContext) BlackReflection.create(IPowerManagerContext.class, obj, false);
    }

    public static IPowerManagerContext getWithException(Object obj) {
        return (IPowerManagerContext) BlackReflection.create(IPowerManagerContext.class, obj, true);
    }
}
