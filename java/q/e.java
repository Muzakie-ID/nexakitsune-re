package q;

import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {
    @Override // g2.j
    public final boolean k(g gVar, c cVar) {
        c cVar2 = c.f4205b;
        synchronized (gVar) {
            try {
                if (gVar.f4220b != cVar) {
                    return false;
                }
                gVar.f4220b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g2.j
    public final boolean l(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f4219a != obj) {
                    return false;
                }
                gVar.f4219a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g2.j
    public final boolean m(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f4221c != fVar) {
                    return false;
                }
                gVar.f4221c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g2.j
    public final void v0(f fVar, f fVar2) {
        fVar.f4214b = fVar2;
    }

    @Override // g2.j
    public final void w0(f fVar, Thread thread) {
        fVar.f4213a = thread;
    }
}
