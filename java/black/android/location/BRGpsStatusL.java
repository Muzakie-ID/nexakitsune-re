package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRGpsStatusL {
    public static GpsStatusLStatic get() {
        return (GpsStatusLStatic) BlackReflection.create(GpsStatusLStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) GpsStatusLContext.class);
    }

    public static GpsStatusLStatic getWithException() {
        return (GpsStatusLStatic) BlackReflection.create(GpsStatusLStatic.class, null, true);
    }

    public static GpsStatusLContext get(Object obj) {
        return (GpsStatusLContext) BlackReflection.create(GpsStatusLContext.class, obj, false);
    }

    public static GpsStatusLContext getWithException(Object obj) {
        return (GpsStatusLContext) BlackReflection.create(GpsStatusLContext.class, obj, true);
    }
}
