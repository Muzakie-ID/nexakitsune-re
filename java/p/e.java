package p;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f3978g = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3979c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f3980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f3981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3982f;

    public e() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 80;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (80 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 8;
        this.f3980d = new long[i7];
        this.f3981e = new Object[i7];
    }

    public final void a(long j4, Long l4) {
        int i4 = this.f3982f;
        if (i4 != 0 && j4 <= this.f3980d[i4 - 1]) {
            f(j4, l4);
            return;
        }
        if (this.f3979c && i4 >= this.f3980d.length) {
            d();
        }
        int i5 = this.f3982f;
        if (i5 >= this.f3980d.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            long[] jArr = new long[i9];
            Object[] objArr = new Object[i9];
            long[] jArr2 = this.f3980d;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f3981e;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3980d = jArr;
            this.f3981e = objArr;
        }
        this.f3980d[i5] = j4;
        this.f3981e[i5] = l4;
        this.f3982f = i5 + 1;
    }

    public final void b() {
        int i4 = this.f3982f;
        Object[] objArr = this.f3981e;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f3982f = 0;
        this.f3979c = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f3980d = (long[]) this.f3980d.clone();
            eVar.f3981e = (Object[]) this.f3981e.clone();
            return eVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void d() {
        int i4 = this.f3982f;
        long[] jArr = this.f3980d;
        Object[] objArr = this.f3981e;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != f3978g) {
                if (i6 != i5) {
                    jArr[i5] = jArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.f3979c = false;
        this.f3982f = i5;
    }

    public final Object e(long j4, Long l4) {
        Object obj;
        int iB = d.b(this.f3980d, this.f3982f, j4);
        return (iB < 0 || (obj = this.f3981e[iB]) == f3978g) ? l4 : obj;
    }

    public final void f(long j4, Object obj) {
        int iB = d.b(this.f3980d, this.f3982f, j4);
        if (iB >= 0) {
            this.f3981e[iB] = obj;
            return;
        }
        int i4 = ~iB;
        int i5 = this.f3982f;
        if (i4 < i5) {
            Object[] objArr = this.f3981e;
            if (objArr[i4] == f3978g) {
                this.f3980d[i4] = j4;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f3979c && i5 >= this.f3980d.length) {
            d();
            i4 = ~d.b(this.f3980d, this.f3982f, j4);
        }
        int i6 = this.f3982f;
        if (i6 >= this.f3980d.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            long[] jArr = new long[i10];
            Object[] objArr2 = new Object[i10];
            long[] jArr2 = this.f3980d;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3981e;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3980d = jArr;
            this.f3981e = objArr2;
        }
        int i11 = this.f3982f - i4;
        if (i11 != 0) {
            long[] jArr3 = this.f3980d;
            int i12 = i4 + 1;
            System.arraycopy(jArr3, i4, jArr3, i12, i11);
            Object[] objArr4 = this.f3981e;
            System.arraycopy(objArr4, i4, objArr4, i12, this.f3982f - i4);
        }
        this.f3980d[i4] = j4;
        this.f3981e[i4] = obj;
        this.f3982f++;
    }

    public final int g() {
        if (this.f3979c) {
            d();
        }
        return this.f3982f;
    }

    public final Object h(int i4) {
        if (this.f3979c) {
            d();
        }
        return this.f3981e[i4];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3982f * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3982f; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            if (this.f3979c) {
                d();
            }
            sb.append(this.f3980d[i4]);
            sb.append('=');
            Object objH = h(i4);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
