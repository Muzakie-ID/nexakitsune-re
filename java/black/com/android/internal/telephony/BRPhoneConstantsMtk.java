package black.com.android.internal.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRPhoneConstantsMtk {
    public static PhoneConstantsMtkStatic get() {
        return (PhoneConstantsMtkStatic) BlackReflection.create(PhoneConstantsMtkStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) PhoneConstantsMtkContext.class);
    }

    public static PhoneConstantsMtkStatic getWithException() {
        return (PhoneConstantsMtkStatic) BlackReflection.create(PhoneConstantsMtkStatic.class, null, true);
    }

    public static PhoneConstantsMtkContext get(Object obj) {
        return (PhoneConstantsMtkContext) BlackReflection.create(PhoneConstantsMtkContext.class, obj, false);
    }

    public static PhoneConstantsMtkContext getWithException(Object obj) {
        return (PhoneConstantsMtkContext) BlackReflection.create(PhoneConstantsMtkContext.class, obj, true);
    }
}
