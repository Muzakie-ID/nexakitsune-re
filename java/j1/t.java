package j1;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f2575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f2576b;

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:108:0x023f  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec A[EDGE_INSN: B:139:0x01ec->B:92:0x01ec BREAK  A[LOOP:1: B:19:0x0088->B:91:0x01e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:172:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:15:0x0053->B:17:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x0200  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        r rVar;
        int i4;
        i.h hVar;
        i.h hVar2;
        p.b bVar;
        p.b bVar2;
        int i5;
        int[] iArr;
        r rVar2;
        int i6;
        int i7;
        p.b bVarO;
        int i8;
        Animator animator;
        p pVar;
        View view;
        y yVar;
        y yVar2;
        int i9;
        r rVar3;
        int i10;
        View view2;
        y yVar3;
        p.b bVar3;
        int i11;
        int i12;
        View view3;
        View view4;
        SparseArray sparseArray;
        int size;
        int i13;
        View view5;
        View view6;
        p.e eVar;
        int iG;
        int i14;
        View view7;
        r rVar4;
        Iterator it;
        ViewGroup viewGroup = this.f2576b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = u.f2579c;
        ViewGroup viewGroup2 = this.f2576b;
        int i15 = 1;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        p.b bVarB = u.b();
        Long l4 = null;
        ArrayList arrayList3 = (ArrayList) bVarB.getOrDefault(viewGroup2, null);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            rVar = this.f2575a;
            arrayList3.add(rVar);
            rVar.a(new h(this, 1, bVarB));
            i4 = 0;
            rVar.h(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).x(viewGroup2);
                }
            }
            rVar.f2565m = new ArrayList();
            rVar.f2566n = new ArrayList();
            hVar = rVar.f2561i;
            hVar2 = rVar.f2562j;
            bVar = new p.b((p.b) hVar.f2199a);
            bVar2 = new p.b((p.b) hVar2.f2199a);
            i5 = 0;
            while (true) {
                iArr = rVar.f2564l;
                if (i5 < iArr.length) {
                    break;
                }
                i9 = iArr[i5];
                if (i9 != i15) {
                    rVar3 = rVar;
                    for (i10 = bVar.f4006e - 1; i10 >= 0; i10--) {
                        view2 = (View) bVar.h(i10);
                        if (view2 == null && rVar3.s(view2) && (yVar3 = (y) bVar2.remove(view2)) != null && rVar3.s(yVar3.f2586b)) {
                            rVar3.f2565m.add((y) bVar.i(i10));
                            rVar3.f2566n.add(yVar3);
                        }
                    }
                } else if (i9 != 2) {
                    rVar3 = rVar;
                    bVar3 = (p.b) hVar.f2202d;
                    p.b bVar4 = (p.b) hVar2.f2202d;
                    i11 = bVar3.f4006e;
                    for (i12 = 0; i12 < i11; i12++) {
                        view3 = (View) bVar3.j(i12);
                        if (view3 == null && rVar3.s(view3) && (view4 = (View) bVar4.getOrDefault(bVar3.h(i12), null)) != null && rVar3.s(view4)) {
                            y yVar4 = (y) bVar.getOrDefault(view3, null);
                            y yVar5 = (y) bVar2.getOrDefault(view4, null);
                            if (yVar4 != null && yVar5 != null) {
                                rVar3.f2565m.add(yVar4);
                                rVar3.f2566n.add(yVar5);
                                bVar.remove(view3);
                                bVar2.remove(view4);
                            }
                        }
                    }
                } else if (i9 != 3) {
                    if (i9 == 4) {
                        eVar = (p.e) hVar.f2201c;
                        p.e eVar2 = (p.e) hVar2.f2201c;
                        iG = eVar.g();
                        i14 = i4;
                        while (i14 < iG) {
                            view7 = (View) eVar.h(i14);
                            if (view7 == null && rVar.s(view7)) {
                                if (eVar.f3979c) {
                                    eVar.d();
                                }
                                View view8 = (View) eVar2.e(eVar.f3980d[i14], l4);
                                rVar4 = rVar;
                                if (view8 != null && rVar4.s(view8)) {
                                    y yVar6 = (y) bVar.getOrDefault(view7, l4);
                                    y yVar7 = (y) bVar2.getOrDefault(view8, l4);
                                    if (yVar6 != null && yVar7 != null) {
                                        rVar4.f2565m.add(yVar6);
                                        rVar4.f2566n.add(yVar7);
                                        bVar.remove(view7);
                                        bVar2.remove(view8);
                                    }
                                }
                            } else {
                                rVar4 = rVar;
                            }
                            i14++;
                            rVar = rVar4;
                            l4 = null;
                        }
                    }
                    rVar3 = rVar;
                } else {
                    rVar3 = rVar;
                    sparseArray = (SparseArray) hVar.f2200b;
                    SparseArray sparseArray2 = (SparseArray) hVar2.f2200b;
                    size = sparseArray.size();
                    for (i13 = 0; i13 < size; i13++) {
                        view5 = (View) sparseArray.valueAt(i13);
                        if (view5 == null && rVar3.s(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i13))) != null && rVar3.s(view6)) {
                            y yVar8 = (y) bVar.getOrDefault(view5, null);
                            y yVar9 = (y) bVar2.getOrDefault(view6, null);
                            if (yVar8 != null && yVar9 != null) {
                                rVar3.f2565m.add(yVar8);
                                rVar3.f2566n.add(yVar9);
                                bVar.remove(view5);
                                bVar2.remove(view6);
                            }
                        }
                    }
                }
                i5++;
                rVar = rVar3;
                i4 = 0;
                l4 = null;
                i15 = 1;
            }
            rVar2 = rVar;
            for (i6 = 0; i6 < bVar.f4006e; i6++) {
                yVar2 = (y) bVar.j(i6);
                if (rVar2.s(yVar2.f2586b)) {
                    rVar2.f2565m.add(yVar2);
                    rVar2.f2566n.add(null);
                }
            }
            for (i7 = 0; i7 < bVar2.f4006e; i7++) {
                yVar = (y) bVar2.j(i7);
                if (rVar2.s(yVar.f2586b)) {
                    rVar2.f2566n.add(yVar);
                    rVar2.f2565m.add(null);
                }
            }
            bVarO = r.o();
            int i16 = bVarO.f4006e;
            d0 d0Var = z.f2588a;
            WindowId windowId = viewGroup2.getWindowId();
            for (i8 = i16 - 1; i8 >= 0; i8--) {
                animator = (Animator) bVarO.h(i8);
                if (animator == null && (pVar = (p) bVarO.getOrDefault(animator, null)) != null && (view = pVar.f2547a) != null) {
                    j0 j0Var = pVar.f2550d;
                    if ((j0Var instanceof i0) && ((i0) j0Var).f2533a.equals(windowId)) {
                        y yVarQ = rVar2.q(view, true);
                        y yVarN = rVar2.n(view, true);
                        if (yVarQ == null && yVarN == null) {
                            yVarN = (y) ((p.b) rVar2.f2562j.f2199a).getOrDefault(view, null);
                        }
                        if ((yVarQ != null || yVarN != null) && pVar.f2551e.r(pVar.f2549c, yVarN)) {
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                bVarO.remove(animator);
                            }
                        }
                    }
                }
            }
            rVar2.l(viewGroup2, rVar2.f2561i, rVar2.f2562j, rVar2.f2565m, rVar2.f2566n);
            rVar2.y();
            return true;
        }
        arrayList3 = new ArrayList();
        bVarB.put(viewGroup2, arrayList3);
        rVar = this.f2575a;
        arrayList3.add(rVar);
        rVar.a(new h(this, 1, bVarB));
        i4 = 0;
        rVar.h(viewGroup2, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((r) it.next()).x(viewGroup2);
            }
        }
        rVar.f2565m = new ArrayList();
        rVar.f2566n = new ArrayList();
        hVar = rVar.f2561i;
        hVar2 = rVar.f2562j;
        bVar = new p.b((p.b) hVar.f2199a);
        bVar2 = new p.b((p.b) hVar2.f2199a);
        i5 = 0;
        while (true) {
            iArr = rVar.f2564l;
            if (i5 < iArr.length) {
                break;
                break;
            }
            i9 = iArr[i5];
            if (i9 != i15) {
                rVar3 = rVar;
                while (i10 >= 0) {
                    view2 = (View) bVar.h(i10);
                    if (view2 == null) {
                    }
                }
            } else if (i9 != 2) {
                rVar3 = rVar;
                bVar3 = (p.b) hVar.f2202d;
                p.b bVar5 = (p.b) hVar2.f2202d;
                i11 = bVar3.f4006e;
                while (i12 < i11) {
                    view3 = (View) bVar3.j(i12);
                    if (view3 == null) {
                    }
                }
            } else if (i9 != 3) {
                if (i9 == 4) {
                    eVar = (p.e) hVar.f2201c;
                    p.e eVar3 = (p.e) hVar2.f2201c;
                    iG = eVar.g();
                    i14 = i4;
                    while (i14 < iG) {
                        view7 = (View) eVar.h(i14);
                        if (view7 == null) {
                            rVar4 = rVar;
                        } else {
                            rVar4 = rVar;
                        }
                        i14++;
                        rVar = rVar4;
                        l4 = null;
                    }
                }
                rVar3 = rVar;
            } else {
                rVar3 = rVar;
                sparseArray = (SparseArray) hVar.f2200b;
                SparseArray sparseArray3 = (SparseArray) hVar2.f2200b;
                size = sparseArray.size();
                while (i13 < size) {
                    view5 = (View) sparseArray.valueAt(i13);
                    if (view5 == null) {
                    }
                }
            }
            i5++;
            rVar = rVar3;
            i4 = 0;
            l4 = null;
            i15 = 1;
        }
        rVar2 = rVar;
        while (i6 < bVar.f4006e) {
            yVar2 = (y) bVar.j(i6);
            if (rVar2.s(yVar2.f2586b)) {
                rVar2.f2565m.add(yVar2);
                rVar2.f2566n.add(null);
            }
        }
        while (i7 < bVar2.f4006e) {
            yVar = (y) bVar2.j(i7);
            if (rVar2.s(yVar.f2586b)) {
                rVar2.f2566n.add(yVar);
                rVar2.f2565m.add(null);
            }
        }
        bVarO = r.o();
        int i17 = bVarO.f4006e;
        d0 d0Var2 = z.f2588a;
        WindowId windowId2 = viewGroup2.getWindowId();
        while (i8 >= 0) {
            animator = (Animator) bVarO.h(i8);
            if (animator == null) {
            }
        }
        rVar2.l(viewGroup2, rVar2.f2561i, rVar2.f2562j, rVar2.f2565m, rVar2.f2566n);
        rVar2.y();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f2576b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = u.f2579c;
        ViewGroup viewGroup2 = this.f2576b;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) u.b().getOrDefault(viewGroup2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((r) it.next()).x(viewGroup2);
            }
        }
        this.f2575a.i(true);
    }
}
