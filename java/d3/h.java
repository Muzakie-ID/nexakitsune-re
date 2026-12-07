package d3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements e, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1315c;

    public h(int i4) {
        this.f1315c = i4;
    }

    @Override // d3.e
    public final int b() {
        return this.f1315c;
    }

    public final String toString() {
        n.f1321a.getClass();
        String strA = o.a(this);
        g2.j.p(strA, "renderLambdaToString(...)");
        return strA;
    }
}
