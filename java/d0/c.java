package d0;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f1212e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1216d;

    public c(int i4, int i5, int i6, int i7) {
        this.f1213a = i4;
        this.f1214b = i5;
        this.f1215c = i6;
        this.f1216d = i7;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f1213a, cVar2.f1213a), Math.max(cVar.f1214b, cVar2.f1214b), Math.max(cVar.f1215c, cVar2.f1215c), Math.max(cVar.f1216d, cVar2.f1216d));
    }

    public static c b(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f1212e : new c(i4, i5, i6, i7);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f1213a, this.f1214b, this.f1215c, this.f1216d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1216d == cVar.f1216d && this.f1213a == cVar.f1213a && this.f1215c == cVar.f1215c && this.f1214b == cVar.f1214b;
    }

    public final int hashCode() {
        return (((((this.f1213a * 31) + this.f1214b) * 31) + this.f1215c) * 31) + this.f1216d;
    }

    public final String toString() {
        return "Insets{left=" + this.f1213a + ", top=" + this.f1214b + ", right=" + this.f1215c + ", bottom=" + this.f1216d + '}';
    }
}
