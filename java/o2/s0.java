package o2;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3852c;

    public s0(String str, String str2, String str3) {
        this.f3850a = str;
        this.f3851b = str2;
        this.f3852c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return g2.j.d(this.f3850a, s0Var.f3850a) && g2.j.d(this.f3851b, s0Var.f3851b) && g2.j.d(this.f3852c, s0Var.f3852c);
    }

    public final int hashCode() {
        return this.f3852c.hashCode() + ((this.f3851b.hashCode() + (this.f3850a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PresetItemModel(filePath=" + this.f3850a + ", namaPreset=" + this.f3851b + ", jsonString=" + this.f3852c + ")";
    }
}
