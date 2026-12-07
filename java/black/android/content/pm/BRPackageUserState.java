package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageUserState {
    public static PackageUserStateStatic get() {
        return (PackageUserStateStatic) BlackReflection.create(PackageUserStateStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageUserStateContext.class);
    }

    public static PackageUserStateStatic getWithException() {
        return (PackageUserStateStatic) BlackReflection.create(PackageUserStateStatic.class, null, true);
    }

    public static PackageUserStateContext get(Object obj) {
        return (PackageUserStateContext) BlackReflection.create(PackageUserStateContext.class, obj, false);
    }

    public static PackageUserStateContext getWithException(Object obj) {
        return (PackageUserStateContext) BlackReflection.create(PackageUserStateContext.class, obj, true);
    }
}
