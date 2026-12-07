package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIIntentReceiver {
    public static IIntentReceiverStatic get() {
        return (IIntentReceiverStatic) BlackReflection.create(IIntentReceiverStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IIntentReceiverContext.class);
    }

    public static IIntentReceiverStatic getWithException() {
        return (IIntentReceiverStatic) BlackReflection.create(IIntentReceiverStatic.class, null, true);
    }

    public static IIntentReceiverContext get(Object obj) {
        return (IIntentReceiverContext) BlackReflection.create(IIntentReceiverContext.class, obj, false);
    }

    public static IIntentReceiverContext getWithException(Object obj) {
        return (IIntentReceiverContext) BlackReflection.create(IIntentReceiverContext.class, obj, true);
    }
}
