package t;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f4522q0 = -1.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4523r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4524s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public c f4525t0 = this.J;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4526u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4527v0;

    public h() {
        this.R.clear();
        this.R.add(this.f4525t0);
        int length = this.Q.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.Q[i4] = this.f4525t0;
        }
    }

    @Override // t.d
    public final boolean B() {
        return this.f4527v0;
    }

    @Override // t.d
    public final boolean C() {
        return this.f4527v0;
    }

    @Override // t.d
    public final void R(r.d dVar, boolean z3) {
        if (this.T == null) {
            return;
        }
        c cVar = this.f4525t0;
        dVar.getClass();
        int iN = r.d.n(cVar);
        if (this.f4526u0 == 1) {
            this.Y = iN;
            this.Z = 0;
            M(this.T.l());
            P(0);
            return;
        }
        this.Y = 0;
        this.Z = iN;
        P(this.T.r());
        M(0);
    }

    public final void S(int i4) {
        this.f4525t0.l(i4);
        this.f4527v0 = true;
    }

    public final void T(int i4) {
        if (this.f4526u0 == i4) {
            return;
        }
        this.f4526u0 = i4;
        ArrayList arrayList = this.R;
        arrayList.clear();
        if (this.f4526u0 == 1) {
            this.f4525t0 = this.I;
        } else {
            this.f4525t0 = this.J;
        }
        arrayList.add(this.f4525t0);
        c[] cVarArr = this.Q;
        int length = cVarArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            cVarArr[i5] = this.f4525t0;
        }
    }

    @Override // t.d
    public final void c(r.d dVar, boolean z3) {
        e eVar = (e) this.T;
        if (eVar == null) {
            return;
        }
        Object objJ = eVar.j(2);
        Object objJ2 = eVar.j(4);
        d dVar2 = this.T;
        boolean z4 = dVar2 != null && dVar2.f4474p0[0] == 2;
        if (this.f4526u0 == 0) {
            objJ = eVar.j(3);
            objJ2 = eVar.j(5);
            d dVar3 = this.T;
            z4 = dVar3 != null && dVar3.f4474p0[1] == 2;
        }
        if (this.f4527v0) {
            c cVar = this.f4525t0;
            if (cVar.f4436c) {
                r.i iVarK = dVar.k(cVar);
                dVar.d(iVarK, this.f4525t0.d());
                if (this.f4523r0 != -1) {
                    if (z4) {
                        dVar.f(dVar.k(objJ2), iVarK, 0, 5);
                    }
                } else if (this.f4524s0 != -1 && z4) {
                    r.i iVarK2 = dVar.k(objJ2);
                    dVar.f(iVarK, dVar.k(objJ), 0, 5);
                    dVar.f(iVarK2, iVarK, 0, 5);
                }
                this.f4527v0 = false;
                return;
            }
        }
        if (this.f4523r0 != -1) {
            r.i iVarK3 = dVar.k(this.f4525t0);
            dVar.e(iVarK3, dVar.k(objJ), this.f4523r0, 8);
            if (z4) {
                dVar.f(dVar.k(objJ2), iVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f4524s0 != -1) {
            r.i iVarK4 = dVar.k(this.f4525t0);
            r.i iVarK5 = dVar.k(objJ2);
            dVar.e(iVarK4, iVarK5, -this.f4524s0, 8);
            if (z4) {
                dVar.f(iVarK4, dVar.k(objJ), 0, 5);
                dVar.f(iVarK5, iVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f4522q0 != -1.0f) {
            r.i iVarK6 = dVar.k(this.f4525t0);
            r.i iVarK7 = dVar.k(objJ2);
            float f4 = this.f4522q0;
            r.c cVarL = dVar.l();
            cVarL.f4274d.d(iVarK6, -1.0f);
            cVarL.f4274d.d(iVarK7, f4);
            dVar.c(cVarL);
        }
    }

    @Override // t.d
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0011  */
    /* JADX WARN: Code duplicated, block: B:15:0x0015  */
    /* JADX WARN: Code duplicated, block: B:17:0x0018  */
    /* JADX WARN: Code duplicated, block: B:19:0x001c  */
    @Override // t.d
    public final c j(int i4) {
        if (i4 == 0) {
            throw null;
        }
        int i5 = i4 - 1;
        if (i5 == 1) {
            if (this.f4526u0 == 1) {
                return this.f4525t0;
            }
        } else if (i5 == 2) {
            if (this.f4526u0 == 0) {
                return this.f4525t0;
            }
        } else if (i5 != 3) {
            if (i5 == 4) {
                if (this.f4526u0 == 0) {
                    return this.f4525t0;
                }
            }
        } else if (this.f4526u0 == 1) {
            return this.f4525t0;
        }
        return null;
    }
}
