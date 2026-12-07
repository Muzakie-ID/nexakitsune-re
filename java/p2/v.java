package p2;

/* JADX INFO: loaded from: classes.dex */
public final class v extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4145c = "0% = Off, 50% = Default, 100% = 2x. Tap the % badge to reset.";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4146d = 50;

    public v(String str, String str2) {
        this.f4143a = str;
        this.f4144b = str2;
    }

    @Override // p2.x
    public final String a() {
        return this.f4145c;
    }

    @Override // p2.x
    public final String b() {
        return this.f4144b;
    }

    @Override // p2.x
    public final String c() {
        return this.f4143a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return g2.j.d(this.f4143a, vVar.f4143a) && g2.j.d(this.f4144b, vVar.f4144b) && g2.j.d(this.f4145c, vVar.f4145c) && this.f4146d == vVar.f4146d;
    }

    public final int hashCode() {
        return ((this.f4145c.hashCode() + ((this.f4144b.hashCode() + (this.f4143a.hashCode() * 31)) * 31)) * 31) + this.f4146d;
    }

    public final String toString() {
        return "Slider(key=" + this.f4143a + ", judul=" + this.f4144b + ", deskripsi=" + this.f4145c + ", default=" + this.f4146d + ")";
    }
}
