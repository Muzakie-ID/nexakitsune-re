package x2;

import v2.j;
import v2.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(v2.e eVar) {
        super(eVar);
        if (eVar != null && eVar.d() != k.f4773c) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // v2.e
    public final j d() {
        return k.f4773c;
    }
}
