package k3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements Runnable, Comparable, w {
    private volatile Object _heap;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3359d;

    public final o3.t a() {
        Object obj = this._heap;
        if (obj instanceof o3.t) {
            return (o3.t) obj;
        }
        return null;
    }

    @Override // k3.w
    public final void b() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                z1.c cVar = p.f3412i;
                if (obj == cVar) {
                    return;
                }
                b0 b0Var = obj instanceof b0 ? (b0) obj : null;
                if (b0Var != null) {
                    b0Var.c(this);
                }
                this._heap = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j4, b0 b0Var, c0 c0Var) {
        synchronized (this) {
            if (this._heap == p.f3412i) {
                return 2;
            }
            synchronized (b0Var) {
                try {
                    a0[] a0VarArr = b0Var.f3960a;
                    a0 a0Var = a0VarArr != null ? a0VarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c0.f3364h;
                    c0Var.getClass();
                    if (c0.f3366j.get(c0Var) != 0) {
                        return 1;
                    }
                    if (a0Var == null) {
                        b0Var.f3362c = j4;
                    } else {
                        long j5 = a0Var.f3358c;
                        if (j5 - j4 < 0) {
                            j4 = j5;
                        }
                        if (j4 - b0Var.f3362c > 0) {
                            b0Var.f3362c = j4;
                        }
                    }
                    long j6 = this.f3358c;
                    long j7 = b0Var.f3362c;
                    if (j6 - j7 < 0) {
                        this.f3358c = j7;
                    }
                    b0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = this.f3358c - ((a0) obj).f3358c;
        if (j4 > 0) {
            return 1;
        }
        return j4 < 0 ? -1 : 0;
    }

    public final void e(b0 b0Var) {
        if (this._heap == p.f3412i) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = b0Var;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f3358c + ']';
    }
}
