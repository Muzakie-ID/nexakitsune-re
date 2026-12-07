package black.android.os.health;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRSystemHealthManager {
    public static SystemHealthManagerStatic get() {
        return (SystemHealthManagerStatic) BlackReflection.create(SystemHealthManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) SystemHealthManagerContext.class);
    }

    public static SystemHealthManagerStatic getWithException() {
        return (SystemHealthManagerStatic) BlackReflection.create(SystemHealthManagerStatic.class, null, true);
    }

    public static SystemHealthManagerContext get(Object obj) {
        return (SystemHealthManagerContext) BlackReflection.create(SystemHealthManagerContext.class, obj, false);
    }

    public static SystemHealthManagerContext getWithException(Object obj) {
        return (SystemHealthManagerContext) BlackReflection.create(SystemHealthManagerContext.class, obj, true);
    }
}
