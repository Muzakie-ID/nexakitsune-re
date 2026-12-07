package black.android.os.storage;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRStorageVolume {
    public static StorageVolumeStatic get() {
        return (StorageVolumeStatic) BlackReflection.create(StorageVolumeStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) StorageVolumeContext.class);
    }

    public static StorageVolumeStatic getWithException() {
        return (StorageVolumeStatic) BlackReflection.create(StorageVolumeStatic.class, null, true);
    }

    public static StorageVolumeContext get(Object obj) {
        return (StorageVolumeContext) BlackReflection.create(StorageVolumeContext.class, obj, false);
    }

    public static StorageVolumeContext getWithException(Object obj) {
        return (StorageVolumeContext) BlackReflection.create(StorageVolumeContext.class, obj, true);
    }
}
