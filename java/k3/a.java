package k3;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends r0 implements v2.e, n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v2.j f3357e;

    public a(v2.j jVar, boolean z3) {
        super(z3);
        C((k0) jVar.h(l.f3397d));
        this.f3357e = jVar.g(this);
    }

    @Override // k3.r0
    public final void B(s2.f fVar) throws IllegalAccessException, InvocationTargetException {
        e2.a.C(this.f3357e, fVar);
    }

    @Override // k3.r0
    public String G() {
        return super.G();
    }

    @Override // k3.r0
    public final void J(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            Throwable th = fVar.f3377a;
            fVar.getClass();
            f.f3376b.get(fVar);
        }
    }

    @Override // k3.r0, k3.k0
    public final boolean a() {
        return super.a();
    }

    @Override // v2.e
    public final v2.j d() {
        return this.f3357e;
    }

    @Override // k3.n
    public final v2.j e() {
        return this.f3357e;
    }

    @Override // v2.e
    public final void f(Object obj) {
        Throwable thA = s2.c.a(obj);
        if (thA != null) {
            obj = new f(thA);
        }
        Object objF = F(obj);
        if (objF == p.f3415l) {
            return;
        }
        l(objF);
    }

    @Override // k3.r0
    public final String o() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
