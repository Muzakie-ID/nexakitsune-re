package k3;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f3375e = 0;

    static {
        new e1();
    }

    @Override // k3.k
    public final void d(v2.j jVar, Runnable runnable) {
        androidx.lifecycle.x.n(jVar.h(h1.f3387d));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // k3.k
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
