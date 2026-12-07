package k0;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f3104e;

    public s1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f3104e = windowInsetsAnimation;
    }

    @Override // k0.t1
    public final long a() {
        return this.f3104e.getDurationMillis();
    }

    @Override // k0.t1
    public final float b() {
        return this.f3104e.getInterpolatedFraction();
    }

    @Override // k0.t1
    public final int c() {
        return this.f3104e.getTypeMask();
    }

    @Override // k0.t1
    public final void d(float f4) {
        this.f3104e.setFraction(f4);
    }
}
