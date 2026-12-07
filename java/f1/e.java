package f1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f1606e;

    public /* synthetic */ e(k kVar, ArrayList arrayList, int i4) {
        this.f1604c = i4;
        this.f1606e = kVar;
        this.f1605d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c4;
        int i4 = this.f1604c;
        k kVar = this.f1606e;
        ArrayList<j> arrayList = this.f1605d;
        switch (i4) {
            case 0:
                for (j jVar : arrayList) {
                    l1 l1Var = jVar.f1677a;
                    kVar.getClass();
                    View view = l1Var.f1711a;
                    int i5 = jVar.f1680d - jVar.f1678b;
                    int i6 = jVar.f1681e - jVar.f1679c;
                    if (i5 != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i6 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    kVar.f1694p.add(l1Var);
                    viewPropertyAnimatorAnimate.setDuration(kVar.f1787e).setListener(new g(kVar, l1Var, i5, view, i6, viewPropertyAnimatorAnimate)).start();
                }
                arrayList.clear();
                kVar.f1691m.remove(arrayList);
                break;
            case 1:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    kVar.getClass();
                    l1 l1Var2 = iVar.f1667a;
                    View view2 = l1Var2 == null ? null : l1Var2.f1711a;
                    l1 l1Var3 = iVar.f1668b;
                    View view3 = l1Var3 != null ? l1Var3.f1711a : null;
                    ArrayList arrayList2 = kVar.f1696r;
                    long j4 = kVar.f1788f;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j4);
                        arrayList2.add(iVar.f1667a);
                        duration.translationX(iVar.f1671e - iVar.f1669c);
                        duration.translationY(iVar.f1672f - iVar.f1670d);
                        duration.alpha(0.0f).setListener(new h(kVar, iVar, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                        arrayList2.add(iVar.f1668b);
                        c4 = 0;
                        viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j4).alpha(1.0f).setListener(new h(kVar, iVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                    } else {
                        c4 = 0;
                    }
                }
                arrayList.clear();
                kVar.f1692n.remove(arrayList);
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    l1 l1Var4 = (l1) it2.next();
                    kVar.getClass();
                    View view4 = l1Var4.f1711a;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                    kVar.f1693o.add(l1Var4);
                    viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(kVar.f1785c).setListener(new f(kVar, l1Var4, view4, viewPropertyAnimatorAnimate3, 1)).start();
                }
                arrayList.clear();
                kVar.f1690l.remove(arrayList);
                break;
        }
    }
}
