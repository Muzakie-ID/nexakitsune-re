package j1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import k0.l0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r implements Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f2552w = {2, 1, 3, 4};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a2.f f2553x = new a2.f();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ThreadLocal f2554y = new ThreadLocal();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f2565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f2566n;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g2.j f2573u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2555c = getClass().getName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2556d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2557e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TimeInterpolator f2558f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2559g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2560h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i.h f2561i = new i.h(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.h f2562j = new i.h(5);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w f2563k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f2564l = f2552w;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f2567o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2568p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2569q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2570r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f2571s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f2572t = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a2.f f2574v = f2553x;

    public static void c(i.h hVar, View view, y yVar) {
        ((p.b) hVar.f2199a).put(view, yVar);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) hVar.f2200b).indexOfKey(id) >= 0) {
                ((SparseArray) hVar.f2200b).put(id, null);
            } else {
                ((SparseArray) hVar.f2200b).put(id, view);
            }
        }
        WeakHashMap weakHashMap = w0.f3122a;
        String strK = l0.k(view);
        if (strK != null) {
            if (((p.b) hVar.f2202d).containsKey(strK)) {
                ((p.b) hVar.f2202d).put(strK, null);
            } else {
                ((p.b) hVar.f2202d).put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                p.e eVar = (p.e) hVar.f2201c;
                if (eVar.f3979c) {
                    eVar.d();
                }
                if (p.d.b(eVar.f3980d, eVar.f3982f, itemIdAtPosition) < 0) {
                    k0.f0.r(view, true);
                    ((p.e) hVar.f2201c).f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ((p.e) hVar.f2201c).e(itemIdAtPosition, null);
                if (view2 != null) {
                    k0.f0.r(view2, false);
                    ((p.e) hVar.f2201c).f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static p.b o() {
        ThreadLocal threadLocal = f2554y;
        p.b bVar = (p.b) threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        p.b bVar2 = new p.b();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean t(y yVar, y yVar2, String str) {
        Object obj = yVar.f2585a.get(str);
        Object obj2 = yVar2.f2585a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(g2.j jVar) {
        this.f2573u = jVar;
    }

    public void B(TimeInterpolator timeInterpolator) {
        this.f2558f = timeInterpolator;
    }

    public void C(a2.f fVar) {
        if (fVar == null) {
            this.f2574v = f2553x;
        } else {
            this.f2574v = fVar;
        }
    }

    public void D() {
    }

    public void E(long j4) {
        this.f2556d = j4;
    }

    public final void F() {
        if (this.f2568p == 0) {
            ArrayList arrayList = this.f2571s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f2571s.clone();
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((q) arrayList2.get(i4)).a();
                }
            }
            this.f2570r = false;
        }
        this.f2568p++;
    }

    public String G(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f2557e != -1) {
            str2 = str2 + "dur(" + this.f2557e + ") ";
        }
        if (this.f2556d != -1) {
            str2 = str2 + "dly(" + this.f2556d + ") ";
        }
        if (this.f2558f != null) {
            str2 = str2 + "interp(" + this.f2558f + ") ";
        }
        ArrayList arrayList = this.f2559g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f2560h;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String strG = androidx.lifecycle.x.g(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > 0) {
                    strG = androidx.lifecycle.x.g(strG, ", ");
                }
                strG = strG + arrayList.get(i4);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                if (i5 > 0) {
                    strG = androidx.lifecycle.x.g(strG, ", ");
                }
                strG = strG + arrayList2.get(i5);
            }
        }
        return androidx.lifecycle.x.g(strG, ")");
    }

    public void a(q qVar) {
        if (this.f2571s == null) {
            this.f2571s = new ArrayList();
        }
        this.f2571s.add(qVar);
    }

    public void b(View view) {
        this.f2560h.add(view);
    }

    public abstract void d(y yVar);

    public final void e(View view, boolean z3) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            y yVar = new y(view);
            if (z3) {
                g(yVar);
            } else {
                d(yVar);
            }
            yVar.f2587c.add(this);
            f(yVar);
            if (z3) {
                c(this.f2561i, view, yVar);
            } else {
                c(this.f2562j, view, yVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                e(viewGroup.getChildAt(i4), z3);
            }
        }
    }

    public void f(y yVar) {
    }

    public abstract void g(y yVar);

    public final void h(ViewGroup viewGroup, boolean z3) {
        i(z3);
        ArrayList arrayList = this.f2559g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f2560h;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z3);
            return;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i4)).intValue());
            if (viewFindViewById != null) {
                y yVar = new y(viewFindViewById);
                if (z3) {
                    g(yVar);
                } else {
                    d(yVar);
                }
                yVar.f2587c.add(this);
                f(yVar);
                if (z3) {
                    c(this.f2561i, viewFindViewById, yVar);
                } else {
                    c(this.f2562j, viewFindViewById, yVar);
                }
            }
        }
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            View view = (View) arrayList2.get(i5);
            y yVar2 = new y(view);
            if (z3) {
                g(yVar2);
            } else {
                d(yVar2);
            }
            yVar2.f2587c.add(this);
            f(yVar2);
            if (z3) {
                c(this.f2561i, view, yVar2);
            } else {
                c(this.f2562j, view, yVar2);
            }
        }
    }

    public final void i(boolean z3) {
        if (z3) {
            ((p.b) this.f2561i.f2199a).clear();
            ((SparseArray) this.f2561i.f2200b).clear();
            ((p.e) this.f2561i.f2201c).b();
        } else {
            ((p.b) this.f2562j.f2199a).clear();
            ((SparseArray) this.f2562j.f2200b).clear();
            ((p.e) this.f2562j.f2201c).b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r clone() {
        try {
            r rVar = (r) super.clone();
            rVar.f2572t = new ArrayList();
            rVar.f2561i = new i.h(5);
            rVar.f2562j = new i.h(5);
            rVar.f2565m = null;
            rVar.f2566n = null;
            return rVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    public void l(ViewGroup viewGroup, i.h hVar, i.h hVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        int i4;
        View view;
        y yVar;
        Animator animator;
        p.b bVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            y yVar2 = (y) arrayList.get(i5);
            y yVar3 = (y) arrayList2.get(i5);
            y yVar4 = null;
            if (yVar2 != null && !yVar2.f2587c.contains(this)) {
                yVar2 = null;
            }
            if (yVar3 != null && !yVar3.f2587c.contains(this)) {
                yVar3 = null;
            }
            if (!(yVar2 == null && yVar3 == null) && ((yVar2 == null || yVar3 == null || r(yVar2, yVar3)) && (animatorK = k(viewGroup, yVar2, yVar3)) != null)) {
                String str = this.f2555c;
                if (yVar3 != null) {
                    String[] strArrP = p();
                    view = yVar3.f2586b;
                    if (strArrP == null || strArrP.length <= 0) {
                        i4 = size;
                        yVar = null;
                    } else {
                        yVar = new y(view);
                        y yVar5 = (y) ((p.b) hVar2.f2199a).getOrDefault(view, null);
                        i4 = size;
                        if (yVar5 != null) {
                            int i6 = 0;
                            while (i6 < strArrP.length) {
                                HashMap map = yVar.f2585a;
                                String str2 = strArrP[i6];
                                map.put(str2, yVar5.f2585a.get(str2));
                                i6++;
                                strArrP = strArrP;
                            }
                        }
                        int i7 = bVarO.f4006e;
                        int i8 = 0;
                        while (true) {
                            if (i8 < i7) {
                                animator = null;
                                p pVar = (p) bVarO.getOrDefault((Animator) bVarO.h(i8), null);
                                if (pVar.f2549c != null && pVar.f2547a == view && pVar.f2548b.equals(str) && pVar.f2549c.equals(yVar)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        animatorK = animator;
                        yVar4 = yVar;
                    }
                    animator = animatorK;
                    animatorK = animator;
                    yVar4 = yVar;
                } else {
                    i4 = size;
                    view = yVar2.f2586b;
                }
                if (animatorK != null) {
                    d0 d0Var = z.f2588a;
                    i0 i0Var = new i0(viewGroup);
                    p pVar2 = new p();
                    pVar2.f2547a = view;
                    pVar2.f2548b = str;
                    pVar2.f2549c = yVar4;
                    pVar2.f2550d = i0Var;
                    pVar2.f2551e = this;
                    bVarO.put(animatorK, pVar2);
                    this.f2572t.add(animatorK);
                }
            } else {
                i4 = size;
            }
            i5++;
            size = i4;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                Animator animator2 = (Animator) this.f2572t.get(sparseIntArray.keyAt(i9));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i9)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i4 = this.f2568p - 1;
        this.f2568p = i4;
        if (i4 == 0) {
            ArrayList arrayList = this.f2571s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f2571s.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((q) arrayList2.get(i5)).b(this);
                }
            }
            for (int i6 = 0; i6 < ((p.e) this.f2561i.f2201c).g(); i6++) {
                View view = (View) ((p.e) this.f2561i.f2201c).h(i6);
                if (view != null) {
                    WeakHashMap weakHashMap = w0.f3122a;
                    k0.f0.r(view, false);
                }
            }
            for (int i7 = 0; i7 < ((p.e) this.f2562j.f2201c).g(); i7++) {
                View view2 = (View) ((p.e) this.f2562j.f2201c).h(i7);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = w0.f3122a;
                    k0.f0.r(view2, false);
                }
            }
            this.f2570r = true;
        }
    }

    public final y n(View view, boolean z3) {
        w wVar = this.f2563k;
        if (wVar != null) {
            return wVar.n(view, z3);
        }
        ArrayList arrayList = z3 ? this.f2565m : this.f2566n;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            }
            y yVar = (y) arrayList.get(i4);
            if (yVar == null) {
                return null;
            }
            if (yVar.f2586b == view) {
                break;
            }
            i4++;
        }
        if (i4 >= 0) {
            return (y) (z3 ? this.f2566n : this.f2565m).get(i4);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public final y q(View view, boolean z3) {
        w wVar = this.f2563k;
        if (wVar != null) {
            return wVar.q(view, z3);
        }
        return (y) ((p.b) (z3 ? this.f2561i : this.f2562j).f2199a).getOrDefault(view, null);
    }

    public boolean r(y yVar, y yVar2) {
        if (yVar == null || yVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator it = yVar.f2585a.keySet().iterator();
            while (it.hasNext()) {
                if (t(yVar, yVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrP) {
            if (!t(yVar, yVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f2559g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f2560h;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return G("");
    }

    public void u(View view) {
        if (this.f2570r) {
            return;
        }
        p.b bVarO = o();
        int i4 = bVarO.f4006e;
        d0 d0Var = z.f2588a;
        WindowId windowId = view.getWindowId();
        for (int i5 = i4 - 1; i5 >= 0; i5--) {
            p pVar = (p) bVarO.j(i5);
            if (pVar.f2547a != null) {
                j0 j0Var = pVar.f2550d;
                if ((j0Var instanceof i0) && ((i0) j0Var).f2533a.equals(windowId)) {
                    ((Animator) bVarO.h(i5)).pause();
                }
            }
        }
        ArrayList arrayList = this.f2571s;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f2571s.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((q) arrayList2.get(i6)).c();
            }
        }
        this.f2569q = true;
    }

    public void v(q qVar) {
        ArrayList arrayList = this.f2571s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(qVar);
        if (this.f2571s.size() == 0) {
            this.f2571s = null;
        }
    }

    public void w(View view) {
        this.f2560h.remove(view);
    }

    public void x(ViewGroup viewGroup) {
        if (this.f2569q) {
            if (!this.f2570r) {
                p.b bVarO = o();
                int i4 = bVarO.f4006e;
                d0 d0Var = z.f2588a;
                WindowId windowId = viewGroup.getWindowId();
                for (int i5 = i4 - 1; i5 >= 0; i5--) {
                    p pVar = (p) bVarO.j(i5);
                    if (pVar.f2547a != null) {
                        j0 j0Var = pVar.f2550d;
                        if ((j0Var instanceof i0) && ((i0) j0Var).f2533a.equals(windowId)) {
                            ((Animator) bVarO.h(i5)).resume();
                        }
                    }
                }
                ArrayList arrayList = this.f2571s;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f2571s.clone();
                    int size = arrayList2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((q) arrayList2.get(i6)).d();
                    }
                }
            }
            this.f2569q = false;
        }
    }

    public void y() {
        F();
        p.b bVarO = o();
        for (Animator animator : this.f2572t) {
            if (bVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new o(this, bVarO));
                    long j4 = this.f2557e;
                    if (j4 >= 0) {
                        animator.setDuration(j4);
                    }
                    long j5 = this.f2556d;
                    if (j5 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j5);
                    }
                    TimeInterpolator timeInterpolator = this.f2558f;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new k.d(1, this));
                    animator.start();
                }
            }
        }
        this.f2572t.clear();
        m();
    }

    public void z(long j4) {
        this.f2557e = j4;
    }
}
