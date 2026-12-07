package black.android.telephony;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.telephony.SmsManager")
public interface SmsManagerContext {
    @BMethodCheckNotProcess
    Method _check_getAutoPersisting();

    @BMethodCheckNotProcess
    Method _check_setAutoPersisting(boolean z3);

    Boolean getAutoPersisting();

    Void setAutoPersisting(boolean z3);
}
