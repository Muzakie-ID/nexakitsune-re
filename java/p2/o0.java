package p2;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4116f;

    public o0(String str, String str2, String str3, long j4, int i4, String str4) {
        this.f4111a = str;
        this.f4112b = str2;
        this.f4113c = str3;
        this.f4114d = j4;
        this.f4115e = i4;
        this.f4116f = str4;
    }

    public static o0 a(o0 o0Var, String str, int i4, String str2, int i5) {
        String str3 = (i5 & 1) != 0 ? o0Var.f4111a : null;
        if ((i5 & 2) != 0) {
            str = o0Var.f4112b;
        }
        String str4 = str;
        String str5 = (i5 & 4) != 0 ? o0Var.f4113c : null;
        long j4 = (i5 & 8) != 0 ? o0Var.f4114d : 0L;
        if ((i5 & 16) != 0) {
            i4 = o0Var.f4115e;
        }
        int i6 = i4;
        if ((i5 & 32) != 0) {
            str2 = o0Var.f4116f;
        }
        String str6 = str2;
        g2.j.q(str3, "id");
        g2.j.q(str4, "name");
        g2.j.q(str5, "sourceType");
        g2.j.q(str6, "thumbPath");
        return new o0(str3, str4, str5, j4, i6, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return g2.j.d(this.f4111a, o0Var.f4111a) && g2.j.d(this.f4112b, o0Var.f4112b) && g2.j.d(this.f4113c, o0Var.f4113c) && this.f4114d == o0Var.f4114d && this.f4115e == o0Var.f4115e && g2.j.d(this.f4116f, o0Var.f4116f);
    }

    public final int hashCode() {
        int iHashCode = (this.f4113c.hashCode() + ((this.f4112b.hashCode() + (this.f4111a.hashCode() * 31)) * 31)) * 31;
        long j4 = this.f4114d;
        return this.f4116f.hashCode() + ((((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f4115e) * 31);
    }

    public final String toString() {
        return "Project(id=" + this.f4111a + ", name=" + this.f4112b + ", sourceType=" + this.f4113c + ", createdAt=" + this.f4114d + ", slotCount=" + this.f4115e + ", thumbPath=" + this.f4116f + ")";
    }
}
