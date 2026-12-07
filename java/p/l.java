package p;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f4007f = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f4008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f4009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4010e;

    public l() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 40;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (40 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 4;
        this.f4008c = new int[i7];
        this.f4009d = new Object[i7];
    }

    public final void a(int i4, Object obj) {
        int i5 = this.f4010e;
        if (i5 != 0 && i4 <= this.f4008c[i5 - 1]) {
            d(i4, obj);
            return;
        }
        if (i5 >= this.f4008c.length) {
            int i6 = (i5 + 1) * 4;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 4;
            int[] iArr = new int[i9];
            Object[] objArr = new Object[i9];
            int[] iArr2 = this.f4008c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f4009d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4008c = iArr;
            this.f4009d = objArr;
        }
        this.f4008c[i5] = i4;
        this.f4009d[i5] = obj;
        this.f4010e = i5 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f4008c = (int[]) this.f4008c.clone();
            lVar.f4009d = (Object[]) this.f4009d.clone();
            return lVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final Object c(int i4, Integer num) {
        Object obj;
        int iA = d.a(this.f4010e, i4, this.f4008c);
        return (iA < 0 || (obj = this.f4009d[iA]) == f4007f) ? num : obj;
    }

    public final void d(int i4, Object obj) {
        int iA = d.a(this.f4010e, i4, this.f4008c);
        if (iA >= 0) {
            this.f4009d[iA] = obj;
            return;
        }
        int i5 = ~iA;
        int i6 = this.f4010e;
        if (i5 < i6) {
            Object[] objArr = this.f4009d;
            if (objArr[i5] == f4007f) {
                this.f4008c[i5] = i4;
                objArr[i5] = obj;
                return;
            }
        }
        if (i6 >= this.f4008c.length) {
            int i7 = (i6 + 1) * 4;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 4;
            int[] iArr = new int[i10];
            Object[] objArr2 = new Object[i10];
            int[] iArr2 = this.f4008c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f4009d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4008c = iArr;
            this.f4009d = objArr2;
        }
        int i11 = this.f4010e - i5;
        if (i11 != 0) {
            int[] iArr3 = this.f4008c;
            int i12 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i12, i11);
            Object[] objArr4 = this.f4009d;
            System.arraycopy(objArr4, i5, objArr4, i12, this.f4010e - i5);
        }
        this.f4008c[i5] = i4;
        this.f4009d[i5] = obj;
        this.f4010e++;
    }

    public final String toString() {
        int i4 = this.f4010e;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        for (int i5 = 0; i5 < this.f4010e; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            sb.append(this.f4008c[i5]);
            sb.append('=');
            Object obj = this.f4009d[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
