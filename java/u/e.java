package u;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t.e f4595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t.e f4598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f4600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f4601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f4602h;

    public final void a(f fVar, int i4, ArrayList arrayList, l lVar) {
        p pVar = fVar.f4606d;
        if (pVar.f4638c == null) {
            t.e eVar = this.f4595a;
            if (pVar == eVar.f4449d || pVar == eVar.f4451e) {
                return;
            }
            if (lVar == null) {
                lVar = new l();
                lVar.f4618a = null;
                lVar.f4619b = new ArrayList();
                lVar.f4618a = pVar;
                arrayList.add(lVar);
            }
            pVar.f4638c = lVar;
            lVar.f4619b.add(pVar);
            f fVar2 = pVar.f4643h;
            for (d dVar : fVar2.f4613k) {
                if (dVar instanceof f) {
                    a((f) dVar, i4, arrayList, lVar);
                }
            }
            f fVar3 = pVar.f4644i;
            for (d dVar2 : fVar3.f4613k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i4, arrayList, lVar);
                }
            }
            if (i4 == 1 && (pVar instanceof m)) {
                for (d dVar3 : ((m) pVar).f4620k.f4613k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i4, arrayList, lVar);
                    }
                }
            }
            Iterator it = fVar2.f4614l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i4, arrayList, lVar);
            }
            Iterator it2 = fVar3.f4614l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i4, arrayList, lVar);
            }
            if (i4 == 1 && (pVar instanceof m)) {
                Iterator it3 = ((m) pVar).f4620k.f4614l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i4, arrayList, lVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:114:0x022e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0235 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0185  */
    /* JADX WARN: Code duplicated, block: B:90:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    public final void b(t.e eVar) {
        int iR;
        int iL;
        int i4;
        int i5;
        int i6;
        int i7;
        float f4;
        for (t.d dVar : eVar.f4531q0) {
            int[] iArr = dVar.f4474p0;
            int i8 = iArr[0];
            int i9 = iArr[1];
            if (dVar.f4456g0 == 8) {
                dVar.f4443a = true;
            } else {
                float f5 = dVar.f4481w;
                if (f5 < 1.0f && i8 == 3) {
                    dVar.f4476r = 2;
                }
                float f6 = dVar.f4484z;
                if (f6 < 1.0f && i9 == 3) {
                    dVar.f4477s = 2;
                }
                int i10 = 1;
                if (dVar.W > 0.0f) {
                    if (i8 == 3 && (i9 == 2 || i9 == 1)) {
                        dVar.f4476r = 3;
                    } else if (i9 == 3 && (i8 == 2 || i8 == 1)) {
                        dVar.f4477s = 3;
                    } else if (i8 == 3 && i9 == 3) {
                        if (dVar.f4476r == 0) {
                            dVar.f4476r = 3;
                        }
                        if (dVar.f4477s == 0) {
                            dVar.f4477s = 3;
                        }
                    }
                }
                t.c cVar = dVar.K;
                t.c cVar2 = dVar.I;
                if (i8 == 3 && dVar.f4476r == 1 && (cVar2.f4439f == null || cVar.f4439f == null)) {
                    i8 = 2;
                }
                t.c cVar3 = dVar.L;
                t.c cVar4 = dVar.J;
                int i11 = (i9 == 3 && dVar.f4477s == 1 && (cVar4.f4439f == null || cVar3.f4439f == null)) ? 2 : i9;
                k kVar = dVar.f4449d;
                kVar.f4639d = i8;
                int i12 = dVar.f4476r;
                kVar.f4636a = i12;
                m mVar = dVar.f4451e;
                mVar.f4639d = i11;
                int i13 = dVar.f4477s;
                mVar.f4636a = i13;
                if ((i8 == 4 || i8 == 1 || i8 == 2) && (i11 == 4 || i11 == 1 || i11 == 2)) {
                    int iR2 = dVar.r();
                    if (i8 == 4) {
                        iR = (eVar.r() - cVar2.f4440g) - cVar.f4440g;
                        i8 = 1;
                    } else {
                        iR = iR2;
                    }
                    int iL2 = dVar.l();
                    if (i11 == 4) {
                        iL = (eVar.l() - cVar4.f4440g) - cVar3.f4440g;
                    } else {
                        iL = iL2;
                        i10 = i11;
                    }
                    f(dVar, i8, iR, i10, iL);
                    dVar.f4449d.f4640e.d(dVar.r());
                    dVar.f4451e.f4640e.d(dVar.l());
                    dVar.f4443a = true;
                } else {
                    int[] iArr2 = eVar.f4474p0;
                    t.c[] cVarArr = dVar.Q;
                    if (i8 != 3 || (i11 != 2 && i11 != 1)) {
                        i4 = 3;
                        if (i11 == i4) {
                            if (i8 == 2 && i8 != 1) {
                                i6 = i4;
                                i5 = 1;
                                if (i8 != i6 && i11 == i6) {
                                    if (i12 == i5 || i13 == i5) {
                                        f(dVar, 2, 0, 2, 0);
                                        dVar.f4449d.f4640e.f4615m = dVar.r();
                                        dVar.f4451e.f4640e.f4615m = dVar.l();
                                    } else if (i13 == 2 && i12 == 2 && iArr2[0] == 1 && iArr2[i5] == 1) {
                                        f(dVar, 1, (int) ((f5 * eVar.r()) + 0.5f), 1, (int) ((f6 * eVar.l()) + 0.5f));
                                        dVar.f4449d.f4640e.d(dVar.r());
                                        dVar.f4451e.f4640e.d(dVar.l());
                                        dVar.f4443a = true;
                                    }
                                }
                            } else if (i13 == i4) {
                                if (i8 == 2) {
                                    f(dVar, 2, 0, 2, 0);
                                }
                                int iR3 = dVar.r();
                                f4 = dVar.W;
                                if (dVar.X == -1) {
                                    f4 = 1.0f / f4;
                                }
                                f(dVar, 1, iR3, 1, (int) ((iR3 * f4) + 0.5f));
                                dVar.f4449d.f4640e.d(dVar.r());
                                dVar.f4451e.f4640e.d(dVar.l());
                                dVar.f4443a = true;
                            } else if (i13 == 1) {
                                f(dVar, i8, 0, 2, 0);
                                dVar.f4451e.f4640e.f4615m = dVar.l();
                            } else if (i13 == 2) {
                                i7 = iArr2[1];
                                if (i7 != 1 || i7 == 4) {
                                    f(dVar, i8, dVar.r(), 1, (int) ((f6 * eVar.l()) + 0.5f));
                                    dVar.f4449d.f4640e.d(dVar.r());
                                    dVar.f4451e.f4640e.d(dVar.l());
                                    dVar.f4443a = true;
                                }
                            } else if (cVarArr[2].f4439f != null || cVarArr[3].f4439f == null) {
                                f(dVar, 2, 0, i11, 0);
                                dVar.f4449d.f4640e.d(dVar.r());
                                dVar.f4451e.f4640e.d(dVar.l());
                                dVar.f4443a = true;
                            }
                        }
                        i5 = 1;
                        i6 = 3;
                        if (i8 != i6) {
                        }
                    } else if (i12 == 3) {
                        if (i11 == 2) {
                            f(dVar, 2, 0, 2, 0);
                        }
                        int iL3 = dVar.l();
                        f(dVar, 1, (int) ((iL3 * dVar.W) + 0.5f), 1, iL3);
                        dVar.f4449d.f4640e.d(dVar.r());
                        dVar.f4451e.f4640e.d(dVar.l());
                        dVar.f4443a = true;
                    } else if (i12 == 1) {
                        f(dVar, 2, 0, i11, 0);
                        dVar.f4449d.f4640e.f4615m = dVar.r();
                    } else if (i12 == 2) {
                        int i14 = iArr2[0];
                        if (i14 == 1 || i14 == 4) {
                            f(dVar, 1, (int) ((f5 * eVar.r()) + 0.5f), i11, dVar.l());
                            dVar.f4449d.f4640e.d(dVar.r());
                            dVar.f4451e.f4640e.d(dVar.l());
                            dVar.f4443a = true;
                        } else {
                            i4 = 3;
                            if (i11 == i4) {
                                if (i8 == 2) {
                                }
                                if (i13 == i4) {
                                    if (i8 == 2) {
                                        f(dVar, 2, 0, 2, 0);
                                    }
                                    int iR4 = dVar.r();
                                    f4 = dVar.W;
                                    if (dVar.X == -1) {
                                        f4 = 1.0f / f4;
                                    }
                                    f(dVar, 1, iR4, 1, (int) ((iR4 * f4) + 0.5f));
                                    dVar.f4449d.f4640e.d(dVar.r());
                                    dVar.f4451e.f4640e.d(dVar.l());
                                    dVar.f4443a = true;
                                } else if (i13 == 1) {
                                    f(dVar, i8, 0, 2, 0);
                                    dVar.f4451e.f4640e.f4615m = dVar.l();
                                } else if (i13 == 2) {
                                    i7 = iArr2[1];
                                    if (i7 != 1) {
                                    }
                                    f(dVar, i8, dVar.r(), 1, (int) ((f6 * eVar.l()) + 0.5f));
                                    dVar.f4449d.f4640e.d(dVar.r());
                                    dVar.f4451e.f4640e.d(dVar.l());
                                    dVar.f4443a = true;
                                } else {
                                    if (cVarArr[2].f4439f != null) {
                                    }
                                    f(dVar, 2, 0, i11, 0);
                                    dVar.f4449d.f4640e.d(dVar.r());
                                    dVar.f4451e.f4640e.d(dVar.l());
                                    dVar.f4443a = true;
                                }
                            }
                            i5 = 1;
                            i6 = 3;
                            if (i8 != i6) {
                            }
                        }
                    } else if (cVarArr[0].f4439f == null || cVarArr[1].f4439f == null) {
                        f(dVar, 2, 0, i11, 0);
                        dVar.f4449d.f4640e.d(dVar.r());
                        dVar.f4451e.f4640e.d(dVar.l());
                        dVar.f4443a = true;
                    } else {
                        i4 = 3;
                        if (i11 == i4) {
                            if (i8 == 2) {
                            }
                            if (i13 == i4) {
                                if (i8 == 2) {
                                    f(dVar, 2, 0, 2, 0);
                                }
                                int iR5 = dVar.r();
                                f4 = dVar.W;
                                if (dVar.X == -1) {
                                    f4 = 1.0f / f4;
                                }
                                f(dVar, 1, iR5, 1, (int) ((iR5 * f4) + 0.5f));
                                dVar.f4449d.f4640e.d(dVar.r());
                                dVar.f4451e.f4640e.d(dVar.l());
                                dVar.f4443a = true;
                            } else if (i13 == 1) {
                                f(dVar, i8, 0, 2, 0);
                                dVar.f4451e.f4640e.f4615m = dVar.l();
                            } else if (i13 == 2) {
                                i7 = iArr2[1];
                                if (i7 != 1) {
                                }
                                f(dVar, i8, dVar.r(), 1, (int) ((f6 * eVar.l()) + 0.5f));
                                dVar.f4449d.f4640e.d(dVar.r());
                                dVar.f4451e.f4640e.d(dVar.l());
                                dVar.f4443a = true;
                            } else {
                                if (cVarArr[2].f4439f != null) {
                                }
                                f(dVar, 2, 0, i11, 0);
                                dVar.f4449d.f4640e.d(dVar.r());
                                dVar.f4451e.f4640e.d(dVar.l());
                                dVar.f4443a = true;
                            }
                        }
                        i5 = 1;
                        i6 = 3;
                        if (i8 != i6) {
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        ArrayList<p> arrayList = this.f4599e;
        arrayList.clear();
        t.e eVar = this.f4598d;
        eVar.f4449d.f();
        eVar.f4451e.f();
        arrayList.add(eVar.f4449d);
        arrayList.add(eVar.f4451e);
        HashSet hashSet = null;
        for (t.d dVar : eVar.f4531q0) {
            if (dVar instanceof t.h) {
                i iVar = new i(dVar);
                dVar.f4449d.f();
                dVar.f4451e.f();
                iVar.f4641f = ((t.h) dVar).f4526u0;
                arrayList.add(iVar);
            } else {
                if (dVar.y()) {
                    if (dVar.f4445b == null) {
                        dVar.f4445b = new c(0, dVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f4445b);
                } else {
                    arrayList.add(dVar.f4449d);
                }
                if (dVar.z()) {
                    if (dVar.f4447c == null) {
                        dVar.f4447c = new c(1, dVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f4447c);
                } else {
                    arrayList.add(dVar.f4451e);
                }
                if (dVar instanceof t.j) {
                    arrayList.add(new j(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
        for (p pVar : arrayList) {
            if (pVar.f4637b != eVar) {
                pVar.d();
            }
        }
        ArrayList arrayList2 = this.f4602h;
        arrayList2.clear();
        t.e eVar2 = this.f4595a;
        e(eVar2.f4449d, 0, arrayList2);
        e(eVar2.f4451e, 1, arrayList2);
        this.f4596b = false;
    }

    public final int d(t.e eVar, int i4) {
        ArrayList arrayList;
        int i5;
        int i6;
        long j4;
        float f4;
        long j5;
        ArrayList arrayList2 = this.f4602h;
        int size = arrayList2.size();
        int i7 = 0;
        long jMax = 0;
        while (i7 < size) {
            p pVar = ((l) arrayList2.get(i7)).f4618a;
            if (!(pVar instanceof c) ? !(i4 != 0 ? (pVar instanceof m) : (pVar instanceof k)) : ((c) pVar).f4641f != i4) {
                f fVar = (i4 == 0 ? eVar.f4449d : eVar.f4451e).f4643h;
                f fVar2 = (i4 == 0 ? eVar.f4449d : eVar.f4451e).f4644i;
                boolean zContains = pVar.f4643h.f4614l.contains(fVar);
                f fVar3 = pVar.f4644i;
                boolean zContains2 = fVar3.f4614l.contains(fVar2);
                long j6 = pVar.j();
                f fVar4 = pVar.f4643h;
                if (zContains && zContains2) {
                    long jB = l.b(fVar4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i5 = size;
                    long jA = l.a(fVar3, 0L);
                    long j7 = jB - j6;
                    int i8 = fVar3.f4608f;
                    arrayList = arrayList3;
                    i6 = i7;
                    if (j7 >= (-i8)) {
                        j7 += (long) i8;
                    }
                    long j8 = (-jA) - j6;
                    long j9 = fVar4.f4608f;
                    long j10 = j8 - j9;
                    if (j10 >= j9) {
                        j10 -= j9;
                    }
                    t.d dVar = pVar.f4637b;
                    if (i4 == 0) {
                        f4 = dVar.f4450d0;
                    } else if (i4 == 1) {
                        f4 = dVar.f4452e0;
                    } else {
                        dVar.getClass();
                        f4 = -1.0f;
                    }
                    if (f4 > 0.0f) {
                        j5 = (long) ((j7 / (1.0f - f4)) + (j10 / f4));
                    } else {
                        j5 = 0;
                    }
                    float f5 = j5;
                    j4 = (((long) fVar4.f4608f) + ((((long) ((f5 * f4) + 0.5f)) + j6) + ((long) (((1.0f - f4) * f5) + 0.5f)))) - ((long) fVar3.f4608f);
                } else {
                    arrayList = arrayList2;
                    i5 = size;
                    i6 = i7;
                    if (zContains) {
                        j4 = Math.max(l.b(fVar4, fVar4.f4608f), ((long) fVar4.f4608f) + j6);
                    } else if (zContains2) {
                        j4 = Math.max(-l.a(fVar3, fVar3.f4608f), ((long) (-fVar3.f4608f)) + j6);
                    } else {
                        j4 = (pVar.j() + ((long) fVar4.f4608f)) - ((long) fVar3.f4608f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i5 = size;
                i6 = i7;
                j4 = 0;
            }
            jMax = Math.max(jMax, j4);
            i7 = i6 + 1;
            size = i5;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(p pVar, int i4, ArrayList arrayList) {
        f fVar;
        Iterator it = pVar.f4643h.f4613k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = pVar.f4644i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                a((f) dVar, i4, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f4643h, i4, arrayList, null);
            }
        }
        for (d dVar2 : fVar.f4613k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i4, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f4644i, i4, arrayList, null);
            }
        }
        if (i4 == 1) {
            for (d dVar3 : ((m) pVar).f4620k.f4613k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i4, arrayList, null);
                }
            }
        }
    }

    public final void f(t.d dVar, int i4, int i5, int i6, int i7) {
        b bVar = this.f4601g;
        bVar.f4583a = i4;
        bVar.f4584b = i6;
        bVar.f4585c = i5;
        bVar.f4586d = i7;
        this.f4600f.b(dVar, bVar);
        dVar.P(bVar.f4587e);
        dVar.M(bVar.f4588f);
        dVar.E = bVar.f4590h;
        dVar.J(bVar.f4589g);
    }

    public final void g() {
        a aVar;
        for (t.d dVar : this.f4595a.f4531q0) {
            if (!dVar.f4443a) {
                int[] iArr = dVar.f4474p0;
                boolean z3 = false;
                int i4 = iArr[0];
                int i5 = iArr[1];
                int i6 = dVar.f4476r;
                int i7 = dVar.f4477s;
                boolean z4 = i4 == 2 || (i4 == 3 && i6 == 1);
                if (i5 == 2 || (i5 == 3 && i7 == 1)) {
                    z3 = true;
                }
                g gVar = dVar.f4449d.f4640e;
                boolean z5 = gVar.f4612j;
                g gVar2 = dVar.f4451e.f4640e;
                boolean z6 = gVar2.f4612j;
                if (z5 && z6) {
                    f(dVar, 1, gVar.f4609g, 1, gVar2.f4609g);
                    dVar.f4443a = true;
                } else if (z5 && z3) {
                    f(dVar, 1, gVar.f4609g, 2, gVar2.f4609g);
                    if (i5 == 3) {
                        dVar.f4451e.f4640e.f4615m = dVar.l();
                    } else {
                        dVar.f4451e.f4640e.d(dVar.l());
                        dVar.f4443a = true;
                    }
                } else if (z6 && z4) {
                    f(dVar, 2, gVar.f4609g, 1, gVar2.f4609g);
                    if (i4 == 3) {
                        dVar.f4449d.f4640e.f4615m = dVar.r();
                    } else {
                        dVar.f4449d.f4640e.d(dVar.r());
                        dVar.f4443a = true;
                    }
                }
                if (dVar.f4443a && (aVar = dVar.f4451e.f4621l) != null) {
                    aVar.d(dVar.f4444a0);
                }
            }
        }
    }
}
