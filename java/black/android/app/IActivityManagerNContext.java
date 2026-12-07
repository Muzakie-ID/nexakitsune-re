package black.android.app;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.app.IActivityManager")
public interface IActivityManagerNContext {
    @BMethodCheckNotProcess
    Method _check_finishActivity(IBinder iBinder, int i4, Intent intent, int i5);

    Boolean finishActivity(IBinder iBinder, int i4, Intent intent, int i5);
}
