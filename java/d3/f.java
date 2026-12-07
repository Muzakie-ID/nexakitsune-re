package d3;

import a.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements e, h3.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1313j;

    public f(d0 d0Var) {
        super(d0Var, d0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", false);
        this.f1312i = 0;
        this.f1313j = 0;
    }

    @Override // d3.e
    public final int b() {
        return this.f1312i;
    }

    public final h3.a e() {
        n.f1321a.getClass();
        return this;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f1307f.equals(fVar.f1307f) && this.f1308g.equals(fVar.f1308g) && this.f1313j == fVar.f1313j && this.f1312i == fVar.f1312i && g2.j.d(this.f1305d, fVar.f1305d) && g2.j.d(d(), fVar.d());
        }
        if (!(obj instanceof h3.c)) {
            return false;
        }
        h3.a aVar = this.f1304c;
        if (aVar == null) {
            e();
            this.f1304c = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.f1308g.hashCode() + ((this.f1307f.hashCode() + (d() == null ? 0 : d().hashCode() * 31)) * 31);
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        h3.a aVar = this.f1304c;
        if (aVar == null) {
            e();
            this.f1304c = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f1307f;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public f(Class cls, String str, String str2) {
        super(a.f1303c, cls, str, str2, false);
        this.f1312i = 1;
        this.f1313j = 0;
    }
}
