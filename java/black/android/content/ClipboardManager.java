package black.android.content;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticField;
import top.niunaijun.blackreflection.annotation.BStaticMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.content.ClipboardManager")
public interface ClipboardManager {
    @BStaticMethod
    IInterface getService();

    @BStaticField
    IInterface sService();
}
