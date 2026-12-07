package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRBroadcastReceiverPendingResultM {
    public static BroadcastReceiverPendingResultMStatic get() {
        return (BroadcastReceiverPendingResultMStatic) BlackReflection.create(BroadcastReceiverPendingResultMStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) BroadcastReceiverPendingResultMContext.class);
    }

    public static BroadcastReceiverPendingResultMStatic getWithException() {
        return (BroadcastReceiverPendingResultMStatic) BlackReflection.create(BroadcastReceiverPendingResultMStatic.class, null, true);
    }

    public static BroadcastReceiverPendingResultMContext get(Object obj) {
        return (BroadcastReceiverPendingResultMContext) BlackReflection.create(BroadcastReceiverPendingResultMContext.class, obj, false);
    }

    public static BroadcastReceiverPendingResultMContext getWithException(Object obj) {
        return (BroadcastReceiverPendingResultMContext) BlackReflection.create(BroadcastReceiverPendingResultMContext.class, obj, true);
    }
}
