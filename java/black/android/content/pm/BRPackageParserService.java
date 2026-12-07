package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserService {
    public static PackageParserServiceStatic get() {
        return (PackageParserServiceStatic) BlackReflection.create(PackageParserServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserServiceContext.class);
    }

    public static PackageParserServiceStatic getWithException() {
        return (PackageParserServiceStatic) BlackReflection.create(PackageParserServiceStatic.class, null, true);
    }

    public static PackageParserServiceContext get(Object obj) {
        return (PackageParserServiceContext) BlackReflection.create(PackageParserServiceContext.class, obj, false);
    }

    public static PackageParserServiceContext getWithException(Object obj) {
        return (PackageParserServiceContext) BlackReflection.create(PackageParserServiceContext.class, obj, true);
    }
}
