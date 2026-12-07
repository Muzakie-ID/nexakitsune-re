package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRCompatibilityInfoHolder {
    public static CompatibilityInfoHolderStatic get() {
        return (CompatibilityInfoHolderStatic) BlackReflection.create(CompatibilityInfoHolderStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) CompatibilityInfoHolderContext.class);
    }

    public static CompatibilityInfoHolderStatic getWithException() {
        return (CompatibilityInfoHolderStatic) BlackReflection.create(CompatibilityInfoHolderStatic.class, null, true);
    }

    public static CompatibilityInfoHolderContext get(Object obj) {
        return (CompatibilityInfoHolderContext) BlackReflection.create(CompatibilityInfoHolderContext.class, obj, false);
    }

    public static CompatibilityInfoHolderContext getWithException(Object obj) {
        return (CompatibilityInfoHolderContext) BlackReflection.create(CompatibilityInfoHolderContext.class, obj, true);
    }
}
