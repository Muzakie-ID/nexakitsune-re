package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRClipboardManager {
    public static ClipboardManagerStatic get() {
        return (ClipboardManagerStatic) BlackReflection.create(ClipboardManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ClipboardManagerContext.class);
    }

    public static ClipboardManagerStatic getWithException() {
        return (ClipboardManagerStatic) BlackReflection.create(ClipboardManagerStatic.class, null, true);
    }

    public static ClipboardManagerContext get(Object obj) {
        return (ClipboardManagerContext) BlackReflection.create(ClipboardManagerContext.class, obj, false);
    }

    public static ClipboardManagerContext getWithException(Object obj) {
        return (ClipboardManagerContext) BlackReflection.create(ClipboardManagerContext.class, obj, true);
    }
}
