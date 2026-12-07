package black.com.android.internal.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRNativeLibraryHelperHandle {
    public static NativeLibraryHelperHandleStatic get() {
        return (NativeLibraryHelperHandleStatic) BlackReflection.create(NativeLibraryHelperHandleStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) NativeLibraryHelperHandleContext.class);
    }

    public static NativeLibraryHelperHandleStatic getWithException() {
        return (NativeLibraryHelperHandleStatic) BlackReflection.create(NativeLibraryHelperHandleStatic.class, null, true);
    }

    public static NativeLibraryHelperHandleContext get(Object obj) {
        return (NativeLibraryHelperHandleContext) BlackReflection.create(NativeLibraryHelperHandleContext.class, obj, false);
    }

    public static NativeLibraryHelperHandleContext getWithException(Object obj) {
        return (NativeLibraryHelperHandleContext) BlackReflection.create(NativeLibraryHelperHandleContext.class, obj, true);
    }
}
