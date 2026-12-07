package black.com.android.internal.view.inputmethod;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRInputMethodManager {
    public static InputMethodManagerStatic get() {
        return (InputMethodManagerStatic) BlackReflection.create(InputMethodManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) InputMethodManagerContext.class);
    }

    public static InputMethodManagerStatic getWithException() {
        return (InputMethodManagerStatic) BlackReflection.create(InputMethodManagerStatic.class, null, true);
    }

    public static InputMethodManagerContext get(Object obj) {
        return (InputMethodManagerContext) BlackReflection.create(InputMethodManagerContext.class, obj, false);
    }

    public static InputMethodManagerContext getWithException(Object obj) {
        return (InputMethodManagerContext) BlackReflection.create(InputMethodManagerContext.class, obj, true);
    }
}
