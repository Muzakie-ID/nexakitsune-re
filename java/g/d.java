package g;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1941c;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f4) {
        int i4 = (int) ((f4 * this.f1941c) + 0.5f);
        int i5 = this.f1940b;
        int[] iArr = this.f1939a;
        int i6 = 0;
        while (i6 < i5) {
            int i7 = iArr[i6];
            if (i4 < i7) {
                break;
            }
            i4 -= i7;
            i6++;
        }
        return (i6 / i5) + (i6 < i5 ? i4 / this.f1941c : 0.0f);
    }
}
