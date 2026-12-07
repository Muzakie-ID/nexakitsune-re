package black.android.app.usage;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIStorageStatsManagerStub {
    public static IStorageStatsManagerStubStatic get() {
        return (IStorageStatsManagerStubStatic) BlackReflection.create(IStorageStatsManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IStorageStatsManagerStubContext.class);
    }

    public static IStorageStatsManagerStubStatic getWithException() {
        return (IStorageStatsManagerStubStatic) BlackReflection.create(IStorageStatsManagerStubStatic.class, null, true);
    }

    public static IStorageStatsManagerStubContext get(Object obj) {
        return (IStorageStatsManagerStubContext) BlackReflection.create(IStorageStatsManagerStubContext.class, obj, false);
    }

    public static IStorageStatsManagerStubContext getWithException(Object obj) {
        return (IStorageStatsManagerStubContext) BlackReflection.create(IStorageStatsManagerStubContext.class, obj, true);
    }
}
