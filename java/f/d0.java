package f;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.HashSet;
import z0.d1;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1378b;

    public d0(d1 d1Var, g0.d dVar) {
        this.f1377a = d1Var;
        this.f1378b = dVar;
    }

    public final void a() {
        Object obj = this.f1377a;
        if (((BroadcastReceiver) obj) != null) {
            try {
                ((g0) this.f1378b).f1425k.unregisterReceiver((BroadcastReceiver) obj);
            } catch (IllegalArgumentException unused) {
            }
            this.f1377a = null;
        }
    }

    public final void b() {
        d1 d1Var = (d1) this.f1377a;
        g0.d dVar = (g0.d) this.f1378b;
        HashSet hashSet = d1Var.f5094e;
        if (hashSet.remove(dVar) && hashSet.isEmpty()) {
            d1Var.b();
        }
    }

    public abstract IntentFilter c();

    public abstract int d();

    public final boolean e() {
        int iC = androidx.lifecycle.x.c(((d1) this.f1377a).f5092c.E);
        int i4 = ((d1) this.f1377a).f5090a;
        return iC == i4 || !(iC == 2 || i4 == 2);
    }

    public abstract void f();

    public final void g() {
        a();
        IntentFilter intentFilterC = c();
        if (intentFilterC == null || intentFilterC.countActions() == 0) {
            return;
        }
        if (((BroadcastReceiver) this.f1377a) == null) {
            this.f1377a = new c0(this);
        }
        ((g0) this.f1378b).f1425k.registerReceiver((BroadcastReceiver) this.f1377a, intentFilterC);
    }

    public d0(g0 g0Var) {
        this.f1378b = g0Var;
    }
}
