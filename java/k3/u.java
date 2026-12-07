package k3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends p3.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3436e;

    public final void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            e2.a.d(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        g2.j.n(th);
        e2.a.C(((o3.e) this).f3930g.d(), new o("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        Object objS = s2.g.f4412a;
        g2.e eVar = this.f4186d;
        try {
            o3.e eVar2 = (o3.e) this;
            v2.e eVar3 = eVar2.f3930g;
            Object obj = eVar2.f3932i;
            v2.j jVarD = eVar3.d();
            Object objC = o3.a.c(jVarD, obj);
            f1 f1VarN0 = objC != o3.a.f3924e ? g2.j.N0(eVar3, jVarD, objC) : null;
            try {
                v2.j jVarD2 = eVar3.d();
                o3.e eVar4 = (o3.e) this;
                Object obj2 = eVar4.f3931h;
                eVar4.f3931h = o3.a.f3921b;
                f fVar = obj2 instanceof f ? (f) obj2 : null;
                Throwable th = fVar != null ? fVar.f3377a : null;
                k0 k0Var = (th == null && ((i4 = this.f3436e) == 1 || i4 == 2)) ? (k0) jVarD2.h(l.f3397d) : null;
                if (k0Var != null && !k0Var.a()) {
                    CancellationException cancellationExceptionT = ((r0) k0Var).t();
                    if (obj2 instanceof g) {
                        ((g) obj2).f3381b.c(cancellationExceptionT);
                    }
                    eVar3.f(e2.a.s(cancellationExceptionT));
                } else if (th != null) {
                    eVar3.f(e2.a.s(th));
                } else {
                    eVar3.f(obj2);
                }
                if (f1VarN0 == null || f1VarN0.O()) {
                    o3.a.a(jVarD, objC);
                }
                try {
                    eVar.getClass();
                } catch (Throwable th2) {
                    objS = e2.a.s(th2);
                }
                a(null, s2.c.a(objS));
            } catch (Throwable th3) {
                if (f1VarN0 == null || f1VarN0.O()) {
                    o3.a.a(jVarD, objC);
                }
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                eVar.getClass();
            } catch (Throwable th5) {
                objS = e2.a.s(th5);
            }
            a(th4, s2.c.a(objS));
        }
    }
}
