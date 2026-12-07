package black.android.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BParamClassName;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.app.IActivityManager")
public interface IActivityManagerContext {
    @BMethodCheckNotProcess
    Method _check_getTaskForActivity(IBinder iBinder, boolean z3);

    @BMethodCheckNotProcess
    Method _check_overridePendingTransition(IBinder iBinder, String str, int i4, int i5);

    @BMethodCheckNotProcess
    Method _check_setRequestedOrientation(IBinder iBinder, int i4);

    @BMethodCheckNotProcess
    Method _check_startActivities();

    @BMethodCheckNotProcess
    Method _check_startActivity(@BParamClassName("android.app.IApplicationThread") Object obj, String str, Intent intent, String str2, IBinder iBinder, String str3, int i4, int i5, @BParamClassName("android.app.ProfilerInfo") Object obj2, Bundle bundle);

    Integer getTaskForActivity(IBinder iBinder, boolean z3);

    Void overridePendingTransition(IBinder iBinder, String str, int i4, int i5);

    Void setRequestedOrientation(IBinder iBinder, int i4);

    Integer startActivities();

    Integer startActivity(@BParamClassName("android.app.IApplicationThread") Object obj, String str, Intent intent, String str2, IBinder iBinder, String str3, int i4, int i5, @BParamClassName("android.app.ProfilerInfo") Object obj2, Bundle bundle);
}
