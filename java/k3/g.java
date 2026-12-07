package k3;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c3.l f3381b;

    public g(Object obj, c3.l lVar) {
        this.f3380a = obj;
        this.f3381b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return g2.j.d(this.f3380a, gVar.f3380a) && g2.j.d(this.f3381b, gVar.f3381b);
    }

    public final int hashCode() {
        Object obj = this.f3380a;
        return this.f3381b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f3380a + ", onCancellation=" + this.f3381b + ')';
    }
}
