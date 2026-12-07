package black.com.android.internal.policy;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPhoneWindow {
    public static PhoneWindowStatic get() {
        return (PhoneWindowStatic) BlackReflection.create(PhoneWindowStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PhoneWindowContext.class);
    }

    public static PhoneWindowStatic getWithException() {
        return (PhoneWindowStatic) BlackReflection.create(PhoneWindowStatic.class, null, true);
    }

    public static PhoneWindowContext get(Object obj) {
        return (PhoneWindowContext) BlackReflection.create(PhoneWindowContext.class, obj, false);
    }

    public static PhoneWindowContext getWithException(Object obj) {
        return (PhoneWindowContext) BlackReflection.create(PhoneWindowContext.class, obj, true);
    }
}
