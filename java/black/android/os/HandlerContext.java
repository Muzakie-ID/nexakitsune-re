package black.android.os;

import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.os.Handler")
public interface HandlerContext {
    @BFieldCheckNotProcess
    Field _check_mCallback();

    @BFieldSetNotProcess
    void _set_mCallback(Object obj);

    @BFieldNotProcess
    android.os.Handler.Callback mCallback();
}
