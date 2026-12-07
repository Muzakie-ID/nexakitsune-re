package g3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f2138f = new c(1, 0, 1);

    @Override // g3.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f2131c == cVar.f2131c) {
                    if (this.f2132d == cVar.f2132d) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // g3.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f2131c * 31) + this.f2132d;
    }

    @Override // g3.a
    public final boolean isEmpty() {
        return this.f2131c > this.f2132d;
    }

    @Override // g3.a
    public final String toString() {
        return this.f2131c + ".." + this.f2132d;
    }
}
