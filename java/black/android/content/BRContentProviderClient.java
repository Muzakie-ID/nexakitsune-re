package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRContentProviderClient {
    public static ContentProviderClientStatic get() {
        return (ContentProviderClientStatic) BlackReflection.create(ContentProviderClientStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ContentProviderClientContext.class);
    }

    public static ContentProviderClientStatic getWithException() {
        return (ContentProviderClientStatic) BlackReflection.create(ContentProviderClientStatic.class, null, true);
    }

    public static ContentProviderClientContext get(Object obj) {
        return (ContentProviderClientContext) BlackReflection.create(ContentProviderClientContext.class, obj, false);
    }

    public static ContentProviderClientContext getWithException(Object obj) {
        return (ContentProviderClientContext) BlackReflection.create(ContentProviderClientContext.class, obj, true);
    }
}
