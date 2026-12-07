package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRParceledListSlice {
    public static ParceledListSliceStatic get() {
        return (ParceledListSliceStatic) BlackReflection.create(ParceledListSliceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ParceledListSliceContext.class);
    }

    public static ParceledListSliceStatic getWithException() {
        return (ParceledListSliceStatic) BlackReflection.create(ParceledListSliceStatic.class, null, true);
    }

    public static ParceledListSliceContext get(Object obj) {
        return (ParceledListSliceContext) BlackReflection.create(ParceledListSliceContext.class, obj, false);
    }

    public static ParceledListSliceContext getWithException(Object obj) {
        return (ParceledListSliceContext) BlackReflection.create(ParceledListSliceContext.class, obj, true);
    }
}
