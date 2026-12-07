package black.android.media;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIAudioService {
    public static IAudioServiceStatic get() {
        return (IAudioServiceStatic) BlackReflection.create(IAudioServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IAudioServiceContext.class);
    }

    public static IAudioServiceStatic getWithException() {
        return (IAudioServiceStatic) BlackReflection.create(IAudioServiceStatic.class, null, true);
    }

    public static IAudioServiceContext get(Object obj) {
        return (IAudioServiceContext) BlackReflection.create(IAudioServiceContext.class, obj, false);
    }

    public static IAudioServiceContext getWithException(Object obj) {
        return (IAudioServiceContext) BlackReflection.create(IAudioServiceContext.class, obj, true);
    }
}
