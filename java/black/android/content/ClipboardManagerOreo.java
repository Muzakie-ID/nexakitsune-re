package black.android.content;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.content.ClipboardManager")
public interface ClipboardManagerOreo {
    @BField
    IInterface mService();

    @BStaticField
    IInterface sService();
}
