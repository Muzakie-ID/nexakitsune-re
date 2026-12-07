package o2;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3663f;

    public c0(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f3658a = f4;
        this.f3659b = f5;
        this.f3660c = f6;
        this.f3661d = f7;
        this.f3662e = f8;
        this.f3663f = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Float.compare(this.f3658a, c0Var.f3658a) == 0 && Float.compare(this.f3659b, c0Var.f3659b) == 0 && Float.compare(this.f3660c, c0Var.f3660c) == 0 && Float.compare(this.f3661d, c0Var.f3661d) == 0 && Float.compare(this.f3662e, c0Var.f3662e) == 0 && Float.compare(this.f3663f, c0Var.f3663f) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f3663f) + ((Float.floatToIntBits(this.f3662e) + ((Float.floatToIntBits(this.f3661d) + ((Float.floatToIntBits(this.f3660c) + ((Float.floatToIntBits(this.f3659b) + (Float.floatToIntBits(this.f3658a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CurveSample(x=" + this.f3658a + ", y=" + this.f3659b + ", tx=" + this.f3660c + ", ty=" + this.f3661d + ", curvature=" + this.f3662e + ", t=" + this.f3663f + ")";
    }
}
