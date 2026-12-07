package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIGraphicsStats {
    public static IGraphicsStatsStatic get() {
        return (IGraphicsStatsStatic) BlackReflection.create(IGraphicsStatsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IGraphicsStatsContext.class);
    }

    public static IGraphicsStatsStatic getWithException() {
        return (IGraphicsStatsStatic) BlackReflection.create(IGraphicsStatsStatic.class, null, true);
    }

    public static IGraphicsStatsContext get(Object obj) {
        return (IGraphicsStatsContext) BlackReflection.create(IGraphicsStatsContext.class, obj, false);
    }

    public static IGraphicsStatsContext getWithException(Object obj) {
        return (IGraphicsStatsContext) BlackReflection.create(IGraphicsStatsContext.class, obj, true);
    }
}
