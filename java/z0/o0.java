package z0;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a0 f5190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f5191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f5192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5193d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5194e = -1;

    public o0(k.a0 a0Var, p0 p0Var, r rVar) {
        this.f5190a = a0Var;
        this.f5191b = p0Var;
        this.f5192c = rVar;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + rVar);
        }
        Bundle bundle = rVar.f5227b;
        rVar.f5245t.J();
        rVar.f5226a = 3;
        rVar.C = true;
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + rVar);
        }
        View view = rVar.E;
        if (view != null) {
            Bundle bundle2 = rVar.f5227b;
            SparseArray<Parcelable> sparseArray = rVar.f5228c;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                rVar.f5228c = null;
            }
            if (rVar.E != null) {
                rVar.N.f5055c.b(rVar.f5229d);
                rVar.f5229d = null;
            }
            rVar.C = false;
            rVar.B(bundle2);
            if (!rVar.C) {
                throw new f1("Fragment " + rVar + " did not call through to super.onViewStateRestored()");
            }
            if (rVar.E != null) {
                rVar.N.b(androidx.lifecycle.l.ON_CREATE);
            }
        }
        rVar.f5227b = null;
        j0 j0Var = rVar.f5245t;
        j0Var.A = false;
        j0Var.B = false;
        j0Var.H.f5173h = false;
        j0Var.s(4);
        this.f5190a.b(false);
    }

    public final void b() {
        View view;
        View view2;
        p0 p0Var = this.f5191b;
        p0Var.getClass();
        r rVar = this.f5192c;
        ViewGroup viewGroup = rVar.D;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList arrayList = p0Var.f5200a;
            int iIndexOf = arrayList.indexOf(rVar);
            for (int i4 = iIndexOf - 1; i4 >= 0; i4--) {
                r rVar2 = (r) arrayList.get(i4);
                if (rVar2.D == viewGroup && (view2 = rVar2.E) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                r rVar3 = (r) arrayList.get(iIndexOf);
                if (rVar3.D == viewGroup && (view = rVar3.E) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        rVar.D.addView(rVar.E, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + rVar);
        }
        r rVar2 = rVar.f5232g;
        o0 o0Var = null;
        p0 p0Var = this.f5191b;
        if (rVar2 != null) {
            o0 o0Var2 = (o0) p0Var.f5201b.get(rVar2.f5230e);
            if (o0Var2 == null) {
                throw new IllegalStateException("Fragment " + rVar + " declared target fragment " + rVar.f5232g + " that does not belong to this FragmentManager!");
            }
            rVar.f5233h = rVar.f5232g.f5230e;
            rVar.f5232g = null;
            o0Var = o0Var2;
        } else {
            String str = rVar.f5233h;
            if (str != null && (o0Var = (o0) p0Var.f5201b.get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(rVar);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(androidx.lifecycle.x.h(sb, rVar.f5233h, " that does not belong to this FragmentManager!"));
            }
        }
        if (o0Var != null) {
            o0Var.k();
        }
        j0 j0Var = rVar.f5243r;
        rVar.f5244s = j0Var.f5137p;
        rVar.f5246u = j0Var.f5139r;
        k.a0 a0Var = this.f5190a;
        a0Var.i(false);
        ArrayList arrayList = rVar.R;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).a();
        }
        arrayList.clear();
        rVar.f5245t.b(rVar.f5244s, rVar.b(), rVar);
        rVar.f5226a = 0;
        rVar.C = false;
        rVar.r(rVar.f5244s.f5263g);
        if (!rVar.C) {
            throw new f1("Fragment " + rVar + " did not call through to super.onAttach()");
        }
        Iterator it2 = rVar.f5243r.f5135n.iterator();
        while (it2.hasNext()) {
            ((m0) it2.next()).b();
        }
        j0 j0Var2 = rVar.f5245t;
        j0Var2.A = false;
        j0Var2.B = false;
        j0Var2.H.f5173h = false;
        j0Var2.s(0);
        a0Var.d(false);
    }

    public final int d() {
        d1 d1Var;
        r rVar = this.f5192c;
        if (rVar.f5243r == null) {
            return rVar.f5226a;
        }
        int iMin = this.f5194e;
        int iOrdinal = rVar.L.ordinal();
        int i4 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (rVar.f5238m) {
            if (rVar.f5239n) {
                iMin = Math.max(this.f5194e, 2);
                View view = rVar.E;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f5194e < 4 ? Math.min(iMin, rVar.f5226a) : Math.min(iMin, 1);
            }
        }
        if (!rVar.f5236k) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = rVar.D;
        if (viewGroup != null) {
            e1 e1VarF = e1.f(viewGroup, rVar.k().C());
            e1VarF.getClass();
            d1 d1VarD = e1VarF.d(rVar);
            i4 = d1VarD != null ? d1VarD.f5091b : 0;
            Iterator it = e1VarF.f5105c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    d1Var = null;
                    break;
                }
                d1Var = (d1) it.next();
                if (d1Var.f5092c.equals(rVar) && !d1Var.f5095f) {
                    break;
                }
            }
            if (d1Var != null && (i4 == 0 || i4 == 1)) {
                i4 = d1Var.f5091b;
            }
        }
        if (i4 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i4 == 3) {
            iMin = Math.max(iMin, 3);
        } else if (rVar.f5237l) {
            iMin = rVar.f5242q > 0 ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (rVar.F && rVar.f5226a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + rVar);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + rVar);
        }
        if (rVar.K) {
            Bundle bundle = rVar.f5227b;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                rVar.f5245t.O(parcelable);
                j0 j0Var = rVar.f5245t;
                j0Var.A = false;
                j0Var.B = false;
                j0Var.H.f5173h = false;
                j0Var.s(1);
            }
            rVar.f5226a = 1;
            return;
        }
        k.a0 a0Var = this.f5190a;
        a0Var.j(false);
        Bundle bundle2 = rVar.f5227b;
        rVar.f5245t.J();
        rVar.f5226a = 1;
        rVar.C = false;
        rVar.M.a(new n(rVar));
        rVar.P.b(bundle2);
        rVar.s(bundle2);
        rVar.K = true;
        if (rVar.C) {
            rVar.M.e(androidx.lifecycle.l.ON_CREATE);
            a0Var.e(false);
        } else {
            throw new f1("Fragment " + rVar + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        r rVar = this.f5192c;
        if (rVar.f5238m) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + rVar);
        }
        LayoutInflater layoutInflaterW = rVar.w(rVar.f5227b);
        ViewGroup viewGroup = rVar.D;
        if (viewGroup == null) {
            int i4 = rVar.f5248w;
            if (i4 == 0) {
                viewGroup = null;
            } else {
                if (i4 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + rVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) rVar.f5243r.f5138q.j0(i4);
                if (viewGroup == null && !rVar.f5240o) {
                    try {
                        resourceName = rVar.m().getResourceName(rVar.f5248w);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(rVar.f5248w) + " (" + resourceName + ") for fragment " + rVar);
                }
            }
        }
        rVar.D = viewGroup;
        rVar.C(layoutInflaterW, viewGroup, rVar.f5227b);
        View view = rVar.E;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            rVar.E.setTag(R.id.fragment_container_view_tag, rVar);
            if (viewGroup != null) {
                b();
            }
            if (rVar.f5250y) {
                rVar.E.setVisibility(8);
            }
            View view2 = rVar.E;
            WeakHashMap weakHashMap = k0.w0.f3122a;
            if (k0.i0.b(view2)) {
                k0.j0.c(rVar.E);
            } else {
                View view3 = rVar.E;
                view3.addOnAttachStateChangeListener(new a0(this, view3));
            }
            rVar.A(rVar.E);
            rVar.f5245t.s(2);
            this.f5190a.p(false);
            int visibility = rVar.E.getVisibility();
            rVar.e().f5216n = rVar.E.getAlpha();
            if (rVar.D != null && visibility == 0) {
                View viewFindFocus = rVar.E.findFocus();
                if (viewFindFocus != null) {
                    rVar.e().f5217o = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + rVar);
                    }
                }
                rVar.E.setAlpha(0.0f);
            }
        }
        rVar.f5226a = 2;
    }

    public final void g() {
        boolean z3;
        r rVarB;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + rVar);
        }
        boolean z4 = rVar.f5237l && rVar.f5242q <= 0;
        p0 p0Var = this.f5191b;
        if (!z4) {
            l0 l0Var = p0Var.f5202c;
            if (l0Var.f5168c.containsKey(rVar.f5230e) && l0Var.f5171f && !l0Var.f5172g) {
                String str = rVar.f5233h;
                if (str != null && (rVarB = p0Var.b(str)) != null && rVarB.A) {
                    rVar.f5232g = rVarB;
                }
                rVar.f5226a = 0;
                return;
            }
        }
        u uVar = rVar.f5244s;
        if (uVar instanceof androidx.lifecycle.u0) {
            z3 = p0Var.f5202c.f5172g;
        } else {
            Context context = uVar.f5263g;
            z3 = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if (z4 || z3) {
            l0 l0Var2 = p0Var.f5202c;
            l0Var2.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + rVar);
            }
            HashMap map = l0Var2.f5169d;
            l0 l0Var3 = (l0) map.get(rVar.f5230e);
            if (l0Var3 != null) {
                l0Var3.a();
                map.remove(rVar.f5230e);
            }
            HashMap map2 = l0Var2.f5170e;
            androidx.lifecycle.t0 t0Var = (androidx.lifecycle.t0) map2.get(rVar.f5230e);
            if (t0Var != null) {
                t0Var.a();
                map2.remove(rVar.f5230e);
            }
        }
        rVar.f5245t.k();
        rVar.M.e(androidx.lifecycle.l.ON_DESTROY);
        rVar.f5226a = 0;
        rVar.K = false;
        rVar.C = true;
        this.f5190a.f(false);
        for (o0 o0Var : p0Var.d()) {
            if (o0Var != null) {
                String str2 = rVar.f5230e;
                r rVar2 = o0Var.f5192c;
                if (str2.equals(rVar2.f5233h)) {
                    rVar2.f5232g = rVar;
                    rVar2.f5233h = null;
                }
            }
        }
        String str3 = rVar.f5233h;
        if (str3 != null) {
            rVar.f5232g = p0Var.b(str3);
        }
        p0Var.h(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + rVar);
        }
        ViewGroup viewGroup = rVar.D;
        if (viewGroup != null && (view = rVar.E) != null) {
            viewGroup.removeView(view);
        }
        rVar.D();
        this.f5190a.q(false);
        rVar.D = null;
        rVar.E = null;
        rVar.N = null;
        rVar.O.d(null);
        rVar.f5239n = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + rVar);
        }
        rVar.f5226a = -1;
        rVar.C = false;
        rVar.v();
        if (!rVar.C) {
            throw new f1("Fragment " + rVar + " did not call through to super.onDetach()");
        }
        j0 j0Var = rVar.f5245t;
        if (!j0Var.C) {
            j0Var.k();
            rVar.f5245t = new j0();
        }
        this.f5190a.g(false);
        rVar.f5226a = -1;
        rVar.f5244s = null;
        rVar.f5246u = null;
        rVar.f5243r = null;
        if (!rVar.f5237l || rVar.f5242q > 0) {
            l0 l0Var = this.f5191b.f5202c;
            if (l0Var.f5168c.containsKey(rVar.f5230e) && l0Var.f5171f && !l0Var.f5172g) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + rVar);
        }
        rVar.M = new androidx.lifecycle.w(rVar);
        rVar.P = new g1.f(rVar);
        rVar.f5230e = UUID.randomUUID().toString();
        rVar.f5236k = false;
        rVar.f5237l = false;
        rVar.f5238m = false;
        rVar.f5239n = false;
        rVar.f5240o = false;
        rVar.f5242q = 0;
        rVar.f5243r = null;
        rVar.f5245t = new j0();
        rVar.f5244s = null;
        rVar.f5247v = 0;
        rVar.f5248w = 0;
        rVar.f5249x = null;
        rVar.f5250y = false;
        rVar.f5251z = false;
    }

    public final void j() {
        r rVar = this.f5192c;
        if (rVar.f5238m && rVar.f5239n && !rVar.f5241p) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + rVar);
            }
            rVar.C(rVar.w(rVar.f5227b), null, rVar.f5227b);
            View view = rVar.E;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                rVar.E.setTag(R.id.fragment_container_view_tag, rVar);
                if (rVar.f5250y) {
                    rVar.E.setVisibility(8);
                }
                rVar.A(rVar.E);
                rVar.f5245t.s(2);
                this.f5190a.p(false);
                rVar.f5226a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z3 = this.f5193d;
        r rVar = this.f5192c;
        if (z3) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + rVar);
                return;
            }
            return;
        }
        try {
            this.f5193d = true;
            while (true) {
                int iD = d();
                int i4 = rVar.f5226a;
                if (iD == i4) {
                    if (rVar.I) {
                        if (rVar.E != null && (viewGroup = rVar.D) != null) {
                            e1 e1VarF = e1.f(viewGroup, rVar.k().C());
                            if (rVar.f5250y) {
                                e1VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + rVar);
                                }
                                e1VarF.a(3, 1, this);
                            } else {
                                e1VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + rVar);
                                }
                                e1VarF.a(2, 1, this);
                            }
                        }
                        j0 j0Var = rVar.f5243r;
                        if (j0Var != null && rVar.f5236k && j0.E(rVar)) {
                            j0Var.f5147z = true;
                        }
                        rVar.I = false;
                    }
                    return;
                }
                if (iD <= i4) {
                    switch (i4 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            rVar.f5226a = 1;
                            break;
                        case 2:
                            rVar.f5239n = false;
                            rVar.f5226a = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + rVar);
                            }
                            if (rVar.E != null && rVar.f5228c == null) {
                                o();
                            }
                            if (rVar.E != null && (viewGroup3 = rVar.D) != null) {
                                e1 e1VarF2 = e1.f(viewGroup3, rVar.k().C());
                                e1VarF2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + rVar);
                                }
                                e1VarF2.a(1, 3, this);
                            }
                            rVar.f5226a = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                            rVar.f5226a = 5;
                            break;
                        case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                            l();
                            break;
                    }
                } else {
                    switch (i4 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (rVar.E != null && (viewGroup2 = rVar.D) != null) {
                                e1 e1VarF3 = e1.f(viewGroup2, rVar.k().C());
                                int iB = androidx.lifecycle.x.b(rVar.E.getVisibility());
                                e1VarF3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + rVar);
                                }
                                e1VarF3.a(iB, 2, this);
                            }
                            rVar.f5226a = 4;
                            break;
                        case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                            p();
                            break;
                        case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                            rVar.f5226a = 6;
                            break;
                        case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.f5193d = false;
        }
    }

    public final void l() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + rVar);
        }
        rVar.f5245t.s(5);
        if (rVar.E != null) {
            rVar.N.b(androidx.lifecycle.l.ON_PAUSE);
        }
        rVar.M.e(androidx.lifecycle.l.ON_PAUSE);
        rVar.f5226a = 6;
        rVar.C = true;
        this.f5190a.h(false);
    }

    public final void m(ClassLoader classLoader) {
        r rVar = this.f5192c;
        Bundle bundle = rVar.f5227b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        rVar.f5228c = rVar.f5227b.getSparseParcelableArray("android:view_state");
        rVar.f5229d = rVar.f5227b.getBundle("android:view_registry_state");
        String string = rVar.f5227b.getString("android:target_state");
        rVar.f5233h = string;
        if (string != null) {
            rVar.f5234i = rVar.f5227b.getInt("android:target_req_state", 0);
        }
        boolean z3 = rVar.f5227b.getBoolean("android:user_visible_hint", true);
        rVar.G = z3;
        if (z3) {
            return;
        }
        rVar.F = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + rVar);
        }
        q qVar = rVar.H;
        View view = qVar == null ? null : qVar.f5217o;
        if (view != null) {
            if (view == rVar.E) {
                zRequestFocus = view.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(rVar);
                    sb.append(" resulting in focused view ");
                    sb.append(rVar.E.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == rVar.E) {
                            zRequestFocus = view.requestFocus();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb2.append(view);
                                sb2.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb2.append(str);
                                sb2.append(" on Fragment ");
                                sb2.append(rVar);
                                sb2.append(" resulting in focused view ");
                                sb2.append(rVar.E.findFocus());
                                Log.v("FragmentManager", sb2.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        rVar.e().f5217o = null;
        rVar.f5245t.J();
        rVar.f5245t.x(true);
        rVar.f5226a = 7;
        rVar.C = true;
        androidx.lifecycle.w wVar = rVar.M;
        androidx.lifecycle.l lVar = androidx.lifecycle.l.ON_RESUME;
        wVar.e(lVar);
        if (rVar.E != null) {
            rVar.N.f5054b.e(lVar);
        }
        j0 j0Var = rVar.f5245t;
        j0Var.A = false;
        j0Var.B = false;
        j0Var.H.f5173h = false;
        j0Var.s(7);
        this.f5190a.k(false);
        rVar.f5227b = null;
        rVar.f5228c = null;
        rVar.f5229d = null;
    }

    public final void o() {
        r rVar = this.f5192c;
        if (rVar.E == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        rVar.E.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            rVar.f5228c = sparseArray;
        }
        Bundle bundle = new Bundle();
        rVar.N.f5055c.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        rVar.f5229d = bundle;
    }

    public final void p() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + rVar);
        }
        rVar.f5245t.J();
        rVar.f5245t.x(true);
        rVar.f5226a = 5;
        rVar.C = false;
        rVar.y();
        if (!rVar.C) {
            throw new f1("Fragment " + rVar + " did not call through to super.onStart()");
        }
        androidx.lifecycle.w wVar = rVar.M;
        androidx.lifecycle.l lVar = androidx.lifecycle.l.ON_START;
        wVar.e(lVar);
        if (rVar.E != null) {
            rVar.N.f5054b.e(lVar);
        }
        j0 j0Var = rVar.f5245t;
        j0Var.A = false;
        j0Var.B = false;
        j0Var.H.f5173h = false;
        j0Var.s(5);
        this.f5190a.n(false);
    }

    public final void q() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        r rVar = this.f5192c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + rVar);
        }
        j0 j0Var = rVar.f5245t;
        j0Var.B = true;
        j0Var.H.f5173h = true;
        j0Var.s(4);
        if (rVar.E != null) {
            rVar.N.b(androidx.lifecycle.l.ON_STOP);
        }
        rVar.M.e(androidx.lifecycle.l.ON_STOP);
        rVar.f5226a = 4;
        rVar.C = false;
        rVar.z();
        if (rVar.C) {
            this.f5190a.o(false);
            return;
        }
        throw new f1("Fragment " + rVar + " did not call through to super.onStop()");
    }

    public o0(k.a0 a0Var, p0 p0Var, ClassLoader classLoader, e0 e0Var, n0 n0Var) {
        this.f5190a = a0Var;
        this.f5191b = p0Var;
        r rVarA = e0Var.a(n0Var.f5176c);
        this.f5192c = rVarA;
        Bundle bundle = n0Var.f5185l;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        rVarA.I(bundle);
        rVarA.f5230e = n0Var.f5177d;
        rVarA.f5238m = n0Var.f5178e;
        rVarA.f5240o = true;
        rVarA.f5247v = n0Var.f5179f;
        rVarA.f5248w = n0Var.f5180g;
        rVarA.f5249x = n0Var.f5181h;
        rVarA.A = n0Var.f5182i;
        rVarA.f5237l = n0Var.f5183j;
        rVarA.f5251z = n0Var.f5184k;
        rVarA.f5250y = n0Var.f5186m;
        rVarA.L = androidx.lifecycle.m.values()[n0Var.f5187n];
        Bundle bundle2 = n0Var.f5188o;
        if (bundle2 != null) {
            rVarA.f5227b = bundle2;
        } else {
            rVarA.f5227b = new Bundle();
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + rVarA);
        }
    }

    public o0(k.a0 a0Var, p0 p0Var, r rVar, n0 n0Var) {
        this.f5190a = a0Var;
        this.f5191b = p0Var;
        this.f5192c = rVar;
        rVar.f5228c = null;
        rVar.f5229d = null;
        rVar.f5242q = 0;
        rVar.f5239n = false;
        rVar.f5236k = false;
        r rVar2 = rVar.f5232g;
        rVar.f5233h = rVar2 != null ? rVar2.f5230e : null;
        rVar.f5232g = null;
        Bundle bundle = n0Var.f5188o;
        if (bundle != null) {
            rVar.f5227b = bundle;
        } else {
            rVar.f5227b = new Bundle();
        }
    }
}
