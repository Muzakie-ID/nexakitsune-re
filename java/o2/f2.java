package o2;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3708c;

    public f2(String str, String str2, float f4) {
        g2.j.q(str, "id");
        g2.j.q(str2, "nama");
        this.f3706a = str;
        this.f3707b = str2;
        this.f3708c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return g2.j.d(this.f3706a, f2Var.f3706a) && g2.j.d(this.f3707b, f2Var.f3707b) && Float.compare(this.f3708c, f2Var.f3708c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f3708c) + ((this.f3707b.hashCode() + (this.f3706a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ParameterEfek(id=" + this.f3706a + ", nama=" + this.f3707b + ", nilai=" + this.f3708c + ")";
    }
}
