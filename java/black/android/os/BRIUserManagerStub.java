package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIUserManagerStub {
    public static IUserManagerStubStatic get() {
        return (IUserManagerStubStatic) BlackReflection.create(IUserManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IUserManagerStubContext.class);
    }

    public static IUserManagerStubStatic getWithException() {
        return (IUserManagerStubStatic) BlackReflection.create(IUserManagerStubStatic.class, null, true);
    }

    public static IUserManagerStubContext get(Object obj) {
        return (IUserManagerStubContext) BlackReflection.create(IUserManagerStubContext.class, obj, false);
    }

    public static IUserManagerStubContext getWithException(Object obj) {
        return (IUserManagerStubContext) BlackReflection.create(IUserManagerStubContext.class, obj, true);
    }
}
