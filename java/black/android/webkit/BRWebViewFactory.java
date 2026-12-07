package black.android.webkit;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRWebViewFactory {
    public static WebViewFactoryStatic get() {
        return (WebViewFactoryStatic) BlackReflection.create(WebViewFactoryStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) WebViewFactoryContext.class);
    }

    public static WebViewFactoryStatic getWithException() {
        return (WebViewFactoryStatic) BlackReflection.create(WebViewFactoryStatic.class, null, true);
    }

    public static WebViewFactoryContext get(Object obj) {
        return (WebViewFactoryContext) BlackReflection.create(WebViewFactoryContext.class, obj, false);
    }

    public static WebViewFactoryContext getWithException(Object obj) {
        return (WebViewFactoryContext) BlackReflection.create(WebViewFactoryContext.class, obj, true);
    }
}
