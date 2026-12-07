package z0;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e1 {
    public static void i(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (k0.a1.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                i(arrayList, childAt);
            }
        }
    }

    public static void j(p.b bVar, View view) {
        WeakHashMap weakHashMap = k0.w0.f3122a;
        String strK = k0.l0.k(view);
        if (strK != null) {
            bVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    j(bVar, childAt);
                }
            }
        }
    }

    public static void k(p.b bVar, Collection collection) {
        Iterator it = ((p.h) bVar.entrySet()).iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            WeakHashMap weakHashMap = k0.w0.f3122a;
            if (!collection.contains(k0.l0.k(view))) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x044e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0455  */
    /* JADX WARN: Code duplicated, block: B:155:0x045b  */
    /* JADX WARN: Code duplicated, block: B:158:0x046b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0472  */
    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    @Override // z0.e1
    public final void b(ArrayList arrayList, boolean z3) {
        ArrayList<f> arrayList2;
        HashMap map;
        ArrayList arrayList3;
        h hVar;
        String str;
        boolean z4;
        String str2;
        d1 d1Var;
        Object obj;
        View view;
        Rect rect;
        View view2;
        View view3;
        String str3;
        ArrayList arrayList4;
        Rect rect2;
        HashMap map2;
        View view4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        View view5;
        boolean z5 = z3;
        Iterator it = arrayList.iterator();
        d1 d1Var2 = null;
        d1 d1Var3 = null;
        while (it.hasNext()) {
            d1 d1Var4 = (d1) it.next();
            int iC = androidx.lifecycle.x.c(d1Var4.f5092c.E);
            int iA = r.h.a(d1Var4.f5090a);
            if (iA != 0) {
                if (iA != 1) {
                    if (iA == 2 || iA == 3) {
                    }
                } else if (iC != 2) {
                    d1Var3 = d1Var4;
                }
            }
            if (iC == 2 && d1Var2 == null) {
                d1Var2 = d1Var4;
            }
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList<g> arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList(arrayList);
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean z6 = false;
            if (!it2.hasNext()) {
                break;
            }
            d1 d1Var5 = (d1) it2.next();
            g0.d dVar = new g0.d();
            d1Var5.d();
            HashSet hashSet = d1Var5.f5094e;
            hashSet.add(dVar);
            f fVar = new f(d1Var5, dVar);
            fVar.f5109d = false;
            fVar.f5108c = z5;
            arrayList9.add(fVar);
            g0.d dVar2 = new g0.d();
            d1Var5.d();
            hashSet.add(dVar2);
            if (z5) {
                if (d1Var5 == d1Var2) {
                    z6 = true;
                }
            } else if (d1Var5 == d1Var3) {
                z6 = true;
            }
            arrayList10.add(new g(d1Var5, dVar2, z5, z6));
            d1Var5.f5093d.add(new r0(this, arrayList11, d1Var5));
        }
        HashMap map3 = new HashMap();
        Iterator it3 = arrayList10.iterator();
        z0 z0Var = null;
        while (it3.hasNext()) {
            g gVar = (g) it3.next();
            if (!gVar.e()) {
                Object obj2 = gVar.f5112c;
                z0 z0VarH = gVar.h(obj2);
                Object obj3 = gVar.f5114e;
                z0 z0VarH2 = gVar.h(obj3);
                Iterator it4 = it3;
                if (z0VarH != null && z0VarH2 != null && z0VarH != z0VarH2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((d1) gVar.f1377a).f5092c + " returned Transition " + obj2 + " which uses a different Transition  type than its shared element transition " + obj3);
                }
                if (z0VarH == null) {
                    z0VarH = z0VarH2;
                }
                if (z0Var == null) {
                    z0Var = z0VarH;
                } else if (z0VarH != null && z0Var != z0VarH) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((d1) gVar.f1377a).f5092c + " returned Transition " + obj2 + " which uses a different Transition  type than other Fragments.");
                }
                it3 = it4;
            }
        }
        ViewGroup viewGroup = this.f5103a;
        String str4 = "FragmentManager";
        if (z0Var == null) {
            for (g gVar2 : arrayList10) {
                map3.put((d1) gVar2.f1377a, Boolean.FALSE);
                gVar2.b();
            }
            arrayList3 = arrayList11;
            hVar = this;
            map = map3;
            arrayList2 = arrayList9;
            z4 = false;
            str = "FragmentManager";
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList12 = new ArrayList();
            ArrayList arrayList13 = new ArrayList();
            p.b bVar = new p.b();
            Iterator it5 = arrayList10.iterator();
            Rect rect4 = rect3;
            ArrayList arrayList14 = arrayList11;
            Object obj4 = null;
            View view7 = null;
            boolean z7 = false;
            while (it5.hasNext()) {
                ArrayList arrayList15 = arrayList9;
                Object obj5 = ((g) it5.next()).f5114e;
                if (obj5 == null || d1Var2 == null || d1Var3 == null) {
                    view3 = view7;
                    str3 = str4;
                    arrayList4 = arrayList10;
                    rect2 = rect4;
                    arrayList14 = arrayList14;
                    arrayList12 = arrayList12;
                    map2 = map3;
                    bVar = bVar;
                    view4 = view6;
                    arrayList13 = arrayList13;
                } else {
                    Object objT = z0Var.t(z0Var.f(obj5));
                    r rVar = d1Var3.f5092c;
                    str3 = str4;
                    q qVar = rVar.H;
                    if (qVar == null || (arrayList5 = qVar.f5211i) == null) {
                        arrayList5 = new ArrayList();
                    }
                    view3 = view7;
                    r rVar2 = d1Var2.f5092c;
                    q qVar2 = rVar2.H;
                    if (qVar2 == null || (arrayList6 = qVar2.f5211i) == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList4 = arrayList10;
                    q qVar3 = rVar2.H;
                    if (qVar3 == null || (arrayList7 = qVar3.f5212j) == null) {
                        arrayList7 = new ArrayList();
                    }
                    HashMap map4 = map3;
                    view4 = view6;
                    int i4 = 0;
                    while (i4 < arrayList7.size()) {
                        int iIndexOf = arrayList5.indexOf(arrayList7.get(i4));
                        ArrayList arrayList16 = arrayList7;
                        if (iIndexOf != -1) {
                            arrayList5.set(iIndexOf, arrayList6.get(i4));
                        }
                        i4++;
                        arrayList7 = arrayList16;
                    }
                    q qVar4 = rVar.H;
                    if (qVar4 == null || (arrayList8 = qVar4.f5212j) == null) {
                        arrayList8 = new ArrayList();
                    }
                    int i5 = 0;
                    for (int size = arrayList5.size(); i5 < size; size = size) {
                        bVar.put((String) arrayList5.get(i5), (String) arrayList8.get(i5));
                        i5++;
                    }
                    p.b bVar2 = new p.b();
                    j(bVar2, rVar2.E);
                    j.d.n(bVar2, arrayList5);
                    j.d.n(bVar, bVar2.keySet());
                    p.b bVar3 = new p.b();
                    j(bVar3, rVar.E);
                    j.d.n(bVar3, arrayList8);
                    j.d.n(bVar3, bVar.values());
                    x0 x0Var = s0.f5257a;
                    int i6 = bVar.f4006e - 1;
                    while (i6 >= 0) {
                        ArrayList arrayList17 = arrayList8;
                        if (!bVar3.containsKey((String) bVar.j(i6))) {
                            bVar.i(i6);
                        }
                        i6--;
                        arrayList8 = arrayList17;
                    }
                    ArrayList arrayList18 = arrayList8;
                    k(bVar2, bVar.keySet());
                    k(bVar3, bVar.values());
                    if (bVar.isEmpty()) {
                        arrayList12.clear();
                        arrayList13.clear();
                        bVar = bVar;
                        arrayList13 = arrayList13;
                        arrayList12 = arrayList12;
                        rect2 = rect4;
                        arrayList14 = arrayList14;
                        view7 = view3;
                        map2 = map4;
                        view4 = view4;
                        obj4 = null;
                    } else {
                        s0.a(rVar, rVar2, z5);
                        k0.w.a(viewGroup, new e(d1Var3, d1Var2, z5, bVar3));
                        arrayList12.addAll(bVar2.values());
                        if (!arrayList5.isEmpty()) {
                            View view8 = (View) bVar2.getOrDefault((String) arrayList5.get(0), null);
                            z0Var.n(view8, objT);
                            view3 = view8;
                        }
                        arrayList13.addAll(bVar3.values());
                        if (arrayList18.isEmpty() || (view5 = (View) bVar3.getOrDefault((String) arrayList18.get(0), null)) == null) {
                            rect2 = rect4;
                            z0Var = z0Var;
                        } else {
                            rect2 = rect4;
                            k0.w.a(viewGroup, new j.g(this, z0Var, view5, rect2, 1));
                            z0Var = z0Var;
                            z7 = true;
                        }
                        z0Var.r(objT, view4, arrayList12);
                        z0Var.m(objT, null, null, null, null, objT, arrayList13);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        map2.put(d1Var2, bool);
                        map2.put(d1Var3, bool);
                        obj4 = objT;
                    }
                    rect4 = rect2;
                    arrayList14 = arrayList14;
                    arrayList13 = arrayList13;
                    arrayList9 = arrayList15;
                    str4 = str3;
                    z5 = z3;
                    view6 = view4;
                    bVar = bVar;
                    map3 = map2;
                    arrayList12 = arrayList12;
                    arrayList10 = arrayList4;
                }
                view7 = view3;
                rect4 = rect2;
                arrayList14 = arrayList14;
                arrayList13 = arrayList13;
                arrayList9 = arrayList15;
                str4 = str3;
                z5 = z3;
                view6 = view4;
                bVar = bVar;
                map3 = map2;
                arrayList12 = arrayList12;
                arrayList10 = arrayList4;
            }
            View view9 = view7;
            String str5 = str4;
            arrayList2 = arrayList9;
            ArrayList arrayList19 = arrayList10;
            Rect rect5 = rect4;
            ArrayList arrayList20 = arrayList14;
            ArrayList arrayList21 = arrayList12;
            map = map3;
            p.b bVar4 = bVar;
            View view10 = view6;
            ArrayList arrayList22 = arrayList13;
            ArrayList arrayList23 = new ArrayList();
            Iterator it6 = arrayList19.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (true) {
                bVar4 = bVar4;
                if (!it6.hasNext()) {
                    break;
                }
                g gVar3 = (g) it6.next();
                if (gVar3.e()) {
                    map.put((d1) gVar3.f1377a, Boolean.FALSE);
                    gVar3.b();
                    it6 = it6;
                } else {
                    Iterator it7 = it6;
                    Object objF = z0Var.f(gVar3.f5112c);
                    d1 d1Var6 = (d1) gVar3.f1377a;
                    boolean z8 = obj4 != null && (d1Var6 == d1Var2 || d1Var6 == d1Var3);
                    if (objF == null) {
                        if (!z8) {
                            map.put(d1Var6, Boolean.FALSE);
                            gVar3.b();
                        }
                        view = view10;
                        obj = obj4;
                        arrayList20 = arrayList20;
                        d1Var = d1Var3;
                        view2 = view9;
                        rect = rect5;
                    } else {
                        d1Var = d1Var3;
                        ArrayList arrayList24 = new ArrayList();
                        obj = obj4;
                        i(arrayList24, d1Var6.f5092c.E);
                        if (z8) {
                            if (d1Var6 == d1Var2) {
                                arrayList24.removeAll(arrayList21);
                            } else {
                                arrayList24.removeAll(arrayList22);
                            }
                        }
                        if (arrayList24.isEmpty()) {
                            z0Var.a(view10, objF);
                            view = view10;
                        } else {
                            z0Var.b(objF, arrayList24);
                            z0Var.m(objF, objF, arrayList24, null, null, null, null);
                            view = view10;
                            if (d1Var6.f5090a == 3) {
                                arrayList20.remove(d1Var6);
                                ArrayList arrayList25 = new ArrayList(arrayList24);
                                r rVar3 = d1Var6.f5092c;
                                arrayList25.remove(rVar3.E);
                                z0Var.l(objF, rVar3.E, arrayList25);
                                k0.w.a(viewGroup, new k.j(this, 4, arrayList24));
                            }
                            if (d1Var6.f5090a == 2) {
                                arrayList23.addAll(arrayList24);
                                rect = rect5;
                                if (z7) {
                                    z0Var.o(objF, rect);
                                }
                                view2 = view9;
                            } else {
                                rect = rect5;
                                view2 = view9;
                                z0Var.n(view2, objF);
                            }
                            map.put(d1Var6, Boolean.TRUE);
                            if (gVar3.f5113d) {
                                objJ = z0Var.j(objJ, objF, null);
                            } else {
                                objJ2 = z0Var.j(objJ2, objF, null);
                            }
                        }
                        if (d1Var6.f5090a == 2) {
                            arrayList23.addAll(arrayList24);
                            rect = rect5;
                            if (z7) {
                                z0Var.o(objF, rect);
                            }
                            view2 = view9;
                        } else {
                            rect = rect5;
                            view2 = view9;
                            z0Var.n(view2, objF);
                        }
                        map.put(d1Var6, Boolean.TRUE);
                        if (gVar3.f5113d) {
                            objJ = z0Var.j(objJ, objF, null);
                        } else {
                            objJ2 = z0Var.j(objJ2, objF, null);
                        }
                    }
                    it6 = it7;
                    rect5 = rect;
                    view9 = view2;
                    view10 = view;
                    arrayList20 = arrayList20;
                    d1Var3 = d1Var;
                    obj4 = obj;
                }
            }
            Object obj6 = obj4;
            arrayList3 = arrayList20;
            d1 d1Var7 = d1Var3;
            hVar = this;
            Object objI = z0Var.i(objJ, objJ2, obj6);
            Iterator it8 = arrayList19.iterator();
            while (it8.hasNext()) {
                g gVar4 = (g) it8.next();
                if (!gVar4.e()) {
                    d1 d1Var8 = (d1) gVar4.f1377a;
                    d1 d1Var9 = d1Var7;
                    boolean z9 = obj6 != null && (d1Var8 == d1Var2 || d1Var8 == d1Var9);
                    if (gVar4.f5112c != null || z9) {
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        if (k0.i0.c(viewGroup)) {
                            it8 = it8;
                            str2 = str5;
                            r rVar4 = ((d1) gVar4.f1377a).f5092c;
                            z0Var.p(objI, new k.j(hVar, 5, gVar4));
                        } else {
                            str2 = str5;
                            if (Log.isLoggable(str2, 2)) {
                                Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + d1Var8);
                            }
                            gVar4.b();
                        }
                    } else {
                        it8 = it8;
                        str2 = str5;
                    }
                    it8 = it8;
                    d1Var7 = d1Var9;
                    str5 = str2;
                }
            }
            str = str5;
            WeakHashMap weakHashMap2 = k0.w0.f3122a;
            if (k0.i0.c(viewGroup)) {
                s0.b(arrayList23, 4);
                ArrayList arrayListK = z0.k(arrayList22);
                z0Var.c(viewGroup, objI);
                z0.q(viewGroup, arrayList21, arrayList22, arrayListK, bVar4);
                z4 = false;
                s0.b(arrayList23, 0);
                z0Var.s(obj6, arrayList21, arrayList22);
            } else {
                z4 = false;
            }
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        Context context = viewGroup.getContext();
        ArrayList<f> arrayList26 = new ArrayList();
        boolean z10 = z4;
        for (f fVar2 : arrayList2) {
            if (fVar2.e()) {
                fVar2.b();
            } else {
                y yVarH = fVar2.h(context);
                if (yVarH == null) {
                    fVar2.b();
                } else {
                    Animator animator = yVarH.f5290b;
                    if (animator == null) {
                        arrayList26.add(fVar2);
                    } else {
                        d1 d1Var10 = (d1) fVar2.f1377a;
                        r rVar5 = d1Var10.f5092c;
                        if (Boolean.TRUE.equals(map.get(d1Var10))) {
                            if (Log.isLoggable(str, 2)) {
                                Log.v(str, "Ignoring Animator set on " + rVar5 + " as this Fragment was involved in a Transition.");
                            }
                            fVar2.b();
                        } else {
                            boolean z11 = d1Var10.f5090a == 3 ? true : z4;
                            ArrayList arrayList27 = arrayList3;
                            if (z11) {
                                arrayList27.remove(d1Var10);
                            }
                            View view11 = rVar5.E;
                            viewGroup.startViewTransition(view11);
                            animator.addListener(new c(viewGroup, view11, z11, d1Var10, fVar2));
                            animator.setTarget(view11);
                            animator.start();
                            ((g0.d) fVar2.f1378b).b(new k.a0(hVar, animator));
                            arrayList3 = arrayList27;
                            z10 = true;
                        }
                    }
                }
            }
        }
        ArrayList<d1> arrayList28 = arrayList3;
        for (f fVar3 : arrayList26) {
            d1 d1Var11 = (d1) fVar3.f1377a;
            r rVar6 = d1Var11.f5092c;
            if (zContainsValue) {
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Ignoring Animation set on " + rVar6 + " as Animations cannot run alongside Transitions.");
                }
                fVar3.b();
            } else if (z10) {
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Ignoring Animation set on " + rVar6 + " as Animations cannot run alongside Animators.");
                }
                fVar3.b();
            } else {
                View view12 = rVar6.E;
                y yVarH2 = fVar3.h(context);
                yVarH2.getClass();
                Animation animation = yVarH2.f5289a;
                animation.getClass();
                if (d1Var11.f5090a != 1) {
                    view12.startAnimation(animation);
                    fVar3.b();
                } else {
                    viewGroup.startViewTransition(view12);
                    z zVar = new z(animation, viewGroup, view12);
                    zVar.setAnimationListener(new d(view12, viewGroup, fVar3, hVar));
                    view12.startAnimation(zVar);
                }
                g0.d dVar3 = (g0.d) fVar3.f1378b;
                i.h hVar2 = new i.h();
                hVar2.f2202d = hVar;
                hVar2.f2199a = view12;
                hVar2.f2200b = viewGroup;
                hVar2.f2201c = fVar3;
                dVar3.b(hVar2);
            }
        }
        for (d1 d1Var12 : arrayList28) {
            androidx.lifecycle.x.a(d1Var12.f5090a, d1Var12.f5092c.E);
        }
        arrayList28.clear();
    }
}
