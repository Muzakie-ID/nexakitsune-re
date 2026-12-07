package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIWindowManagerStub {
    public static IWindowManagerStubStatic get() {
        return (IWindowManagerStubStatic) BlackReflection.create(IWindowManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IWindowManagerStubContext.class);
    }

    public static IWindowManagerStubStatic getWithException() {
        return (IWindowManagerStubStatic) BlackReflection.create(IWindowManagerStubStatic.class, null, true);
    }

    public static IWindowManagerStubContext get(Object obj) {
        return (IWindowManagerStubContext) BlackReflection.create(IWindowManagerStubContext.class, obj, false);
    }

    public static IWindowManagerStubContext getWithException(Object obj) {
        return (IWindowManagerStubContext) BlackReflection.create(IWindowManagerStubContext.class, obj, true);
    }
}
