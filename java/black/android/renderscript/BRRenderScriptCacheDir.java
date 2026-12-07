package black.android.renderscript;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRRenderScriptCacheDir {
    public static RenderScriptCacheDirStatic get() {
        return (RenderScriptCacheDirStatic) BlackReflection.create(RenderScriptCacheDirStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) RenderScriptCacheDirContext.class);
    }

    public static RenderScriptCacheDirStatic getWithException() {
        return (RenderScriptCacheDirStatic) BlackReflection.create(RenderScriptCacheDirStatic.class, null, true);
    }

    public static RenderScriptCacheDirContext get(Object obj) {
        return (RenderScriptCacheDirContext) BlackReflection.create(RenderScriptCacheDirContext.class, obj, false);
    }

    public static RenderScriptCacheDirContext getWithException(Object obj) {
        return (RenderScriptCacheDirContext) BlackReflection.create(RenderScriptCacheDirContext.class, obj, true);
    }
}
