package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageManager {
    public static PackageManagerStatic get() {
        return (PackageManagerStatic) BlackReflection.create(PackageManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageManagerContext.class);
    }

    public static PackageManagerStatic getWithException() {
        return (PackageManagerStatic) BlackReflection.create(PackageManagerStatic.class, null, true);
    }

    public static PackageManagerContext get(Object obj) {
        return (PackageManagerContext) BlackReflection.create(PackageManagerContext.class, obj, false);
    }

    public static PackageManagerContext getWithException(Object obj) {
        return (PackageManagerContext) BlackReflection.create(PackageManagerContext.class, obj, true);
    }
}
