package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRThreadedRenderer {
    public static ThreadedRendererStatic get() {
        return (ThreadedRendererStatic) BlackReflection.create(ThreadedRendererStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ThreadedRendererContext.class);
    }

    public static ThreadedRendererStatic getWithException() {
        return (ThreadedRendererStatic) BlackReflection.create(ThreadedRendererStatic.class, null, true);
    }

    public static ThreadedRendererContext get(Object obj) {
        return (ThreadedRendererContext) BlackReflection.create(ThreadedRendererContext.class, obj, false);
    }

    public static ThreadedRendererContext getWithException(Object obj) {
        return (ThreadedRendererContext) BlackReflection.create(ThreadedRendererContext.class, obj, true);
    }
}
