package z0;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f5103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5104b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5105c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5106d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5107e = false;

    public e1(ViewGroup viewGroup) {
        this.f5103a = viewGroup;
    }

    public static e1 f(ViewGroup viewGroup, c0 c0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof e1) {
            return (e1) tag;
        }
        c0Var.getClass();
        h hVar = new h(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, hVar);
        return hVar;
    }

    public final void a(int i4, int i5, o0 o0Var) {
        synchronized (this.f5104b) {
            try {
                g0.d dVar = new g0.d();
                d1 d1VarD = d(o0Var.f5192c);
                if (d1VarD != null) {
                    d1VarD.c(i4, i5);
                    return;
                }
                d1 d1Var = new d1(i4, i5, o0Var, dVar);
                this.f5104b.add(d1Var);
                d1Var.f5093d.add(new c1(this, d1Var, 0));
                d1Var.f5093d.add(new c1(this, d1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(ArrayList arrayList, boolean z3);

    public final void c() {
        if (this.f5107e) {
            return;
        }
        ViewGroup viewGroup = this.f5103a;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        if (!k0.i0.b(viewGroup)) {
            e();
            this.f5106d = false;
            return;
        }
        synchronized (this.f5104b) {
            try {
                if (!this.f5104b.isEmpty()) {
                    ArrayList<d1> arrayList = new ArrayList(this.f5105c);
                    this.f5105c.clear();
                    for (d1 d1Var : arrayList) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + d1Var);
                        }
                        d1Var.a();
                        if (!d1Var.f5096g) {
                            this.f5105c.add(d1Var);
                        }
                    }
                    h();
                    ArrayList arrayList2 = new ArrayList(this.f5104b);
                    this.f5104b.clear();
                    this.f5105c.addAll(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((d1) it.next()).d();
                    }
                    b(arrayList2, this.f5106d);
                    this.f5106d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d1 d(r rVar) {
        for (d1 d1Var : this.f5104b) {
            if (d1Var.f5092c.equals(rVar) && !d1Var.f5095f) {
                return d1Var;
            }
        }
        return null;
    }

    public final void e() {
        ViewGroup viewGroup = this.f5103a;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        boolean zB = k0.i0.b(viewGroup);
        synchronized (this.f5104b) {
            try {
                h();
                Iterator it = this.f5104b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).d();
                }
                for (d1 d1Var : new ArrayList(this.f5105c)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        sb.append(zB ? "" : "Container " + this.f5103a + " is not attached to window. ");
                        sb.append("Cancelling running operation ");
                        sb.append(d1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    d1Var.a();
                }
                for (d1 d1Var2 : new ArrayList(this.f5104b)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zB ? "" : "Container " + this.f5103a + " is not attached to window. ");
                        sb2.append("Cancelling pending operation ");
                        sb2.append(d1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    d1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.f5104b) {
            try {
                h();
                this.f5107e = false;
                for (int size = this.f5104b.size() - 1; size >= 0; size--) {
                    d1 d1Var = (d1) this.f5104b.get(size);
                    int iC = androidx.lifecycle.x.c(d1Var.f5092c.E);
                    if (d1Var.f5090a == 2 && iC != 2) {
                        d1Var.f5092c.getClass();
                        this.f5107e = false;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        for (d1 d1Var : this.f5104b) {
            if (d1Var.f5091b == 2) {
                d1Var.c(androidx.lifecycle.x.b(d1Var.f5092c.G().getVisibility()), 1);
            }
        }
    }
}
