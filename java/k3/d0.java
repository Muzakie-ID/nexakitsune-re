package k3;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t2.g f3371g;

    public final void f() {
        long j4 = this.f3369e - 4294967296L;
        this.f3369e = j4;
        if (j4 <= 0 && this.f3370f) {
            m();
        }
    }

    public abstract Thread j();

    public final boolean k() {
        t2.g gVar = this.f3371g;
        if (gVar == null) {
            return false;
        }
        u uVar = (u) (gVar.isEmpty() ? null : gVar.f());
        if (uVar == null) {
            return false;
        }
        uVar.run();
        return true;
    }

    public void l(long j4, a0 a0Var) {
        q.f3425k.r(j4, a0Var);
    }

    public abstract void m();
}
