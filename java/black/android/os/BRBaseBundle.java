package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRBaseBundle {
    public static BaseBundleStatic get() {
        return (BaseBundleStatic) BlackReflection.create(BaseBundleStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) BaseBundleContext.class);
    }

    public static BaseBundleStatic getWithException() {
        return (BaseBundleStatic) BlackReflection.create(BaseBundleStatic.class, null, true);
    }

    public static BaseBundleContext get(Object obj) {
        return (BaseBundleContext) BlackReflection.create(BaseBundleContext.class, obj, false);
    }

    public static BaseBundleContext getWithException(Object obj) {
        return (BaseBundleContext) BlackReflection.create(BaseBundleContext.class, obj, true);
    }
}
