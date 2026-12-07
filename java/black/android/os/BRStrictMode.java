package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRStrictMode {
    public static StrictModeStatic get() {
        return (StrictModeStatic) BlackReflection.create(StrictModeStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) StrictModeContext.class);
    }

    public static StrictModeStatic getWithException() {
        return (StrictModeStatic) BlackReflection.create(StrictModeStatic.class, null, true);
    }

    public static StrictModeContext get(Object obj) {
        return (StrictModeContext) BlackReflection.create(StrictModeContext.class, obj, false);
    }

    public static StrictModeContext getWithException(Object obj) {
        return (StrictModeContext) BlackReflection.create(StrictModeContext.class, obj, true);
    }
}
