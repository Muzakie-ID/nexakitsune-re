package black.android.telephony;

import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.telephony.CellIdentityCdma")
public interface CellIdentityCdmaContext {
    @BFieldCheckNotProcess
    Field _check_mBasestationId();

    @BFieldCheckNotProcess
    Field _check_mNetworkId();

    @BFieldCheckNotProcess
    Field _check_mSystemId();

    @BFieldSetNotProcess
    void _set_mBasestationId(Object obj);

    @BFieldSetNotProcess
    void _set_mNetworkId(Object obj);

    @BFieldSetNotProcess
    void _set_mSystemId(Object obj);

    @BFieldNotProcess
    Integer mBasestationId();

    @BFieldNotProcess
    Integer mNetworkId();

    @BFieldNotProcess
    Integer mSystemId();
}
