package black.android.media.session;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRISessionManagerStub {
    public static ISessionManagerStubStatic get() {
        return (ISessionManagerStubStatic) BlackReflection.create(ISessionManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ISessionManagerStubContext.class);
    }

    public static ISessionManagerStubStatic getWithException() {
        return (ISessionManagerStubStatic) BlackReflection.create(ISessionManagerStubStatic.class, null, true);
    }

    public static ISessionManagerStubContext get(Object obj) {
        return (ISessionManagerStubContext) BlackReflection.create(ISessionManagerStubContext.class, obj, false);
    }

    public static ISessionManagerStubContext getWithException(Object obj) {
        return (ISessionManagerStubContext) BlackReflection.create(ISessionManagerStubContext.class, obj, true);
    }
}
