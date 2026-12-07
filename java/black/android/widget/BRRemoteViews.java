package black.android.widget;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRRemoteViews {
    public static RemoteViewsStatic get() {
        return (RemoteViewsStatic) BlackReflection.create(RemoteViewsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) RemoteViewsContext.class);
    }

    public static RemoteViewsStatic getWithException() {
        return (RemoteViewsStatic) BlackReflection.create(RemoteViewsStatic.class, null, true);
    }

    public static RemoteViewsContext get(Object obj) {
        return (RemoteViewsContext) BlackReflection.create(RemoteViewsContext.class, obj, false);
    }

    public static RemoteViewsContext getWithException(Object obj) {
        return (RemoteViewsContext) BlackReflection.create(RemoteViewsContext.class, obj, true);
    }
}
