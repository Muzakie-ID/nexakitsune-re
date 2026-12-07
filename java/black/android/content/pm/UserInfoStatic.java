package black.android.content.pm;

import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BConstructorNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.content.pm.UserInfo")
public interface UserInfoStatic {
    @BFieldNotProcess
    Integer FLAG_PRIMARY();

    @BFieldCheckNotProcess
    Field _check_FLAG_PRIMARY();

    @BConstructorNotProcess
    Object _new(int i4, String str, int i5);

    @BFieldSetNotProcess
    void _set_FLAG_PRIMARY(Object obj);
}
