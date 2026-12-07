package u;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4617k = new int[2];

    public static void m(int[] iArr, int i4, int i5, int i6, int i7, float f4, int i8) {
        int i9 = i5 - i4;
        int i10 = i7 - i6;
        if (i8 != -1) {
            if (i8 == 0) {
                iArr[0] = (int) ((i10 * f4) + 0.5f);
                iArr[1] = i10;
                return;
            } else {
                if (i8 != 1) {
                    return;
                }
                iArr[0] = i9;
                iArr[1] = (int) ((i9 * f4) + 0.5f);
                return;
            }
        }
        int i11 = (int) ((i10 * f4) + 0.5f);
        int i12 = (int) ((i9 / f4) + 0.5f);
        if (i11 <= i9) {
            iArr[0] = i11;
            iArr[1] = i10;
        } else if (i12 <= i10) {
            iArr[0] = i9;
            iArr[1] = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0267  */
    /* JADX WARN: Code duplicated, block: B:120:0x0276  */
    @Override // u.d
    public final void a(d dVar) {
        int iG;
        int i4;
        int iG2;
        float f4;
        float f5;
        float f6;
        int i5;
        if (r.h.a(this.f4645j) == 3) {
            t.d dVar2 = this.f4637b;
            l(dVar2.I, dVar2.K, 0);
            return;
        }
        g gVar = this.f4640e;
        boolean z3 = gVar.f4612j;
        f fVar = this.f4643h;
        f fVar2 = this.f4644i;
        if (!z3 && this.f4639d == 3) {
            t.d dVar3 = this.f4637b;
            int i6 = dVar3.f4476r;
            if (i6 == 2) {
                t.d dVar4 = dVar3.T;
                if (dVar4 != null) {
                    g gVar2 = dVar4.f4449d.f4640e;
                    if (gVar2.f4612j) {
                        gVar.d((int) ((gVar2.f4609g * dVar3.f4481w) + 0.5f));
                    }
                }
            } else if (i6 == 3) {
                int i7 = dVar3.f4477s;
                if (i7 == 0 || i7 == 3) {
                    m mVar = dVar3.f4451e;
                    f fVar3 = mVar.f4643h;
                    f fVar4 = mVar.f4644i;
                    boolean z4 = dVar3.I.f4439f != null;
                    boolean z5 = dVar3.J.f4439f != null;
                    boolean z6 = dVar3.K.f4439f != null;
                    boolean z7 = dVar3.L.f4439f != null;
                    int i8 = dVar3.X;
                    if (z4 && z5 && z6 && z7) {
                        float f7 = dVar3.W;
                        boolean z8 = fVar3.f4612j;
                        int[] iArr = f4617k;
                        if (z8 && fVar4.f4612j) {
                            if (fVar.f4605c && fVar2.f4605c) {
                                m(iArr, ((f) fVar.f4614l.get(0)).f4609g + fVar.f4608f, ((f) fVar2.f4614l.get(0)).f4609g - fVar2.f4608f, fVar3.f4609g + fVar3.f4608f, fVar4.f4609g - fVar4.f4608f, f7, i8);
                                gVar.d(iArr[0]);
                                this.f4637b.f4451e.f4640e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z9 = fVar.f4612j;
                        ArrayList arrayList = fVar3.f4614l;
                        if (z9 && fVar2.f4612j) {
                            if (!fVar3.f4605c || !fVar4.f4605c) {
                                return;
                            }
                            m(iArr, fVar.f4609g + fVar.f4608f, fVar2.f4609g - fVar2.f4608f, ((f) arrayList.get(0)).f4609g + fVar3.f4608f, ((f) fVar4.f4614l.get(0)).f4609g - fVar4.f4608f, f7, i8);
                            gVar.d(iArr[0]);
                            this.f4637b.f4451e.f4640e.d(iArr[1]);
                        }
                        if (!fVar.f4605c || !fVar2.f4605c || !fVar3.f4605c || !fVar4.f4605c) {
                            return;
                        }
                        m(iArr, ((f) fVar.f4614l.get(0)).f4609g + fVar.f4608f, ((f) fVar2.f4614l.get(0)).f4609g - fVar2.f4608f, ((f) arrayList.get(0)).f4609g + fVar3.f4608f, ((f) fVar4.f4614l.get(0)).f4609g - fVar4.f4608f, f7, i8);
                        gVar.d(iArr[0]);
                        this.f4637b.f4451e.f4640e.d(iArr[1]);
                    } else if (z4 && z6) {
                        if (!fVar.f4605c || !fVar2.f4605c) {
                            return;
                        }
                        float f8 = dVar3.W;
                        int i9 = ((f) fVar.f4614l.get(0)).f4609g + fVar.f4608f;
                        int i10 = ((f) fVar2.f4614l.get(0)).f4609g - fVar2.f4608f;
                        if (i8 == -1 || i8 == 0) {
                            int iG3 = g(i10 - i9, 0);
                            int i11 = (int) ((iG3 * f8) + 0.5f);
                            int iG4 = g(i11, 1);
                            if (i11 != iG4) {
                                iG3 = (int) ((iG4 / f8) + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f4637b.f4451e.f4640e.d(iG4);
                        } else if (i8 == 1) {
                            int iG5 = g(i10 - i9, 0);
                            int i12 = (int) ((iG5 / f8) + 0.5f);
                            int iG6 = g(i12, 1);
                            if (i12 != iG6) {
                                iG5 = (int) ((iG6 * f8) + 0.5f);
                            }
                            gVar.d(iG5);
                            this.f4637b.f4451e.f4640e.d(iG6);
                        }
                    } else if (z5 && z7) {
                        if (!fVar3.f4605c || !fVar4.f4605c) {
                            return;
                        }
                        float f9 = dVar3.W;
                        int i13 = ((f) fVar3.f4614l.get(0)).f4609g + fVar3.f4608f;
                        int i14 = ((f) fVar4.f4614l.get(0)).f4609g - fVar4.f4608f;
                        if (i8 == -1) {
                            iG = g(i14 - i13, 1);
                            i4 = (int) ((iG / f9) + 0.5f);
                            iG2 = g(i4, 0);
                            if (i4 != iG2) {
                                iG = (int) ((iG2 * f9) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f4637b.f4451e.f4640e.d(iG);
                        } else if (i8 == 0) {
                            int iG7 = g(i14 - i13, 1);
                            int i15 = (int) ((iG7 * f9) + 0.5f);
                            int iG8 = g(i15, 0);
                            if (i15 != iG8) {
                                iG7 = (int) ((iG8 / f9) + 0.5f);
                            }
                            gVar.d(iG8);
                            this.f4637b.f4451e.f4640e.d(iG7);
                        } else if (i8 == 1) {
                            iG = g(i14 - i13, 1);
                            i4 = (int) ((iG / f9) + 0.5f);
                            iG2 = g(i4, 0);
                            if (i4 != iG2) {
                                iG = (int) ((iG2 * f9) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f4637b.f4451e.f4640e.d(iG);
                        }
                    }
                } else {
                    int i16 = dVar3.X;
                    if (i16 != -1) {
                        if (i16 == 0) {
                            f6 = dVar3.f4451e.f4640e.f4609g / dVar3.W;
                            i5 = (int) (f6 + 0.5f);
                        } else if (i16 != 1) {
                            i5 = 0;
                        } else {
                            f4 = dVar3.f4451e.f4640e.f4609g;
                            f5 = dVar3.W;
                        }
                        gVar.d(i5);
                    } else {
                        f4 = dVar3.f4451e.f4640e.f4609g;
                        f5 = dVar3.W;
                    }
                    f6 = f4 * f5;
                    i5 = (int) (f6 + 0.5f);
                    gVar.d(i5);
                }
            }
        }
        if (fVar.f4605c && fVar2.f4605c) {
            if (fVar.f4612j && fVar2.f4612j && gVar.f4612j) {
                return;
            }
            if (!gVar.f4612j && this.f4639d == 3) {
                t.d dVar5 = this.f4637b;
                if (dVar5.f4476r == 0 && !dVar5.y()) {
                    f fVar5 = (f) fVar.f4614l.get(0);
                    f fVar6 = (f) fVar2.f4614l.get(0);
                    int i17 = fVar5.f4609g + fVar.f4608f;
                    int i18 = fVar6.f4609g + fVar2.f4608f;
                    fVar.d(i17);
                    fVar2.d(i18);
                    gVar.d(i18 - i17);
                    return;
                }
            }
            if (!gVar.f4612j && this.f4639d == 3 && this.f4636a == 1 && fVar.f4614l.size() > 0 && fVar2.f4614l.size() > 0) {
                int iMin = Math.min((((f) fVar2.f4614l.get(0)).f4609g + fVar2.f4608f) - (((f) fVar.f4614l.get(0)).f4609g + fVar.f4608f), gVar.f4615m);
                t.d dVar6 = this.f4637b;
                int i19 = dVar6.f4480v;
                int iMax = Math.max(dVar6.f4479u, iMin);
                if (i19 > 0) {
                    iMax = Math.min(i19, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.f4612j) {
                f fVar7 = (f) fVar.f4614l.get(0);
                f fVar8 = (f) fVar2.f4614l.get(0);
                int i20 = fVar7.f4609g;
                int i21 = fVar.f4608f + i20;
                int i22 = fVar8.f4609g;
                int i23 = fVar2.f4608f + i22;
                float f10 = this.f4637b.f4450d0;
                if (fVar7 == fVar8) {
                    f10 = 0.5f;
                } else {
                    i20 = i21;
                    i22 = i23;
                }
                fVar.d((int) ((((i22 - i20) - gVar.f4609g) * f10) + i20 + 0.5f));
                fVar2.d(fVar.f4609g + gVar.f4609g);
            }
        }
    }

    @Override // u.p
    public final void d() {
        t.d dVar;
        t.d dVar2;
        int i4;
        t.d dVar3;
        t.d dVar4;
        int i5;
        t.d dVar5 = this.f4637b;
        boolean z3 = dVar5.f4443a;
        g gVar = this.f4640e;
        if (z3) {
            gVar.d(dVar5.r());
        }
        boolean z4 = gVar.f4612j;
        f fVar = this.f4644i;
        f fVar2 = this.f4643h;
        if (!z4) {
            t.d dVar6 = this.f4637b;
            int i6 = dVar6.f4474p0[0];
            this.f4639d = i6;
            if (i6 != 3) {
                if (i6 == 4 && (dVar4 = dVar6.T) != null && ((i5 = dVar4.f4474p0[0]) == 1 || i5 == 4)) {
                    int iR = (dVar4.r() - this.f4637b.I.e()) - this.f4637b.K.e();
                    p.b(fVar2, dVar4.f4449d.f4643h, this.f4637b.I.e());
                    p.b(fVar, dVar4.f4449d.f4644i, -this.f4637b.K.e());
                    gVar.d(iR);
                    return;
                }
                if (i6 == 1) {
                    gVar.d(dVar6.r());
                }
            }
        } else if (this.f4639d == 4 && (dVar2 = (dVar = this.f4637b).T) != null && ((i4 = dVar2.f4474p0[0]) == 1 || i4 == 4)) {
            p.b(fVar2, dVar2.f4449d.f4643h, dVar.I.e());
            p.b(fVar, dVar2.f4449d.f4644i, -this.f4637b.K.e());
            return;
        }
        if (gVar.f4612j) {
            t.d dVar7 = this.f4637b;
            if (dVar7.f4443a) {
                t.c[] cVarArr = dVar7.Q;
                t.c cVar = cVarArr[0];
                t.c cVar2 = cVar.f4439f;
                if (cVar2 != null && cVarArr[1].f4439f != null) {
                    if (dVar7.y()) {
                        fVar2.f4608f = this.f4637b.Q[0].e();
                        fVar.f4608f = -this.f4637b.Q[1].e();
                        return;
                    }
                    f fVarH = p.h(this.f4637b.Q[0]);
                    if (fVarH != null) {
                        p.b(fVar2, fVarH, this.f4637b.Q[0].e());
                    }
                    f fVarH2 = p.h(this.f4637b.Q[1]);
                    if (fVarH2 != null) {
                        p.b(fVar, fVarH2, -this.f4637b.Q[1].e());
                    }
                    fVar2.f4604b = true;
                    fVar.f4604b = true;
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = p.h(cVar);
                    if (fVarH3 != null) {
                        p.b(fVar2, fVarH3, this.f4637b.Q[0].e());
                        p.b(fVar, fVar2, gVar.f4609g);
                        return;
                    }
                    return;
                }
                t.c cVar3 = cVarArr[1];
                if (cVar3.f4439f != null) {
                    f fVarH4 = p.h(cVar3);
                    if (fVarH4 != null) {
                        p.b(fVar, fVarH4, -this.f4637b.Q[1].e());
                        p.b(fVar2, fVar, -gVar.f4609g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof t.i) || dVar7.T == null || dVar7.j(7).f4439f != null) {
                    return;
                }
                t.d dVar8 = this.f4637b;
                p.b(fVar2, dVar8.T.f4449d.f4643h, dVar8.s());
                p.b(fVar, fVar2, gVar.f4609g);
                return;
            }
        }
        if (this.f4639d == 3) {
            t.d dVar9 = this.f4637b;
            int i7 = dVar9.f4476r;
            if (i7 == 2) {
                t.d dVar10 = dVar9.T;
                if (dVar10 != null) {
                    g gVar2 = dVar10.f4451e.f4640e;
                    gVar.f4614l.add(gVar2);
                    gVar2.f4613k.add(gVar);
                    gVar.f4604b = true;
                    gVar.f4613k.add(fVar2);
                    gVar.f4613k.add(fVar);
                }
            } else if (i7 == 3) {
                if (dVar9.f4477s == 3) {
                    fVar2.f4603a = this;
                    fVar.f4603a = this;
                    m mVar = dVar9.f4451e;
                    mVar.f4643h.f4603a = this;
                    mVar.f4644i.f4603a = this;
                    gVar.f4603a = this;
                    if (dVar9.z()) {
                        gVar.f4614l.add(this.f4637b.f4451e.f4640e);
                        this.f4637b.f4451e.f4640e.f4613k.add(gVar);
                        m mVar2 = this.f4637b.f4451e;
                        mVar2.f4640e.f4603a = this;
                        gVar.f4614l.add(mVar2.f4643h);
                        gVar.f4614l.add(this.f4637b.f4451e.f4644i);
                        this.f4637b.f4451e.f4643h.f4613k.add(gVar);
                        this.f4637b.f4451e.f4644i.f4613k.add(gVar);
                    } else if (this.f4637b.y()) {
                        this.f4637b.f4451e.f4640e.f4614l.add(gVar);
                        gVar.f4613k.add(this.f4637b.f4451e.f4640e);
                    } else {
                        this.f4637b.f4451e.f4640e.f4614l.add(gVar);
                    }
                } else {
                    g gVar3 = dVar9.f4451e.f4640e;
                    gVar.f4614l.add(gVar3);
                    gVar3.f4613k.add(gVar);
                    this.f4637b.f4451e.f4643h.f4613k.add(gVar);
                    this.f4637b.f4451e.f4644i.f4613k.add(gVar);
                    gVar.f4604b = true;
                    gVar.f4613k.add(fVar2);
                    gVar.f4613k.add(fVar);
                    fVar2.f4614l.add(gVar);
                    fVar.f4614l.add(gVar);
                }
            }
        }
        t.d dVar11 = this.f4637b;
        t.c[] cVarArr2 = dVar11.Q;
        t.c cVar4 = cVarArr2[0];
        t.c cVar5 = cVar4.f4439f;
        if (cVar5 != null && cVarArr2[1].f4439f != null) {
            if (dVar11.y()) {
                fVar2.f4608f = this.f4637b.Q[0].e();
                fVar.f4608f = -this.f4637b.Q[1].e();
                return;
            }
            f fVarH5 = p.h(this.f4637b.Q[0]);
            f fVarH6 = p.h(this.f4637b.Q[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f4645j = 4;
            return;
        }
        if (cVar5 != null) {
            f fVarH7 = p.h(cVar4);
            if (fVarH7 != null) {
                p.b(fVar2, fVarH7, this.f4637b.Q[0].e());
                c(fVar, fVar2, 1, gVar);
                return;
            }
            return;
        }
        t.c cVar6 = cVarArr2[1];
        if (cVar6.f4439f != null) {
            f fVarH8 = p.h(cVar6);
            if (fVarH8 != null) {
                p.b(fVar, fVarH8, -this.f4637b.Q[1].e());
                c(fVar2, fVar, -1, gVar);
                return;
            }
            return;
        }
        if ((dVar11 instanceof t.i) || (dVar3 = dVar11.T) == null) {
            return;
        }
        p.b(fVar2, dVar3.f4449d.f4643h, dVar11.s());
        c(fVar, fVar2, 1, gVar);
    }

    @Override // u.p
    public final void e() {
        f fVar = this.f4643h;
        if (fVar.f4612j) {
            this.f4637b.Y = fVar.f4609g;
        }
    }

    @Override // u.p
    public final void f() {
        this.f4638c = null;
        this.f4643h.c();
        this.f4644i.c();
        this.f4640e.c();
        this.f4642g = false;
    }

    @Override // u.p
    public final boolean k() {
        return this.f4639d != 3 || this.f4637b.f4476r == 0;
    }

    public final void n() {
        this.f4642g = false;
        f fVar = this.f4643h;
        fVar.c();
        fVar.f4612j = false;
        f fVar2 = this.f4644i;
        fVar2.c();
        fVar2.f4612j = false;
        this.f4640e.f4612j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f4637b.f4458h0;
    }
}
