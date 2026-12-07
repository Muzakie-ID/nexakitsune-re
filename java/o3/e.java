package o3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k3.a1;
import k3.d0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k3.u implements x2.d, v2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3928j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k3.k f3929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v2.e f3930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3932i;

    public e(k3.k kVar, x2.c cVar) {
        super(0L, p3.j.f4194g);
        this.f3436e = -1;
        this.f3929f = kVar;
        this.f3930g = cVar;
        this.f3931h = a.f3921b;
        v2.j jVar = cVar.f4994d;
        g2.j.n(jVar);
        Object objB = jVar.b(0, s.f3955e);
        g2.j.n(objB);
        this.f3932i = objB;
    }

    @Override // x2.d
    public final x2.d c() {
        v2.e eVar = this.f3930g;
        if (eVar instanceof x2.d) {
            return (x2.d) eVar;
        }
        return null;
    }

    @Override // v2.e
    public final v2.j d() {
        return this.f3930g.d();
    }

    @Override // v2.e
    public final void f(Object obj) {
        v2.e eVar = this.f3930g;
        v2.j jVarD = eVar.d();
        Throwable thA = s2.c.a(obj);
        Object fVar = thA == null ? obj : new k3.f(thA);
        k3.k kVar = this.f3929f;
        if (kVar.e()) {
            this.f3931h = fVar;
            this.f3436e = 0;
            kVar.d(jVarD, this);
            return;
        }
        ThreadLocal threadLocal = a1.f3360a;
        d0 bVar = (d0) threadLocal.get();
        if (bVar == null) {
            bVar = new k3.b(Thread.currentThread());
            threadLocal.set(bVar);
        }
        long j4 = bVar.f3369e;
        if (j4 >= 4294967296L) {
            this.f3931h = fVar;
            this.f3436e = 0;
            t2.g gVar = bVar.f3371g;
            if (gVar == null) {
                gVar = new t2.g();
                bVar.f3371g = gVar;
            }
            gVar.a(this);
            return;
        }
        bVar.f3369e = 4294967296L + j4;
        try {
            v2.j jVarD2 = eVar.d();
            Object objC = a.c(jVarD2, this.f3932i);
            try {
                eVar.f(obj);
                a.a(jVarD2, objC);
                while (bVar.k()) {
                }
            } catch (Throwable th) {
                a.a(jVarD2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                a(th2, null);
            } finally {
                bVar.f();
            }
        }
    }

    public final String toString() {
        Object objS;
        String string;
        StringBuilder sb = new StringBuilder("DispatchedContinuation[");
        sb.append(this.f3929f);
        sb.append(", ");
        v2.e eVar = this.f3930g;
        if (eVar instanceof e) {
            string = eVar.toString();
        } else {
            try {
                objS = eVar + '@' + k3.p.h(eVar);
            } catch (Throwable th) {
                objS = e2.a.s(th);
            }
            if (s2.c.a(objS) != null) {
                objS = eVar.getClass().getName() + '@' + k3.p.h(eVar);
            }
            string = (String) objS;
        }
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
