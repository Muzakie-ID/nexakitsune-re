package k0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f3108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3109d;

    public t1(int i4, Interpolator interpolator, long j4) {
        this.f3106a = i4;
        this.f3108c = interpolator;
        this.f3109d = j4;
    }

    public long a() {
        return this.f3109d;
    }

    public float b() {
        Interpolator interpolator = this.f3108c;
        return interpolator != null ? interpolator.getInterpolation(this.f3107b) : this.f3107b;
    }

    public int c() {
        return this.f3106a;
    }

    public void d(float f4) {
        this.f3107b = f4;
    }
}
