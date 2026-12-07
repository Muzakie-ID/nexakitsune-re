package w;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f4841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f4844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f4847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f4848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f4851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4852l;

    public final void a(int i4, float f4) {
        int i5 = this.f4846f;
        int[] iArr = this.f4844d;
        if (i5 >= iArr.length) {
            this.f4844d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f4845e;
            this.f4845e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f4844d;
        int i6 = this.f4846f;
        iArr2[i6] = i4;
        float[] fArr2 = this.f4845e;
        this.f4846f = i6 + 1;
        fArr2[i6] = f4;
    }

    public final void b(int i4, int i5) {
        int i6 = this.f4843c;
        int[] iArr = this.f4841a;
        if (i6 >= iArr.length) {
            this.f4841a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f4842b;
            this.f4842b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f4841a;
        int i7 = this.f4843c;
        iArr3[i7] = i4;
        int[] iArr4 = this.f4842b;
        this.f4843c = i7 + 1;
        iArr4[i7] = i5;
    }

    public final void c(int i4, String str) {
        int i5 = this.f4849i;
        int[] iArr = this.f4847g;
        if (i5 >= iArr.length) {
            this.f4847g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f4848h;
            this.f4848h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f4847g;
        int i6 = this.f4849i;
        iArr2[i6] = i4;
        String[] strArr2 = this.f4848h;
        this.f4849i = i6 + 1;
        strArr2[i6] = str;
    }

    public final void d(int i4, boolean z3) {
        int i5 = this.f4852l;
        int[] iArr = this.f4850j;
        if (i5 >= iArr.length) {
            this.f4850j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f4851k;
            this.f4851k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f4850j;
        int i6 = this.f4852l;
        iArr2[i6] = i4;
        boolean[] zArr2 = this.f4851k;
        this.f4852l = i6 + 1;
        zArr2[i6] = z3;
    }
}
