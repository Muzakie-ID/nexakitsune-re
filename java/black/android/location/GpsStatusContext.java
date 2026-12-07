package black.android.location;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.location.GpsStatus")
public interface GpsStatusContext {
    @BMethodCheckNotProcess
    Method _check_setStatus(int i4, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i5, int i6, int i7);

    Void setStatus(int i4, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i5, int i6, int i7);
}
