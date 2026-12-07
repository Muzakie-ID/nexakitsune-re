package black.android.permission;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIPermissionManagerStub {
    public static IPermissionManagerStubStatic get() {
        return (IPermissionManagerStubStatic) BlackReflection.create(IPermissionManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IPermissionManagerStubContext.class);
    }

    public static IPermissionManagerStubStatic getWithException() {
        return (IPermissionManagerStubStatic) BlackReflection.create(IPermissionManagerStubStatic.class, null, true);
    }

    public static IPermissionManagerStubContext get(Object obj) {
        return (IPermissionManagerStubContext) BlackReflection.create(IPermissionManagerStubContext.class, obj, false);
    }

    public static IPermissionManagerStubContext getWithException(Object obj) {
        return (IPermissionManagerStubContext) BlackReflection.create(IPermissionManagerStubContext.class, obj, true);
    }
}
