package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserSigningDetails {
    public static PackageParserSigningDetailsStatic get() {
        return (PackageParserSigningDetailsStatic) BlackReflection.create(PackageParserSigningDetailsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserSigningDetailsContext.class);
    }

    public static PackageParserSigningDetailsStatic getWithException() {
        return (PackageParserSigningDetailsStatic) BlackReflection.create(PackageParserSigningDetailsStatic.class, null, true);
    }

    public static PackageParserSigningDetailsContext get(Object obj) {
        return (PackageParserSigningDetailsContext) BlackReflection.create(PackageParserSigningDetailsContext.class, obj, false);
    }

    public static PackageParserSigningDetailsContext getWithException(Object obj) {
        return (PackageParserSigningDetailsContext) BlackReflection.create(PackageParserSigningDetailsContext.class, obj, true);
    }
}
