package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserPermissionGroup {
    public static PackageParserPermissionGroupStatic get() {
        return (PackageParserPermissionGroupStatic) BlackReflection.create(PackageParserPermissionGroupStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserPermissionGroupContext.class);
    }

    public static PackageParserPermissionGroupStatic getWithException() {
        return (PackageParserPermissionGroupStatic) BlackReflection.create(PackageParserPermissionGroupStatic.class, null, true);
    }

    public static PackageParserPermissionGroupContext get(Object obj) {
        return (PackageParserPermissionGroupContext) BlackReflection.create(PackageParserPermissionGroupContext.class, obj, false);
    }

    public static PackageParserPermissionGroupContext getWithException(Object obj) {
        return (PackageParserPermissionGroupContext) BlackReflection.create(PackageParserPermissionGroupContext.class, obj, true);
    }
}
