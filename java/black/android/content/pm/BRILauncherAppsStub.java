package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRILauncherAppsStub {
    public static ILauncherAppsStubStatic get() {
        return (ILauncherAppsStubStatic) BlackReflection.create(ILauncherAppsStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ILauncherAppsStubContext.class);
    }

    public static ILauncherAppsStubStatic getWithException() {
        return (ILauncherAppsStubStatic) BlackReflection.create(ILauncherAppsStubStatic.class, null, true);
    }

    public static ILauncherAppsStubContext get(Object obj) {
        return (ILauncherAppsStubContext) BlackReflection.create(ILauncherAppsStubContext.class, obj, false);
    }

    public static ILauncherAppsStubContext getWithException(Object obj) {
        return (ILauncherAppsStubContext) BlackReflection.create(ILauncherAppsStubContext.class, obj, true);
    }
}
