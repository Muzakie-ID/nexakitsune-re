package p2;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4094e;

    public l0(String str, String str2, long j4, long j5, long j6) {
        this.f4090a = str;
        this.f4091b = str2;
        this.f4092c = j4;
        this.f4093d = j5;
        this.f4094e = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return g2.j.d(this.f4090a, l0Var.f4090a) && g2.j.d(this.f4091b, l0Var.f4091b) && this.f4092c == l0Var.f4092c && this.f4093d == l0Var.f4093d && this.f4094e == l0Var.f4094e;
    }

    public final int hashCode() {
        int iHashCode = (this.f4091b.hashCode() + (this.f4090a.hashCode() * 31)) * 31;
        long j4 = this.f4092c;
        int i4 = (iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f4093d;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f4094e;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        return "AudioInfo(name=" + this.f4090a + ", path=" + this.f4091b + ", startMs=" + this.f4092c + ", endMs=" + this.f4093d + ", durMs=" + this.f4094e + ")";
    }
}
