package z0;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements c.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f5079b;

    public /* synthetic */ c0(j0 j0Var, int i4) {
        this.f5078a = i4;
        this.f5079b = j0Var;
    }

    @Override // c.c
    public final void a(Object obj) {
        switch (this.f5078a) {
            case 0:
                b((c.b) obj);
                break;
            case 1:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    iArr[i4] = ((Boolean) arrayList.get(i4)).booleanValue() ? 0 : -1;
                }
                j0 j0Var = this.f5079b;
                g0 g0Var = (g0) j0Var.f5146y.pollFirst();
                if (g0Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = g0Var.f5115c;
                    if (j0Var.f5124c.c(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            default:
                b((c.b) obj);
                break;
        }
    }

    public final void b(c.b bVar) {
        int i4 = this.f5078a;
        j0 j0Var = this.f5079b;
        switch (i4) {
            case 0:
                g0 g0Var = (g0) j0Var.f5146y.pollFirst();
                if (g0Var != null) {
                    String str = g0Var.f5115c;
                    r rVarC = j0Var.f5124c.c(str);
                    if (rVarC != null) {
                        rVarC.q(g0Var.f5116d, bVar.f676c, bVar.f677d);
                    } else {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                    }
                } else {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                }
                break;
            default:
                g0 g0Var2 = (g0) j0Var.f5146y.pollFirst();
                if (g0Var2 != null) {
                    String str2 = g0Var2.f5115c;
                    r rVarC2 = j0Var.f5124c.c(str2);
                    if (rVarC2 != null) {
                        rVarC2.q(g0Var2.f5116d, bVar.f676c, bVar.f677d);
                    } else {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    }
                } else {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                }
                break;
        }
    }

    public final void c(r rVar, g0.d dVar) {
        boolean z3;
        synchronized (dVar) {
            z3 = dVar.f1992a;
        }
        if (z3) {
            return;
        }
        j0 j0Var = this.f5079b;
        HashSet hashSet = (HashSet) j0Var.f5132k.get(rVar);
        if (hashSet != null && hashSet.remove(dVar) && hashSet.isEmpty()) {
            j0Var.f5132k.remove(rVar);
            if (rVar.f5226a < 5) {
                rVar.D();
                j0Var.f5134m.q(false);
                rVar.D = null;
                rVar.E = null;
                rVar.N = null;
                rVar.O.d(null);
                rVar.f5239n = false;
                j0Var.H(j0Var.f5136o, rVar);
            }
        }
    }

    public final void d(r rVar, g0.d dVar) {
        j0 j0Var = this.f5079b;
        if (j0Var.f5132k.get(rVar) == null) {
            j0Var.f5132k.put(rVar, new HashSet());
        }
        ((HashSet) j0Var.f5132k.get(rVar)).add(dVar);
    }
}
