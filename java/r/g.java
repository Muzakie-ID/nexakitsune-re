package r;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i[] f4298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i[] f4299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f.c f4301i;

    @Override // r.c
    public final i d(boolean[] zArr) {
        int i4 = -1;
        for (int i5 = 0; i5 < this.f4300h; i5++) {
            i[] iVarArr = this.f4298f;
            i iVar = iVarArr[i5];
            if (!zArr[iVar.f4303d]) {
                f.c cVar = this.f4301i;
                cVar.f1370b = iVar;
                int i6 = 8;
                if (i4 != -1) {
                    i iVar2 = iVarArr[i4];
                    while (i6 >= 0) {
                        float f4 = iVar2.f4309j[i6];
                        float f5 = ((i) cVar.f1370b).f4309j[i6];
                        if (f5 != f4) {
                            if (f5 >= f4) {
                                break;
                            }
                            i4 = i5;
                            break;
                            break;
                        }
                        i6--;
                    }
                } else {
                    while (i6 >= 0) {
                        float f6 = ((i) cVar.f1370b).f4309j[i6];
                        if (f6 > 0.0f) {
                            break;
                        }
                        if (f6 < 0.0f) {
                            i4 = i5;
                            break;
                        }
                        i6--;
                    }
                }
            }
        }
        if (i4 == -1) {
            return null;
        }
        return this.f4298f[i4];
    }

    @Override // r.c
    public final boolean e() {
        return this.f4300h == 0;
    }

    @Override // r.c
    public final void i(d dVar, c cVar, boolean z3) {
        i iVar = cVar.f4271a;
        if (iVar == null) {
            return;
        }
        b bVar = cVar.f4274d;
        int iF = bVar.f();
        for (int i4 = 0; i4 < iF; i4++) {
            i iVarH = bVar.h(i4);
            float fA = bVar.a(i4);
            f.c cVar2 = this.f4301i;
            cVar2.f1370b = iVarH;
            boolean z4 = iVarH.f4302c;
            float[] fArr = iVar.f4309j;
            if (z4) {
                boolean z5 = true;
                for (int i5 = 0; i5 < 9; i5++) {
                    float[] fArr2 = ((i) cVar2.f1370b).f4309j;
                    float f4 = (fArr[i5] * fA) + fArr2[i5];
                    fArr2[i5] = f4;
                    if (Math.abs(f4) < 1.0E-4f) {
                        ((i) cVar2.f1370b).f4309j[i5] = 0.0f;
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    ((g) cVar2.f1372d).k((i) cVar2.f1370b);
                }
            } else {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f5 = fArr[i6];
                    if (f5 != 0.0f) {
                        float f6 = f5 * fA;
                        if (Math.abs(f6) < 1.0E-4f) {
                            f6 = 0.0f;
                        }
                        ((i) cVar2.f1370b).f4309j[i6] = f6;
                    } else {
                        ((i) cVar2.f1370b).f4309j[i6] = 0.0f;
                    }
                }
                j(iVarH);
            }
            this.f4272b = (cVar.f4272b * fA) + this.f4272b;
        }
        k(iVar);
    }

    public final void j(i iVar) {
        int i4;
        int i5 = this.f4300h + 1;
        i[] iVarArr = this.f4298f;
        if (i5 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f4298f = iVarArr2;
            this.f4299g = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f4298f;
        int i6 = this.f4300h;
        iVarArr3[i6] = iVar;
        int i7 = i6 + 1;
        this.f4300h = i7;
        if (i7 > 1 && iVarArr3[i6].f4303d > iVar.f4303d) {
            int i8 = 0;
            while (true) {
                i4 = this.f4300h;
                if (i8 >= i4) {
                    break;
                }
                this.f4299g[i8] = this.f4298f[i8];
                i8++;
            }
            Arrays.sort(this.f4299g, 0, i4, new f(0, this));
            for (int i9 = 0; i9 < this.f4300h; i9++) {
                this.f4298f[i9] = this.f4299g[i9];
            }
        }
        iVar.f4302c = true;
        iVar.a(this);
    }

    public final void k(i iVar) {
        int i4 = 0;
        while (i4 < this.f4300h) {
            if (this.f4298f[i4] == iVar) {
                while (true) {
                    int i5 = this.f4300h;
                    if (i4 >= i5 - 1) {
                        this.f4300h = i5 - 1;
                        iVar.f4302c = false;
                        return;
                    } else {
                        i[] iVarArr = this.f4298f;
                        int i6 = i4 + 1;
                        iVarArr[i4] = iVarArr[i6];
                        i4 = i6;
                    }
                }
            } else {
                i4++;
            }
        }
    }

    @Override // r.c
    public final String toString() {
        String str = " goal -> (" + this.f4272b + ") : ";
        for (int i4 = 0; i4 < this.f4300h; i4++) {
            i iVar = this.f4298f[i4];
            f.c cVar = this.f4301i;
            cVar.f1370b = iVar;
            str = str + cVar + " ";
        }
        return str;
    }
}
