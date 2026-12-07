package f1;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a1 f1579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1580h;

    public b1(RecyclerView recyclerView) {
        this.f1580h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1573a = arrayList;
        this.f1574b = null;
        this.f1575c = new ArrayList();
        this.f1576d = Collections.unmodifiableList(arrayList);
        this.f1577e = 2;
        this.f1578f = 2;
    }

    public final void a(l1 l1Var, boolean z3) {
        RecyclerView.l(l1Var);
        RecyclerView recyclerView = this.f1580h;
        n1 n1Var = recyclerView.f595o0;
        View view = l1Var.f1711a;
        if (n1Var != null) {
            m1 m1Var = n1Var.f1737e;
            k0.w0.l(view, m1Var instanceof m1 ? (k0.c) m1Var.f1732e.remove(view) : null);
        }
        if (z3) {
            ArrayList arrayList = recyclerView.f594o;
            if (arrayList.size() > 0) {
                androidx.lifecycle.x.q(arrayList.get(0));
                throw null;
            }
            if (recyclerView.f581h0 != null) {
                recyclerView.f578g.m(l1Var);
            }
            if (RecyclerView.C0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + l1Var);
            }
        }
        l1Var.f1729s = null;
        l1Var.f1728r = null;
        a1 a1VarC = c();
        a1VarC.getClass();
        int i4 = l1Var.f1716f;
        ArrayList arrayList2 = a1VarC.a(i4).f1919a;
        if (((z0) a1VarC.f1560a.get(i4)).f1920b <= arrayList2.size()) {
            g2.j.e(view);
        } else {
            if (RecyclerView.B0 && arrayList2.contains(l1Var)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            l1Var.p();
            arrayList2.add(l1Var);
        }
    }

    public final int b(int i4) {
        RecyclerView recyclerView = this.f1580h;
        if (i4 >= 0 && i4 < recyclerView.f581h0.b()) {
            return !recyclerView.f581h0.f1659g ? i4 : recyclerView.f574e.f(i4, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i4 + ". State item count is " + recyclerView.f581h0.b() + recyclerView.C());
    }

    public final a1 c() {
        if (this.f1579g == null) {
            a1 a1Var = new a1();
            a1Var.f1560a = new SparseArray();
            a1Var.f1561b = 0;
            a1Var.f1562c = Collections.newSetFromMap(new IdentityHashMap());
            this.f1579g = a1Var;
            e();
        }
        return this.f1579g;
    }

    public final View d(int i4) {
        return l(i4, Long.MAX_VALUE).f1711a;
    }

    public final void e() {
        if (this.f1579g != null) {
            RecyclerView recyclerView = this.f1580h;
            if (recyclerView.f590m == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            a1 a1Var = this.f1579g;
            a1Var.f1562c.add(recyclerView.f590m);
        }
    }

    public final void f(l0 l0Var, boolean z3) {
        a1 a1Var = this.f1579g;
        if (a1Var == null) {
            return;
        }
        Set set = a1Var.f1562c;
        set.remove(l0Var);
        if (set.size() != 0 || z3) {
            return;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = a1Var.f1560a;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((z0) sparseArray.get(sparseArray.keyAt(i4))).f1919a;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                g2.j.e(((l1) arrayList.get(i5)).f1711a);
            }
            i4++;
        }
    }

    public final void g() {
        ArrayList arrayList = this.f1575c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.H0) {
            q qVar = this.f1580h.f579g0;
            int[] iArr = qVar.f1781c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            qVar.f1782d = 0;
        }
    }

    public final void h(int i4) {
        if (RecyclerView.C0) {
            Log.d("RecyclerView", "Recycling cached view at index " + i4);
        }
        ArrayList arrayList = this.f1575c;
        l1 l1Var = (l1) arrayList.get(i4);
        if (RecyclerView.C0) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + l1Var);
        }
        a(l1Var, true);
        arrayList.remove(i4);
    }

    public final void i(View view) {
        l1 l1VarM = RecyclerView.M(view);
        boolean zM = l1VarM.m();
        RecyclerView recyclerView = this.f1580h;
        if (zM) {
            recyclerView.removeDetachedView(view, false);
        }
        if (l1VarM.l()) {
            l1VarM.f1724n.m(l1VarM);
        } else if (l1VarM.s()) {
            l1VarM.f1720j &= -33;
        }
        j(l1VarM);
        if (recyclerView.M == null || l1VarM.j()) {
            return;
        }
        recyclerView.M.d(l1VarM);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6 A[LOOP:2: B:50:0x00ab->B:54:0x00b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b9 A[EDGE_INSN: B:83:0x00b9->B:55:0x00b9 BREAK  A[LOOP:1: B:46:0x0096->B:53:0x00b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b9 A[EDGE_INSN: B:84:0x00b9->B:55:0x00b9 BREAK  A[LOOP:1: B:46:0x0096->B:53:0x00b3, LOOP_LABEL: LOOP:1: B:46:0x0096->B:53:0x00b3], SYNTHETIC] */
    public final void j(l1 l1Var) {
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        q qVar;
        int i6;
        int i7;
        boolean zL = l1Var.l();
        boolean z5 = false;
        boolean z6 = true;
        RecyclerView recyclerView = this.f1580h;
        View view = l1Var.f1711a;
        if (zL || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(l1Var.l());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.C());
            throw new IllegalArgumentException(sb.toString());
        }
        if (l1Var.m()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(l1Var);
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb2));
        }
        if (l1Var.r()) {
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        if ((l1Var.f1720j & 16) == 0) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            if (k0.f0.i(view)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        l0 l0Var = recyclerView.f590m;
        boolean z7 = RecyclerView.B0;
        ArrayList arrayList = this.f1575c;
        if (z7 && arrayList.contains(l1Var)) {
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(l1Var);
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb3));
        }
        if (l1Var.j()) {
            if (this.f1578f <= 0 || l1Var.f(526)) {
                z4 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f1578f && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.H0 && size > 0) {
                    q qVar2 = recyclerView.f579g0;
                    int i8 = l1Var.f1713c;
                    if (qVar2.f1781c != null) {
                        int i9 = qVar2.f1782d * 2;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= i9) {
                                i4 = size - 1;
                                loop1: while (i4 >= 0) {
                                    i5 = ((l1) arrayList.get(i4)).f1713c;
                                    qVar = recyclerView.f579g0;
                                    if (qVar.f1781c != null) {
                                        break;
                                    }
                                    i6 = qVar.f1782d * 2;
                                    i7 = 0;
                                    while (true) {
                                        if (i7 < i6) {
                                            break loop1;
                                        } else if (qVar.f1781c[i7] == i5) {
                                            break;
                                        } else {
                                            i7 += 2;
                                        }
                                    }
                                    i4--;
                                }
                                size = i4 + 1;
                            } else if (qVar2.f1781c[i10] != i8) {
                                i10 += 2;
                            }
                        }
                    } else {
                        i4 = size - 1;
                        loop1: while (i4 >= 0) {
                            i5 = ((l1) arrayList.get(i4)).f1713c;
                            qVar = recyclerView.f579g0;
                            if (qVar.f1781c != null) {
                                break;
                                break;
                            }
                            i6 = qVar.f1782d * 2;
                            i7 = 0;
                            while (true) {
                                if (i7 < i6) {
                                    break loop1;
                                    break loop1;
                                } else if (qVar.f1781c[i7] == i5) {
                                    break;
                                } else {
                                    i7 += 2;
                                }
                            }
                            i4--;
                        }
                        size = i4 + 1;
                    }
                }
                arrayList.add(size, l1Var);
                z4 = true;
            }
            if (z4) {
                z6 = false;
            } else {
                a(l1Var, true);
            }
            z5 = z4;
        } else {
            if (RecyclerView.C0) {
                Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.C());
            }
            z6 = false;
        }
        recyclerView.f578g.m(l1Var);
        if (z5 || z6 || !z3) {
            return;
        }
        g2.j.e(view);
        l1Var.f1729s = null;
        l1Var.f1728r = null;
    }

    public final void k(View view) {
        q0 q0Var;
        l1 l1VarM = RecyclerView.M(view);
        boolean zF = l1VarM.f(12);
        RecyclerView recyclerView = this.f1580h;
        if (!zF && l1VarM.n() && (q0Var = recyclerView.M) != null) {
            k kVar = (k) q0Var;
            if (l1VarM.e().isEmpty() && kVar.f1685g && !l1VarM.i()) {
                if (this.f1574b == null) {
                    this.f1574b = new ArrayList();
                }
                l1VarM.f1724n = this;
                l1VarM.f1725o = true;
                this.f1574b.add(l1VarM);
                return;
            }
        }
        if (l1VarM.i() && !l1VarM.k() && !recyclerView.f590m.f1708b) {
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        l1VarM.f1724n = this;
        l1VarM.f1725o = false;
        this.f1573a.add(l1VarM);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0206  */
    /* JADX WARN: Code duplicated, block: B:129:0x0223  */
    /* JADX WARN: Code duplicated, block: B:130:0x022e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0234  */
    /* JADX WARN: Code duplicated, block: B:134:0x023f  */
    /* JADX WARN: Code duplicated, block: B:190:0x035f A[EDGE_INSN: B:190:0x035f->B:191:0x0360 BREAK  A[LOOP:6: B:185:0x0347->B:189:0x035c]] */
    /* JADX WARN: Code duplicated, block: B:339:0x0604  */
    /* JADX WARN: Code duplicated, block: B:340:0x060e  */
    /* JADX WARN: Code duplicated, block: B:342:0x0614  */
    /* JADX WARN: Code duplicated, block: B:343:0x061e  */
    /* JADX WARN: Code duplicated, block: B:348:0x0628  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[EDGE_INSN: B:35:0x007e->B:36:0x007f BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    public final l1 l(int i4, long j4) {
        boolean z3;
        l1 l1VarE;
        boolean z4;
        boolean z5;
        boolean z6;
        k0.c cVar;
        ViewGroup.LayoutParams layoutParams;
        v0 v0Var;
        RecyclerView recyclerViewH;
        l1 l1Var;
        int i5;
        l1 l1Var2;
        View view;
        int iB;
        l0 l0Var;
        int size;
        int iF;
        RecyclerView recyclerView = this.f1580h;
        if (i4 < 0 || i4 >= recyclerView.f581h0.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i4 + "(" + i4 + "). Item count:" + recyclerView.f581h0.b() + recyclerView.C());
        }
        h1 h1Var = recyclerView.f581h0;
        if (h1Var.f1659g) {
            ArrayList arrayList = this.f1574b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        if (recyclerView.f590m.f1708b && (iF = recyclerView.f574e.f(i4, 0)) > 0 && iF < recyclerView.f590m.a()) {
                            long jB = recyclerView.f590m.b(iF);
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size) {
                                    l1VarE = null;
                                    break;
                                }
                                l1 l1Var3 = (l1) this.f1574b.get(i7);
                                if (!l1Var3.s() && l1Var3.f1715e == jB) {
                                    l1Var3.b(32);
                                    l1VarE = l1Var3;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            l1VarE = null;
                            break;
                        }
                    } else {
                        l1VarE = (l1) this.f1574b.get(i6);
                        if (!l1VarE.s() && l1VarE.d() == i4) {
                            l1VarE.b(32);
                            break;
                        }
                        i6++;
                    }
                }
            } else {
                l1VarE = null;
                break;
            }
            z3 = l1VarE != null;
        } else {
            z3 = false;
            l1VarE = null;
        }
        ArrayList arrayList2 = this.f1575c;
        ArrayList arrayList3 = this.f1573a;
        if (l1VarE == null) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size2) {
                    d dVar = recyclerView.f576f;
                    ArrayList arrayList4 = dVar.f1597c;
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            view = null;
                            break;
                        }
                        View view2 = (View) arrayList4.get(i9);
                        dVar.f1595a.getClass();
                        l1 l1VarM = RecyclerView.M(view2);
                        if (l1VarM.d() == i4 && !l1VarM.i() && !l1VarM.k()) {
                            view = view2;
                            break;
                        }
                        i9++;
                    }
                    if (view == null) {
                        int size4 = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size4) {
                                l1VarE = null;
                                break;
                            }
                            l1VarE = (l1) arrayList2.get(i10);
                            if (!l1VarE.i() && l1VarE.d() == i4 && !l1VarE.g()) {
                                arrayList2.remove(i10);
                                if (!RecyclerView.C0) {
                                    break;
                                }
                                Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i4 + ") found match in cache: " + l1VarE);
                                break;
                            }
                            i10++;
                        }
                    } else {
                        l1 l1VarM2 = RecyclerView.M(view);
                        d dVar2 = recyclerView.f576f;
                        int iIndexOfChild = dVar2.f1595a.f1697a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        c cVar2 = dVar2.f1596b;
                        if (!cVar2.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        cVar2.a(iIndexOfChild);
                        dVar2.k(view);
                        d dVar3 = recyclerView.f576f;
                        int iIndexOfChild2 = dVar3.f1595a.f1697a.indexOfChild(view);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            c cVar3 = dVar3.f1596b;
                            if (cVar3.d(iIndexOfChild2)) {
                                iB = -1;
                            } else {
                                iB = iIndexOfChild2 - cVar3.b(iIndexOfChild2);
                            }
                        }
                        if (iB == -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(l1VarM2);
                            throw new IllegalStateException(androidx.lifecycle.x.e(recyclerView, sb));
                        }
                        recyclerView.f576f.c(iB);
                        k(view);
                        l1VarM2.b(8224);
                        l1VarE = l1VarM2;
                        break;
                    }
                } else {
                    l1 l1Var4 = (l1) arrayList3.get(i8);
                    if (!l1Var4.s() && l1Var4.d() == i4 && !l1Var4.i() && (h1Var.f1659g || !l1Var4.k())) {
                        l1Var4.b(32);
                        l1VarE = l1Var4;
                        break;
                    }
                    i8++;
                }
            }
            if (l1VarE != null) {
                if (!l1VarE.k()) {
                    int i11 = l1VarE.f1713c;
                    if (i11 < 0 || i11 >= recyclerView.f590m.a()) {
                        StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb2.append(l1VarE);
                        throw new IndexOutOfBoundsException(androidx.lifecycle.x.e(recyclerView, sb2));
                    }
                    if (h1Var.f1659g) {
                        l0Var = recyclerView.f590m;
                        if (l0Var.f1708b) {
                        }
                        z3 = true;
                    } else {
                        recyclerView.f590m.getClass();
                        if (l1VarE.f1716f == 0) {
                            l0Var = recyclerView.f590m;
                            if (l0Var.f1708b || l1VarE.f1715e == l0Var.b(l1VarE.f1713c)) {
                                z3 = true;
                            }
                        }
                        l1VarE.b(4);
                        if (l1VarE.l()) {
                            recyclerView.removeDetachedView(l1VarE.f1711a, false);
                            l1VarE.f1724n.m(l1VarE);
                        } else if (l1VarE.s()) {
                            l1VarE.f1720j &= -33;
                        }
                        j(l1VarE);
                        l1VarE = null;
                    }
                } else {
                    if (RecyclerView.B0 && !h1Var.f1659g) {
                        throw new IllegalStateException(androidx.lifecycle.x.e(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                    }
                    if (h1Var.f1659g) {
                        z3 = true;
                    } else {
                        l1VarE.b(4);
                        if (l1VarE.l()) {
                            recyclerView.removeDetachedView(l1VarE.f1711a, false);
                            l1VarE.f1724n.m(l1VarE);
                        } else if (l1VarE.s()) {
                            l1VarE.f1720j &= -33;
                        }
                        j(l1VarE);
                        l1VarE = null;
                    }
                }
            }
        }
        if (l1VarE == null) {
            int iF2 = recyclerView.f574e.f(i4, 0);
            if (iF2 < 0 || iF2 >= recyclerView.f590m.a()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i4 + "(offset:" + iF2 + ").state:" + h1Var.b() + recyclerView.C());
            }
            recyclerView.f590m.getClass();
            l0 l0Var2 = recyclerView.f590m;
            if (l0Var2.f1708b) {
                long jB2 = l0Var2.b(iF2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        i5 = iF2;
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                l1Var2 = (l1) arrayList2.get(size6);
                                if (l1Var2.f1715e != jB2 || l1Var2.g()) {
                                    size6--;
                                } else {
                                    if (l1Var2.f1716f == 0) {
                                        arrayList2.remove(size6);
                                        break;
                                    }
                                    h(size6);
                                }
                            }
                            l1Var2 = null;
                            break;
                        }
                    }
                    l1 l1Var5 = (l1) arrayList3.get(size5);
                    i5 = iF2;
                    if (l1Var5.f1715e == jB2 && !l1Var5.s()) {
                        if (l1Var5.f1716f == 0) {
                            l1Var5.b(32);
                            if (l1Var5.k() && !h1Var.f1659g) {
                                l1Var5.f1720j = (l1Var5.f1720j & (-15)) | 2;
                            }
                            l1Var2 = l1Var5;
                            break;
                        }
                        arrayList3.remove(size5);
                        View view3 = l1Var5.f1711a;
                        recyclerView.removeDetachedView(view3, false);
                        l1 l1VarM3 = RecyclerView.M(view3);
                        l1VarM3.f1724n = null;
                        l1VarM3.f1725o = false;
                        l1VarM3.f1720j &= -33;
                        j(l1VarM3);
                    }
                    size5--;
                    iF2 = i5;
                }
                if (l1Var2 != null) {
                    l1Var2.f1713c = i5;
                    l1VarE = l1Var2;
                    z3 = true;
                } else {
                    l1VarE = l1Var2;
                }
            }
            if (l1VarE == null) {
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i4 + ") fetching from shared pool");
                }
                z0 z0Var = (z0) c().f1560a.get(0);
                if (z0Var == null) {
                    l1Var = null;
                    break;
                }
                ArrayList arrayList5 = z0Var.f1919a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            l1Var = null;
                            break;
                        }
                        if (!((l1) arrayList5.get(size7)).g()) {
                            l1Var = (l1) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    l1Var = null;
                    break;
                }
                if (l1Var != null) {
                    l1Var.p();
                    boolean z7 = RecyclerView.B0;
                }
                l1VarE = l1Var;
            }
            if (l1VarE == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j4 != Long.MAX_VALUE) {
                    long j5 = this.f1579g.a(0).f1921c;
                    if (j5 != 0 && j5 + nanoTime >= j4) {
                        return null;
                    }
                }
                l0 l0Var3 = recyclerView.f590m;
                l0Var3.getClass();
                try {
                    int i12 = g0.l.f2002a;
                    g0.k.a("RV CreateView");
                    l1VarE = l0Var3.e(recyclerView);
                    if (l1VarE.f1711a.getParent() != null) {
                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                    }
                    l1VarE.f1716f = 0;
                    g0.k.b();
                    if (RecyclerView.H0 && (recyclerViewH = RecyclerView.H(l1VarE.f1711a)) != null) {
                        l1VarE.f1712b = new WeakReference(recyclerViewH);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    z0 z0VarA = this.f1579g.a(0);
                    long j6 = z0VarA.f1921c;
                    if (j6 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j6 / 4) * 3);
                    }
                    z0VarA.f1921c = nanoTime2;
                    if (RecyclerView.C0) {
                        Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                    }
                } catch (Throwable th) {
                    int i13 = g0.l.f2002a;
                    g0.k.b();
                    throw th;
                }
            }
        }
        if (z3 && !h1Var.f1659g && l1VarE.f(JarConfig.DEFAULT_BUFFER_SIZE)) {
            l1VarE.f1720j &= -8193;
            if (h1Var.f1662j) {
                q0.b(l1VarE);
                q0 q0Var = recyclerView.M;
                l1VarE.e();
                q0Var.getClass();
                p0 p0Var = new p0();
                p0Var.a(l1VarE);
                recyclerView.Z(l1VarE, p0Var);
            }
        }
        boolean z8 = h1Var.f1659g;
        View view4 = l1VarE.f1711a;
        if (!z8 || !l1VarE.h()) {
            if (!l1VarE.h() || (l1VarE.f1720j & 2) != 0 || l1VarE.i()) {
                if (RecyclerView.B0 && l1VarE.k()) {
                    StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                    sb3.append(l1VarE);
                    throw new IllegalStateException(androidx.lifecycle.x.e(recyclerView, sb3));
                }
                int iF3 = recyclerView.f574e.f(i4, 0);
                l1VarE.f1729s = null;
                l1VarE.f1728r = recyclerView;
                int i14 = l1VarE.f1716f;
                long nanoTime3 = recyclerView.getNanoTime();
                if (j4 != Long.MAX_VALUE) {
                    long j7 = this.f1579g.a(i14).f1922d;
                    if (j7 == 0 || j7 + nanoTime3 < j4) {
                    }
                }
                if (l1VarE.m()) {
                    recyclerView.attachViewToParent(view4, recyclerView.getChildCount(), view4.getLayoutParams());
                    z4 = true;
                } else {
                    z4 = false;
                }
                l0 l0Var4 = recyclerView.f590m;
                l0Var4.getClass();
                boolean z9 = l1VarE.f1729s == null;
                if (z9) {
                    l1VarE.f1713c = iF3;
                    if (l0Var4.f1708b) {
                        l1VarE.f1715e = l0Var4.b(iF3);
                    }
                    l1VarE.f1720j = (l1VarE.f1720j & (-520)) | 1;
                    int i15 = g0.l.f2002a;
                    g0.k.a("RV OnBindView");
                }
                l1VarE.f1729s = l0Var4;
                if (RecyclerView.B0) {
                    if (view4.getParent() == null) {
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        if (k0.i0.b(view4) != l1VarE.m()) {
                            throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + l1VarE.m() + ", attached to window: " + k0.i0.b(view4) + ", holder: " + l1VarE);
                        }
                    }
                    if (view4.getParent() == null) {
                        WeakHashMap weakHashMap2 = k0.w0.f3122a;
                        if (k0.i0.b(view4)) {
                            throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + l1VarE);
                        }
                    }
                }
                l1VarE.e();
                l0Var4.d(l1VarE, iF3);
                if (z9) {
                    ArrayList arrayList6 = l1VarE.f1721k;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    l1VarE.f1720j &= -1025;
                    ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                    if (layoutParams2 instanceof v0) {
                        ((v0) layoutParams2).f1868c = true;
                    }
                    int i16 = g0.l.f2002a;
                    g0.k.b();
                }
                if (z4) {
                    recyclerView.detachViewFromParent(view4);
                }
                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                z0 z0VarA2 = this.f1579g.a(l1VarE.f1716f);
                long j8 = z0VarA2.f1922d;
                if (j8 != 0) {
                    nanoTime4 = (nanoTime4 / 4) + ((j8 / 4) * 3);
                }
                z0VarA2.f1922d = nanoTime4;
                AccessibilityManager accessibilityManager = recyclerView.B;
                if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                    z5 = true;
                } else {
                    WeakHashMap weakHashMap3 = k0.w0.f3122a;
                    if (k0.f0.c(view4) == 0) {
                        z5 = true;
                        k0.f0.s(view4, 1);
                    } else {
                        z5 = true;
                    }
                    n1 n1Var = recyclerView.f595o0;
                    if (n1Var != null) {
                        m1 m1Var = n1Var.f1737e;
                        if (m1Var instanceof m1) {
                            m1Var.getClass();
                            View.AccessibilityDelegate accessibilityDelegateC = k0.w0.c(view4);
                            if (accessibilityDelegateC == null) {
                                cVar = null;
                            } else {
                                cVar = accessibilityDelegateC instanceof k0.a ? ((k0.a) accessibilityDelegateC).f3012a : new k0.c(accessibilityDelegateC);
                            }
                            if (cVar != null && cVar != m1Var) {
                                m1Var.f1732e.put(view4, cVar);
                            }
                        }
                        k0.w0.l(view4, m1Var);
                    }
                }
                if (h1Var.f1659g) {
                    l1VarE.f1717g = i4;
                }
                z6 = z5;
            }
            layoutParams = view4.getLayoutParams();
            if (layoutParams == null) {
                v0Var = (v0) recyclerView.generateDefaultLayoutParams();
                view4.setLayoutParams(v0Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                v0Var = (v0) layoutParams;
            } else {
                v0Var = (v0) recyclerView.generateLayoutParams(layoutParams);
                view4.setLayoutParams(v0Var);
            }
            v0Var.f1866a = l1VarE;
            if (z3 || !z6) {
                z5 = false;
            }
            v0Var.f1869d = z5;
            return l1VarE;
        }
        l1VarE.f1717g = i4;
        z5 = true;
        z6 = false;
        layoutParams = view4.getLayoutParams();
        if (layoutParams == null) {
            v0Var = (v0) recyclerView.generateDefaultLayoutParams();
            view4.setLayoutParams(v0Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            v0Var = (v0) recyclerView.generateLayoutParams(layoutParams);
            view4.setLayoutParams(v0Var);
        } else {
            v0Var = (v0) layoutParams;
        }
        v0Var.f1866a = l1VarE;
        if (z3) {
            z5 = false;
        } else {
            z5 = false;
        }
        v0Var.f1869d = z5;
        return l1VarE;
    }

    public final void m(l1 l1Var) {
        if (l1Var.f1725o) {
            this.f1574b.remove(l1Var);
        } else {
            this.f1573a.remove(l1Var);
        }
        l1Var.f1724n = null;
        l1Var.f1725o = false;
        l1Var.f1720j &= -33;
    }

    public final void n() {
        u0 u0Var = this.f1580h.f592n;
        this.f1578f = this.f1577e + (u0Var != null ? u0Var.f1839j : 0);
        ArrayList arrayList = this.f1575c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1578f; size--) {
            h(size);
        }
    }
}
