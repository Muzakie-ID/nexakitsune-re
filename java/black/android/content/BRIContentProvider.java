package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIContentProvider {
    public static IContentProviderStatic get() {
        return (IContentProviderStatic) BlackReflection.create(IContentProviderStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IContentProviderContext.class);
    }

    public static IContentProviderStatic getWithException() {
        return (IContentProviderStatic) BlackReflection.create(IContentProviderStatic.class, null, true);
    }

    public static IContentProviderContext get(Object obj) {
        return (IContentProviderContext) BlackReflection.create(IContentProviderContext.class, obj, false);
    }

    public static IContentProviderContext getWithException(Object obj) {
        return (IContentProviderContext) BlackReflection.create(IContentProviderContext.class, obj, true);
    }
}
