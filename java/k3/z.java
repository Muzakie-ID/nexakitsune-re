package k3;

/* JADX INFO: loaded from: classes.dex */
public final class z extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f3444e;

    public z(Runnable runnable, long j4) {
        this.f3358c = j4;
        this.f3359d = -1;
        this.f3444e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3444e.run();
    }

    @Override // k3.a0
    public final String toString() {
        return super.toString() + this.f3444e;
    }
}
