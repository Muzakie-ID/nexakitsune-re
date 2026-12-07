package p3;

import k3.p;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f4187e;

    public i(Runnable runnable, long j4, g2.e eVar) {
        super(j4, eVar);
        this.f4187e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f4187e.run();
        } finally {
            this.f4186d.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f4187e;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(p.h(runnable));
        sb.append(", ");
        sb.append(this.f4185c);
        sb.append(", ");
        sb.append(this.f4186d);
        sb.append(']');
        return sb.toString();
    }
}
