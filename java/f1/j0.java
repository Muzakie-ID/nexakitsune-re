package f1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1683d;

    public /* synthetic */ j0(RecyclerView recyclerView, int i4) {
        this.f1682c = i4;
        this.f1683d = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        int i4 = this.f1682c;
        RecyclerView recyclerView3 = this.f1683d;
        switch (i4) {
            case 0:
                if (recyclerView3.f606u && !recyclerView3.isLayoutRequested()) {
                    if (!recyclerView3.f602s) {
                        recyclerView3.requestLayout();
                    } else if (!recyclerView3.f612x) {
                        recyclerView3.p();
                    } else {
                        recyclerView3.f610w = true;
                    }
                    break;
                }
                break;
            default:
                q0 q0Var = recyclerView3.M;
                if (q0Var != null) {
                    k kVar = (k) q0Var;
                    ArrayList arrayList = kVar.f1686h;
                    boolean z3 = !arrayList.isEmpty();
                    ArrayList arrayList2 = kVar.f1688j;
                    boolean z4 = !arrayList2.isEmpty();
                    ArrayList arrayList3 = kVar.f1689k;
                    boolean z5 = !arrayList3.isEmpty();
                    ArrayList arrayList4 = kVar.f1687i;
                    boolean z6 = !arrayList4.isEmpty();
                    if (z3 || z4 || z6 || z5) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            recyclerView2 = recyclerView3;
                            long j4 = kVar.f1786d;
                            if (zHasNext) {
                                l1 l1Var = (l1) it.next();
                                View view = l1Var.f1711a;
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                kVar.f1695q.add(l1Var);
                                viewPropertyAnimatorAnimate.setDuration(j4).alpha(0.0f).setListener(new f(kVar, l1Var, viewPropertyAnimatorAnimate, view)).start();
                                recyclerView3 = recyclerView2;
                            } else {
                                arrayList.clear();
                                if (z4) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    kVar.f1691m.add(arrayList5);
                                    arrayList2.clear();
                                    e eVar = new e(kVar, arrayList5, 0);
                                    if (z3) {
                                        View view2 = ((j) arrayList5.get(0)).f1677a.f1711a;
                                        WeakHashMap weakHashMap = k0.w0.f3122a;
                                        k0.f0.n(view2, eVar, j4);
                                    } else {
                                        eVar.run();
                                    }
                                }
                                if (z5) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    kVar.f1692n.add(arrayList6);
                                    arrayList3.clear();
                                    e eVar2 = new e(kVar, arrayList6, 1);
                                    if (z3) {
                                        View view3 = ((i) arrayList6.get(0)).f1667a.f1711a;
                                        WeakHashMap weakHashMap2 = k0.w0.f3122a;
                                        k0.f0.n(view3, eVar2, j4);
                                    } else {
                                        eVar2.run();
                                    }
                                }
                                if (z6) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    kVar.f1690l.add(arrayList7);
                                    arrayList4.clear();
                                    e eVar3 = new e(kVar, arrayList7, 2);
                                    if (z3 || z4 || z5) {
                                        if (!z3) {
                                            j4 = 0;
                                        }
                                        long jMax = Math.max(z4 ? kVar.f1787e : 0L, z5 ? kVar.f1788f : 0L) + j4;
                                        View view4 = ((l1) arrayList7.get(0)).f1711a;
                                        WeakHashMap weakHashMap3 = k0.w0.f3122a;
                                        k0.f0.n(view4, eVar3, jMax);
                                    } else {
                                        eVar3.run();
                                    }
                                }
                            }
                        }
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    recyclerView = recyclerView2;
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.f593n0 = false;
                break;
        }
    }
}
