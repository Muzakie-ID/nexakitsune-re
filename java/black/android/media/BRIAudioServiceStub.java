package black.android.media;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRIAudioServiceStub {
    public static IAudioServiceStubStatic get() {
        return (IAudioServiceStubStatic) BlackReflection.create(IAudioServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) IAudioServiceStubContext.class);
    }

    public static IAudioServiceStubStatic getWithException() {
        return (IAudioServiceStubStatic) BlackReflection.create(IAudioServiceStubStatic.class, null, true);
    }

    public static IAudioServiceStubContext get(Object obj) {
        return (IAudioServiceStubContext) BlackReflection.create(IAudioServiceStubContext.class, obj, false);
    }

    public static IAudioServiceStubContext getWithException(Object obj) {
        return (IAudioServiceStubContext) BlackReflection.create(IAudioServiceStubContext.class, obj, true);
    }
}
