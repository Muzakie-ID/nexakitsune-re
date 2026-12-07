package u;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f4620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f4621l;

    @Override // u.d
    public final void a(d dVar) {
        float f4;
        float f5;
        float f6;
        int i4;
        if (r.h.a(this.f4645j) == 3) {
            t.d dVar2 = this.f4637b;
            l(dVar2.J, dVar2.L, 1);
            return;
        }
        g gVar = this.f4640e;
        if (gVar.f4605c && !gVar.f4612j && this.f4639d == 3) {
            t.d dVar3 = this.f4637b;
            int i5 = dVar3.f4477s;
            if (i5 == 2) {
                t.d dVar4 = dVar3.T;
                if (dVar4 != null) {
                    g gVar2 = dVar4.f4451e.f4640e;
                    if (gVar2.f4612j) {
                        gVar.d((int) ((gVar2.f4609g * dVar3.f4484z) + 0.5f));
                    }
                }
            } else if (i5 == 3) {
                g gVar3 = dVar3.f4449d.f4640e;
                if (gVar3.f4612j) {
                    int i6 = dVar3.X;
                    if (i6 != -1) {
                        if (i6 == 0) {
                            f6 = gVar3.f4609g * dVar3.W;
                            i4 = (int) (f6 + 0.5f);
                        } else if (i6 != 1) {
                            i4 = 0;
                        } else {
                            f4 = gVar3.f4609g;
                            f5 = dVar3.W;
                        }
                        gVar.d(i4);
                    } else {
                        f4 = gVar3.f4609g;
                        f5 = dVar3.W;
                    }
                    f6 = f4 / f5;
                    i4 = (int) (f6 + 0.5f);
                    gVar.d(i4);
                }
            }
        }
        f fVar = this.f4643h;
        if (fVar.f4605c) {
            f fVar2 = this.f4644i;
            if (fVar2.f4605c) {
                if (fVar.f4612j && fVar2.f4612j && gVar.f4612j) {
                    return;
                }
                if (!gVar.f4612j && this.f4639d == 3) {
                    t.d dVar5 = this.f4637b;
                    if (dVar5.f4476r == 0 && !dVar5.z()) {
                        f fVar3 = (f) fVar.f4614l.get(0);
                        f fVar4 = (f) fVar2.f4614l.get(0);
                        int i7 = fVar3.f4609g + fVar.f4608f;
                        int i8 = fVar4.f4609g + fVar2.f4608f;
                        fVar.d(i7);
                        fVar2.d(i8);
                        gVar.d(i8 - i7);
                        return;
                    }
                }
                if (!gVar.f4612j && this.f4639d == 3 && this.f4636a == 1 && fVar.f4614l.size() > 0 && fVar2.f4614l.size() > 0) {
                    f fVar5 = (f) fVar.f4614l.get(0);
                    int i9 = (((f) fVar2.f4614l.get(0)).f4609g + fVar2.f4608f) - (fVar5.f4609g + fVar.f4608f);
                    int i10 = gVar.f4615m;
                    if (i9 < i10) {
                        gVar.d(i9);
                    } else {
                        gVar.d(i10);
                    }
                }
                if (gVar.f4612j && fVar.f4614l.size() > 0 && fVar2.f4614l.size() > 0) {
                    f fVar6 = (f) fVar.f4614l.get(0);
                    f fVar7 = (f) fVar2.f4614l.get(0);
                    int i11 = fVar6.f4609g;
                    int i12 = fVar.f4608f + i11;
                    int i13 = fVar7.f4609g;
                    int i14 = fVar2.f4608f + i13;
                    float f7 = this.f4637b.f4452e0;
                    if (fVar6 == fVar7) {
                        f7 = 0.5f;
                    } else {
                        i11 = i12;
                        i13 = i14;
                    }
                    fVar.d((int) ((((i13 - i11) - gVar.f4609g) * f7) + i11 + 0.5f));
                    fVar2.d(fVar.f4609g + gVar.f4609g);
                }
            }
        }
    }

    @Override // u.p
    public final void d() {
        t.d dVar;
        t.d dVar2;
        t.d dVar3;
        t.d dVar4;
        t.d dVar5 = this.f4637b;
        boolean z3 = dVar5.f4443a;
        g gVar = this.f4640e;
        if (z3) {
            gVar.d(dVar5.l());
        }
        boolean z4 = gVar.f4612j;
        f fVar = this.f4644i;
        f fVar2 = this.f4643h;
        if (!z4) {
            t.d dVar6 = this.f4637b;
            this.f4639d = dVar6.f4474p0[1];
            if (dVar6.E) {
                this.f4621l = new a(this);
            }
            int i4 = this.f4639d;
            if (i4 != 3) {
                if (i4 == 4 && (dVar4 = this.f4637b.T) != null && dVar4.f4474p0[1] == 1) {
                    int iL = (dVar4.l() - this.f4637b.J.e()) - this.f4637b.L.e();
                    p.b(fVar2, dVar4.f4451e.f4643h, this.f4637b.J.e());
                    p.b(fVar, dVar4.f4451e.f4644i, -this.f4637b.L.e());
                    gVar.d(iL);
                    return;
                }
                if (i4 == 1) {
                    gVar.d(this.f4637b.l());
                }
            }
        } else if (this.f4639d == 4 && (dVar2 = (dVar = this.f4637b).T) != null && dVar2.f4474p0[1] == 1) {
            p.b(fVar2, dVar2.f4451e.f4643h, dVar.J.e());
            p.b(fVar, dVar2.f4451e.f4644i, -this.f4637b.L.e());
            return;
        }
        boolean z5 = gVar.f4612j;
        f fVar3 = this.f4620k;
        if (z5) {
            t.d dVar7 = this.f4637b;
            if (dVar7.f4443a) {
                t.c[] cVarArr = dVar7.Q;
                t.c cVar = cVarArr[2];
                t.c cVar2 = cVar.f4439f;
                if (cVar2 != null && cVarArr[3].f4439f != null) {
                    if (dVar7.z()) {
                        fVar2.f4608f = this.f4637b.Q[2].e();
                        fVar.f4608f = -this.f4637b.Q[3].e();
                    } else {
                        f fVarH = p.h(this.f4637b.Q[2]);
                        if (fVarH != null) {
                            p.b(fVar2, fVarH, this.f4637b.Q[2].e());
                        }
                        f fVarH2 = p.h(this.f4637b.Q[3]);
                        if (fVarH2 != null) {
                            p.b(fVar, fVarH2, -this.f4637b.Q[3].e());
                        }
                        fVar2.f4604b = true;
                        fVar.f4604b = true;
                    }
                    t.d dVar8 = this.f4637b;
                    if (dVar8.E) {
                        p.b(fVar3, fVar2, dVar8.f4444a0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = p.h(cVar);
                    if (fVarH3 != null) {
                        p.b(fVar2, fVarH3, this.f4637b.Q[2].e());
                        p.b(fVar, fVar2, gVar.f4609g);
                        t.d dVar9 = this.f4637b;
                        if (dVar9.E) {
                            p.b(fVar3, fVar2, dVar9.f4444a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                t.c cVar3 = cVarArr[3];
                if (cVar3.f4439f != null) {
                    f fVarH4 = p.h(cVar3);
                    if (fVarH4 != null) {
                        p.b(fVar, fVarH4, -this.f4637b.Q[3].e());
                        p.b(fVar2, fVar, -gVar.f4609g);
                    }
                    t.d dVar10 = this.f4637b;
                    if (dVar10.E) {
                        p.b(fVar3, fVar2, dVar10.f4444a0);
                        return;
                    }
                    return;
                }
                t.c cVar4 = cVarArr[4];
                if (cVar4.f4439f != null) {
                    f fVarH5 = p.h(cVar4);
                    if (fVarH5 != null) {
                        p.b(fVar3, fVarH5, 0);
                        p.b(fVar2, fVar3, -this.f4637b.f4444a0);
                        p.b(fVar, fVar2, gVar.f4609g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof t.i) || dVar7.T == null || dVar7.j(7).f4439f != null) {
                    return;
                }
                t.d dVar11 = this.f4637b;
                p.b(fVar2, dVar11.T.f4451e.f4643h, dVar11.t());
                p.b(fVar, fVar2, gVar.f4609g);
                t.d dVar12 = this.f4637b;
                if (dVar12.E) {
                    p.b(fVar3, fVar2, dVar12.f4444a0);
                    return;
                }
                return;
            }
        }
        if (z5 || this.f4639d != 3) {
            gVar.b(this);
        } else {
            t.d dVar13 = this.f4637b;
            int i5 = dVar13.f4477s;
            if (i5 == 2) {
                t.d dVar14 = dVar13.T;
                if (dVar14 != null) {
                    g gVar2 = dVar14.f4451e.f4640e;
                    gVar.f4614l.add(gVar2);
                    gVar2.f4613k.add(gVar);
                    gVar.f4604b = true;
                    gVar.f4613k.add(fVar2);
                    gVar.f4613k.add(fVar);
                }
            } else if (i5 == 3 && !dVar13.z()) {
                t.d dVar15 = this.f4637b;
                if (dVar15.f4476r != 3) {
                    g gVar3 = dVar15.f4449d.f4640e;
                    gVar.f4614l.add(gVar3);
                    gVar3.f4613k.add(gVar);
                    gVar.f4604b = true;
                    gVar.f4613k.add(fVar2);
                    gVar.f4613k.add(fVar);
                }
            }
        }
        t.d dVar16 = this.f4637b;
        t.c[] cVarArr2 = dVar16.Q;
        t.c cVar5 = cVarArr2[2];
        t.c cVar6 = cVar5.f4439f;
        if (cVar6 != null && cVarArr2[3].f4439f != null) {
            if (dVar16.z()) {
                fVar2.f4608f = this.f4637b.Q[2].e();
                fVar.f4608f = -this.f4637b.Q[3].e();
            } else {
                f fVarH6 = p.h(this.f4637b.Q[2]);
                f fVarH7 = p.h(this.f4637b.Q[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f4645j = 4;
            }
            if (this.f4637b.E) {
                c(fVar3, fVar2, 1, this.f4621l);
            }
        } else if (cVar6 != null) {
            f fVarH8 = p.h(cVar5);
            if (fVarH8 != null) {
                p.b(fVar2, fVarH8, this.f4637b.Q[2].e());
                c(fVar, fVar2, 1, gVar);
                if (this.f4637b.E) {
                    c(fVar3, fVar2, 1, this.f4621l);
                }
                if (this.f4639d == 3) {
                    t.d dVar17 = this.f4637b;
                    if (dVar17.W > 0.0f) {
                        k kVar = dVar17.f4449d;
                        if (kVar.f4639d == 3) {
                            kVar.f4640e.f4613k.add(gVar);
                            gVar.f4614l.add(this.f4637b.f4449d.f4640e);
                            gVar.f4603a = this;
                        }
                    }
                }
            }
        } else {
            t.c cVar7 = cVarArr2[3];
            if (cVar7.f4439f != null) {
                f fVarH9 = p.h(cVar7);
                if (fVarH9 != null) {
                    p.b(fVar, fVarH9, -this.f4637b.Q[3].e());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f4637b.E) {
                        c(fVar3, fVar2, 1, this.f4621l);
                    }
                }
            } else {
                t.c cVar8 = cVarArr2[4];
                if (cVar8.f4439f != null) {
                    f fVarH10 = p.h(cVar8);
                    if (fVarH10 != null) {
                        p.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.f4621l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(dVar16 instanceof t.i) && (dVar3 = dVar16.T) != null) {
                    p.b(fVar2, dVar3.f4451e.f4643h, dVar16.t());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f4637b.E) {
                        c(fVar3, fVar2, 1, this.f4621l);
                    }
                    if (this.f4639d == 3) {
                        t.d dVar18 = this.f4637b;
                        if (dVar18.W > 0.0f) {
                            k kVar2 = dVar18.f4449d;
                            if (kVar2.f4639d == 3) {
                                kVar2.f4640e.f4613k.add(gVar);
                                gVar.f4614l.add(this.f4637b.f4449d.f4640e);
                                gVar.f4603a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f4614l.size() == 0) {
            gVar.f4605c = true;
        }
    }

    @Override // u.p
    public final void e() {
        f fVar = this.f4643h;
        if (fVar.f4612j) {
            this.f4637b.Z = fVar.f4609g;
        }
    }

    @Override // u.p
    public final void f() {
        this.f4638c = null;
        this.f4643h.c();
        this.f4644i.c();
        this.f4620k.c();
        this.f4640e.c();
        this.f4642g = false;
    }

    @Override // u.p
    public final boolean k() {
        return this.f4639d != 3 || this.f4637b.f4477s == 0;
    }

    public final void m() {
        this.f4642g = false;
        f fVar = this.f4643h;
        fVar.c();
        fVar.f4612j = false;
        f fVar2 = this.f4644i;
        fVar2.c();
        fVar2.f4612j = false;
        f fVar3 = this.f4620k;
        fVar3.c();
        fVar3.f4612j = false;
        this.f4640e.f4612j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f4637b.f4458h0;
    }
}
