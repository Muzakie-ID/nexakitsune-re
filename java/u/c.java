package u;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4594l;

    public c(int i4, t.d dVar) {
        t.d dVar2;
        super(dVar);
        this.f4593k = new ArrayList();
        this.f4641f = i4;
        t.d dVar3 = this.f4637b;
        t.d dVarN = dVar3.n(i4);
        while (true) {
            dVar2 = dVar3;
            dVar3 = dVarN;
            if (dVar3 == null) {
                break;
            } else {
                dVarN = dVar3.n(this.f4641f);
            }
        }
        this.f4637b = dVar2;
        int i5 = this.f4641f;
        p pVar = i5 == 0 ? dVar2.f4449d : i5 == 1 ? dVar2.f4451e : null;
        ArrayList<p> arrayList = this.f4593k;
        arrayList.add(pVar);
        t.d dVarM = dVar2.m(this.f4641f);
        while (dVarM != null) {
            int i6 = this.f4641f;
            arrayList.add(i6 == 0 ? dVarM.f4449d : i6 == 1 ? dVarM.f4451e : null);
            dVarM = dVarM.m(this.f4641f);
        }
        for (p pVar2 : arrayList) {
            int i7 = this.f4641f;
            if (i7 == 0) {
                pVar2.f4637b.f4445b = this;
            } else if (i7 == 1) {
                pVar2.f4637b.f4447c = this;
            }
        }
        if (this.f4641f == 0 && ((t.e) this.f4637b.T).f4489v0 && arrayList.size() > 1) {
            this.f4637b = ((p) arrayList.get(arrayList.size() - 1)).f4637b;
        }
        this.f4594l = this.f4641f == 0 ? this.f4637b.f4460i0 : this.f4637b.f4462j0;
    }

    /* JADX WARN: Code duplicated, block: B:295:0x00e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    @Override // u.d
    public final void a(d dVar) {
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        int i10;
        boolean z3;
        ArrayList arrayList2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f5;
        f fVar = this.f4643h;
        if (fVar.f4612j) {
            f fVar2 = this.f4644i;
            if (fVar2.f4612j) {
                t.d dVar2 = this.f4637b.T;
                boolean z4 = dVar2 instanceof t.e ? ((t.e) dVar2).f4489v0 : false;
                int i19 = fVar2.f4609g - fVar.f4609g;
                ArrayList arrayList3 = this.f4593k;
                int size = arrayList3.size();
                int i20 = 0;
                while (true) {
                    i4 = -1;
                    i5 = 8;
                    if (i20 >= size) {
                        i20 = -1;
                        break;
                    } else if (((p) arrayList3.get(i20)).f4637b.f4456g0 != 8) {
                        break;
                    } else {
                        i20++;
                    }
                }
                int i21 = size - 1;
                for (int i22 = i21; i22 >= 0; i22--) {
                    if (((p) arrayList3.get(i22)).f4637b.f4456g0 != 8) {
                        i4 = i22;
                        break;
                    }
                }
                int i23 = 0;
                while (true) {
                    if (i23 >= 2) {
                        arrayList = arrayList3;
                        i6 = i20;
                        i7 = 0;
                        i8 = 0;
                        i9 = 0;
                        f4 = 0.0f;
                        break;
                    }
                    int i24 = 0;
                    i9 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    f4 = 0.0f;
                    while (i24 < size) {
                        p pVar = (p) arrayList3.get(i24);
                        t.d dVar3 = pVar.f4637b;
                        ArrayList arrayList4 = arrayList3;
                        if (dVar3.f4456g0 == i5) {
                            i17 = i20;
                        } else {
                            i26++;
                            if (i24 > 0 && i24 >= i20) {
                                i9 += pVar.f4643h.f4608f;
                            }
                            g gVar = pVar.f4640e;
                            int i27 = gVar.f4609g;
                            i17 = i20;
                            boolean z5 = pVar.f4639d != 3;
                            if (z5) {
                                int i28 = this.f4641f;
                                if (i28 == 0 && !dVar3.f4449d.f4640e.f4612j) {
                                    return;
                                }
                                if (i28 == 1 && !dVar3.f4451e.f4640e.f4612j) {
                                    return;
                                }
                            } else {
                                if (pVar.f4636a == 1 && i23 == 0) {
                                    i18 = gVar.f4615m;
                                    i25++;
                                } else {
                                    if (gVar.f4612j) {
                                        i18 = i27;
                                    }
                                    if (z5) {
                                        i9 += i18;
                                    } else {
                                        i25++;
                                        f5 = dVar3.f4464k0[this.f4641f];
                                        if (f5 >= 0.0f) {
                                            f4 += f5;
                                        }
                                    }
                                    if (i24 >= i21 && i24 < i4) {
                                        i9 += -pVar.f4644i.f4608f;
                                    }
                                }
                                z5 = true;
                                if (z5) {
                                    i25++;
                                    f5 = dVar3.f4464k0[this.f4641f];
                                    if (f5 >= 0.0f) {
                                        f4 += f5;
                                    }
                                } else {
                                    i9 += i18;
                                }
                                if (i24 >= i21) {
                                }
                            }
                            i18 = i27;
                            if (z5) {
                                i25++;
                                f5 = dVar3.f4464k0[this.f4641f];
                                if (f5 >= 0.0f) {
                                    f4 += f5;
                                }
                            } else {
                                i9 += i18;
                            }
                            if (i24 >= i21) {
                            }
                        }
                        i24++;
                        arrayList3 = arrayList4;
                        i20 = i17;
                        i5 = 8;
                    }
                    arrayList = arrayList3;
                    i6 = i20;
                    if (i9 < i19 || i25 == 0) {
                        i7 = i25;
                        i8 = i26;
                        break;
                    } else {
                        i23++;
                        arrayList3 = arrayList;
                        i20 = i6;
                        i5 = 8;
                    }
                }
                int i29 = fVar.f4609g;
                if (z4) {
                    i29 = fVar2.f4609g;
                }
                if (i9 > i19) {
                    i29 = z4 ? i29 + ((int) (((i9 - i19) / 2.0f) + 0.5f)) : i29 - ((int) (((i9 - i19) / 2.0f) + 0.5f));
                }
                if (i7 > 0) {
                    float f6 = i19 - i9;
                    int i30 = (int) ((f6 / i7) + 0.5f);
                    int i31 = 0;
                    int i32 = 0;
                    while (i31 < size) {
                        ArrayList arrayList5 = arrayList;
                        p pVar2 = (p) arrayList5.get(i31);
                        int i33 = i30;
                        t.d dVar4 = pVar2.f4637b;
                        int i34 = i9;
                        int i35 = i29;
                        if (dVar4.f4456g0 != 8 && pVar2.f4639d == 3) {
                            g gVar2 = pVar2.f4640e;
                            if (gVar2.f4612j) {
                                z4 = z4;
                            } else {
                                int i36 = f4 > 0.0f ? (int) (((dVar4.f4464k0[this.f4641f] * f6) / f4) + 0.5f) : i33;
                                if (this.f4641f == 0) {
                                    i15 = dVar4.f4480v;
                                    i16 = dVar4.f4479u;
                                } else {
                                    i15 = dVar4.f4483y;
                                    i16 = dVar4.f4482x;
                                }
                                int iMax = Math.max(i16, pVar2.f4636a == 1 ? Math.min(i36, gVar2.f4615m) : i36);
                                if (i15 > 0) {
                                    iMax = Math.min(i15, iMax);
                                }
                                if (iMax != i36) {
                                    i32++;
                                    i36 = iMax;
                                }
                                gVar2.d(i36);
                            }
                        } else {
                            z4 = z4;
                        }
                        i31++;
                        i30 = i33;
                        i9 = i34;
                        i29 = i35;
                        z4 = z4;
                        f6 = f6;
                        arrayList = arrayList5;
                    }
                    i10 = i29;
                    z3 = z4;
                    arrayList2 = arrayList;
                    int i37 = i9;
                    if (i32 > 0) {
                        i7 -= i32;
                        int i38 = 0;
                        i9 = 0;
                        while (i38 < size) {
                            p pVar3 = (p) arrayList2.get(i38);
                            if (pVar3.f4637b.f4456g0 == 8) {
                                i14 = i6;
                            } else {
                                i14 = i6;
                                if (i38 > 0 && i38 >= i14) {
                                    i9 += pVar3.f4643h.f4608f;
                                }
                                i9 += pVar3.f4640e.f4609g;
                                if (i38 < i21 && i38 < i4) {
                                    i9 += -pVar3.f4644i.f4608f;
                                }
                            }
                            i38++;
                            i6 = i14;
                        }
                        i11 = i6;
                    } else {
                        i11 = i6;
                        i9 = i37;
                    }
                    i13 = 2;
                    if (this.f4594l == 2 && i32 == 0) {
                        i12 = 0;
                        this.f4594l = 0;
                    } else {
                        i12 = 0;
                    }
                } else {
                    i10 = i29;
                    z3 = z4;
                    arrayList2 = arrayList;
                    i11 = i6;
                    i12 = 0;
                    i13 = 2;
                }
                if (i9 > i19) {
                    this.f4594l = i13;
                }
                if (i8 > 0 && i7 == 0 && i11 == i4) {
                    this.f4594l = i13;
                }
                int i39 = this.f4594l;
                if (i39 == 1) {
                    int i40 = i8 > 1 ? (i19 - i9) / (i8 - 1) : i8 == 1 ? (i19 - i9) / 2 : i12;
                    if (i7 > 0) {
                        i40 = i12;
                    }
                    int i41 = i10;
                    for (int i42 = i12; i42 < size; i42++) {
                        p pVar4 = (p) arrayList2.get(z3 ? size - (i42 + 1) : i42);
                        int i43 = pVar4.f4637b.f4456g0;
                        f fVar3 = pVar4.f4644i;
                        f fVar4 = pVar4.f4643h;
                        if (i43 == 8) {
                            fVar4.d(i41);
                            fVar3.d(i41);
                        } else {
                            if (i42 > 0) {
                                i41 = z3 ? i41 - i40 : i41 + i40;
                            }
                            if (i42 > 0 && i42 >= i11) {
                                i41 = z3 ? i41 - fVar4.f4608f : i41 + fVar4.f4608f;
                            }
                            if (z3) {
                                fVar3.d(i41);
                            } else {
                                fVar4.d(i41);
                            }
                            g gVar3 = pVar4.f4640e;
                            int i44 = gVar3.f4609g;
                            if (pVar4.f4639d == 3 && pVar4.f4636a == 1) {
                                i44 = gVar3.f4615m;
                            }
                            i41 = z3 ? i41 - i44 : i41 + i44;
                            if (z3) {
                                fVar4.d(i41);
                            } else {
                                fVar3.d(i41);
                            }
                            pVar4.f4642g = true;
                            if (i42 < i21 && i42 < i4) {
                                i41 = z3 ? i41 - (-fVar3.f4608f) : i41 + (-fVar3.f4608f);
                            }
                        }
                    }
                    return;
                }
                if (i39 == 0) {
                    int i45 = (i19 - i9) / (i8 + 1);
                    if (i7 > 0) {
                        i45 = i12;
                    }
                    int i46 = i10;
                    for (int i47 = i12; i47 < size; i47++) {
                        p pVar5 = (p) arrayList2.get(z3 ? size - (i47 + 1) : i47);
                        int i48 = pVar5.f4637b.f4456g0;
                        f fVar5 = pVar5.f4644i;
                        f fVar6 = pVar5.f4643h;
                        if (i48 == 8) {
                            fVar6.d(i46);
                            fVar5.d(i46);
                        } else {
                            int i49 = z3 ? i46 - i45 : i46 + i45;
                            if (i47 > 0 && i47 >= i11) {
                                i49 = z3 ? i49 - fVar6.f4608f : i49 + fVar6.f4608f;
                            }
                            if (z3) {
                                fVar5.d(i49);
                            } else {
                                fVar6.d(i49);
                            }
                            g gVar4 = pVar5.f4640e;
                            int iMin = gVar4.f4609g;
                            if (pVar5.f4639d == 3 && pVar5.f4636a == 1) {
                                iMin = Math.min(iMin, gVar4.f4615m);
                            }
                            i46 = z3 ? i49 - iMin : i49 + iMin;
                            if (z3) {
                                fVar6.d(i46);
                            } else {
                                fVar5.d(i46);
                            }
                            if (i47 < i21 && i47 < i4) {
                                i46 = z3 ? i46 - (-fVar5.f4608f) : i46 + (-fVar5.f4608f);
                            }
                        }
                    }
                    return;
                }
                if (i39 == 2) {
                    float f7 = this.f4641f == 0 ? this.f4637b.f4450d0 : this.f4637b.f4452e0;
                    if (z3) {
                        f7 = 1.0f - f7;
                    }
                    int i50 = (int) (((i19 - i9) * f7) + 0.5f);
                    if (i50 < 0 || i7 > 0) {
                        i50 = i12;
                    }
                    int i51 = z3 ? i10 - i50 : i10 + i50;
                    for (int i52 = i12; i52 < size; i52++) {
                        p pVar6 = (p) arrayList2.get(z3 ? size - (i52 + 1) : i52);
                        int i53 = pVar6.f4637b.f4456g0;
                        f fVar7 = pVar6.f4644i;
                        f fVar8 = pVar6.f4643h;
                        if (i53 == 8) {
                            fVar8.d(i51);
                            fVar7.d(i51);
                        } else {
                            if (i52 > 0 && i52 >= i11) {
                                i51 = z3 ? i51 - fVar8.f4608f : i51 + fVar8.f4608f;
                            }
                            if (z3) {
                                fVar7.d(i51);
                            } else {
                                fVar8.d(i51);
                            }
                            g gVar5 = pVar6.f4640e;
                            int i54 = gVar5.f4609g;
                            if (pVar6.f4639d == 3 && pVar6.f4636a == 1) {
                                i54 = gVar5.f4615m;
                            }
                            i51 = z3 ? i51 - i54 : i51 + i54;
                            if (z3) {
                                fVar8.d(i51);
                            } else {
                                fVar7.d(i51);
                            }
                            if (i52 < i21 && i52 < i4) {
                                i51 = z3 ? i51 - (-fVar7.f4608f) : i51 + (-fVar7.f4608f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // u.p
    public final void d() {
        ArrayList arrayList = this.f4593k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        t.d dVar = ((p) arrayList.get(0)).f4637b;
        t.d dVar2 = ((p) arrayList.get(size - 1)).f4637b;
        int i4 = this.f4641f;
        f fVar = this.f4644i;
        f fVar2 = this.f4643h;
        if (i4 == 0) {
            t.c cVar = dVar.I;
            t.c cVar2 = dVar2.K;
            f fVarI = p.i(cVar, 0);
            int iE = cVar.e();
            t.d dVarM = m();
            if (dVarM != null) {
                iE = dVarM.I.e();
            }
            if (fVarI != null) {
                p.b(fVar2, fVarI, iE);
            }
            f fVarI2 = p.i(cVar2, 0);
            int iE2 = cVar2.e();
            t.d dVarN = n();
            if (dVarN != null) {
                iE2 = dVarN.K.e();
            }
            if (fVarI2 != null) {
                p.b(fVar, fVarI2, -iE2);
            }
        } else {
            t.c cVar3 = dVar.J;
            t.c cVar4 = dVar2.L;
            f fVarI3 = p.i(cVar3, 1);
            int iE3 = cVar3.e();
            t.d dVarM2 = m();
            if (dVarM2 != null) {
                iE3 = dVarM2.J.e();
            }
            if (fVarI3 != null) {
                p.b(fVar2, fVarI3, iE3);
            }
            f fVarI4 = p.i(cVar4, 1);
            int iE4 = cVar4.e();
            t.d dVarN2 = n();
            if (dVarN2 != null) {
                iE4 = dVarN2.L.e();
            }
            if (fVarI4 != null) {
                p.b(fVar, fVarI4, -iE4);
            }
        }
        fVar2.f4603a = this;
        fVar.f4603a = this;
    }

    @Override // u.p
    public final void e() {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f4593k;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i4)).e();
            i4++;
        }
    }

    @Override // u.p
    public final void f() {
        this.f4638c = null;
        Iterator it = this.f4593k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
    }

    @Override // u.p
    public final long j() {
        ArrayList arrayList = this.f4593k;
        int size = arrayList.size();
        long j4 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            p pVar = (p) arrayList.get(i4);
            j4 = ((long) pVar.f4644i.f4608f) + pVar.j() + j4 + ((long) pVar.f4643h.f4608f);
        }
        return j4;
    }

    @Override // u.p
    public final boolean k() {
        ArrayList arrayList = this.f4593k;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!((p) arrayList.get(i4)).k()) {
                return false;
            }
        }
        return true;
    }

    public final t.d m() {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f4593k;
            if (i4 >= arrayList.size()) {
                return null;
            }
            t.d dVar = ((p) arrayList.get(i4)).f4637b;
            if (dVar.f4456g0 != 8) {
                return dVar;
            }
            i4++;
        }
    }

    public final t.d n() {
        ArrayList arrayList = this.f4593k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t.d dVar = ((p) arrayList.get(size)).f4637b;
            if (dVar.f4456g0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f4641f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f4593k) {
            sb.append("<");
            sb.append(pVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
