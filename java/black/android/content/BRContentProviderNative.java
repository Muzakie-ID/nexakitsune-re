package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRContentProviderNative {
    public static ContentProviderNativeStatic get() {
        return (ContentProviderNativeStatic) BlackReflection.create(ContentProviderNativeStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ContentProviderNativeContext.class);
    }

    public static ContentProviderNativeStatic getWithException() {
        return (ContentProviderNativeStatic) BlackReflection.create(ContentProviderNativeStatic.class, null, true);
    }

    public static ContentProviderNativeContext get(Object obj) {
        return (ContentProviderNativeContext) BlackReflection.create(ContentProviderNativeContext.class, obj, false);
    }

    public static ContentProviderNativeContext getWithException(Object obj) {
        return (ContentProviderNativeContext) BlackReflection.create(ContentProviderNativeContext.class, obj, true);
    }
}
