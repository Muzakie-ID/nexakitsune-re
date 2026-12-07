package i3;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import k0.b1;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f2289a;

    public a(b1 b1Var) {
        this.f2289a = new AtomicReference(b1Var);
    }

    @Override // i3.d
    public final Iterator iterator() {
        d dVar = (d) this.f2289a.getAndSet(null);
        if (dVar != null) {
            return dVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
