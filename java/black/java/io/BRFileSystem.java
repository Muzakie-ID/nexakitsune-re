package black.java.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRFileSystem {
    public static FileSystemStatic get() {
        return (FileSystemStatic) BlackReflection.create(FileSystemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) FileSystemContext.class);
    }

    public static FileSystemStatic getWithException() {
        return (FileSystemStatic) BlackReflection.create(FileSystemStatic.class, null, true);
    }

    public static FileSystemContext get(Object obj) {
        return (FileSystemContext) BlackReflection.create(FileSystemContext.class, obj, false);
    }

    public static FileSystemContext getWithException(Object obj) {
        return (FileSystemContext) BlackReflection.create(FileSystemContext.class, obj, true);
    }
}
