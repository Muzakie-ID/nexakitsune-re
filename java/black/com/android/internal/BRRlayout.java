package black.com.android.internal;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRRlayout {
    public static RlayoutStatic get() {
        return (RlayoutStatic) BlackReflection.create(RlayoutStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) RlayoutContext.class);
    }

    public static RlayoutStatic getWithException() {
        return (RlayoutStatic) BlackReflection.create(RlayoutStatic.class, null, true);
    }

    public static RlayoutContext get(Object obj) {
        return (RlayoutContext) BlackReflection.create(RlayoutContext.class, obj, false);
    }

    public static RlayoutContext getWithException(Object obj) {
        return (RlayoutContext) BlackReflection.create(RlayoutContext.class, obj, true);
    }
}
