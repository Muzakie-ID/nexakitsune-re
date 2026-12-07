package o3;

import androidx.lifecycle.x;
import java.util.concurrent.CancellationException;
import k3.a1;
import k3.d0;
import k3.f1;
import k3.k0;
import k3.r0;
import k3.z0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z1.c f3920a = new z1.c(4, "NO_DECISION");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z1.c f3921b = new z1.c(4, "UNDEFINED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z1.c f3922c = new z1.c(4, "REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z1.c f3923d = new z1.c(4, "CONDITION_FALSE");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z1.c f3924e = new z1.c(4, "NO_THREAD_ELEMENTS");

    public static final void a(v2.j jVar, Object obj) {
        if (obj == f3924e) {
            return;
        }
        if (!(obj instanceof u)) {
            Object objB = jVar.b(null, s.f3956f);
            g2.j.o(objB, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            x.q(objB);
            throw null;
        }
        u uVar = (u) obj;
        z0[] z0VarArr = uVar.f3962b;
        int length = z0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        z0 z0Var = z0VarArr[length];
        g2.j.n(null);
        Object obj2 = uVar.f3961a[length];
        throw null;
    }

    public static final void b(v2.e eVar, Object obj, c3.l lVar) {
        Object fVar;
        if (!(eVar instanceof e)) {
            eVar.f(obj);
            return;
        }
        e eVar2 = (e) eVar;
        Throwable thA = s2.c.a(obj);
        if (thA == null) {
            fVar = lVar != null ? new k3.g(obj, lVar) : obj;
        } else {
            fVar = new k3.f(thA);
        }
        v2.e eVar3 = eVar2.f3930g;
        eVar3.d();
        k3.k kVar = eVar2.f3929f;
        if (kVar.e()) {
            eVar2.f3931h = fVar;
            eVar2.f3436e = 1;
            kVar.d(eVar3.d(), eVar2);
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
            eVar2.f3931h = fVar;
            eVar2.f3436e = 1;
            t2.g gVar = bVar.f3371g;
            if (gVar == null) {
                gVar = new t2.g();
                bVar.f3371g = gVar;
            }
            gVar.a(eVar2);
            return;
        }
        bVar.f3369e = 4294967296L + j4;
        try {
            k0 k0Var = (k0) eVar3.d().h(k3.l.f3397d);
            if (k0Var == null || k0Var.a()) {
                Object obj2 = eVar2.f3932i;
                v2.j jVarD = eVar3.d();
                Object objC = c(jVarD, obj2);
                f1 f1VarN0 = objC != f3924e ? g2.j.N0(eVar3, jVarD, objC) : null;
                try {
                    eVar3.f(obj);
                    if (f1VarN0 == null || f1VarN0.O()) {
                        a(jVarD, objC);
                    }
                } catch (Throwable th) {
                    if (f1VarN0 == null || f1VarN0.O()) {
                        a(jVarD, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionT = ((r0) k0Var).t();
                if (fVar instanceof k3.g) {
                    ((k3.g) fVar).f3381b.c(cancellationExceptionT);
                }
                eVar2.f(e2.a.s(cancellationExceptionT));
            }
            while (bVar.k()) {
            }
        } catch (Throwable th2) {
            try {
                eVar2.a(th2, null);
            } finally {
                bVar.f();
            }
        }
    }

    public static final Object c(v2.j jVar, Object obj) {
        if (obj == null) {
            obj = jVar.b(0, s.f3955e);
            g2.j.n(obj);
        }
        if (obj == 0) {
            return f3924e;
        }
        if (obj instanceof Integer) {
            return jVar.b(new u(jVar, ((Number) obj).intValue()), s.f3957g);
        }
        x.q(obj);
        throw null;
    }
}
