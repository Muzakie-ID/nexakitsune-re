package v2;

import c3.p;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f4773c = new k();

    @Override // v2.j
    public final Object b(Object obj, p pVar) {
        return obj;
    }

    @Override // v2.j
    public final j g(j jVar) {
        g2.j.q(jVar, "context");
        return jVar;
    }

    @Override // v2.j
    public final h h(i iVar) {
        g2.j.q(iVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // v2.j
    public final j i(i iVar) {
        g2.j.q(iVar, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
