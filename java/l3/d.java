package l3;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.x;
import java.util.concurrent.CancellationException;
import k3.s;
import k3.t0;
import k3.v;
import k3.v0;
import k3.w;
import o3.m;
import v2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends t0 implements s {
    private volatile d _immediate;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f3487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f3490h;

    public d(Handler handler, String str, boolean z3) {
        this.f3487e = handler;
        this.f3488f = str;
        this.f3489g = z3;
        this._immediate = z3 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f3490h = dVar;
    }

    @Override // k3.s
    public final w c(long j4, final Runnable runnable, j jVar) {
        if (j4 > 4611686018427387903L) {
            j4 = 4611686018427387903L;
        }
        if (this.f3487e.postDelayed(runnable, j4)) {
            return new w() { // from class: l3.c
                @Override // k3.w
                public final void b() {
                    this.f3485c.f3487e.removeCallbacks(runnable);
                }
            };
        }
        f(jVar, runnable);
        return v0.f3439c;
    }

    @Override // k3.k
    public final void d(j jVar, Runnable runnable) {
        if (this.f3487e.post(runnable)) {
            return;
        }
        f(jVar, runnable);
    }

    @Override // k3.k
    public final boolean e() {
        return (this.f3489g && g2.j.d(Looper.myLooper(), this.f3487e.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f3487e == this.f3487e;
    }

    public final void f(j jVar, Runnable runnable) {
        e2.a.i(jVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        v.f3438b.d(jVar, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3487e);
    }

    @Override // k3.k
    public final String toString() {
        d dVar;
        String str;
        p3.d dVar2 = v.f3437a;
        t0 t0Var = m.f3951a;
        if (this == t0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = ((d) t0Var).f3490h;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f3488f;
        if (string == null) {
            string = this.f3487e.toString();
        }
        return this.f3489g ? x.g(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
