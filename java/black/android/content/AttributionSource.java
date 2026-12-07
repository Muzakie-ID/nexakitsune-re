package black.android.content;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.content.AttributionSource")
public interface AttributionSource {
    @BMethod
    Object getNext();

    @BField
    Object mAttributionSourceState();
}
