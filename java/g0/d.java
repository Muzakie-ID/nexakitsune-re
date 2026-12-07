package g0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1994c;

    public final void a() {
        synchronized (this) {
            try {
                if (this.f1992a) {
                    return;
                }
                this.f1992a = true;
                this.f1994c = true;
                c cVar = this.f1993b;
                if (cVar != null) {
                    try {
                        cVar.c();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f1994c = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.f1994c = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(c cVar) {
        synchronized (this) {
            while (this.f1994c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f1993b == cVar) {
                return;
            }
            this.f1993b = cVar;
            if (this.f1992a) {
                cVar.c();
            }
        }
    }
}
