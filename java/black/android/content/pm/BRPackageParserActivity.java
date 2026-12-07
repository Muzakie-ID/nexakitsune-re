package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPackageParserActivity {
    public static PackageParserActivityStatic get() {
        return (PackageParserActivityStatic) BlackReflection.create(PackageParserActivityStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PackageParserActivityContext.class);
    }

    public static PackageParserActivityStatic getWithException() {
        return (PackageParserActivityStatic) BlackReflection.create(PackageParserActivityStatic.class, null, true);
    }

    public static PackageParserActivityContext get(Object obj) {
        return (PackageParserActivityContext) BlackReflection.create(PackageParserActivityContext.class, obj, false);
    }

    public static PackageParserActivityContext getWithException(Object obj) {
        return (PackageParserActivityContext) BlackReflection.create(PackageParserActivityContext.class, obj, true);
    }
}
