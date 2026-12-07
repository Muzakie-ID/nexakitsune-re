package black.android.webkit;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticField;
import top.niunaijun.blackreflection.annotation.BStaticMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.webkit.WebViewFactory")
public interface WebViewFactory {
    @BStaticMethod
    Object getUpdateService();

    @BStaticField
    Boolean sWebViewSupported();
}
