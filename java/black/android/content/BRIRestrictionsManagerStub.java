package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIRestrictionsManagerStub {
    public static IRestrictionsManagerStubStatic get() {
        return (IRestrictionsManagerStubStatic) BlackReflection.create(IRestrictionsManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IRestrictionsManagerStubContext.class);
    }

    public static IRestrictionsManagerStubStatic getWithException() {
        return (IRestrictionsManagerStubStatic) BlackReflection.create(IRestrictionsManagerStubStatic.class, null, true);
    }

    public static IRestrictionsManagerStubContext get(Object obj) {
        return (IRestrictionsManagerStubContext) BlackReflection.create(IRestrictionsManagerStubContext.class, obj, false);
    }

    public static IRestrictionsManagerStubContext getWithException(Object obj) {
        return (IRestrictionsManagerStubContext) BlackReflection.create(IRestrictionsManagerStubContext.class, obj, true);
    }
}
