package black.com.android.internal.appwidget;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIAppWidgetService {
    public static IAppWidgetServiceStatic get() {
        return (IAppWidgetServiceStatic) BlackReflection.create(IAppWidgetServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IAppWidgetServiceContext.class);
    }

    public static IAppWidgetServiceStatic getWithException() {
        return (IAppWidgetServiceStatic) BlackReflection.create(IAppWidgetServiceStatic.class, null, true);
    }

    public static IAppWidgetServiceContext get(Object obj) {
        return (IAppWidgetServiceContext) BlackReflection.create(IAppWidgetServiceContext.class, obj, false);
    }

    public static IAppWidgetServiceContext getWithException(Object obj) {
        return (IAppWidgetServiceContext) BlackReflection.create(IAppWidgetServiceContext.class, obj, true);
    }
}
