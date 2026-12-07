package d3;

import androidx.lifecycle.x;
import k3.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends b implements h3.d, c3.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1317i;

    public j(Object obj) {
        super(obj, p.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.f1317i = false;
    }

    @Override // c3.a
    public final Object a() {
        return ((o3.g) this).f1305d.getClass().getSimpleName();
    }

    public final h3.a e() {
        if (!this.f1317i) {
            h3.a aVar = this.f1304c;
            if (aVar != null) {
                return aVar;
            }
            f();
            this.f1304c = this;
        }
        return this;
    }

    public final h3.a f() {
        n.f1321a.getClass();
        return this;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return d().equals(jVar.d()) && this.f1307f.equals(jVar.f1307f) && this.f1308g.equals(jVar.f1308g) && g2.j.d(this.f1305d, jVar.f1305d);
        }
        if (obj instanceof h3.d) {
            return obj.equals(e());
        }
        return false;
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.f1308g.hashCode() + ((this.f1307f.hashCode() + (d().hashCode() * 31)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        h3.a aVarE = e();
        return aVarE != this ? aVarE.toString() : x.h(new StringBuilder("property "), this.f1307f, " (Kotlin reflection is not available)");
    }
}
