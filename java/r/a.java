package r;

import androidx.lifecycle.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i.h f4263c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4261a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4264d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4265e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f4266f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4267g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4268h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4269i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4270j = false;

    public a(c cVar, i.h hVar) {
        this.f4262b = cVar;
        this.f4263c = hVar;
    }

    @Override // r.b
    public final float a(int i4) {
        int i5 = this.f4268h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4261a; i6++) {
            if (i6 == i4) {
                return this.f4267g[i5];
            }
            i5 = this.f4266f[i5];
        }
        return 0.0f;
    }

    @Override // r.b
    public final boolean b(i iVar) {
        int i4 = this.f4268h;
        if (i4 == -1) {
            return false;
        }
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            if (this.f4265e[i4] == iVar.f4303d) {
                return true;
            }
            i4 = this.f4266f[i4];
        }
        return false;
    }

    @Override // r.b
    public final float c(i iVar) {
        int i4 = this.f4268h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            if (this.f4265e[i4] == iVar.f4303d) {
                return this.f4267g[i4];
            }
            i4 = this.f4266f[i4];
        }
        return 0.0f;
    }

    @Override // r.b
    public final void clear() {
        int i4 = this.f4268h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            i iVar = ((i[]) this.f4263c.f2202d)[this.f4265e[i4]];
            if (iVar != null) {
                iVar.b(this.f4262b);
            }
            i4 = this.f4266f[i4];
        }
        this.f4268h = -1;
        this.f4269i = -1;
        this.f4270j = false;
        this.f4261a = 0;
    }

    @Override // r.b
    public final void d(i iVar, float f4) {
        if (f4 == 0.0f) {
            g(iVar, true);
            return;
        }
        int i4 = this.f4268h;
        c cVar = this.f4262b;
        if (i4 == -1) {
            this.f4268h = 0;
            this.f4267g[0] = f4;
            this.f4265e[0] = iVar.f4303d;
            this.f4266f[0] = -1;
            iVar.f4312m++;
            iVar.a(cVar);
            this.f4261a++;
            if (this.f4270j) {
                return;
            }
            int i5 = this.f4269i + 1;
            this.f4269i = i5;
            int[] iArr = this.f4265e;
            if (i5 >= iArr.length) {
                this.f4270j = true;
                this.f4269i = iArr.length - 1;
                return;
            }
            return;
        }
        int i6 = -1;
        for (int i7 = 0; i4 != -1 && i7 < this.f4261a; i7++) {
            int i8 = this.f4265e[i4];
            int i9 = iVar.f4303d;
            if (i8 == i9) {
                this.f4267g[i4] = f4;
                return;
            }
            if (i8 < i9) {
                i6 = i4;
            }
            i4 = this.f4266f[i4];
        }
        int length = this.f4269i;
        int i10 = length + 1;
        if (this.f4270j) {
            int[] iArr2 = this.f4265e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i10;
        }
        int[] iArr3 = this.f4265e;
        if (length >= iArr3.length && this.f4261a < iArr3.length) {
            int i11 = 0;
            while (true) {
                int[] iArr4 = this.f4265e;
                if (i11 >= iArr4.length) {
                    break;
                }
                if (iArr4[i11] == -1) {
                    length = i11;
                    break;
                }
                i11++;
            }
        }
        int[] iArr5 = this.f4265e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i12 = this.f4264d * 2;
            this.f4264d = i12;
            this.f4270j = false;
            this.f4269i = length - 1;
            this.f4267g = Arrays.copyOf(this.f4267g, i12);
            this.f4265e = Arrays.copyOf(this.f4265e, this.f4264d);
            this.f4266f = Arrays.copyOf(this.f4266f, this.f4264d);
        }
        this.f4265e[length] = iVar.f4303d;
        this.f4267g[length] = f4;
        if (i6 != -1) {
            int[] iArr6 = this.f4266f;
            iArr6[length] = iArr6[i6];
            iArr6[i6] = length;
        } else {
            this.f4266f[length] = this.f4268h;
            this.f4268h = length;
        }
        iVar.f4312m++;
        iVar.a(cVar);
        int i13 = this.f4261a + 1;
        this.f4261a = i13;
        if (!this.f4270j) {
            this.f4269i++;
        }
        int[] iArr7 = this.f4265e;
        if (i13 >= iArr7.length) {
            this.f4270j = true;
        }
        if (this.f4269i >= iArr7.length) {
            this.f4270j = true;
            this.f4269i = iArr7.length - 1;
        }
    }

    @Override // r.b
    public final float e(c cVar, boolean z3) {
        float fC = c(cVar.f4271a);
        g(cVar.f4271a, z3);
        b bVar = cVar.f4274d;
        int iF = bVar.f();
        for (int i4 = 0; i4 < iF; i4++) {
            i iVarH = bVar.h(i4);
            i(iVarH, bVar.c(iVarH) * fC, z3);
        }
        return fC;
    }

    @Override // r.b
    public final int f() {
        return this.f4261a;
    }

    @Override // r.b
    public final float g(i iVar, boolean z3) {
        int i4 = this.f4268h;
        if (i4 == -1) {
            return 0.0f;
        }
        int i5 = 0;
        int i6 = -1;
        while (i4 != -1 && i5 < this.f4261a) {
            if (this.f4265e[i4] == iVar.f4303d) {
                if (i4 == this.f4268h) {
                    this.f4268h = this.f4266f[i4];
                } else {
                    int[] iArr = this.f4266f;
                    iArr[i6] = iArr[i4];
                }
                if (z3) {
                    iVar.b(this.f4262b);
                }
                iVar.f4312m--;
                this.f4261a--;
                this.f4265e[i4] = -1;
                if (this.f4270j) {
                    this.f4269i = i4;
                }
                return this.f4267g[i4];
            }
            i5++;
            i6 = i4;
            i4 = this.f4266f[i4];
        }
        return 0.0f;
    }

    @Override // r.b
    public final i h(int i4) {
        int i5 = this.f4268h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4261a; i6++) {
            if (i6 == i4) {
                return ((i[]) this.f4263c.f2202d)[this.f4265e[i5]];
            }
            i5 = this.f4266f[i5];
        }
        return null;
    }

    @Override // r.b
    public final void i(i iVar, float f4, boolean z3) {
        if (f4 <= -0.001f || f4 >= 0.001f) {
            int i4 = this.f4268h;
            c cVar = this.f4262b;
            if (i4 == -1) {
                this.f4268h = 0;
                this.f4267g[0] = f4;
                this.f4265e[0] = iVar.f4303d;
                this.f4266f[0] = -1;
                iVar.f4312m++;
                iVar.a(cVar);
                this.f4261a++;
                if (this.f4270j) {
                    return;
                }
                int i5 = this.f4269i + 1;
                this.f4269i = i5;
                int[] iArr = this.f4265e;
                if (i5 >= iArr.length) {
                    this.f4270j = true;
                    this.f4269i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i6 = -1;
            for (int i7 = 0; i4 != -1 && i7 < this.f4261a; i7++) {
                int i8 = this.f4265e[i4];
                int i9 = iVar.f4303d;
                if (i8 == i9) {
                    float[] fArr = this.f4267g;
                    float f5 = fArr[i4] + f4;
                    if (f5 > -0.001f && f5 < 0.001f) {
                        f5 = 0.0f;
                    }
                    fArr[i4] = f5;
                    if (f5 == 0.0f) {
                        if (i4 == this.f4268h) {
                            this.f4268h = this.f4266f[i4];
                        } else {
                            int[] iArr2 = this.f4266f;
                            iArr2[i6] = iArr2[i4];
                        }
                        if (z3) {
                            iVar.b(cVar);
                        }
                        if (this.f4270j) {
                            this.f4269i = i4;
                        }
                        iVar.f4312m--;
                        this.f4261a--;
                        return;
                    }
                    return;
                }
                if (i8 < i9) {
                    i6 = i4;
                }
                i4 = this.f4266f[i4];
            }
            int length = this.f4269i;
            int i10 = length + 1;
            if (this.f4270j) {
                int[] iArr3 = this.f4265e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i10;
            }
            int[] iArr4 = this.f4265e;
            if (length >= iArr4.length && this.f4261a < iArr4.length) {
                int i11 = 0;
                while (true) {
                    int[] iArr5 = this.f4265e;
                    if (i11 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i11] == -1) {
                        length = i11;
                        break;
                    }
                    i11++;
                }
            }
            int[] iArr6 = this.f4265e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i12 = this.f4264d * 2;
                this.f4264d = i12;
                this.f4270j = false;
                this.f4269i = length - 1;
                this.f4267g = Arrays.copyOf(this.f4267g, i12);
                this.f4265e = Arrays.copyOf(this.f4265e, this.f4264d);
                this.f4266f = Arrays.copyOf(this.f4266f, this.f4264d);
            }
            this.f4265e[length] = iVar.f4303d;
            this.f4267g[length] = f4;
            if (i6 != -1) {
                int[] iArr7 = this.f4266f;
                iArr7[length] = iArr7[i6];
                iArr7[i6] = length;
            } else {
                this.f4266f[length] = this.f4268h;
                this.f4268h = length;
            }
            iVar.f4312m++;
            iVar.a(cVar);
            this.f4261a++;
            if (!this.f4270j) {
                this.f4269i++;
            }
            int i13 = this.f4269i;
            int[] iArr8 = this.f4265e;
            if (i13 >= iArr8.length) {
                this.f4270j = true;
                this.f4269i = iArr8.length - 1;
            }
        }
    }

    @Override // r.b
    public final void j(float f4) {
        int i4 = this.f4268h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            float[] fArr = this.f4267g;
            fArr[i4] = fArr[i4] / f4;
            i4 = this.f4266f[i4];
        }
    }

    @Override // r.b
    public final void k() {
        int i4 = this.f4268h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            float[] fArr = this.f4267g;
            fArr[i4] = fArr[i4] * (-1.0f);
            i4 = this.f4266f[i4];
        }
    }

    public final String toString() {
        int i4 = this.f4268h;
        String str = "";
        for (int i5 = 0; i4 != -1 && i5 < this.f4261a; i5++) {
            str = (x.g(str, " -> ") + this.f4267g[i4] + " : ") + ((i[]) this.f4263c.f2202d)[this.f4265e[i4]];
            i4 = this.f4266f[i4];
        }
        return str;
    }
}
