package z0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5252c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5255f;

    public r0(h hVar, ArrayList arrayList, d1 d1Var) {
        this.f5255f = hVar;
        this.f5253d = arrayList;
        this.f5254e = d1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f5252c;
        Object obj = this.f5255f;
        Object obj2 = this.f5254e;
        Object obj3 = this.f5253d;
        switch (i4) {
            case 0:
                ((c0) obj3).c((r) obj2, (g0.d) obj);
                break;
            case 1:
                ((c0) obj3).c((r) obj2, (g0.d) obj);
                break;
            default:
                List list = (List) obj3;
                d1 d1Var = (d1) obj2;
                if (list.contains(d1Var)) {
                    list.remove(d1Var);
                    ((h) obj).getClass();
                    androidx.lifecycle.x.a(d1Var.f5090a, d1Var.f5092c.E);
                }
                break;
        }
    }
}
