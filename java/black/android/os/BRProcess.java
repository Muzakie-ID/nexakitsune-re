package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRProcess {
    public static ProcessStatic get() {
        return (ProcessStatic) BlackReflection.create(ProcessStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ProcessContext.class);
    }

    public static ProcessStatic getWithException() {
        return (ProcessStatic) BlackReflection.create(ProcessStatic.class, null, true);
    }

    public static ProcessContext get(Object obj) {
        return (ProcessContext) BlackReflection.create(ProcessContext.class, obj, false);
    }

    public static ProcessContext getWithException(Object obj) {
        return (ProcessContext) BlackReflection.create(ProcessContext.class, obj, true);
    }
}
