package o2;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f3833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f3834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3835f;

    public q2(String str, String str2, int i4, Drawable drawable, String str3, int i5) {
        i4 = (i5 & 4) != 0 ? 0 : i4;
        drawable = (i5 & 16) != 0 ? null : drawable;
        str3 = (i5 & 32) != 0 ? null : str3;
        g2.j.q(str, "id");
        g2.j.q(str2, "title");
        this.f3830a = str;
        this.f3831b = str2;
        this.f3832c = i4;
        this.f3833d = null;
        this.f3834e = drawable;
        this.f3835f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return g2.j.d(this.f3830a, q2Var.f3830a) && g2.j.d(this.f3831b, q2Var.f3831b) && this.f3832c == q2Var.f3832c && g2.j.d(this.f3833d, q2Var.f3833d) && g2.j.d(this.f3834e, q2Var.f3834e) && g2.j.d(this.f3835f, q2Var.f3835f);
    }

    public final int hashCode() {
        int iHashCode = (((this.f3831b.hashCode() + (this.f3830a.hashCode() * 31)) * 31) + this.f3832c) * 31;
        Class cls = this.f3833d;
        int iHashCode2 = (iHashCode + (cls == null ? 0 : cls.hashCode())) * 31;
        Drawable drawable = this.f3834e;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.f3835f;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ToolItem(id=" + this.f3830a + ", title=" + this.f3831b + ", icon=" + this.f3832c + ", activity=" + this.f3833d + ", drawableIcon=" + this.f3834e + ", virtualPkg=" + this.f3835f + ")";
    }
}
