package black.android.app.usage;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRStorageStats {
    public static StorageStatsStatic get() {
        return (StorageStatsStatic) BlackReflection.create(StorageStatsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) StorageStatsContext.class);
    }

    public static StorageStatsStatic getWithException() {
        return (StorageStatsStatic) BlackReflection.create(StorageStatsStatic.class, null, true);
    }

    public static StorageStatsContext get(Object obj) {
        return (StorageStatsContext) BlackReflection.create(StorageStatsContext.class, obj, false);
    }

    public static StorageStatsContext getWithException(Object obj) {
        return (StorageStatsContext) BlackReflection.create(StorageStatsContext.class, obj, true);
    }
}
