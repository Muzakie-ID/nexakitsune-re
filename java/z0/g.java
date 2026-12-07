package z0;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5114e;

    public g(d1 d1Var, g0.d dVar, boolean z3, boolean z4) {
        Object objN;
        Object objL;
        super(d1Var, dVar);
        int i4 = d1Var.f5090a;
        r rVar = d1Var.f5092c;
        if (i4 == 2) {
            if (z3) {
                objL = rVar.l();
            } else {
                rVar.getClass();
                objL = null;
            }
            this.f5112c = objL;
            if (z3) {
                rVar.getClass();
            } else {
                rVar.getClass();
            }
            this.f5113d = true;
        } else {
            if (z3) {
                objN = rVar.n();
            } else {
                rVar.getClass();
                objN = null;
            }
            this.f5112c = objN;
            this.f5113d = true;
        }
        if (!z4) {
            this.f5114e = null;
        } else if (z3) {
            this.f5114e = rVar.o();
        } else {
            rVar.getClass();
            this.f5114e = null;
        }
    }

    public final z0 h(Object obj) {
        if (obj == null) {
            return null;
        }
        x0 x0Var = s0.f5257a;
        if (obj instanceof Transition) {
            return x0Var;
        }
        z0 z0Var = s0.f5258b;
        if (z0Var != null && z0Var.e(obj)) {
            return z0Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + ((d1) this.f1377a).f5092c + " is not a valid framework Transition or AndroidX Transition");
    }
}
