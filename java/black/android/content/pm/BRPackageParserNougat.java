package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserNougat {
    public static PackageParserNougatStatic get() {
        return (PackageParserNougatStatic) BlackReflection.create(PackageParserNougatStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserNougatContext.class);
    }

    public static PackageParserNougatStatic getWithException() {
        return (PackageParserNougatStatic) BlackReflection.create(PackageParserNougatStatic.class, null, true);
    }

    public static PackageParserNougatContext get(Object obj) {
        return (PackageParserNougatContext) BlackReflection.create(PackageParserNougatContext.class, obj, false);
    }

    public static PackageParserNougatContext getWithException(Object obj) {
        return (PackageParserNougatContext) BlackReflection.create(PackageParserNougatContext.class, obj, true);
    }
}
