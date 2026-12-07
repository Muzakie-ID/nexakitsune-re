package black.android.content;

import android.content.Intent;
import android.os.Bundle;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess(android.content.IIntentReceiver.Stub.DESCRIPTOR)
public interface IIntentReceiverContext {
    @BMethodCheckNotProcess
    Method _check_performReceive(Intent intent, int i4, String str, Bundle bundle, boolean z3, boolean z4, int i5);

    Void performReceive(Intent intent, int i4, String str, Bundle bundle, boolean z3, boolean z4, int i5);
}
