package black.android.util;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRSingleton {
    public static SingletonStatic get() {
        return (SingletonStatic) BlackReflection.create(SingletonStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) SingletonContext.class);
    }

    public static SingletonStatic getWithException() {
        return (SingletonStatic) BlackReflection.create(SingletonStatic.class, null, true);
    }

    public static SingletonContext get(Object obj) {
        return (SingletonContext) BlackReflection.create(SingletonContext.class, obj, false);
    }

    public static SingletonContext getWithException(Object obj) {
        return (SingletonContext) BlackReflection.create(SingletonContext.class, obj, true);
    }
}
