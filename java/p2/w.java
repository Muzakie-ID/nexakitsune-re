package p2;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4147a = "zoom_diperkecil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4148b = "Scale reduction";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4149c = "Tile 15 & non-tile. Off = default scale.";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4150d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c3.l f4151e;

    public w(a0 a0Var) {
        this.f4151e = a0Var;
    }

    @Override // p2.x
    public final String a() {
        return this.f4149c;
    }

    @Override // p2.x
    public final String b() {
        return this.f4148b;
    }

    @Override // p2.x
    public final String c() {
        return this.f4147a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return g2.j.d(this.f4147a, wVar.f4147a) && g2.j.d(this.f4148b, wVar.f4148b) && g2.j.d(this.f4149c, wVar.f4149c) && this.f4150d == wVar.f4150d && g2.j.d(this.f4151e, wVar.f4151e);
    }

    public final int hashCode() {
        return this.f4151e.hashCode() + ((((this.f4149c.hashCode() + ((this.f4148b.hashCode() + (this.f4147a.hashCode() * 31)) * 31)) * 31) + (this.f4150d ? 1231 : 1237)) * 31);
    }

    public final String toString() {
        return "Toggle(key=" + this.f4147a + ", judul=" + this.f4148b + ", deskripsi=" + this.f4149c + ", default=" + this.f4150d + ", onChange=" + this.f4151e + ")";
    }
}
