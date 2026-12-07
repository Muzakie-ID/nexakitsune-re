package k0;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t1 f3110a;

    public u1(int i4, Interpolator interpolator, long j4) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3110a = new s1(y.i(i4, interpolator, j4));
        } else {
            this.f3110a = new q1(i4, interpolator, j4);
        }
    }
}
