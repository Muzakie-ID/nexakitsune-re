package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRBuild {
    public static BuildStatic get() {
        return (BuildStatic) BlackReflection.create(BuildStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) BuildContext.class);
    }

    public static BuildStatic getWithException() {
        return (BuildStatic) BlackReflection.create(BuildStatic.class, null, true);
    }

    public static BuildContext get(Object obj) {
        return (BuildContext) BlackReflection.create(BuildContext.class, obj, false);
    }

    public static BuildContext getWithException(Object obj) {
        return (BuildContext) BlackReflection.create(BuildContext.class, obj, true);
    }
}
