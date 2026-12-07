package r;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f4276p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f4277q = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f4280c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c[] f4283f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i.h f4289l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f4292o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4278a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4279b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4281d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4282e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4284g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f4285h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4286i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4287j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4288k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i[] f4290m = new i[f4277q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4291n = 0;

    public d() {
        this.f4283f = null;
        this.f4283f = new c[32];
        s();
        i.h hVar = new i.h(1);
        this.f4289l = hVar;
        g gVar = new g(hVar);
        gVar.f4298f = new i[128];
        gVar.f4299g = new i[128];
        gVar.f4300h = 0;
        gVar.f4301i = new f.c(gVar, gVar);
        this.f4280c = gVar;
        this.f4292o = new c(hVar);
    }

    public static int n(t.c cVar) {
        i iVar = cVar.f4442i;
        if (iVar != null) {
            return (int) (iVar.f4306g + 0.5f);
        }
        return 0;
    }

    public final i a(int i4) {
        i iVar = (i) ((e) this.f4289l.f2201c).a();
        if (iVar == null) {
            iVar = new i(i4);
            iVar.f4313n = i4;
        } else {
            iVar.c();
            iVar.f4313n = i4;
        }
        int i5 = this.f4291n;
        int i6 = f4277q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f4277q = i7;
            this.f4290m = (i[]) Arrays.copyOf(this.f4290m, i7);
        }
        i[] iVarArr = this.f4290m;
        int i8 = this.f4291n;
        this.f4291n = i8 + 1;
        iVarArr[i8] = iVar;
        return iVar;
    }

    public final void b(i iVar, i iVar2, int i4, float f4, i iVar3, i iVar4, int i5, int i6) {
        c cVarL = l();
        if (iVar2 == iVar3) {
            cVarL.f4274d.d(iVar, 1.0f);
            cVarL.f4274d.d(iVar4, 1.0f);
            cVarL.f4274d.d(iVar2, -2.0f);
        } else if (f4 == 0.5f) {
            cVarL.f4274d.d(iVar, 1.0f);
            cVarL.f4274d.d(iVar2, -1.0f);
            cVarL.f4274d.d(iVar3, -1.0f);
            cVarL.f4274d.d(iVar4, 1.0f);
            if (i4 > 0 || i5 > 0) {
                cVarL.f4272b = (-i4) + i5;
            }
        } else if (f4 <= 0.0f) {
            cVarL.f4274d.d(iVar, -1.0f);
            cVarL.f4274d.d(iVar2, 1.0f);
            cVarL.f4272b = i4;
        } else if (f4 >= 1.0f) {
            cVarL.f4274d.d(iVar4, -1.0f);
            cVarL.f4274d.d(iVar3, 1.0f);
            cVarL.f4272b = -i5;
        } else {
            float f5 = 1.0f - f4;
            cVarL.f4274d.d(iVar, f5 * 1.0f);
            cVarL.f4274d.d(iVar2, f5 * (-1.0f));
            cVarL.f4274d.d(iVar3, (-1.0f) * f4);
            cVarL.f4274d.d(iVar4, 1.0f * f4);
            if (i4 > 0 || i5 > 0) {
                cVarL.f4272b = (i5 * f4) + ((-i4) * f5);
            }
        }
        if (i6 != 8) {
            cVarL.a(this, i6);
        }
        c(cVarL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0195  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    public final void c(c cVar) {
        boolean z3;
        boolean z4;
        i iVarF;
        ArrayList arrayList;
        if (this.f4287j + 1 >= this.f4288k || this.f4286i + 1 >= this.f4282e) {
            o();
        }
        if (!cVar.f4275e) {
            if (this.f4283f.length != 0) {
                boolean z5 = false;
                while (!z5) {
                    int iF = cVar.f4274d.f();
                    int i4 = 0;
                    while (true) {
                        arrayList = cVar.f4273c;
                        if (i4 >= iF) {
                            break;
                        }
                        i iVarH = cVar.f4274d.h(i4);
                        if (iVarH.f4304e != -1 || iVarH.f4307h) {
                            arrayList.add(iVarH);
                        }
                        i4++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i5 = 0; i5 < size; i5++) {
                            i iVar = (i) arrayList.get(i5);
                            if (iVar.f4307h) {
                                cVar.h(this, iVar, true);
                            } else {
                                cVar.i(this, this.f4283f[iVar.f4304e], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z5 = true;
                    }
                }
                if (cVar.f4271a != null && cVar.f4274d.f() == 0) {
                    cVar.f4275e = true;
                    this.f4278a = true;
                }
            }
            if (cVar.e()) {
                return;
            }
            float f4 = cVar.f4272b;
            if (f4 < 0.0f) {
                cVar.f4272b = f4 * (-1.0f);
                cVar.f4274d.k();
            }
            int iF2 = cVar.f4274d.f();
            float f5 = 0.0f;
            float f6 = 0.0f;
            i iVar2 = null;
            i iVar3 = null;
            boolean z6 = false;
            boolean z7 = false;
            for (int i6 = 0; i6 < iF2; i6++) {
                float fA = cVar.f4274d.a(i6);
                i iVarH2 = cVar.f4274d.h(i6);
                if (iVarH2.f4313n == 1) {
                    if (iVar2 == null) {
                        if (iVarH2.f4312m <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        iVar2 = iVarH2;
                        f5 = fA;
                    } else {
                        if (f5 > fA) {
                            if (iVarH2.f4312m > 1) {
                                z6 = false;
                            }
                            iVar2 = iVarH2;
                            f5 = fA;
                        } else if (z6 || iVarH2.f4312m > 1) {
                        }
                        z6 = true;
                        iVar2 = iVarH2;
                        f5 = fA;
                    }
                } else if (iVar2 == null && fA < 0.0f) {
                    if (iVar3 == null) {
                        if (iVarH2.f4312m <= 1) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        iVar3 = iVarH2;
                        f6 = fA;
                    } else {
                        if (f6 > fA) {
                            if (iVarH2.f4312m > 1) {
                                z7 = false;
                            }
                            iVar3 = iVarH2;
                            f6 = fA;
                        } else if (z7 || iVarH2.f4312m > 1) {
                        }
                        z7 = true;
                        iVar3 = iVarH2;
                        f6 = fA;
                    }
                }
            }
            if (iVar2 == null) {
                iVar2 = iVar3;
            }
            if (iVar2 == null) {
                z3 = true;
            } else {
                cVar.g(iVar2);
                z3 = false;
            }
            if (cVar.f4274d.f() == 0) {
                cVar.f4275e = true;
            }
            if (z3) {
                if (this.f4286i + 1 >= this.f4282e) {
                    o();
                }
                i iVarA = a(3);
                int i7 = this.f4279b + 1;
                this.f4279b = i7;
                this.f4286i++;
                iVarA.f4303d = i7;
                i.h hVar = this.f4289l;
                ((i[]) hVar.f2202d)[i7] = iVarA;
                cVar.f4271a = iVarA;
                int i8 = this.f4287j;
                h(cVar);
                if (this.f4287j == i8 + 1) {
                    c cVar2 = this.f4292o;
                    cVar2.getClass();
                    cVar2.f4271a = null;
                    cVar2.f4274d.clear();
                    for (int i9 = 0; i9 < cVar.f4274d.f(); i9++) {
                        cVar2.f4274d.i(cVar.f4274d.h(i9), cVar.f4274d.a(i9), true);
                    }
                    r(this.f4292o);
                    if (iVarA.f4304e == -1) {
                        if (cVar.f4271a == iVarA && (iVarF = cVar.f(null, iVarA)) != null) {
                            cVar.g(iVarF);
                        }
                        if (!cVar.f4275e) {
                            cVar.f4271a.e(this, cVar);
                        }
                        ((e) hVar.f2200b).b(cVar);
                        this.f4287j--;
                    }
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            i iVar4 = cVar.f4271a;
            if (iVar4 == null) {
                return;
            }
            if ((iVar4.f4313n != 1 && cVar.f4272b < 0.0f) || z4) {
                return;
            }
        }
        h(cVar);
    }

    public final void d(i iVar, int i4) {
        int i5 = iVar.f4304e;
        if (i5 == -1) {
            iVar.d(this, i4);
            for (int i6 = 0; i6 < this.f4279b + 1; i6++) {
                i iVar2 = ((i[]) this.f4289l.f2202d)[i6];
            }
            return;
        }
        if (i5 == -1) {
            c cVarL = l();
            cVarL.f4271a = iVar;
            float f4 = i4;
            iVar.f4306g = f4;
            cVarL.f4272b = f4;
            cVarL.f4275e = true;
            c(cVarL);
            return;
        }
        c cVar = this.f4283f[i5];
        if (cVar.f4275e) {
            cVar.f4272b = i4;
            return;
        }
        if (cVar.f4274d.f() == 0) {
            cVar.f4275e = true;
            cVar.f4272b = i4;
            return;
        }
        c cVarL2 = l();
        if (i4 < 0) {
            cVarL2.f4272b = i4 * (-1);
            cVarL2.f4274d.d(iVar, 1.0f);
        } else {
            cVarL2.f4272b = i4;
            cVarL2.f4274d.d(iVar, -1.0f);
        }
        c(cVarL2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public final void e(i iVar, i iVar2, int i4, int i5) {
        boolean z3;
        if (i5 == 8 && iVar2.f4307h && iVar.f4304e == -1) {
            iVar.d(this, iVar2.f4306g + i4);
            return;
        }
        c cVarL = l();
        if (i4 == 0) {
            cVarL.f4274d.d(iVar, -1.0f);
            cVarL.f4274d.d(iVar2, 1.0f);
        } else {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            } else {
                z3 = false;
            }
            cVarL.f4272b = i4;
            if (z3) {
                cVarL.f4274d.d(iVar, 1.0f);
                cVarL.f4274d.d(iVar2, -1.0f);
            } else {
                cVarL.f4274d.d(iVar, -1.0f);
                cVarL.f4274d.d(iVar2, 1.0f);
            }
        }
        if (i5 != 8) {
            cVarL.a(this, i5);
        }
        c(cVarL);
    }

    public final void f(i iVar, i iVar2, int i4, int i5) {
        c cVarL = l();
        i iVarM = m();
        iVarM.f4305f = 0;
        cVarL.b(iVar, iVar2, iVarM, i4);
        if (i5 != 8) {
            cVarL.f4274d.d(j(i5), (int) (cVarL.f4274d.c(iVarM) * (-1.0f)));
        }
        c(cVarL);
    }

    public final void g(i iVar, i iVar2, int i4, int i5) {
        c cVarL = l();
        i iVarM = m();
        iVarM.f4305f = 0;
        cVarL.c(iVar, iVar2, iVarM, i4);
        if (i5 != 8) {
            cVarL.f4274d.d(j(i5), (int) (cVarL.f4274d.c(iVarM) * (-1.0f)));
        }
        c(cVarL);
    }

    public final void h(c cVar) {
        int i4;
        if (cVar.f4275e) {
            cVar.f4271a.d(this, cVar.f4272b);
        } else {
            c[] cVarArr = this.f4283f;
            int i5 = this.f4287j;
            cVarArr[i5] = cVar;
            i iVar = cVar.f4271a;
            iVar.f4304e = i5;
            this.f4287j = i5 + 1;
            iVar.e(this, cVar);
        }
        if (this.f4278a) {
            int i6 = 0;
            while (i6 < this.f4287j) {
                if (this.f4283f[i6] == null) {
                    System.out.println("WTF");
                }
                c cVar2 = this.f4283f[i6];
                if (cVar2 != null && cVar2.f4275e) {
                    cVar2.f4271a.d(this, cVar2.f4272b);
                    ((e) this.f4289l.f2200b).b(cVar2);
                    this.f4283f[i6] = null;
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        i4 = this.f4287j;
                        if (i7 >= i4) {
                            break;
                        }
                        c[] cVarArr2 = this.f4283f;
                        int i9 = i7 - 1;
                        c cVar3 = cVarArr2[i7];
                        cVarArr2[i9] = cVar3;
                        i iVar2 = cVar3.f4271a;
                        if (iVar2.f4304e == i7) {
                            iVar2.f4304e = i9;
                        }
                        i8 = i7;
                        i7++;
                    }
                    if (i8 < i4) {
                        this.f4283f[i8] = null;
                    }
                    this.f4287j = i4 - 1;
                    i6--;
                }
                i6++;
            }
            this.f4278a = false;
        }
    }

    public final void i() {
        for (int i4 = 0; i4 < this.f4287j; i4++) {
            c cVar = this.f4283f[i4];
            cVar.f4271a.f4306g = cVar.f4272b;
        }
    }

    public final i j(int i4) {
        if (this.f4286i + 1 >= this.f4282e) {
            o();
        }
        i iVarA = a(4);
        int i5 = this.f4279b + 1;
        this.f4279b = i5;
        this.f4286i++;
        iVarA.f4303d = i5;
        iVarA.f4305f = i4;
        ((i[]) this.f4289l.f2202d)[i5] = iVarA;
        g gVar = this.f4280c;
        gVar.f4301i.f1370b = iVarA;
        float[] fArr = iVarA.f4309j;
        Arrays.fill(fArr, 0.0f);
        fArr[iVarA.f4305f] = 1.0f;
        gVar.j(iVarA);
        return iVarA;
    }

    public final i k(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f4286i + 1 >= this.f4282e) {
            o();
        }
        if (obj instanceof t.c) {
            t.c cVar = (t.c) obj;
            iVar = cVar.f4442i;
            if (iVar == null) {
                cVar.k();
                iVar = cVar.f4442i;
            }
            int i4 = iVar.f4303d;
            i.h hVar = this.f4289l;
            if (i4 == -1 || i4 > this.f4279b || ((i[]) hVar.f2202d)[i4] == null) {
                if (i4 != -1) {
                    iVar.c();
                }
                int i5 = this.f4279b + 1;
                this.f4279b = i5;
                this.f4286i++;
                iVar.f4303d = i5;
                iVar.f4313n = 1;
                ((i[]) hVar.f2202d)[i5] = iVar;
            }
        }
        return iVar;
    }

    public final c l() {
        i.h hVar = this.f4289l;
        c cVar = (c) ((e) hVar.f2200b).a();
        if (cVar == null) {
            return new c(hVar);
        }
        cVar.f4271a = null;
        cVar.f4274d.clear();
        cVar.f4272b = 0.0f;
        cVar.f4275e = false;
        return cVar;
    }

    public final i m() {
        if (this.f4286i + 1 >= this.f4282e) {
            o();
        }
        i iVarA = a(3);
        int i4 = this.f4279b + 1;
        this.f4279b = i4;
        this.f4286i++;
        iVarA.f4303d = i4;
        ((i[]) this.f4289l.f2202d)[i4] = iVarA;
        return iVarA;
    }

    public final void o() {
        int i4 = this.f4281d * 2;
        this.f4281d = i4;
        this.f4283f = (c[]) Arrays.copyOf(this.f4283f, i4);
        i.h hVar = this.f4289l;
        hVar.f2202d = (i[]) Arrays.copyOf((i[]) hVar.f2202d, this.f4281d);
        int i5 = this.f4281d;
        this.f4285h = new boolean[i5];
        this.f4282e = i5;
        this.f4288k = i5;
    }

    public final void p() {
        g gVar = this.f4280c;
        if (gVar.e()) {
            i();
            return;
        }
        if (!this.f4284g) {
            q(gVar);
            return;
        }
        for (int i4 = 0; i4 < this.f4287j; i4++) {
            if (!this.f4283f[i4].f4275e) {
                q(gVar);
                return;
            }
        }
        i();
    }

    public final void q(g gVar) {
        for (int i4 = 0; i4 < this.f4287j; i4++) {
            c cVar = this.f4283f[i4];
            int i5 = 1;
            if (cVar.f4271a.f4313n != 1) {
                float f4 = 0.0f;
                if (cVar.f4272b < 0.0f) {
                    boolean z3 = false;
                    int i6 = 0;
                    while (!z3) {
                        i6 += i5;
                        float f5 = Float.MAX_VALUE;
                        int i7 = -1;
                        int i8 = -1;
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < this.f4287j) {
                            c cVar2 = this.f4283f[i9];
                            if (cVar2.f4271a.f4313n != i5 && !cVar2.f4275e && cVar2.f4272b < f4) {
                                int iF = cVar2.f4274d.f();
                                int i11 = 0;
                                while (i11 < iF) {
                                    i iVarH = cVar2.f4274d.h(i11);
                                    float fC = cVar2.f4274d.c(iVarH);
                                    if (fC > f4) {
                                        for (int i12 = 0; i12 < 9; i12++) {
                                            float f6 = iVarH.f4308i[i12] / fC;
                                            if ((f6 < f5 && i12 == i10) || i12 > i10) {
                                                i10 = i12;
                                                i8 = iVarH.f4303d;
                                                i7 = i9;
                                                f5 = f6;
                                            }
                                        }
                                    }
                                    i11++;
                                    f4 = 0.0f;
                                }
                            }
                            i9++;
                            f4 = 0.0f;
                            i5 = 1;
                        }
                        if (i7 != -1) {
                            c cVar3 = this.f4283f[i7];
                            cVar3.f4271a.f4304e = -1;
                            cVar3.g(((i[]) this.f4289l.f2202d)[i8]);
                            i iVar = cVar3.f4271a;
                            iVar.f4304e = i7;
                            iVar.e(this, cVar3);
                        } else {
                            z3 = true;
                        }
                        if (i6 > this.f4286i / 2) {
                            z3 = true;
                        }
                        f4 = 0.0f;
                        i5 = 1;
                    }
                    break;
                }
            }
        }
        r(gVar);
        i();
    }

    public final void r(c cVar) {
        for (int i4 = 0; i4 < this.f4286i; i4++) {
            this.f4285h[i4] = false;
        }
        boolean z3 = false;
        int i5 = 0;
        while (!z3) {
            i5++;
            if (i5 >= this.f4286i * 2) {
                return;
            }
            i iVar = cVar.f4271a;
            if (iVar != null) {
                this.f4285h[iVar.f4303d] = true;
            }
            i iVarD = cVar.d(this.f4285h);
            if (iVarD != null) {
                boolean[] zArr = this.f4285h;
                int i6 = iVarD.f4303d;
                if (zArr[i6]) {
                    return;
                } else {
                    zArr[i6] = true;
                }
            }
            if (iVarD != null) {
                float f4 = Float.MAX_VALUE;
                int i7 = -1;
                for (int i8 = 0; i8 < this.f4287j; i8++) {
                    c cVar2 = this.f4283f[i8];
                    if (cVar2.f4271a.f4313n != 1 && !cVar2.f4275e && cVar2.f4274d.b(iVarD)) {
                        float fC = cVar2.f4274d.c(iVarD);
                        if (fC < 0.0f) {
                            float f5 = (-cVar2.f4272b) / fC;
                            if (f5 < f4) {
                                i7 = i8;
                                f4 = f5;
                            }
                        }
                    }
                }
                if (i7 > -1) {
                    c cVar3 = this.f4283f[i7];
                    cVar3.f4271a.f4304e = -1;
                    cVar3.g(iVarD);
                    i iVar2 = cVar3.f4271a;
                    iVar2.f4304e = i7;
                    iVar2.e(this, cVar3);
                }
            } else {
                z3 = true;
            }
        }
    }

    public final void s() {
        for (int i4 = 0; i4 < this.f4287j; i4++) {
            c cVar = this.f4283f[i4];
            if (cVar != null) {
                ((e) this.f4289l.f2200b).b(cVar);
            }
            this.f4283f[i4] = null;
        }
    }

    public final void t() {
        i.h hVar;
        int i4 = 0;
        while (true) {
            hVar = this.f4289l;
            i[] iVarArr = (i[]) hVar.f2202d;
            if (i4 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i4];
            if (iVar != null) {
                iVar.c();
            }
            i4++;
        }
        e eVar = (e) hVar.f2201c;
        i[] iVarArr2 = this.f4290m;
        int length = this.f4291n;
        eVar.getClass();
        if (length > iVarArr2.length) {
            length = iVarArr2.length;
        }
        for (int i5 = 0; i5 < length; i5++) {
            i iVar2 = iVarArr2[i5];
            int i6 = eVar.f4295c;
            Object[] objArr = eVar.f4294b;
            if (i6 < objArr.length) {
                objArr[i6] = iVar2;
                eVar.f4295c = i6 + 1;
            }
        }
        this.f4291n = 0;
        Arrays.fill((i[]) hVar.f2202d, (Object) null);
        this.f4279b = 0;
        g gVar = this.f4280c;
        gVar.f4300h = 0;
        gVar.f4272b = 0.0f;
        this.f4286i = 1;
        for (int i7 = 0; i7 < this.f4287j; i7++) {
            c cVar = this.f4283f[i7];
        }
        s();
        this.f4287j = 0;
        this.f4292o = new c(hVar);
    }
}
