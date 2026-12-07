package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIVibratorManagerServiceStub {
    public static IVibratorManagerServiceStubStatic get() {
        return (IVibratorManagerServiceStubStatic) BlackReflection.create(IVibratorManagerServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IVibratorManagerServiceStubContext.class);
    }

    public static IVibratorManagerServiceStubStatic getWithException() {
        return (IVibratorManagerServiceStubStatic) BlackReflection.create(IVibratorManagerServiceStubStatic.class, null, true);
    }

    public static IVibratorManagerServiceStubContext get(Object obj) {
        return (IVibratorManagerServiceStubContext) BlackReflection.create(IVibratorManagerServiceStubContext.class, obj, false);
    }

    public static IVibratorManagerServiceStubContext getWithException(Object obj) {
        return (IVibratorManagerServiceStubContext) BlackReflection.create(IVibratorManagerServiceStubContext.class, obj, true);
    }
}
