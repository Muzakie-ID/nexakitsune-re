package black.android.service.notification;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRStatusBarNotification {
    public static StatusBarNotificationStatic get() {
        return (StatusBarNotificationStatic) BlackReflection.create(StatusBarNotificationStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) StatusBarNotificationContext.class);
    }

    public static StatusBarNotificationStatic getWithException() {
        return (StatusBarNotificationStatic) BlackReflection.create(StatusBarNotificationStatic.class, null, true);
    }

    public static StatusBarNotificationContext get(Object obj) {
        return (StatusBarNotificationContext) BlackReflection.create(StatusBarNotificationContext.class, obj, false);
    }

    public static StatusBarNotificationContext getWithException(Object obj) {
        return (StatusBarNotificationContext) BlackReflection.create(StatusBarNotificationContext.class, obj, true);
    }
}
