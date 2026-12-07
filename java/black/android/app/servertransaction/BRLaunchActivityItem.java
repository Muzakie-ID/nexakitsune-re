package black.android.app.servertransaction;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRLaunchActivityItem {
    public static LaunchActivityItemStatic get() {
        return (LaunchActivityItemStatic) BlackReflection.create(LaunchActivityItemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) LaunchActivityItemContext.class);
    }

    public static LaunchActivityItemStatic getWithException() {
        return (LaunchActivityItemStatic) BlackReflection.create(LaunchActivityItemStatic.class, null, true);
    }

    public static LaunchActivityItemContext get(Object obj) {
        return (LaunchActivityItemContext) BlackReflection.create(LaunchActivityItemContext.class, obj, false);
    }

    public static LaunchActivityItemContext getWithException(Object obj) {
        return (LaunchActivityItemContext) BlackReflection.create(LaunchActivityItemContext.class, obj, true);
    }
}
