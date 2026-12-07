package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserPackage {
    public static PackageParserPackageStatic get() {
        return (PackageParserPackageStatic) BlackReflection.create(PackageParserPackageStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserPackageContext.class);
    }

    public static PackageParserPackageStatic getWithException() {
        return (PackageParserPackageStatic) BlackReflection.create(PackageParserPackageStatic.class, null, true);
    }

    public static PackageParserPackageContext get(Object obj) {
        return (PackageParserPackageContext) BlackReflection.create(PackageParserPackageContext.class, obj, false);
    }

    public static PackageParserPackageContext getWithException(Object obj) {
        return (PackageParserPackageContext) BlackReflection.create(PackageParserPackageContext.class, obj, true);
    }
}
