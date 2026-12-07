package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRILocationManagerStub {
    public static ILocationManagerStubStatic get() {
        return (ILocationManagerStubStatic) BlackReflection.create(ILocationManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ILocationManagerStubContext.class);
    }

    public static ILocationManagerStubStatic getWithException() {
        return (ILocationManagerStubStatic) BlackReflection.create(ILocationManagerStubStatic.class, null, true);
    }

    public static ILocationManagerStubContext get(Object obj) {
        return (ILocationManagerStubContext) BlackReflection.create(ILocationManagerStubContext.class, obj, false);
    }

    public static ILocationManagerStubContext getWithException(Object obj) {
        return (ILocationManagerStubContext) BlackReflection.create(ILocationManagerStubContext.class, obj, true);
    }
}
