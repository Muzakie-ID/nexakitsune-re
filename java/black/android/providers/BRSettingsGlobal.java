package black.android.providers;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRSettingsGlobal {
    public static SettingsGlobalStatic get() {
        return (SettingsGlobalStatic) BlackReflection.create(SettingsGlobalStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) SettingsGlobalContext.class);
    }

    public static SettingsGlobalStatic getWithException() {
        return (SettingsGlobalStatic) BlackReflection.create(SettingsGlobalStatic.class, null, true);
    }

    public static SettingsGlobalContext get(Object obj) {
        return (SettingsGlobalContext) BlackReflection.create(SettingsGlobalContext.class, obj, false);
    }

    public static SettingsGlobalContext getWithException(Object obj) {
        return (SettingsGlobalContext) BlackReflection.create(SettingsGlobalContext.class, obj, true);
    }
}
