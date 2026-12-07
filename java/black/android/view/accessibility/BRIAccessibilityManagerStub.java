package black.android.view.accessibility;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIAccessibilityManagerStub {
    public static IAccessibilityManagerStubStatic get() {
        return (IAccessibilityManagerStubStatic) BlackReflection.create(IAccessibilityManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IAccessibilityManagerStubContext.class);
    }

    public static IAccessibilityManagerStubStatic getWithException() {
        return (IAccessibilityManagerStubStatic) BlackReflection.create(IAccessibilityManagerStubStatic.class, null, true);
    }

    public static IAccessibilityManagerStubContext get(Object obj) {
        return (IAccessibilityManagerStubContext) BlackReflection.create(IAccessibilityManagerStubContext.class, obj, false);
    }

    public static IAccessibilityManagerStubContext getWithException(Object obj) {
        return (IAccessibilityManagerStubContext) BlackReflection.create(IAccessibilityManagerStubContext.class, obj, true);
    }
}
