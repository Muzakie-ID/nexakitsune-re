package z0;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f5092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f5094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f5097h;

    public d1(int i4, int i5, o0 o0Var, g0.d dVar) {
        r rVar = o0Var.f5192c;
        this.f5093d = new ArrayList();
        this.f5094e = new HashSet();
        this.f5095f = false;
        this.f5096g = false;
        this.f5090a = i4;
        this.f5091b = i5;
        this.f5092c = rVar;
        dVar.b(new d.a(this));
        this.f5097h = o0Var;
    }

    public final void a() {
        if (this.f5095f) {
            return;
        }
        this.f5095f = true;
        HashSet hashSet = this.f5094e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        Iterator it = new ArrayList(hashSet).iterator();
        while (it.hasNext()) {
            ((g0.d) it.next()).a();
        }
    }

    public final void b() {
        if (!this.f5096g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f5096g = true;
            Iterator it = this.f5093d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f5097h.k();
    }

    public final void c(int i4, int i5) {
        if (i5 == 0) {
            throw null;
        }
        int i6 = i5 - 1;
        r rVar = this.f5092c;
        if (i6 == 0) {
            if (this.f5090a != 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = " + androidx.lifecycle.x.u(this.f5090a) + " -> " + androidx.lifecycle.x.u(i4) + ". ");
                }
                this.f5090a = i4;
                return;
            }
            return;
        }
        if (i6 == 1) {
            if (this.f5090a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + androidx.lifecycle.x.t(this.f5091b) + " to ADDING.");
                }
                this.f5090a = 2;
                this.f5091b = 2;
                return;
            }
            return;
        }
        if (i6 != 2) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + rVar + " mFinalState = " + androidx.lifecycle.x.u(this.f5090a) + " -> REMOVED. mLifecycleImpact  = " + androidx.lifecycle.x.t(this.f5091b) + " to REMOVING.");
        }
        this.f5090a = 1;
        this.f5091b = 3;
    }

    public final void d() {
        if (this.f5091b == 2) {
            o0 o0Var = this.f5097h;
            r rVar = o0Var.f5192c;
            View viewFindFocus = rVar.E.findFocus();
            if (viewFindFocus != null) {
                rVar.e().f5217o = viewFindFocus;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + rVar);
                }
            }
            View viewG = this.f5092c.G();
            if (viewG.getParent() == null) {
                o0Var.b();
                viewG.setAlpha(0.0f);
            }
            if (viewG.getAlpha() == 0.0f && viewG.getVisibility() == 0) {
                viewG.setVisibility(4);
            }
            q qVar = rVar.H;
            viewG.setAlpha(qVar == null ? 1.0f : qVar.f5216n);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + androidx.lifecycle.x.u(this.f5090a) + "} {mLifecycleImpact = " + androidx.lifecycle.x.t(this.f5091b) + "} {mFragment = " + this.f5092c + "}";
    }
}
