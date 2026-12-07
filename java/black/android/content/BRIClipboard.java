package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIClipboard {
    public static IClipboardStatic get() {
        return (IClipboardStatic) BlackReflection.create(IClipboardStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IClipboardContext.class);
    }

    public static IClipboardStatic getWithException() {
        return (IClipboardStatic) BlackReflection.create(IClipboardStatic.class, null, true);
    }

    public static IClipboardContext get(Object obj) {
        return (IClipboardContext) BlackReflection.create(IClipboardContext.class, obj, false);
    }

    public static IClipboardContext getWithException(Object obj) {
        return (IClipboardContext) BlackReflection.create(IClipboardContext.class, obj, true);
    }
}
