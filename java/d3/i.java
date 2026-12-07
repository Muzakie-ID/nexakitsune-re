package d3;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1316a;

    public i(Class cls) {
        g2.j.q(cls, "jClass");
        this.f1316a = cls;
    }

    @Override // d3.c
    public final Class a() {
        return this.f1316a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            if (g2.j.d(this.f1316a, ((i) obj).f1316a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1316a.hashCode();
    }

    public final String toString() {
        return this.f1316a.toString() + " (Kotlin reflection is not available)";
    }
}
