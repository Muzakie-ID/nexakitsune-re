package j0;

import r.e;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2494d;

    public c() {
        super(12, 1);
        this.f2494d = new Object();
    }

    @Override // r.e
    public final Object a() {
        Object objA;
        synchronized (this.f2494d) {
            objA = super.a();
        }
        return objA;
    }

    @Override // r.e
    public final boolean b(Object obj) {
        boolean zB;
        synchronized (this.f2494d) {
            zB = super.b(obj);
        }
        return zB;
    }
}
