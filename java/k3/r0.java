package k3;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class r0 implements k0, e, w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3432c = AtomicReferenceFieldUpdater.newUpdater(r0.class, Object.class, "_state");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3433d = AtomicReferenceFieldUpdater.newUpdater(r0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public r0(boolean z3) {
        this._state = z3 ? p.f3420q : p.f3419p;
    }

    public static d H(o3.h hVar) {
        while (hVar.i()) {
            o3.h hVarE = hVar.e();
            if (hVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o3.h.f3940d;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                while (true) {
                    hVar = (o3.h) obj;
                    if (!hVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(hVar);
                }
            } else {
                hVar = hVarE;
            }
        }
        while (true) {
            hVar = hVar.h();
            if (!hVar.i()) {
                if (hVar instanceof d) {
                    return (d) hVar;
                }
                if (hVar instanceof u0) {
                    return null;
                }
            }
        }
    }

    public static String M(Object obj) {
        if (!(obj instanceof p0)) {
            if (obj instanceof h0) {
                return ((h0) obj).a() ? "Active" : "New";
            }
            return obj instanceof f ? "Cancelled" : "Completed";
        }
        p0 p0Var = (p0) obj;
        if (p0Var.d()) {
            return "Cancelling";
        }
        return p0Var.e() ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        return false;
    }

    public final void C(k0 k0Var) {
        byte b4;
        v0 v0Var = v0.f3439c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3433d;
        if (k0Var == null) {
            atomicReferenceFieldUpdater.set(this, v0Var);
            return;
        }
        r0 r0Var = (r0) k0Var;
        do {
            Object objZ = r0Var.z();
            boolean z3 = objZ instanceof y;
            b4 = 0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3432c;
            if (z3) {
                if (!((y) objZ).f3442c) {
                    y yVar = p.f3420q;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(r0Var, objZ, yVar)) {
                            r0Var.K();
                            b4 = 1;
                        } else if (atomicReferenceFieldUpdater2.get(r0Var) != objZ) {
                            b4 = -1;
                        }
                    }
                }
            } else if (objZ instanceof g0) {
                u0 u0Var = ((g0) objZ).f3382c;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(r0Var, objZ, u0Var)) {
                        r0Var.K();
                        b4 = 1;
                    } else if (atomicReferenceFieldUpdater2.get(r0Var) != objZ) {
                        b4 = -1;
                    }
                }
            }
            if (b4 == 0) {
                break;
            }
        } while (b4 != 1);
        c cVar = (c) g2.j.X(r0Var, true, new d(this), 2);
        atomicReferenceFieldUpdater.set(this, cVar);
        if (!(z() instanceof h0)) {
            cVar.b();
            atomicReferenceFieldUpdater.set(this, v0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c2 A[SYNTHETIC] */
    public final w D(boolean z3, boolean z4, c3.l lVar) {
        n0 xVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thC;
        if (z3) {
            xVar = lVar instanceof m0 ? (m0) lVar : null;
            if (xVar == null) {
                xVar = new j0(lVar);
            }
        } else {
            xVar = lVar instanceof n0 ? (n0) lVar : null;
            if (xVar == null) {
                xVar = new x(1, lVar);
            }
        }
        xVar.f3399f = this;
        while (true) {
            Object objZ = z();
            if (objZ instanceof y) {
                y yVar = (y) objZ;
                if (yVar.f3442c) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3432c;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objZ, xVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objZ) {
                        }
                    }
                    return xVar;
                }
                u0 u0Var = new u0();
                h0 g0Var = yVar.f3442c ? u0Var : new g0(u0Var);
                do {
                    atomicReferenceFieldUpdater = f3432c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, yVar, g0Var)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == yVar);
            } else {
                if (!(objZ instanceof h0)) {
                    if (z4) {
                        f fVar = objZ instanceof f ? (f) objZ : null;
                        lVar.c(fVar != null ? fVar.f3377a : null);
                    }
                    return v0.f3439c;
                }
                u0 list = ((h0) objZ).getList();
                if (list == null) {
                    g2.j.o(objZ, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    L((n0) objZ);
                } else {
                    w wVar = v0.f3439c;
                    if (z3 && (objZ instanceof p0)) {
                        synchronized (objZ) {
                            try {
                                thC = ((p0) objZ).c();
                                if (thC == null || ((lVar instanceof d) && !((p0) objZ).e())) {
                                    if (j(objZ, list, xVar)) {
                                        if (thC == null) {
                                            return xVar;
                                        }
                                        wVar = xVar;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z4) {
                                lVar.c(thC);
                            }
                            return wVar;
                        }
                        if (j(objZ, list, xVar)) {
                            return xVar;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z4) {
                                lVar.c(thC);
                            }
                            return wVar;
                        }
                        if (j(objZ, list, xVar)) {
                            return xVar;
                        }
                    }
                }
            }
        }
    }

    public boolean E() {
        return false;
    }

    public final Object F(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objN;
        do {
            objN = N(z(), obj);
            if (objN == p.f3414k) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                f fVar = obj instanceof f ? (f) obj : null;
                throw new IllegalStateException(str, fVar != null ? fVar.f3377a : null);
            }
        } while (objN == p.f3416m);
        return objN;
    }

    public String G() {
        return getClass().getSimpleName();
    }

    public final void I(u0 u0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objG = u0Var.g();
        g2.j.o(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        s2.f fVar = null;
        for (o3.h hVarH = (o3.h) objG; !g2.j.d(hVarH, u0Var); hVarH = hVarH.h()) {
            if (hVarH instanceof m0) {
                n0 n0Var = (n0) hVarH;
                try {
                    n0Var.k(th);
                } catch (Throwable th2) {
                    if (fVar != null) {
                        e2.a.d(fVar, th2);
                    } else {
                        fVar = new s2.f("Exception in completion handler " + n0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (fVar != null) {
            B(fVar);
        }
        n(th);
    }

    public void J(Object obj) {
    }

    public void K() {
    }

    public final void L(n0 n0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        u0 u0Var = new u0();
        n0Var.getClass();
        o3.h.f3940d.lazySet(u0Var, n0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = o3.h.f3939c;
        atomicReferenceFieldUpdater2.lazySet(u0Var, n0Var);
        loop0: while (n0Var.g() == n0Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(n0Var, n0Var, u0Var)) {
                    u0Var.f(n0Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(n0Var) == n0Var);
        }
        o3.h hVarH = n0Var.h();
        do {
            atomicReferenceFieldUpdater = f3432c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, n0Var, hVarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == n0Var);
    }

    public final Object N(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof h0)) {
            return p.f3414k;
        }
        if (((obj instanceof y) || (obj instanceof n0)) && !(obj instanceof d) && !(obj2 instanceof f)) {
            h0 h0Var = (h0) obj;
            Object i0Var = obj2 instanceof h0 ? new i0((h0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f3432c;
                if (atomicReferenceFieldUpdater.compareAndSet(this, h0Var, i0Var)) {
                    J(obj2);
                    q(h0Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == h0Var);
            return p.f3416m;
        }
        h0 h0Var2 = (h0) obj;
        u0 u0VarX = x(h0Var2);
        if (u0VarX == null) {
            return p.f3416m;
        }
        d dVarH = null;
        p0 p0Var = h0Var2 instanceof p0 ? (p0) h0Var2 : null;
        if (p0Var == null) {
            p0Var = new p0(u0VarX, null);
        }
        synchronized (p0Var) {
            if (p0Var.e()) {
                return p.f3414k;
            }
            p0.f3421d.set(p0Var, 1);
            if (p0Var != h0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3432c;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, h0Var2, p0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != h0Var2) {
                        return p.f3416m;
                    }
                }
            }
            boolean zD = p0Var.d();
            f fVar = obj2 instanceof f ? (f) obj2 : null;
            if (fVar != null) {
                p0Var.b(fVar.f3377a);
            }
            Throwable thC = p0Var.c();
            if (!Boolean.valueOf(!zD).booleanValue()) {
                thC = null;
            }
            if (thC != null) {
                I(u0VarX, thC);
            }
            d dVar = h0Var2 instanceof d ? (d) h0Var2 : null;
            if (dVar == null) {
                u0 list = h0Var2.getList();
                if (list != null) {
                    dVarH = H(list);
                }
            } else {
                dVarH = dVar;
            }
            if (dVarH != null) {
                while (g2.j.X(dVarH.f3368g, false, new o0(this, p0Var, dVarH, obj2), 1) == v0.f3439c) {
                    dVarH = H(dVarH);
                    if (dVarH == null) {
                    }
                }
                return p.f3415l;
            }
            return s(p0Var, obj2);
        }
    }

    @Override // k3.k0
    public boolean a() {
        Object objZ = z();
        return (objZ instanceof h0) && ((h0) objZ).a();
    }

    @Override // v2.j
    public final Object b(Object obj, c3.p pVar) {
        return pVar.e(obj, this);
    }

    @Override // v2.j
    public final v2.j g(v2.j jVar) {
        g2.j.q(jVar, "context");
        return g2.j.u0(this, jVar);
    }

    @Override // v2.h
    public final v2.i getKey() {
        return l.f3397d;
    }

    @Override // v2.j
    public final v2.h h(v2.i iVar) {
        return e2.a.v(this, iVar);
    }

    @Override // v2.j
    public final v2.j i(v2.i iVar) {
        return e2.a.P(this, iVar);
    }

    public final boolean j(Object obj, u0 u0Var, n0 n0Var) {
        char c4;
        q0 q0Var = new q0(n0Var, this, obj);
        do {
            o3.h hVarE = u0Var.e();
            if (hVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o3.h.f3940d;
                Object obj2 = atomicReferenceFieldUpdater.get(u0Var);
                while (true) {
                    hVarE = (o3.h) obj2;
                    if (!hVarE.i()) {
                        break;
                    }
                    obj2 = atomicReferenceFieldUpdater.get(hVarE);
                }
            }
            o3.h.f3940d.lazySet(n0Var, hVarE);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = o3.h.f3939c;
            atomicReferenceFieldUpdater2.lazySet(n0Var, u0Var);
            q0Var.f3428c = u0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(hVarE, u0Var, q0Var)) {
                    if (q0Var.a(hVarE) != null) {
                        c4 = 2;
                        break;
                    }
                    c4 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(hVarE) != u0Var) {
                    c4 = 0;
                    break;
                }
            }
            if (c4 == 1) {
                return true;
            }
        } while (c4 != 2);
        return false;
    }

    public void k(Object obj) {
    }

    public void l(Object obj) {
        k(obj);
    }

    public final boolean m(Object obj) {
        z1.c cVar;
        Object objN = p.f3414k;
        if (w()) {
            do {
                Object objZ = z();
                if (!(objZ instanceof h0) || ((objZ instanceof p0) && ((p0) objZ).e())) {
                    objN = p.f3414k;
                    break;
                }
                objN = N(objZ, new f(r(obj)));
            } while (objN == p.f3416m);
            if (objN == p.f3415l) {
                return true;
            }
        }
        if (objN == p.f3414k) {
            Throwable thR = null;
            loop1: while (true) {
                Object objZ2 = z();
                if (objZ2 instanceof p0) {
                    synchronized (objZ2) {
                        try {
                            if (p0.f3423f.get((p0) objZ2) == p.f3418o) {
                                cVar = p.f3417n;
                            } else {
                                boolean zD = ((p0) objZ2).d();
                                if (thR == null) {
                                    thR = r(obj);
                                }
                                ((p0) objZ2).b(thR);
                                Throwable thC = zD ^ true ? ((p0) objZ2).c() : null;
                                if (thC != null) {
                                    I(((p0) objZ2).f3424c, thC);
                                }
                                cVar = p.f3414k;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objZ2 instanceof h0) {
                    if (thR == null) {
                        thR = r(obj);
                    }
                    h0 h0Var = (h0) objZ2;
                    if (h0Var.a()) {
                        u0 u0VarX = x(h0Var);
                        if (u0VarX == null) {
                            continue;
                        } else {
                            p0 p0Var = new p0(u0VarX, thR);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3432c;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, h0Var, p0Var)) {
                                    I(u0VarX, thR);
                                    cVar = p.f3414k;
                                } else if (atomicReferenceFieldUpdater.get(this) != h0Var) {
                                }
                            }
                        }
                    } else {
                        Object objN2 = N(objZ2, new f(thR));
                        if (objN2 == p.f3414k) {
                            throw new IllegalStateException(("Cannot happen in " + objZ2).toString());
                        }
                        if (objN2 != p.f3416m) {
                            objN = objN2;
                            break;
                        }
                    }
                } else {
                    cVar = p.f3417n;
                }
                objN = cVar;
                break;
            }
        }
        if (objN == p.f3414k || objN == p.f3415l) {
            return true;
        }
        if (objN == p.f3417n) {
            return false;
        }
        k(objN);
        return true;
    }

    public final boolean n(Throwable th) {
        if (E()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        c cVarY = y();
        if (cVarY == null || cVarY == v0.f3439c) {
            return z3;
        }
        return cVarY.d(th) || z3;
    }

    public String o() {
        return "Job was cancelled";
    }

    public boolean p(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m(th) && v();
    }

    public final void q(h0 h0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        c cVarY = y();
        if (cVarY != null) {
            cVarY.b();
            f3433d.set(this, v0.f3439c);
        }
        s2.f fVar = null;
        f fVar2 = obj instanceof f ? (f) obj : null;
        Throwable th = fVar2 != null ? fVar2.f3377a : null;
        if (h0Var instanceof n0) {
            try {
                ((n0) h0Var).k(th);
                return;
            } catch (Throwable th2) {
                B(new s2.f("Exception in completion handler " + h0Var + " for " + this, th2));
                return;
            }
        }
        u0 list = h0Var.getList();
        if (list != null) {
            Object objG = list.g();
            g2.j.o(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (o3.h hVarH = (o3.h) objG; !g2.j.d(hVarH, list); hVarH = hVarH.h()) {
                if (hVarH instanceof n0) {
                    n0 n0Var = (n0) hVarH;
                    try {
                        n0Var.k(th);
                    } catch (Throwable th3) {
                        if (fVar != null) {
                            e2.a.d(fVar, th3);
                        } else {
                            fVar = new s2.f("Exception in completion handler " + n0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (fVar != null) {
                B(fVar);
            }
        }
    }

    public final Throwable r(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        r0 r0Var = (r0) ((w0) obj);
        Object objZ = r0Var.z();
        if (objZ instanceof p0) {
            thC = ((p0) objZ).c();
        } else if (objZ instanceof f) {
            thC = ((f) objZ).f3377a;
        } else {
            if (objZ instanceof h0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objZ).toString());
            }
            thC = null;
        }
        CancellationException l0Var = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (l0Var == null) {
            l0Var = new l0("Parent job is ".concat(M(objZ)), thC, r0Var);
        }
        return l0Var;
    }

    public final Object s(p0 p0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thU;
        f fVar = obj instanceof f ? (f) obj : null;
        Throwable th = fVar != null ? fVar.f3377a : null;
        synchronized (p0Var) {
            p0Var.d();
            ArrayList<Throwable> arrayListF = p0Var.f(th);
            thU = u(p0Var, arrayListF);
            if (thU != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thU && th2 != thU && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        e2.a.d(thU, th2);
                    }
                }
            }
        }
        if (thU != null && thU != th) {
            obj = new f(thU);
        }
        if (thU != null && (n(thU) || A(thU))) {
            g2.j.o(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            f.f3376b.compareAndSet((f) obj, 0, 1);
        }
        J(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3432c;
        Object i0Var = obj instanceof h0 ? new i0((h0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, p0Var, i0Var) && atomicReferenceFieldUpdater.get(this) == p0Var) {
        }
        q(p0Var, obj);
        return obj;
    }

    public final CancellationException t() {
        CancellationException cancellationException;
        Object objZ = z();
        if (!(objZ instanceof p0)) {
            if (objZ instanceof h0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objZ instanceof f)) {
                return new l0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((f) objZ).f3377a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new l0(o(), th, this) : cancellationException;
        }
        Throwable thC = ((p0) objZ).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = o();
        }
        return new l0(strConcat, thC, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(G() + '{' + M(z()) + '}');
        sb.append('@');
        sb.append(p.h(this));
        return sb.toString();
    }

    public final Throwable u(p0 p0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (p0Var.d()) {
                return new l0(o(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof b1) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof b1)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return false;
    }

    public final u0 x(h0 h0Var) {
        u0 list = h0Var.getList();
        if (list != null) {
            return list;
        }
        if (h0Var instanceof y) {
            return new u0();
        }
        if (h0Var instanceof n0) {
            L((n0) h0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + h0Var).toString());
    }

    public final c y() {
        return (c) f3433d.get(this);
    }

    public final Object z() {
        while (true) {
            Object obj = f3432c.get(this);
            if (!(obj instanceof o3.n)) {
                return obj;
            }
            ((o3.n) obj).a(this);
        }
    }

    public void B(s2.f fVar) {
        throw fVar;
    }
}
