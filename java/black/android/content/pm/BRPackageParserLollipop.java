package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserLollipop {
    public static PackageParserLollipopStatic get() {
        return (PackageParserLollipopStatic) BlackReflection.create(PackageParserLollipopStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserLollipopContext.class);
    }

    public static PackageParserLollipopStatic getWithException() {
        return (PackageParserLollipopStatic) BlackReflection.create(PackageParserLollipopStatic.class, null, true);
    }

    public static PackageParserLollipopContext get(Object obj) {
        return (PackageParserLollipopContext) BlackReflection.create(PackageParserLollipopContext.class, obj, false);
    }

    public static PackageParserLollipopContext getWithException(Object obj) {
        return (PackageParserLollipopContext) BlackReflection.create(PackageParserLollipopContext.class, obj, true);
    }
}
