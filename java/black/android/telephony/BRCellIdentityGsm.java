package black.android.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRCellIdentityGsm {
    public static CellIdentityGsmStatic get() {
        return (CellIdentityGsmStatic) BlackReflection.create(CellIdentityGsmStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) CellIdentityGsmContext.class);
    }

    public static CellIdentityGsmStatic getWithException() {
        return (CellIdentityGsmStatic) BlackReflection.create(CellIdentityGsmStatic.class, null, true);
    }

    public static CellIdentityGsmContext get(Object obj) {
        return (CellIdentityGsmContext) BlackReflection.create(CellIdentityGsmContext.class, obj, false);
    }

    public static CellIdentityGsmContext getWithException(Object obj) {
        return (CellIdentityGsmContext) BlackReflection.create(CellIdentityGsmContext.class, obj, true);
    }
}
