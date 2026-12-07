package black.android.app.servertransaction;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.app.servertransaction.LaunchActivityItem")
public interface LaunchActivityItemContext {
    @BFieldCheckNotProcess
    Field _check_mInfo();

    @BFieldCheckNotProcess
    Field _check_mIntent();

    @BFieldSetNotProcess
    void _set_mInfo(Object obj);

    @BFieldSetNotProcess
    void _set_mIntent(Object obj);

    @BFieldNotProcess
    ActivityInfo mInfo();

    @BFieldNotProcess
    Intent mIntent();
}
