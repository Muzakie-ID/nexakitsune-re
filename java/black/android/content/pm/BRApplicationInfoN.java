package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRApplicationInfoN {
    public static ApplicationInfoNStatic get() {
        return (ApplicationInfoNStatic) BlackReflection.create(ApplicationInfoNStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ApplicationInfoNContext.class);
    }

    public static ApplicationInfoNStatic getWithException() {
        return (ApplicationInfoNStatic) BlackReflection.create(ApplicationInfoNStatic.class, null, true);
    }

    public static ApplicationInfoNContext get(Object obj) {
        return (ApplicationInfoNContext) BlackReflection.create(ApplicationInfoNContext.class, obj, false);
    }

    public static ApplicationInfoNContext getWithException(Object obj) {
        return (ApplicationInfoNContext) BlackReflection.create(ApplicationInfoNContext.class, obj, true);
    }
}
