package u;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t.d f4637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f4638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f4640e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4641f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4642g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f4643h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f4644i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4645j = 1;

    public p(t.d dVar) {
        this.f4637b = dVar;
    }

    public static void b(f fVar, f fVar2, int i4) {
        fVar.f4614l.add(fVar2);
        fVar.f4608f = i4;
        fVar2.f4613k.add(fVar);
    }

    public static f h(t.c cVar) {
        t.c cVar2 = cVar.f4439f;
        if (cVar2 == null) {
            return null;
        }
        int iA = r.h.a(cVar2.f4438e);
        t.d dVar = cVar2.f4437d;
        if (iA == 1) {
            return dVar.f4449d.f4643h;
        }
        if (iA == 2) {
            return dVar.f4451e.f4643h;
        }
        if (iA == 3) {
            return dVar.f4449d.f4644i;
        }
        if (iA == 4) {
            return dVar.f4451e.f4644i;
        }
        if (iA != 5) {
            return null;
        }
        return dVar.f4451e.f4620k;
    }

    public static f i(t.c cVar, int i4) {
        t.c cVar2 = cVar.f4439f;
        if (cVar2 == null) {
            return null;
        }
        t.d dVar = cVar2.f4437d;
        p pVar = i4 == 0 ? dVar.f4449d : dVar.f4451e;
        int iA = r.h.a(cVar2.f4438e);
        if (iA == 1 || iA == 2) {
            return pVar.f4643h;
        }
        if (iA == 3 || iA == 4) {
            return pVar.f4644i;
        }
        return null;
    }

    public final void c(f fVar, f fVar2, int i4, g gVar) {
        fVar.f4614l.add(fVar2);
        fVar.f4614l.add(this.f4640e);
        fVar.f4610h = i4;
        fVar.f4611i = gVar;
        fVar2.f4613k.add(fVar);
        gVar.f4613k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i4, int i5) {
        int iMax;
        if (i5 == 0) {
            t.d dVar = this.f4637b;
            int i6 = dVar.f4480v;
            iMax = Math.max(dVar.f4479u, i4);
            if (i6 > 0) {
                iMax = Math.min(i6, i4);
            }
            if (iMax == i4) {
                return i4;
            }
        } else {
            t.d dVar2 = this.f4637b;
            int i7 = dVar2.f4483y;
            iMax = Math.max(dVar2.f4482x, i4);
            if (i7 > 0) {
                iMax = Math.min(i7, i4);
            }
            if (iMax == i4) {
                return i4;
            }
        }
        return iMax;
    }

    public long j() {
        g gVar = this.f4640e;
        if (gVar.f4612j) {
            return gVar.f4609g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public final void l(t.c cVar, t.c cVar2, int i4) {
        g gVar;
        float f4;
        int i5;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.f4612j && fVarH2.f4612j) {
            int iE = cVar.e() + fVarH.f4609g;
            int iE2 = fVarH2.f4609g - cVar2.e();
            int i6 = iE2 - iE;
            g gVar2 = this.f4640e;
            if (!gVar2.f4612j && this.f4639d == 3) {
                int i7 = this.f4636a;
                if (i7 == 0) {
                    gVar2.d(g(i6, i4));
                } else if (i7 == 1) {
                    gVar2.d(Math.min(g(gVar2.f4615m, i4), i6));
                } else if (i7 == 2) {
                    t.d dVar = this.f4637b;
                    t.d dVar2 = dVar.T;
                    if (dVar2 != null) {
                        g gVar3 = (i4 == 0 ? dVar2.f4449d : dVar2.f4451e).f4640e;
                        if (gVar3.f4612j) {
                            gVar2.d(g((int) ((gVar3.f4609g * (i4 == 0 ? dVar.f4481w : dVar.f4484z)) + 0.5f), i4));
                        }
                    }
                } else if (i7 == 3) {
                    t.d dVar3 = this.f4637b;
                    p pVar = dVar3.f4449d;
                    if (pVar.f4639d == 3 && pVar.f4636a == 3) {
                        m mVar = dVar3.f4451e;
                        if (mVar.f4639d != 3 || mVar.f4636a != 3) {
                            if (i4 == 0) {
                                pVar = dVar3.f4451e;
                            }
                            gVar = pVar.f4640e;
                            if (gVar.f4612j) {
                                f4 = dVar3.W;
                                if (i4 == 1) {
                                    i5 = (int) ((gVar.f4609g / f4) + 0.5f);
                                } else {
                                    i5 = (int) ((f4 * gVar.f4609g) + 0.5f);
                                }
                                gVar2.d(i5);
                            }
                        }
                    } else {
                        if (i4 == 0) {
                            pVar = dVar3.f4451e;
                        }
                        gVar = pVar.f4640e;
                        if (gVar.f4612j) {
                            f4 = dVar3.W;
                            if (i4 == 1) {
                                i5 = (int) ((gVar.f4609g / f4) + 0.5f);
                            } else {
                                i5 = (int) ((f4 * gVar.f4609g) + 0.5f);
                            }
                            gVar2.d(i5);
                        }
                    }
                }
            }
            if (gVar2.f4612j) {
                int i8 = gVar2.f4609g;
                f fVar = this.f4644i;
                f fVar2 = this.f4643h;
                if (i8 == i6) {
                    fVar2.d(iE);
                    fVar.d(iE2);
                    return;
                }
                t.d dVar4 = this.f4637b;
                float f5 = i4 == 0 ? dVar4.f4450d0 : dVar4.f4452e0;
                if (fVarH == fVarH2) {
                    iE = fVarH.f4609g;
                    iE2 = fVarH2.f4609g;
                    f5 = 0.5f;
                }
                fVar2.d((int) ((((iE2 - iE) - i8) * f5) + iE + 0.5f));
                fVar.d(fVar2.f4609g + gVar2.f4609g);
            }
        }
    }
}
