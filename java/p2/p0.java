package p2;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4121b;

    public p0(String str, String str2) {
        g2.j.q(str, "xml");
        g2.j.q(str2, "nama");
        this.f4120a = str;
        this.f4121b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return g2.j.d(this.f4120a, p0Var.f4120a) && g2.j.d(this.f4121b, p0Var.f4121b);
    }

    public final int hashCode() {
        return this.f4121b.hashCode() + (this.f4120a.hashCode() * 31);
    }

    public final String toString() {
        return "ScenePaket(xml=" + this.f4120a + ", nama=" + this.f4121b + ")";
    }
}
