package black.com.android.internal.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRReferrerIntent {
    public static ReferrerIntentStatic get() {
        return (ReferrerIntentStatic) BlackReflection.create(ReferrerIntentStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ReferrerIntentContext.class);
    }

    public static ReferrerIntentStatic getWithException() {
        return (ReferrerIntentStatic) BlackReflection.create(ReferrerIntentStatic.class, null, true);
    }

    public static ReferrerIntentContext get(Object obj) {
        return (ReferrerIntentContext) BlackReflection.create(ReferrerIntentContext.class, obj, false);
    }

    public static ReferrerIntentContext getWithException(Object obj) {
        return (ReferrerIntentContext) BlackReflection.create(ReferrerIntentContext.class, obj, true);
    }
}
