package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserComponent {
    public static PackageParserComponentStatic get() {
        return (PackageParserComponentStatic) BlackReflection.create(PackageParserComponentStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserComponentContext.class);
    }

    public static PackageParserComponentStatic getWithException() {
        return (PackageParserComponentStatic) BlackReflection.create(PackageParserComponentStatic.class, null, true);
    }

    public static PackageParserComponentContext get(Object obj) {
        return (PackageParserComponentContext) BlackReflection.create(PackageParserComponentContext.class, obj, false);
    }

    public static PackageParserComponentContext getWithException(Object obj) {
        return (PackageParserComponentContext) BlackReflection.create(PackageParserComponentContext.class, obj, true);
    }
}
