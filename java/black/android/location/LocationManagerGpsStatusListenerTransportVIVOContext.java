package black.android.location;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.location.LocationManager$GnssStatusListenerTransport")
public interface LocationManagerGpsStatusListenerTransportVIVOContext {
    @BMethodCheckNotProcess
    Method _check_onSvStatusChanged(int i4, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i5, int i6, int i7, long[] jArr);

    Void onSvStatusChanged(int i4, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i5, int i6, int i7, long[] jArr);
}
