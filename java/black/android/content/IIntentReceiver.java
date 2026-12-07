package black.android.content;

import android.content.Intent;
import android.os.Bundle;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName(android.content.IIntentReceiver.Stub.DESCRIPTOR)
public interface IIntentReceiver {
    @BMethod
    void performReceive(Intent intent, int i4, String str, Bundle bundle, boolean z3, boolean z4, int i5);
}
