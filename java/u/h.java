package u;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4616a = new b();

    public static boolean a(t.d dVar) {
        int[] iArr = dVar.f4474p0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        t.d dVar2 = dVar.T;
        t.e eVar = dVar2 != null ? (t.e) dVar2 : null;
        if (eVar != null) {
            int i6 = eVar.f4474p0[0];
        }
        if (eVar != null) {
            int i7 = eVar.f4474p0[1];
        }
        boolean z3 = i4 == 1 || dVar.B() || i4 == 2 || (i4 == 3 && dVar.f4476r == 0 && dVar.W == 0.0f && dVar.u(0)) || (i4 == 3 && dVar.f4476r == 1 && dVar.v(0, dVar.r()));
        boolean z4 = i5 == 1 || dVar.C() || i5 == 2 || (i5 == 3 && dVar.f4477s == 0 && dVar.W == 0.0f && dVar.u(1)) || (i5 == 3 && dVar.f4477s == 1 && dVar.v(1, dVar.l()));
        if (dVar.W <= 0.0f || !(z3 || z4)) {
            return z3 && z4;
        }
        return true;
    }

    public static void b(int i4, t.d dVar, n nVar, boolean z3) {
        t.c cVar;
        t.c cVar2;
        t.c cVar3;
        t.c cVar4;
        if (dVar.f4467m) {
            return;
        }
        if (!(dVar instanceof t.e) && dVar.A() && a(dVar)) {
            t.e.W(dVar, nVar, new b());
        }
        t.c cVarJ = dVar.j(2);
        t.c cVarJ2 = dVar.j(4);
        int iD = cVarJ.d();
        int iD2 = cVarJ2.d();
        HashSet<t.c> hashSet = cVarJ.f4434a;
        char c4 = 0;
        if (hashSet != null && cVarJ.f4436c) {
            for (t.c cVar5 : hashSet) {
                t.d dVar2 = cVar5.f4437d;
                int i5 = i4 + 1;
                boolean zA = a(dVar2);
                if (dVar2.A() && zA) {
                    t.e.W(dVar2, nVar, new b());
                }
                t.c cVar6 = dVar2.I;
                t.c cVar7 = dVar2.K;
                char c5 = ((cVar5 == cVar6 && (cVar4 = cVar7.f4439f) != null && cVar4.f4436c) || (cVar5 == cVar7 && (cVar3 = cVar6.f4439f) != null && cVar3.f4436c)) ? (char) 1 : c4;
                int i6 = dVar2.f4474p0[c4];
                if (i6 != 3 || zA) {
                    if (!dVar2.A()) {
                        if (cVar5 == cVar6 && cVar7.f4439f == null) {
                            int iE = cVar6.e() + iD;
                            dVar2.K(iE, dVar2.r() + iE);
                            b(i5, dVar2, nVar, z3);
                        } else if (cVar5 == cVar7 && cVar6.f4439f == null) {
                            int iE2 = iD - cVar7.e();
                            dVar2.K(iE2 - dVar2.r(), iE2);
                            b(i5, dVar2, nVar, z3);
                        } else if (c5 != 0 && !dVar2.y()) {
                            c(i5, dVar2, nVar, z3);
                        }
                    }
                } else if (i6 == 3 && dVar2.f4480v >= 0 && dVar2.f4479u >= 0 && ((dVar2.f4456g0 == 8 || (dVar2.f4476r == 0 && dVar2.W == 0.0f)) && !dVar2.y() && !dVar2.F && c5 != 0 && !dVar2.y())) {
                    d(i5, dVar, nVar, dVar2, z3);
                }
                c4 = 0;
            }
        }
        if (dVar instanceof t.h) {
            return;
        }
        HashSet<t.c> hashSet2 = cVarJ2.f4434a;
        if (hashSet2 != null && cVarJ2.f4436c) {
            for (t.c cVar8 : hashSet2) {
                t.d dVar3 = cVar8.f4437d;
                int i7 = i4 + 1;
                boolean zA2 = a(dVar3);
                if (dVar3.A() && zA2) {
                    t.e.W(dVar3, nVar, new b());
                }
                t.c cVar9 = dVar3.I;
                t.c cVar10 = dVar3.K;
                boolean z4 = (cVar8 == cVar9 && (cVar2 = cVar10.f4439f) != null && cVar2.f4436c) || (cVar8 == cVar10 && (cVar = cVar9.f4439f) != null && cVar.f4436c);
                int i8 = dVar3.f4474p0[0];
                if (i8 != 3 || zA2) {
                    if (!dVar3.A()) {
                        if (cVar8 == cVar9 && cVar10.f4439f == null) {
                            int iE3 = cVar9.e() + iD2;
                            dVar3.K(iE3, dVar3.r() + iE3);
                            b(i7, dVar3, nVar, z3);
                        } else if (cVar8 == cVar10 && cVar9.f4439f == null) {
                            int iE4 = iD2 - cVar10.e();
                            dVar3.K(iE4 - dVar3.r(), iE4);
                            b(i7, dVar3, nVar, z3);
                        } else if (z4 && !dVar3.y()) {
                            c(i7, dVar3, nVar, z3);
                        }
                    }
                } else if (i8 == 3 && dVar3.f4480v >= 0 && dVar3.f4479u >= 0) {
                    if (dVar3.f4456g0 != 8) {
                        if (dVar3.f4476r == 0) {
                            if (dVar3.W == 0.0f) {
                            }
                        }
                    }
                    if (!dVar3.y() && !dVar3.F && z4 && !dVar3.y()) {
                        d(i7, dVar, nVar, dVar3, z3);
                    }
                }
            }
        }
        dVar.f4467m = true;
    }

    public static void c(int i4, t.d dVar, n nVar, boolean z3) {
        float f4 = dVar.f4450d0;
        t.c cVar = dVar.I;
        int iD = cVar.f4439f.d();
        t.c cVar2 = dVar.K;
        int iD2 = cVar2.f4439f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f4 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iR = dVar.r();
        int i5 = (iD2 - iD) - iR;
        if (iD > iD2) {
            i5 = (iD - iD2) - iR;
        }
        int i6 = ((int) (i5 > 0 ? (f4 * i5) + 0.5f : f4 * i5)) + iD;
        int i7 = i6 + iR;
        if (iD > iD2) {
            i7 = i6 - iR;
        }
        dVar.K(i6, i7);
        b(i4 + 1, dVar, nVar, z3);
    }

    public static void d(int i4, t.d dVar, n nVar, t.d dVar2, boolean z3) {
        float f4 = dVar2.f4450d0;
        t.c cVar = dVar2.I;
        int iE = cVar.e() + cVar.f4439f.d();
        t.c cVar2 = dVar2.K;
        int iD = cVar2.f4439f.d() - cVar2.e();
        if (iD >= iE) {
            int iR = dVar2.r();
            if (dVar2.f4456g0 != 8) {
                int i5 = dVar2.f4476r;
                if (i5 == 2) {
                    iR = (int) (dVar2.f4450d0 * 0.5f * (dVar instanceof t.e ? dVar.r() : dVar.T.r()));
                } else if (i5 == 0) {
                    iR = iD - iE;
                }
                iR = Math.max(dVar2.f4479u, iR);
                int i6 = dVar2.f4480v;
                if (i6 > 0) {
                    iR = Math.min(i6, iR);
                }
            }
            int i7 = iE + ((int) ((f4 * ((iD - iE) - iR)) + 0.5f));
            dVar2.K(i7, iR + i7);
            b(i4 + 1, dVar2, nVar, z3);
        }
    }

    public static void e(int i4, t.d dVar, n nVar) {
        float f4 = dVar.f4452e0;
        t.c cVar = dVar.J;
        int iD = cVar.f4439f.d();
        t.c cVar2 = dVar.L;
        int iD2 = cVar2.f4439f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f4 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iL = dVar.l();
        int i5 = (iD2 - iD) - iL;
        if (iD > iD2) {
            i5 = (iD - iD2) - iL;
        }
        int i6 = (int) (i5 > 0 ? (f4 * i5) + 0.5f : f4 * i5);
        int i7 = iD + i6;
        int i8 = i7 + iL;
        if (iD > iD2) {
            i7 = iD - i6;
            i8 = i7 - iL;
        }
        dVar.L(i7, i8);
        g(i4 + 1, dVar, nVar);
    }

    public static void f(int i4, t.d dVar, n nVar, t.d dVar2) {
        float f4 = dVar2.f4452e0;
        t.c cVar = dVar2.J;
        int iE = cVar.e() + cVar.f4439f.d();
        t.c cVar2 = dVar2.L;
        int iD = cVar2.f4439f.d() - cVar2.e();
        if (iD >= iE) {
            int iL = dVar2.l();
            if (dVar2.f4456g0 != 8) {
                int i5 = dVar2.f4477s;
                if (i5 == 2) {
                    iL = (int) (f4 * 0.5f * (dVar instanceof t.e ? dVar.l() : dVar.T.l()));
                } else if (i5 == 0) {
                    iL = iD - iE;
                }
                iL = Math.max(dVar2.f4482x, iL);
                int i6 = dVar2.f4483y;
                if (i6 > 0) {
                    iL = Math.min(i6, iL);
                }
            }
            int i7 = iE + ((int) ((f4 * ((iD - iE) - iL)) + 0.5f));
            dVar2.L(i7, iL + i7);
            g(i4 + 1, dVar2, nVar);
        }
    }

    public static void g(int i4, t.d dVar, n nVar) {
        t.c cVar;
        t.c cVar2;
        t.c cVar3;
        t.c cVar4;
        t.c cVar5;
        if (dVar.f4469n) {
            return;
        }
        if (!(dVar instanceof t.e) && dVar.A() && a(dVar)) {
            t.e.W(dVar, nVar, new b());
        }
        t.c cVarJ = dVar.j(3);
        t.c cVarJ2 = dVar.j(5);
        int iD = cVarJ.d();
        int iD2 = cVarJ2.d();
        HashSet<t.c> hashSet = cVarJ.f4434a;
        if (hashSet != null && cVarJ.f4436c) {
            for (t.c cVar6 : hashSet) {
                t.d dVar2 = cVar6.f4437d;
                int i5 = i4 + 1;
                boolean zA = a(dVar2);
                if (dVar2.A() && zA) {
                    t.e.W(dVar2, nVar, new b());
                }
                t.c cVar7 = dVar2.J;
                t.c cVar8 = dVar2.L;
                boolean z3 = (cVar6 == cVar7 && (cVar5 = cVar8.f4439f) != null && cVar5.f4436c) || (cVar6 == cVar8 && (cVar4 = cVar7.f4439f) != null && cVar4.f4436c);
                int i6 = dVar2.f4474p0[1];
                if (i6 != 3 || zA) {
                    if (!dVar2.A()) {
                        if (cVar6 == cVar7 && cVar8.f4439f == null) {
                            int iE = cVar7.e() + iD;
                            dVar2.L(iE, dVar2.l() + iE);
                            g(i5, dVar2, nVar);
                        } else if (cVar6 == cVar8 && cVar7.f4439f == null) {
                            int iE2 = iD - cVar8.e();
                            dVar2.L(iE2 - dVar2.l(), iE2);
                            g(i5, dVar2, nVar);
                        } else if (z3 && !dVar2.z()) {
                            e(i5, dVar2, nVar);
                        }
                    }
                } else if (i6 == 3 && dVar2.f4483y >= 0 && dVar2.f4482x >= 0 && (dVar2.f4456g0 == 8 || (dVar2.f4477s == 0 && dVar2.W == 0.0f))) {
                    if (!dVar2.z() && !dVar2.F && z3 && !dVar2.z()) {
                        f(i5, dVar, nVar, dVar2);
                    }
                }
            }
        }
        if (dVar instanceof t.h) {
            return;
        }
        HashSet<t.c> hashSet2 = cVarJ2.f4434a;
        if (hashSet2 != null && cVarJ2.f4436c) {
            for (t.c cVar9 : hashSet2) {
                t.d dVar3 = cVar9.f4437d;
                int i7 = i4 + 1;
                boolean zA2 = a(dVar3);
                if (dVar3.A() && zA2) {
                    t.e.W(dVar3, nVar, new b());
                }
                t.c cVar10 = dVar3.J;
                t.c cVar11 = dVar3.L;
                boolean z4 = (cVar9 == cVar10 && (cVar3 = cVar11.f4439f) != null && cVar3.f4436c) || (cVar9 == cVar11 && (cVar2 = cVar10.f4439f) != null && cVar2.f4436c);
                int i8 = dVar3.f4474p0[1];
                if (i8 != 3 || zA2) {
                    if (!dVar3.A()) {
                        if (cVar9 == cVar10 && cVar11.f4439f == null) {
                            int iE3 = cVar10.e() + iD2;
                            dVar3.L(iE3, dVar3.l() + iE3);
                            g(i7, dVar3, nVar);
                        } else if (cVar9 == cVar11 && cVar10.f4439f == null) {
                            int iE4 = iD2 - cVar11.e();
                            dVar3.L(iE4 - dVar3.l(), iE4);
                            g(i7, dVar3, nVar);
                        } else if (z4 && !dVar3.z()) {
                            e(i7, dVar3, nVar);
                        }
                    }
                } else if (i8 == 3 && dVar3.f4483y >= 0 && dVar3.f4482x >= 0) {
                    if (dVar3.f4456g0 != 8) {
                        if (dVar3.f4477s == 0) {
                            if (dVar3.W == 0.0f) {
                            }
                        }
                    }
                    if (!dVar3.z() && !dVar3.F && z4 && !dVar3.z()) {
                        f(i7, dVar, nVar, dVar3);
                    }
                }
            }
        }
        t.c cVarJ3 = dVar.j(6);
        if (cVarJ3.f4434a != null && cVarJ3.f4436c) {
            int iD3 = cVarJ3.d();
            for (t.c cVar12 : cVarJ3.f4434a) {
                t.d dVar4 = cVar12.f4437d;
                int i9 = i4 + 1;
                boolean zA3 = a(dVar4);
                if (dVar4.A() && zA3) {
                    t.e.W(dVar4, nVar, new b());
                }
                if (dVar4.f4474p0[1] != 3 || zA3) {
                    if (!dVar4.A() && cVar12 == (cVar = dVar4.M)) {
                        int iE5 = cVar12.e() + iD3;
                        if (dVar4.E) {
                            int i10 = iE5 - dVar4.f4444a0;
                            int i11 = dVar4.V + i10;
                            dVar4.Z = i10;
                            dVar4.J.l(i10);
                            dVar4.L.l(i11);
                            cVar.l(iE5);
                            dVar4.f4465l = true;
                        }
                        g(i9, dVar4, nVar);
                    }
                }
            }
        }
        dVar.f4469n = true;
    }
}
