package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRGpsStatus {
    public static GpsStatusStatic get() {
        return (GpsStatusStatic) BlackReflection.create(GpsStatusStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) GpsStatusContext.class);
    }

    public static GpsStatusStatic getWithException() {
        return (GpsStatusStatic) BlackReflection.create(GpsStatusStatic.class, null, true);
    }

    public static GpsStatusContext get(Object obj) {
        return (GpsStatusContext) BlackReflection.create(GpsStatusContext.class, obj, false);
    }

    public static GpsStatusContext getWithException(Object obj) {
        return (GpsStatusContext) BlackReflection.create(GpsStatusContext.class, obj, true);
    }
}
