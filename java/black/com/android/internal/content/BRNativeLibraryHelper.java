package black.com.android.internal.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRNativeLibraryHelper {
    public static NativeLibraryHelperStatic get() {
        return (NativeLibraryHelperStatic) BlackReflection.create(NativeLibraryHelperStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) NativeLibraryHelperContext.class);
    }

    public static NativeLibraryHelperStatic getWithException() {
        return (NativeLibraryHelperStatic) BlackReflection.create(NativeLibraryHelperStatic.class, null, true);
    }

    public static NativeLibraryHelperContext get(Object obj) {
        return (NativeLibraryHelperContext) BlackReflection.create(NativeLibraryHelperContext.class, obj, false);
    }

    public static NativeLibraryHelperContext getWithException(Object obj) {
        return (NativeLibraryHelperContext) BlackReflection.create(NativeLibraryHelperContext.class, obj, true);
    }
}
