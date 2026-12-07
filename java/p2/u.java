package p2;

/* JADX INFO: loaded from: classes.dex */
public final class u extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4142d;

    public u(String str, String str2, String str3, String str4) {
        this.f4139a = str;
        this.f4140b = str2;
        this.f4141c = str3;
        this.f4142d = str4;
    }

    @Override // p2.x
    public final String a() {
        return this.f4141c;
    }

    @Override // p2.x
    public final String b() {
        return this.f4140b;
    }

    @Override // p2.x
    public final String c() {
        return this.f4139a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return g2.j.d(this.f4139a, uVar.f4139a) && g2.j.d(this.f4140b, uVar.f4140b) && g2.j.d(this.f4141c, uVar.f4141c) && g2.j.d(this.f4142d, uVar.f4142d);
    }

    public final int hashCode() {
        return this.f4142d.hashCode() + ((this.f4141c.hashCode() + ((this.f4140b.hashCode() + (this.f4139a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MediaPicker(key=" + this.f4139a + ", judul=" + this.f4140b + ", deskripsi=" + this.f4141c + ", defaultLabel=" + this.f4142d + ")";
    }
}
