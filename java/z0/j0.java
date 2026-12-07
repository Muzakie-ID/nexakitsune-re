package z0;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentContainerView;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ArrayList E;
    public ArrayList F;
    public ArrayList G;
    public l0 H;
    public final w I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5123b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f5125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f5126e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a.d0 f5128g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f5132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c0 f5133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k.a0 f5134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f5135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u f5137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g2.j f5138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public r f5139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f5140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e0 f5141t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c0 f5142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c.f f5143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c.f f5144w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c.f f5145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayDeque f5146y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5147z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5122a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f5124c = new p0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f5127f = new b0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f5129h = new d0(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f5130i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f5131j = DesugarCollections.synchronizedMap(new HashMap());

    public j0() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.f5132k = DesugarCollections.synchronizedMap(new HashMap());
        this.f5133l = new c0(this, 2);
        this.f5134m = new k.a0(this);
        this.f5135n = new CopyOnWriteArrayList();
        this.f5136o = -1;
        this.f5141t = new e0(this);
        int i4 = 3;
        this.f5142u = new c0(this, i4);
        this.f5146y = new ArrayDeque();
        this.I = new w(i4, this);
    }

    public static boolean E(r rVar) {
        rVar.getClass();
        boolean zE = false;
        for (r rVar2 : rVar.f5245t.f5124c.e()) {
            if (rVar2 != null) {
                zE = E(rVar2);
            }
            if (zE) {
                return true;
            }
        }
        return false;
    }

    public static boolean F(r rVar) {
        if (rVar == null) {
            return true;
        }
        return rVar.B && (rVar.f5243r == null || F(rVar.f5246u));
    }

    public static boolean G(r rVar) {
        if (rVar == null) {
            return true;
        }
        j0 j0Var = rVar.f5243r;
        return rVar.equals(j0Var.f5140s) && G(j0Var.f5139r);
    }

    public static void V(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + rVar);
        }
        if (rVar.f5250y) {
            rVar.f5250y = false;
            rVar.I = !rVar.I;
        }
    }

    public final ViewGroup A(r rVar) {
        ViewGroup viewGroup = rVar.D;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rVar.f5248w > 0 && this.f5138q.n0()) {
            View viewJ0 = this.f5138q.j0(rVar.f5248w);
            if (viewJ0 instanceof ViewGroup) {
                return (ViewGroup) viewJ0;
            }
        }
        return null;
    }

    public final e0 B() {
        r rVar = this.f5139r;
        return rVar != null ? rVar.f5243r.B() : this.f5141t;
    }

    public final c0 C() {
        r rVar = this.f5139r;
        return rVar != null ? rVar.f5243r.C() : this.f5142u;
    }

    public final void D(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + rVar);
        }
        if (rVar.f5250y) {
            return;
        }
        rVar.f5250y = true;
        rVar.I = true ^ rVar.I;
        U(rVar);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    public final void H(int i4, r rVar) {
        int i5;
        int i6;
        ViewGroup viewGroup;
        HashSet hashSet;
        String str = rVar.f5230e;
        p0 p0Var = this.f5124c;
        o0 o0Var = (o0) p0Var.f5201b.get(str);
        k.a0 a0Var = this.f5134m;
        if (o0Var == null) {
            o0Var = new o0(a0Var, p0Var, rVar);
            o0Var.f5194e = 1;
        }
        o0 o0Var2 = o0Var;
        int iMin = Math.min((rVar.f5238m && rVar.f5239n && rVar.f5226a == 2) ? Math.max(i4, 2) : i4, o0Var2.d());
        int i7 = rVar.f5226a;
        y yVarL = null;
        if (i7 <= iMin) {
            if (i7 < iMin && !this.f5132k.isEmpty() && (hashSet = (HashSet) this.f5132k.get(rVar)) != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((g0.d) it.next()).a();
                }
                hashSet.clear();
                rVar.D();
                a0Var.q(false);
                rVar.D = null;
                rVar.E = null;
                rVar.N = null;
                rVar.O.d(null);
                rVar.f5239n = false;
                this.f5132k.remove(rVar);
            }
            int i8 = rVar.f5226a;
            if (i8 != -1) {
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 4) {
                                if (i8 == 5) {
                                }
                            }
                            if (iMin > 5) {
                                o0Var2.n();
                            }
                        }
                        if (iMin > 4) {
                            o0Var2.p();
                        }
                        if (iMin > 5) {
                            o0Var2.n();
                        }
                    }
                    if (iMin > 2) {
                        o0Var2.a();
                    }
                    if (iMin > 4) {
                        o0Var2.p();
                    }
                    if (iMin > 5) {
                        o0Var2.n();
                    }
                }
                if (iMin > -1) {
                    o0Var2.j();
                }
                if (iMin > 1) {
                    o0Var2.f();
                }
                if (iMin > 2) {
                    o0Var2.a();
                }
                if (iMin > 4) {
                    o0Var2.p();
                }
                if (iMin > 5) {
                    o0Var2.n();
                }
            } else if (iMin > -1) {
                o0Var2.c();
            }
            if (iMin > 0) {
                o0Var2.e();
            }
            if (iMin > -1) {
                o0Var2.j();
            }
            if (iMin > 1) {
                o0Var2.f();
            }
            if (iMin > 2) {
                o0Var2.a();
            }
            if (iMin > 4) {
                o0Var2.p();
            }
            if (iMin > 5) {
                o0Var2.n();
            }
        } else if (i7 > iMin) {
            if (i7 == 0) {
                i5 = iMin;
                if (i5 < 0) {
                    o0Var2.i();
                }
                iMin = i5;
            } else if (i7 == 1) {
                i6 = 1;
                if (iMin >= i6) {
                    i5 = iMin;
                } else if (this.f5132k.get(rVar) != null) {
                    i5 = i6;
                } else {
                    o0Var2.g();
                    i5 = iMin;
                }
                if (i5 < 0) {
                    o0Var2.i();
                }
                iMin = i5;
            } else {
                if (i7 != 2) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            if (i7 == 7) {
                                if (iMin < 7) {
                                    o0Var2.l();
                                }
                            }
                        }
                        if (iMin < 5) {
                            o0Var2.q();
                        }
                    }
                    if (iMin < 4) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + rVar);
                        }
                        if (rVar.E != null && (!this.f5137p.f5266j.isFinishing()) && rVar.f5228c == null) {
                            o0Var2.o();
                        }
                    }
                }
                if (iMin < 2) {
                    View view = rVar.E;
                    if (view != null && (viewGroup = rVar.D) != null) {
                        viewGroup.endViewTransition(view);
                        rVar.E.clearAnimation();
                        if (!rVar.p()) {
                            if (this.f5136o > -1 && !this.C && rVar.E.getVisibility() == 0 && rVar.J >= 0.0f) {
                                Context context = this.f5137p.f5263g;
                                q qVar = rVar.H;
                                yVarL = e2.a.L(context, rVar, false, qVar == null ? false : qVar.f5205c);
                            }
                            rVar.J = 0.0f;
                            ViewGroup viewGroup2 = rVar.D;
                            View view2 = rVar.E;
                            if (yVarL != null) {
                                viewGroup2.startViewTransition(view2);
                                g0.d dVar = new g0.d();
                                dVar.b(new o(rVar));
                                c0 c0Var = this.f5133l;
                                c0Var.d(rVar, dVar);
                                Animation animation = yVarL.f5289a;
                                if (animation != null) {
                                    z zVar = new z(animation, viewGroup2, view2);
                                    rVar.e().f5203a = rVar.E;
                                    zVar.setAnimationListener(new d(viewGroup2, rVar, c0Var, dVar));
                                    rVar.E.startAnimation(zVar);
                                } else {
                                    q qVarE = rVar.e();
                                    Animator animator = yVarL.f5290b;
                                    qVarE.f5204b = animator;
                                    animator.addListener(new x(viewGroup2, view2, rVar, c0Var, dVar));
                                    animator.setTarget(rVar.E);
                                    animator.start();
                                }
                            }
                            viewGroup2.removeView(view2);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + rVar + " from container " + viewGroup2);
                            }
                            if (viewGroup2 != rVar.D) {
                                return;
                            }
                        }
                    }
                    if (this.f5132k.get(rVar) == null) {
                        o0Var2.h();
                    }
                    i6 = 1;
                } else {
                    i6 = 1;
                }
                if (iMin >= i6) {
                    i5 = iMin;
                } else if (this.f5132k.get(rVar) != null) {
                    i5 = i6;
                } else {
                    o0Var2.g();
                    i5 = iMin;
                }
                if (i5 < 0) {
                    o0Var2.i();
                }
                iMin = i5;
            }
        }
        if (rVar.f5226a != iMin) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + rVar + " not updated inline; expected state " + iMin + " found " + rVar.f5226a);
            }
            rVar.f5226a = iMin;
        }
    }

    public final void I(int i4, boolean z3) {
        HashMap map;
        u uVar;
        if (this.f5137p == null && i4 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z3 || i4 != this.f5136o) {
            this.f5136o = i4;
            p0 p0Var = this.f5124c;
            Iterator it = p0Var.f5200a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = p0Var.f5201b;
                if (!zHasNext) {
                    break;
                }
                o0 o0Var = (o0) map.get(((r) it.next()).f5230e);
                if (o0Var != null) {
                    o0Var.k();
                }
            }
            for (o0 o0Var2 : map.values()) {
                if (o0Var2 != null) {
                    o0Var2.k();
                    r rVar = o0Var2.f5192c;
                    if (rVar.f5237l && rVar.f5242q <= 0) {
                        p0Var.h(o0Var2);
                    }
                }
            }
            W();
            if (this.f5147z && (uVar = this.f5137p) != null && this.f5136o == 7) {
                ((f.m) uVar.f5266j).n().b();
                this.f5147z = false;
            }
        }
    }

    public final void J() {
        if (this.f5137p == null) {
            return;
        }
        this.A = false;
        this.B = false;
        this.H.f5173h = false;
        for (r rVar : this.f5124c.f()) {
            if (rVar != null) {
                rVar.f5245t.J();
            }
        }
    }

    public final boolean K() {
        x(false);
        w(true);
        r rVar = this.f5140s;
        if (rVar != null && rVar.g().K()) {
            return true;
        }
        boolean zL = L(this.E, this.F, -1, 0);
        if (zL) {
            this.f5123b = true;
            try {
                N(this.E, this.F);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        Y();
        t();
        this.f5124c.f5201b.values().removeAll(Collections.singleton(null));
        return zL;
    }

    public final boolean L(ArrayList arrayList, ArrayList arrayList2, int i4, int i5) {
        int size;
        a aVar;
        ArrayList arrayList3 = this.f5125d;
        if (arrayList3 == null) {
            return false;
        }
        if (i4 >= 0 || (i5 & 1) != 0) {
            if (i4 >= 0) {
                size = arrayList3.size() - 1;
                while (size >= 0) {
                    a aVar2 = (a) this.f5125d.get(size);
                    if (i4 >= 0 && i4 == aVar2.f5049r) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i5 & 1) != 0) {
                    do {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        aVar = (a) this.f5125d.get(size);
                        if (i4 < 0) {
                            break;
                        }
                    } while (i4 == aVar.f5049r);
                }
            } else {
                size = -1;
            }
            if (size == this.f5125d.size() - 1) {
                return false;
            }
            for (int size2 = this.f5125d.size() - 1; size2 > size; size2--) {
                arrayList.add(this.f5125d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
        } else {
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                return false;
            }
            arrayList.add(this.f5125d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void M(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + rVar + " nesting=" + rVar.f5242q);
        }
        boolean z3 = !(rVar.f5242q > 0);
        if (!rVar.f5251z || z3) {
            p0 p0Var = this.f5124c;
            synchronized (p0Var.f5200a) {
                p0Var.f5200a.remove(rVar);
            }
            rVar.f5236k = false;
            if (E(rVar)) {
                this.f5147z = true;
            }
            rVar.f5237l = true;
            U(rVar);
        }
    }

    public final void N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            if (!((a) arrayList.get(i4)).f5046o) {
                if (i5 != i4) {
                    y(arrayList, arrayList2, i5, i4);
                }
                i5 = i4 + 1;
                if (((Boolean) arrayList2.get(i4)).booleanValue()) {
                    while (i5 < size && ((Boolean) arrayList2.get(i5)).booleanValue() && !((a) arrayList.get(i5)).f5046o) {
                        i5++;
                    }
                }
                y(arrayList, arrayList2, i4, i5);
                i4 = i5 - 1;
            }
            i4++;
        }
        if (i5 != size) {
            y(arrayList, arrayList2, i5, size);
        }
    }

    public final void O(Parcelable parcelable) {
        int i4;
        k.a0 a0Var;
        int i5;
        o0 o0Var;
        if (parcelable == null) {
            return;
        }
        k0 k0Var = (k0) parcelable;
        if (k0Var.f5150c == null) {
            return;
        }
        p0 p0Var = this.f5124c;
        p0Var.f5201b.clear();
        Iterator it = k0Var.f5150c.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i4 = 2;
            a0Var = this.f5134m;
            if (!zHasNext) {
                break;
            }
            n0 n0Var = (n0) it.next();
            if (n0Var != null) {
                r rVar = (r) this.H.f5168c.get(n0Var.f5177d);
                if (rVar != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + rVar);
                    }
                    o0Var = new o0(a0Var, p0Var, rVar, n0Var);
                } else {
                    o0Var = new o0(this.f5134m, this.f5124c, this.f5137p.f5263g.getClassLoader(), B(), n0Var);
                }
                r rVar2 = o0Var.f5192c;
                rVar2.f5243r = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + rVar2.f5230e + "): " + rVar2);
                }
                o0Var.m(this.f5137p.f5263g.getClassLoader());
                p0Var.g(o0Var);
                o0Var.f5194e = this.f5136o;
            }
        }
        l0 l0Var = this.H;
        l0Var.getClass();
        for (r rVar3 : new ArrayList(l0Var.f5168c.values())) {
            if (!(p0Var.f5201b.get(rVar3.f5230e) != null)) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + rVar3 + " that was not found in the set of active Fragments " + k0Var.f5150c);
                }
                this.H.b(rVar3);
                rVar3.f5243r = this;
                o0 o0Var2 = new o0(a0Var, p0Var, rVar3);
                o0Var2.f5194e = 1;
                o0Var2.k();
                rVar3.f5237l = true;
                o0Var2.k();
            }
        }
        ArrayList<String> arrayList = k0Var.f5151d;
        p0Var.f5200a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                r rVarB = p0Var.b(str);
                if (rVarB == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + rVarB);
                }
                p0Var.a(rVarB);
            }
        }
        r rVar4 = null;
        if (k0Var.f5152e != null) {
            this.f5125d = new ArrayList(k0Var.f5152e.length);
            int i6 = 0;
            while (true) {
                b[] bVarArr = k0Var.f5152e;
                if (i6 >= bVarArr.length) {
                    break;
                }
                b bVar = bVarArr[i6];
                bVar.getClass();
                a aVar = new a(this);
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int[] iArr = bVar.f5056c;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    q0 q0Var = new q0();
                    int i9 = i7 + 1;
                    q0Var.f5218a = iArr[i7];
                    if (Log.isLoggable("FragmentManager", i4)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    String str2 = (String) bVar.f5057d.get(i8);
                    if (str2 != null) {
                        q0Var.f5219b = p0Var.b(str2);
                    } else {
                        q0Var.f5219b = rVar4;
                    }
                    q0Var.f5224g = androidx.lifecycle.m.values()[bVar.f5058e[i8]];
                    q0Var.f5225h = androidx.lifecycle.m.values()[bVar.f5059f[i8]];
                    int i10 = iArr[i9];
                    q0Var.f5220c = i10;
                    int i11 = iArr[i7 + 2];
                    q0Var.f5221d = i11;
                    int i12 = i7 + 4;
                    int i13 = iArr[i7 + 3];
                    q0Var.f5222e = i13;
                    i7 += 5;
                    int i14 = iArr[i12];
                    q0Var.f5223f = i14;
                    aVar.f5033b = i10;
                    aVar.f5034c = i11;
                    aVar.f5035d = i13;
                    aVar.f5036e = i14;
                    aVar.b(q0Var);
                    i8++;
                    rVar4 = null;
                    i4 = 2;
                }
                aVar.f5037f = bVar.f5060g;
                aVar.f5039h = bVar.f5061h;
                aVar.f5049r = bVar.f5062i;
                aVar.f5038g = true;
                aVar.f5040i = bVar.f5063j;
                aVar.f5041j = bVar.f5064k;
                aVar.f5042k = bVar.f5065l;
                aVar.f5043l = bVar.f5066m;
                aVar.f5044m = bVar.f5067n;
                aVar.f5045n = bVar.f5068o;
                aVar.f5046o = bVar.f5069p;
                aVar.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i6 + " (index " + aVar.f5049r + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new b1());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f5125d.add(aVar);
                i6++;
                i4 = 2;
                rVar4 = null;
            }
            i5 = 0;
        } else {
            i5 = 0;
            this.f5125d = null;
        }
        this.f5130i.set(k0Var.f5153f);
        String str3 = k0Var.f5154g;
        if (str3 != null) {
            r rVarB2 = p0Var.b(str3);
            this.f5140s = rVarB2;
            p(rVarB2);
        }
        ArrayList arrayList2 = k0Var.f5155h;
        if (arrayList2 != null) {
            while (i5 < arrayList2.size()) {
                Bundle bundle = (Bundle) k0Var.f5156i.get(i5);
                bundle.setClassLoader(this.f5137p.f5263g.getClassLoader());
                this.f5131j.put(arrayList2.get(i5), bundle);
                i5++;
            }
        }
        this.f5146y = new ArrayDeque(k0Var.f5157j);
    }

    public final k0 P() {
        int i4;
        ArrayList arrayList;
        b[] bVarArr;
        int size;
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            e1 e1Var = (e1) it.next();
            if (e1Var.f5107e) {
                e1Var.f5107e = false;
                e1Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((e1) it2.next()).e();
        }
        x(true);
        this.A = true;
        this.H.f5173h = true;
        p0 p0Var = this.f5124c;
        p0Var.getClass();
        HashMap map = p0Var.f5201b;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            o0 o0Var = (o0) it3.next();
            if (o0Var != null) {
                r rVar = o0Var.f5192c;
                n0 n0Var = new n0(rVar);
                if (rVar.f5226a <= -1 || n0Var.f5188o != null) {
                    n0Var.f5188o = rVar.f5227b;
                } else {
                    Bundle bundle = new Bundle();
                    rVar.x(bundle);
                    rVar.P.c(bundle);
                    k0 k0VarP = rVar.f5245t.P();
                    if (k0VarP != null) {
                        bundle.putParcelable("android:support:fragments", k0VarP);
                    }
                    o0Var.f5190a.l(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (rVar.E != null) {
                        o0Var.o();
                    }
                    if (rVar.f5228c != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", rVar.f5228c);
                    }
                    if (rVar.f5229d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", rVar.f5229d);
                    }
                    if (!rVar.G) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", rVar.G);
                    }
                    n0Var.f5188o = bundle2;
                    if (rVar.f5233h != null) {
                        if (bundle2 == null) {
                            n0Var.f5188o = new Bundle();
                        }
                        n0Var.f5188o.putString("android:target_state", rVar.f5233h);
                        int i5 = rVar.f5234i;
                        if (i5 != 0) {
                            n0Var.f5188o.putInt("android:target_req_state", i5);
                        }
                    }
                }
                arrayList2.add(n0Var);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + rVar + ": " + n0Var.f5188o);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (!Log.isLoggable("FragmentManager", 2)) {
                return null;
            }
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return null;
        }
        p0 p0Var2 = this.f5124c;
        synchronized (p0Var2.f5200a) {
            try {
                if (p0Var2.f5200a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(p0Var2.f5200a.size());
                    for (r rVar2 : p0Var2.f5200a) {
                        arrayList.add(rVar2.f5230e);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + rVar2.f5230e + "): " + rVar2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList3 = this.f5125d;
        if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
            bVarArr = null;
        } else {
            bVarArr = new b[size];
            for (i4 = 0; i4 < size; i4++) {
                bVarArr[i4] = new b((a) this.f5125d.get(i4));
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i4 + ": " + this.f5125d.get(i4));
                }
            }
        }
        k0 k0Var = new k0();
        k0Var.f5154g = null;
        ArrayList arrayList4 = new ArrayList();
        k0Var.f5155h = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        k0Var.f5156i = arrayList5;
        k0Var.f5150c = arrayList2;
        k0Var.f5151d = arrayList;
        k0Var.f5152e = bVarArr;
        k0Var.f5153f = this.f5130i.get();
        r rVar3 = this.f5140s;
        if (rVar3 != null) {
            k0Var.f5154g = rVar3.f5230e;
        }
        arrayList4.addAll(this.f5131j.keySet());
        arrayList5.addAll(this.f5131j.values());
        k0Var.f5157j = new ArrayList(this.f5146y);
        return k0Var;
    }

    public final void Q() {
        synchronized (this.f5122a) {
            try {
                if (this.f5122a.size() == 1) {
                    this.f5137p.f5264h.removeCallbacks(this.I);
                    this.f5137p.f5264h.post(this.I);
                    Y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R(r rVar, boolean z3) {
        ViewGroup viewGroupA = A(rVar);
        if (viewGroupA == null || !(viewGroupA instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupA).setDrawDisappearingViewsLast(!z3);
    }

    public final void S(r rVar, androidx.lifecycle.m mVar) {
        if (rVar.equals(this.f5124c.b(rVar.f5230e)) && (rVar.f5244s == null || rVar.f5243r == this)) {
            rVar.L = mVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + rVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void T(r rVar) {
        if (rVar != null) {
            if (!rVar.equals(this.f5124c.b(rVar.f5230e)) || (rVar.f5244s != null && rVar.f5243r != this)) {
                throw new IllegalArgumentException("Fragment " + rVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        r rVar2 = this.f5140s;
        this.f5140s = rVar;
        p(rVar2);
        p(this.f5140s);
    }

    public final void U(r rVar) {
        ViewGroup viewGroupA = A(rVar);
        if (viewGroupA != null) {
            q qVar = rVar.H;
            if ((qVar == null ? 0 : qVar.f5209g) + (qVar == null ? 0 : qVar.f5208f) + (qVar == null ? 0 : qVar.f5207e) + (qVar == null ? 0 : qVar.f5206d) > 0) {
                if (viewGroupA.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupA.setTag(R.id.visible_removing_fragment_view_tag, rVar);
                }
                r rVar2 = (r) viewGroupA.getTag(R.id.visible_removing_fragment_view_tag);
                q qVar2 = rVar.H;
                boolean z3 = qVar2 != null ? qVar2.f5205c : false;
                if (rVar2.H == null) {
                    return;
                }
                rVar2.e().f5205c = z3;
            }
        }
    }

    public final void W() {
        for (o0 o0Var : this.f5124c.d()) {
            r rVar = o0Var.f5192c;
            if (rVar.F) {
                if (this.f5123b) {
                    this.D = true;
                } else {
                    rVar.F = false;
                    o0Var.k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        r rVar = this.f5139r;
        if (rVar != null) {
            sb.append(rVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f5139r)));
            sb.append("}");
        } else {
            u uVar = this.f5137p;
            if (uVar != null) {
                sb.append(uVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f5137p)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void Y() {
        synchronized (this.f5122a) {
            try {
                if (!this.f5122a.isEmpty()) {
                    d0 d0Var = this.f5129h;
                    d0Var.f64a = true;
                    c3.a aVar = d0Var.f66c;
                    if (aVar != null) {
                        aVar.a();
                    }
                    return;
                }
                d0 d0Var2 = this.f5129h;
                ArrayList arrayList = this.f5125d;
                d0Var2.f64a = arrayList != null && arrayList.size() > 0 && G(this.f5139r);
                c3.a aVar2 = d0Var2.f66c;
                if (aVar2 != null) {
                    aVar2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o0 a(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + rVar);
        }
        o0 o0VarF = f(rVar);
        rVar.f5243r = this;
        p0 p0Var = this.f5124c;
        p0Var.g(o0VarF);
        if (!rVar.f5251z) {
            p0Var.a(rVar);
            rVar.f5237l = false;
            if (rVar.E == null) {
                rVar.I = false;
            }
            if (E(rVar)) {
                this.f5147z = true;
            }
        }
        return o0VarF;
    }

    public final void b(u uVar, g2.j jVar, r rVar) {
        if (this.f5137p != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f5137p = uVar;
        this.f5138q = jVar;
        this.f5139r = rVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5135n;
        if (rVar != null) {
            copyOnWriteArrayList.add(new f0(rVar));
        } else if (uVar instanceof m0) {
            copyOnWriteArrayList.add(uVar);
        }
        if (this.f5139r != null) {
            Y();
        }
        if (uVar instanceof a.e0) {
            a.d0 d0VarK = uVar.f5266j.k();
            this.f5128g = d0VarK;
            d0VarK.a(rVar != null ? rVar : uVar, this.f5129h);
        }
        int i4 = 0;
        if (rVar != null) {
            l0 l0Var = rVar.f5243r.H;
            HashMap map = l0Var.f5169d;
            l0 l0Var2 = (l0) map.get(rVar.f5230e);
            if (l0Var2 == null) {
                l0Var2 = new l0(l0Var.f5171f);
                map.put(rVar.f5230e, l0Var2);
            }
            this.H = l0Var2;
        } else if (uVar instanceof androidx.lifecycle.u0) {
            f.c cVar = new f.c(uVar.f5266j.f(), l0.f5167i, 0);
            String canonicalName = l0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.H = (l0) cVar.h(l0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            this.H = new l0(false);
        }
        l0 l0Var3 = this.H;
        int i5 = 1;
        l0Var3.f5173h = this.A || this.B;
        this.f5124c.f5202c = l0Var3;
        u uVar2 = this.f5137p;
        if (uVar2 instanceof c.j) {
            a.i iVar = uVar2.f5266j.f47k;
            String str = "FragmentManager:" + (rVar != null ? androidx.lifecycle.x.h(new StringBuilder(), rVar.f5230e, ":") : "");
            this.f5143v = iVar.d(androidx.lifecycle.x.g(str, "StartActivityForResult"), new d.d(), new c0(this, 4));
            this.f5144w = iVar.d(androidx.lifecycle.x.g(str, "StartIntentSenderForResult"), new d.b(i5), new c0(this, i4));
            this.f5145x = iVar.d(androidx.lifecycle.x.g(str, "RequestPermissions"), new d.c(), new c0(this, i5));
        }
    }

    public final void c(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + rVar);
        }
        if (rVar.f5251z) {
            rVar.f5251z = false;
            if (rVar.f5236k) {
                return;
            }
            this.f5124c.a(rVar);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + rVar);
            }
            if (E(rVar)) {
                this.f5147z = true;
            }
        }
    }

    public final void d() {
        this.f5123b = false;
        this.F.clear();
        this.E.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f5124c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((o0) it.next()).f5192c.D;
            if (viewGroup != null) {
                hashSet.add(e1.f(viewGroup, C()));
            }
        }
        return hashSet;
    }

    public final o0 f(r rVar) {
        String str = rVar.f5230e;
        p0 p0Var = this.f5124c;
        o0 o0Var = (o0) p0Var.f5201b.get(str);
        if (o0Var != null) {
            return o0Var;
        }
        o0 o0Var2 = new o0(this.f5134m, p0Var, rVar);
        o0Var2.m(this.f5137p.f5263g.getClassLoader());
        o0Var2.f5194e = this.f5136o;
        return o0Var2;
    }

    public final void g(r rVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + rVar);
        }
        if (rVar.f5251z) {
            return;
        }
        rVar.f5251z = true;
        if (rVar.f5236k) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + rVar);
            }
            p0 p0Var = this.f5124c;
            synchronized (p0Var.f5200a) {
                p0Var.f5200a.remove(rVar);
            }
            rVar.f5236k = false;
            if (E(rVar)) {
                this.f5147z = true;
            }
            U(rVar);
        }
    }

    public final void h(Configuration configuration) {
        for (r rVar : this.f5124c.f()) {
            if (rVar != null) {
                rVar.onConfigurationChanged(configuration);
                rVar.f5245t.h(configuration);
            }
        }
    }

    public final boolean i() {
        if (this.f5136o < 1) {
            return false;
        }
        for (r rVar : this.f5124c.f()) {
            if (rVar != null && !rVar.f5250y && rVar.f5245t.i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.f5136o < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z3 = false;
        for (r rVar : this.f5124c.f()) {
            if (rVar != null && F(rVar) && !rVar.f5250y && rVar.f5245t.j()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(rVar);
                z3 = true;
            }
        }
        if (this.f5126e != null) {
            for (int i4 = 0; i4 < this.f5126e.size(); i4++) {
                r rVar2 = (r) this.f5126e.get(i4);
                if (arrayList == null || !arrayList.contains(rVar2)) {
                    rVar2.getClass();
                }
            }
        }
        this.f5126e = arrayList;
        return z3;
    }

    public final void k() {
        this.C = true;
        x(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((e1) it.next()).e();
        }
        s(-1);
        this.f5137p = null;
        this.f5138q = null;
        this.f5139r = null;
        if (this.f5128g != null) {
            Iterator it2 = this.f5129h.f65b.iterator();
            while (it2.hasNext()) {
                ((a.c) it2.next()).cancel();
            }
            this.f5128g = null;
        }
        c.f fVar = this.f5143v;
        if (fVar != null) {
            fVar.b();
            this.f5144w.b();
            this.f5145x.b();
        }
    }

    public final void l() {
        for (r rVar : this.f5124c.f()) {
            if (rVar != null) {
                rVar.onLowMemory();
                rVar.f5245t.l();
            }
        }
    }

    public final void m(boolean z3) {
        for (r rVar : this.f5124c.f()) {
            if (rVar != null) {
                rVar.f5245t.m(z3);
            }
        }
    }

    public final boolean n() {
        if (this.f5136o < 1) {
            return false;
        }
        for (r rVar : this.f5124c.f()) {
            if (rVar != null && !rVar.f5250y && rVar.f5245t.n()) {
                return true;
            }
        }
        return false;
    }

    public final void o() {
        if (this.f5136o < 1) {
            return;
        }
        for (r rVar : this.f5124c.f()) {
            if (rVar != null && !rVar.f5250y) {
                rVar.f5245t.o();
            }
        }
    }

    public final void p(r rVar) {
        if (rVar != null) {
            if (rVar.equals(this.f5124c.b(rVar.f5230e))) {
                rVar.f5243r.getClass();
                boolean zG = G(rVar);
                Boolean bool = rVar.f5235j;
                if (bool == null || bool.booleanValue() != zG) {
                    rVar.f5235j = Boolean.valueOf(zG);
                    j0 j0Var = rVar.f5245t;
                    j0Var.Y();
                    j0Var.p(j0Var.f5140s);
                }
            }
        }
    }

    public final void q(boolean z3) {
        for (r rVar : this.f5124c.f()) {
            if (rVar != null) {
                rVar.f5245t.q(z3);
            }
        }
    }

    public final boolean r() {
        boolean z3 = false;
        if (this.f5136o >= 1) {
            for (r rVar : this.f5124c.f()) {
                if (rVar != null && F(rVar) && !rVar.f5250y && rVar.f5245t.r()) {
                    z3 = true;
                }
            }
        }
        return z3;
    }

    public final void s(int i4) {
        try {
            this.f5123b = true;
            for (o0 o0Var : this.f5124c.f5201b.values()) {
                if (o0Var != null) {
                    o0Var.f5194e = i4;
                }
            }
            I(i4, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((e1) it.next()).e();
            }
            this.f5123b = false;
            x(true);
        } catch (Throwable th) {
            this.f5123b = false;
            throw th;
        }
    }

    public final void t() {
        if (this.D) {
            this.D = false;
            W();
        }
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strG = androidx.lifecycle.x.g(str, "    ");
        p0 p0Var = this.f5124c;
        p0Var.getClass();
        String str2 = str + "    ";
        HashMap map = p0Var.f5201b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (o0 o0Var : map.values()) {
                printWriter.print(str);
                if (o0Var != null) {
                    r rVar = o0Var.f5192c;
                    printWriter.println(rVar);
                    rVar.c(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = p0Var.f5200a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i4 = 0; i4 < size3; i4++) {
                r rVar2 = (r) arrayList.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(rVar2.toString());
            }
        }
        ArrayList arrayList2 = this.f5126e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i5 = 0; i5 < size2; i5++) {
                r rVar3 = (r) this.f5126e.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(rVar3.toString());
            }
        }
        ArrayList arrayList3 = this.f5125d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i6 = 0; i6 < size; i6++) {
                a aVar = (a) this.f5125d.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strG, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f5130i.get());
        synchronized (this.f5122a) {
            try {
                int size4 = this.f5122a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i7 = 0; i7 < size4; i7++) {
                        Object obj = (h0) this.f5122a.get(i7);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i7);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5137p);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5138q);
        if (this.f5139r != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5139r);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5136o);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.A);
        printWriter.print(" mStopped=");
        printWriter.print(this.B);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.C);
        if (this.f5147z) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f5147z);
        }
    }

    public final void v(h0 h0Var, boolean z3) {
        if (!z3) {
            if (this.f5137p == null) {
                if (!this.C) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.A || this.B) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f5122a) {
            try {
                if (this.f5137p == null) {
                    if (!z3) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f5122a.add(h0Var);
                    Q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(boolean z3) {
        if (this.f5123b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f5137p == null) {
            if (!this.C) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f5137p.f5264h.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z3 && (this.A || this.B)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.E == null) {
            this.E = new ArrayList();
            this.F = new ArrayList();
        }
        this.f5123b = false;
    }

    public final boolean x(boolean z3) {
        w(z3);
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.E;
            ArrayList arrayList2 = this.F;
            synchronized (this.f5122a) {
                try {
                    if (this.f5122a.isEmpty()) {
                        break;
                    }
                    int size = this.f5122a.size();
                    boolean zA = false;
                    for (int i4 = 0; i4 < size; i4++) {
                        zA |= ((h0) this.f5122a.get(i4)).a(arrayList, arrayList2);
                    }
                    this.f5122a.clear();
                    this.f5137p.f5264h.removeCallbacks(this.I);
                    if (!zA) {
                        break;
                    }
                    z4 = true;
                    this.f5123b = true;
                    try {
                        N(this.E, this.F);
                        d();
                    } catch (Throwable th) {
                        d();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        Y();
        t();
        this.f5124c.f5201b.values().removeAll(Collections.singleton(null));
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    public final void y(ArrayList arrayList, ArrayList arrayList2, int i4, int i5) {
        ViewGroup viewGroup;
        p0 p0Var;
        p0 p0Var2;
        int i6;
        boolean z3 = ((a) arrayList.get(i4)).f5046o;
        ArrayList arrayList3 = this.G;
        if (arrayList3 == null) {
            this.G = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.G;
        p0 p0Var3 = this.f5124c;
        arrayList4.addAll(p0Var3.f());
        r rVar = this.f5140s;
        int i7 = i4;
        boolean z4 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i5) {
                p0 p0Var4 = p0Var3;
                this.G.clear();
                if (!z3 && this.f5136o >= 1) {
                    for (int i9 = i4; i9 < i5; i9++) {
                        Iterator it = ((a) arrayList.get(i9)).f5032a.iterator();
                        while (it.hasNext()) {
                            r rVar2 = ((q0) it.next()).f5219b;
                            if (rVar2 == null || rVar2.f5243r == null) {
                                p0Var = p0Var4;
                            } else {
                                p0Var = p0Var4;
                                p0Var.g(f(rVar2));
                            }
                            p0Var4 = p0Var;
                        }
                    }
                }
                for (int i10 = i4; i10 < i5; i10++) {
                    a aVar = (a) arrayList.get(i10);
                    if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                        aVar.c(-1);
                        aVar.h();
                    } else {
                        aVar.c(1);
                        aVar.g();
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i5 - 1)).booleanValue();
                for (int i11 = i4; i11 < i5; i11++) {
                    a aVar2 = (a) arrayList.get(i11);
                    if (zBooleanValue) {
                        for (int size = aVar2.f5032a.size() - 1; size >= 0; size--) {
                            r rVar3 = ((q0) aVar2.f5032a.get(size)).f5219b;
                            if (rVar3 != null) {
                                f(rVar3).k();
                            }
                        }
                    } else {
                        Iterator it2 = aVar2.f5032a.iterator();
                        while (it2.hasNext()) {
                            r rVar4 = ((q0) it2.next()).f5219b;
                            if (rVar4 != null) {
                                f(rVar4).k();
                            }
                        }
                    }
                }
                I(this.f5136o, true);
                HashSet<e1> hashSet = new HashSet();
                for (int i12 = i4; i12 < i5; i12++) {
                    Iterator it3 = ((a) arrayList.get(i12)).f5032a.iterator();
                    while (it3.hasNext()) {
                        r rVar5 = ((q0) it3.next()).f5219b;
                        if (rVar5 != null && (viewGroup = rVar5.D) != null) {
                            hashSet.add(e1.f(viewGroup, C()));
                        }
                    }
                }
                for (e1 e1Var : hashSet) {
                    e1Var.f5106d = zBooleanValue;
                    e1Var.g();
                    e1Var.c();
                }
                for (int i13 = i4; i13 < i5; i13++) {
                    a aVar3 = (a) arrayList.get(i13);
                    if (((Boolean) arrayList2.get(i13)).booleanValue() && aVar3.f5049r >= 0) {
                        aVar3.f5049r = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList.get(i7);
            if (((Boolean) arrayList2.get(i7)).booleanValue()) {
                p0Var2 = p0Var3;
                int i14 = 1;
                ArrayList arrayList5 = this.G;
                int size2 = aVar4.f5032a.size() - 1;
                while (size2 >= 0) {
                    q0 q0Var = (q0) aVar4.f5032a.get(size2);
                    int i15 = q0Var.f5218a;
                    if (i15 != i14) {
                        if (i15 != 3) {
                            switch (i15) {
                                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                                    arrayList5.add(q0Var.f5219b);
                                    break;
                                case 8:
                                    rVar = null;
                                    break;
                                case 9:
                                    rVar = q0Var.f5219b;
                                    break;
                                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                                    q0Var.f5225h = q0Var.f5224g;
                                    break;
                            }
                        } else {
                            arrayList5.add(q0Var.f5219b);
                        }
                        size2--;
                        i14 = 1;
                    }
                    arrayList5.remove(q0Var.f5219b);
                    size2--;
                    i14 = 1;
                }
            } else {
                ArrayList arrayList6 = this.G;
                int i16 = 0;
                while (i16 < aVar4.f5032a.size()) {
                    q0 q0Var2 = (q0) aVar4.f5032a.get(i16);
                    int i17 = q0Var2.f5218a;
                    if (i17 != i8) {
                        if (i17 != 2) {
                            if (i17 == 3 || i17 == 6) {
                                arrayList6.remove(q0Var2.f5219b);
                                r rVar6 = q0Var2.f5219b;
                                if (rVar6 == rVar) {
                                    aVar4.f5032a.add(i16, new q0(9, rVar6));
                                    i16++;
                                    p0Var3 = p0Var3;
                                    i6 = 1;
                                    rVar = null;
                                }
                            } else if (i17 == 7) {
                                i6 = 1;
                            } else if (i17 == 8) {
                                aVar4.f5032a.add(i16, new q0(9, rVar));
                                i16++;
                                rVar = q0Var2.f5219b;
                            }
                            p0Var3 = p0Var3;
                            i6 = 1;
                        } else {
                            r rVar7 = q0Var2.f5219b;
                            int i18 = rVar7.f5248w;
                            int size3 = arrayList6.size() - 1;
                            boolean z5 = false;
                            while (size3 >= 0) {
                                r rVar8 = (r) arrayList6.get(size3);
                                p0 p0Var5 = p0Var3;
                                if (rVar8.f5248w != i18) {
                                    i18 = i18;
                                } else if (rVar8 == rVar7) {
                                    i18 = i18;
                                    z5 = true;
                                } else {
                                    if (rVar8 == rVar) {
                                        aVar4.f5032a.add(i16, new q0(9, rVar8));
                                        i16++;
                                        rVar = null;
                                    }
                                    q0 q0Var3 = new q0(3, rVar8);
                                    q0Var3.f5220c = q0Var2.f5220c;
                                    q0Var3.f5222e = q0Var2.f5222e;
                                    q0Var3.f5221d = q0Var2.f5221d;
                                    q0Var3.f5223f = q0Var2.f5223f;
                                    aVar4.f5032a.add(i16, q0Var3);
                                    arrayList6.remove(rVar8);
                                    i16++;
                                }
                                size3--;
                                p0Var3 = p0Var5;
                                i18 = i18;
                            }
                            p0Var3 = p0Var3;
                            if (z5) {
                                aVar4.f5032a.remove(i16);
                                i16--;
                                i6 = 1;
                            } else {
                                i6 = 1;
                                q0Var2.f5218a = 1;
                                arrayList6.add(rVar7);
                            }
                        }
                        i16 += i6;
                        i8 = i6;
                        p0Var3 = p0Var3;
                    } else {
                        i6 = i8;
                    }
                    arrayList6.add(q0Var2.f5219b);
                    i16 += i6;
                    i8 = i6;
                    p0Var3 = p0Var3;
                }
                p0Var2 = p0Var3;
            }
            z4 = z4 || aVar4.f5038g;
            i7++;
            p0Var3 = p0Var2;
        }
    }

    public final r z(int i4) {
        p0 p0Var = this.f5124c;
        ArrayList arrayList = p0Var.f5200a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r rVar = (r) arrayList.get(size);
            if (rVar != null && rVar.f5247v == i4) {
                return rVar;
            }
        }
        for (o0 o0Var : p0Var.f5201b.values()) {
            if (o0Var != null) {
                r rVar2 = o0Var.f5192c;
                if (rVar2.f5247v == i4) {
                    return rVar2;
                }
            }
        }
        return null;
    }
}
