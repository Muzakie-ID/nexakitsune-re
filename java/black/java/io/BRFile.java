package black.java.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRFile {
    public static FileStatic get() {
        return (FileStatic) BlackReflection.create(FileStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) FileContext.class);
    }

    public static FileStatic getWithException() {
        return (FileStatic) BlackReflection.create(FileStatic.class, null, true);
    }

    public static FileContext get(Object obj) {
        return (FileContext) BlackReflection.create(FileContext.class, obj, false);
    }

    public static FileContext getWithException(Object obj) {
        return (FileContext) BlackReflection.create(FileContext.class, obj, true);
    }
}
