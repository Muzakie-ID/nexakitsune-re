package black.android.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRCellInfoCdma {
    public static CellInfoCdmaStatic get() {
        return (CellInfoCdmaStatic) BlackReflection.create(CellInfoCdmaStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) CellInfoCdmaContext.class);
    }

    public static CellInfoCdmaStatic getWithException() {
        return (CellInfoCdmaStatic) BlackReflection.create(CellInfoCdmaStatic.class, null, true);
    }

    public static CellInfoCdmaContext get(Object obj) {
        return (CellInfoCdmaContext) BlackReflection.create(CellInfoCdmaContext.class, obj, false);
    }

    public static CellInfoCdmaContext getWithException(Object obj) {
        return (CellInfoCdmaContext) BlackReflection.create(CellInfoCdmaContext.class, obj, true);
    }
}
