package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRILocationListenerStub {
    public static ILocationListenerStubStatic get() {
        return (ILocationListenerStubStatic) BlackReflection.create(ILocationListenerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ILocationListenerStubContext.class);
    }

    public static ILocationListenerStubStatic getWithException() {
        return (ILocationListenerStubStatic) BlackReflection.create(ILocationListenerStubStatic.class, null, true);
    }

    public static ILocationListenerStubContext get(Object obj) {
        return (ILocationListenerStubContext) BlackReflection.create(ILocationListenerStubContext.class, obj, false);
    }

    public static ILocationListenerStubContext getWithException(Object obj) {
        return (ILocationListenerStubContext) BlackReflection.create(ILocationListenerStubContext.class, obj, true);
    }
}
