package x2;

import d3.n;
import d3.o;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements d3.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4999f;

    public i(v2.e eVar) {
        super(eVar);
        this.f4999f = 2;
    }

    @Override // d3.e
    public final int b() {
        return this.f4999f;
    }

    @Override // x2.a
    public final String toString() {
        if (this.f4992c != null) {
            return super.toString();
        }
        n.f1321a.getClass();
        String strA = o.a(this);
        j.p(strA, "renderLambdaToString(...)");
        return strA;
    }
}
