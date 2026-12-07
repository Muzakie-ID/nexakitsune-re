package j1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import z0.z0;

/* JADX INFO: loaded from: classes.dex */
public class m extends z0 {
    @Override // z0.z0
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((r) obj).b(view);
        }
    }

    @Override // z0.z0
    public final void b(Object obj, ArrayList arrayList) {
        r rVar = (r) obj;
        if (rVar == null) {
            return;
        }
        int i4 = 0;
        if (rVar instanceof w) {
            w wVar = (w) rVar;
            int size = wVar.f2581z.size();
            while (i4 < size) {
                b((i4 < 0 || i4 >= wVar.f2581z.size()) ? null : (r) wVar.f2581z.get(i4), arrayList);
                i4++;
            }
            return;
        }
        if (z0.h(rVar.f2559g) && z0.h(null) && z0.h(null) && z0.h(rVar.f2560h)) {
            int size2 = arrayList.size();
            while (i4 < size2) {
                rVar.b((View) arrayList.get(i4));
                i4++;
            }
        }
    }

    @Override // z0.z0
    public final void c(ViewGroup viewGroup, Object obj) {
        u.a(viewGroup, (r) obj);
    }

    @Override // z0.z0
    public final boolean e(Object obj) {
        return obj instanceof r;
    }

    @Override // z0.z0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((r) obj).clone();
        }
        return null;
    }

    @Override // z0.z0
    public final Object i(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        r rVar3 = (r) obj3;
        if (rVar != null && rVar2 != null) {
            w wVar = new w();
            wVar.H(rVar);
            wVar.H(rVar2);
            wVar.A = false;
            rVar = wVar;
        } else if (rVar == null) {
            rVar = rVar2 != null ? rVar2 : null;
        }
        if (rVar3 == null) {
            return rVar;
        }
        w wVar2 = new w();
        if (rVar != null) {
            wVar2.H(rVar);
        }
        wVar2.H(rVar3);
        return wVar2;
    }

    @Override // z0.z0
    public final Object j(Object obj, Object obj2, Object obj3) {
        w wVar = new w();
        if (obj != null) {
            wVar.H((r) obj);
        }
        if (obj2 != null) {
            wVar.H((r) obj2);
        }
        if (obj3 != null) {
            wVar.H((r) obj3);
        }
        return wVar;
    }

    @Override // z0.z0
    public final void l(Object obj, View view, ArrayList arrayList) {
        ((r) obj).a(new k(view, arrayList));
    }

    @Override // z0.z0
    public final void m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((r) obj).a(new l(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // z0.z0
    public final void n(View view, Object obj) {
        if (view != null) {
            z0.g(view, new Rect());
            ((r) obj).A(new j());
        }
    }

    @Override // z0.z0
    public final void o(Object obj, Rect rect) {
        if (obj != null) {
            ((r) obj).A(new j());
        }
    }

    @Override // z0.z0
    public final void r(Object obj, View view, ArrayList arrayList) {
        w wVar = (w) obj;
        ArrayList arrayList2 = wVar.f2560h;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            z0.d((View) arrayList.get(i4), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(wVar, arrayList);
    }

    @Override // z0.z0
    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        w wVar = (w) obj;
        if (wVar != null) {
            ArrayList arrayList3 = wVar.f2560h;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            u(wVar, arrayList, arrayList2);
        }
    }

    @Override // z0.z0
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        w wVar = new w();
        wVar.H((r) obj);
        return wVar;
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        r rVar = (r) obj;
        int i4 = 0;
        if (rVar instanceof w) {
            w wVar = (w) rVar;
            int size = wVar.f2581z.size();
            while (i4 < size) {
                u((i4 < 0 || i4 >= wVar.f2581z.size()) ? null : (r) wVar.f2581z.get(i4), arrayList, arrayList2);
                i4++;
            }
            return;
        }
        if (z0.h(rVar.f2559g) && z0.h(null) && z0.h(null)) {
            ArrayList arrayList3 = rVar.f2560h;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i4 < size2) {
                    rVar.b((View) arrayList2.get(i4));
                    i4++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    rVar.w((View) arrayList.get(size3));
                }
            }
        }
    }
}
