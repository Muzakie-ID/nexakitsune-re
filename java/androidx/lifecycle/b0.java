package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f483j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m.g f485b = new m.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f486c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f492i;

    public b0() {
        Object obj = f483j;
        this.f489f = obj;
        this.f488e = obj;
        this.f490g = -1;
    }

    public static void a(String str) {
        if (l.b.P0().f3447f.P0()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public final void b(a0 a0Var) {
        if (a0Var.f478b) {
            int i4 = a0Var.f479c;
            int i5 = this.f490g;
            if (i4 >= i5) {
                return;
            }
            a0Var.f479c = i5;
            d.a aVar = a0Var.f477a;
            Object obj = this.f488e;
            aVar.getClass();
            if (((u) obj) != null) {
                z0.l lVar = (z0.l) aVar.f1209a;
                if (lVar.f5158a0) {
                    View viewG = lVar.G();
                    if (viewG.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (lVar.f5162e0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "DialogFragment " + aVar + " setting the content view on " + lVar.f5162e0);
                        }
                        lVar.f5162e0.setContentView(viewG);
                    }
                }
            }
        }
    }

    public final void c(a0 a0Var) {
        if (this.f491h) {
            this.f492i = true;
            return;
        }
        this.f491h = true;
        do {
            this.f492i = false;
            if (a0Var != null) {
                b(a0Var);
                a0Var = null;
            } else {
                m.g gVar = this.f485b;
                gVar.getClass();
                m.d dVar = new m.d(gVar);
                gVar.f3504e.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((a0) ((Map.Entry) dVar.next()).getValue());
                    if (this.f492i) {
                        break;
                    }
                }
            }
        } while (this.f492i);
        this.f491h = false;
    }

    public final void d(Object obj) {
        a("setValue");
        this.f490g++;
        this.f488e = obj;
        c(null);
    }
}
