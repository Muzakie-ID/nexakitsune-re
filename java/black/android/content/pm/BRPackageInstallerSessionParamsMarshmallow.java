package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageInstallerSessionParamsMarshmallow {
    public static PackageInstallerSessionParamsMarshmallowStatic get() {
        return (PackageInstallerSessionParamsMarshmallowStatic) BlackReflection.create(PackageInstallerSessionParamsMarshmallowStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageInstallerSessionParamsMarshmallowContext.class);
    }

    public static PackageInstallerSessionParamsMarshmallowStatic getWithException() {
        return (PackageInstallerSessionParamsMarshmallowStatic) BlackReflection.create(PackageInstallerSessionParamsMarshmallowStatic.class, null, true);
    }

    public static PackageInstallerSessionParamsMarshmallowContext get(Object obj) {
        return (PackageInstallerSessionParamsMarshmallowContext) BlackReflection.create(PackageInstallerSessionParamsMarshmallowContext.class, obj, false);
    }

    public static PackageInstallerSessionParamsMarshmallowContext getWithException(Object obj) {
        return (PackageInstallerSessionParamsMarshmallowContext) BlackReflection.create(PackageInstallerSessionParamsMarshmallowContext.class, obj, true);
    }
}
