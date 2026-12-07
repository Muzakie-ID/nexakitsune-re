package o2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3680g;

    public d1(boolean z3, float f4, float f5, float f6, String str, String str2, float[] fArr) {
        g2.j.q(str, "nama");
        g2.j.q(str2, "idKlip");
        this.f3674a = z3;
        this.f3675b = f4;
        this.f3676c = f5;
        this.f3677d = f6;
        this.f3678e = str;
        this.f3679f = str2;
        this.f3680g = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f3674a == d1Var.f3674a && Float.compare(this.f3675b, d1Var.f3675b) == 0 && Float.compare(this.f3676c, d1Var.f3676c) == 0 && Float.compare(this.f3677d, d1Var.f3677d) == 0 && g2.j.d(this.f3678e, d1Var.f3678e) && g2.j.d(this.f3679f, d1Var.f3679f) && g2.j.d(this.f3680g, d1Var.f3680g);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3680g) + ((this.f3679f.hashCode() + ((this.f3678e.hashCode() + ((Float.floatToIntBits(this.f3677d) + ((Float.floatToIntBits(this.f3676c) + ((Float.floatToIntBits(this.f3675b) + ((this.f3674a ? 1231 : 1237) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "KlipData(isEfek=" + this.f3674a + ", posX=" + this.f3675b + ", lebar=" + this.f3676c + ", posY=" + this.f3677d + ", nama=" + this.f3678e + ", idKlip=" + this.f3679f + ", keyframesX=" + Arrays.toString(this.f3680g) + ")";
    }
}
