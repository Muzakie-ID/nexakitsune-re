package black.libcore.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BROs {
    public static OsStatic get() {
        return (OsStatic) BlackReflection.create(OsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) OsContext.class);
    }

    public static OsStatic getWithException() {
        return (OsStatic) BlackReflection.create(OsStatic.class, null, true);
    }

    public static OsContext get(Object obj) {
        return (OsContext) BlackReflection.create(OsContext.class, obj, false);
    }

    public static OsContext getWithException(Object obj) {
        return (OsContext) BlackReflection.create(OsContext.class, obj, true);
    }
}
