package black.android.app.servertransaction;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRActivityLifecycleItem {
    public static ActivityLifecycleItemStatic get() {
        return (ActivityLifecycleItemStatic) BlackReflection.create(ActivityLifecycleItemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ActivityLifecycleItemContext.class);
    }

    public static ActivityLifecycleItemStatic getWithException() {
        return (ActivityLifecycleItemStatic) BlackReflection.create(ActivityLifecycleItemStatic.class, null, true);
    }

    public static ActivityLifecycleItemContext get(Object obj) {
        return (ActivityLifecycleItemContext) BlackReflection.create(ActivityLifecycleItemContext.class, obj, false);
    }

    public static ActivityLifecycleItemContext getWithException(Object obj) {
        return (ActivityLifecycleItemContext) BlackReflection.create(ActivityLifecycleItemContext.class, obj, true);
    }
}
