package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRLocationManagerGpsStatusListenerTransportVIVO {
    public static LocationManagerGpsStatusListenerTransportVIVOStatic get() {
        return (LocationManagerGpsStatusListenerTransportVIVOStatic) BlackReflection.create(LocationManagerGpsStatusListenerTransportVIVOStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) LocationManagerGpsStatusListenerTransportVIVOContext.class);
    }

    public static LocationManagerGpsStatusListenerTransportVIVOStatic getWithException() {
        return (LocationManagerGpsStatusListenerTransportVIVOStatic) BlackReflection.create(LocationManagerGpsStatusListenerTransportVIVOStatic.class, null, true);
    }

    public static LocationManagerGpsStatusListenerTransportVIVOContext get(Object obj) {
        return (LocationManagerGpsStatusListenerTransportVIVOContext) BlackReflection.create(LocationManagerGpsStatusListenerTransportVIVOContext.class, obj, false);
    }

    public static LocationManagerGpsStatusListenerTransportVIVOContext getWithException(Object obj) {
        return (LocationManagerGpsStatusListenerTransportVIVOContext) BlackReflection.create(LocationManagerGpsStatusListenerTransportVIVOContext.class, obj, true);
    }
}
