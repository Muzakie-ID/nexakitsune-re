package black.com.android.internal;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRRdrawable {
    public static RdrawableStatic get() {
        return (RdrawableStatic) BlackReflection.create(RdrawableStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) RdrawableContext.class);
    }

    public static RdrawableStatic getWithException() {
        return (RdrawableStatic) BlackReflection.create(RdrawableStatic.class, null, true);
    }

    public static RdrawableContext get(Object obj) {
        return (RdrawableContext) BlackReflection.create(RdrawableContext.class, obj, false);
    }

    public static RdrawableContext getWithException(Object obj) {
        return (RdrawableContext) BlackReflection.create(RdrawableContext.class, obj, true);
    }
}
