package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRContentProviderHolderOreo {
    public static ContentProviderHolderOreoStatic get() {
        return (ContentProviderHolderOreoStatic) BlackReflection.create(ContentProviderHolderOreoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ContentProviderHolderOreoContext.class);
    }

    public static ContentProviderHolderOreoStatic getWithException() {
        return (ContentProviderHolderOreoStatic) BlackReflection.create(ContentProviderHolderOreoStatic.class, null, true);
    }

    public static ContentProviderHolderOreoContext get(Object obj) {
        return (ContentProviderHolderOreoContext) BlackReflection.create(ContentProviderHolderOreoContext.class, obj, false);
    }

    public static ContentProviderHolderOreoContext getWithException(Object obj) {
        return (ContentProviderHolderOreoContext) BlackReflection.create(ContentProviderHolderOreoContext.class, obj, true);
    }
}
