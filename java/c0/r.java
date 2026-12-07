package c0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final r f744k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f754j;

    static {
        float[] fArr = b.f713c;
        float fC = (float) ((((double) b.c()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f711a;
        float f4 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f5 = fArr3[0] * f4;
        float f6 = fArr[1];
        float f7 = (fArr3[1] * f6) + f5;
        float f8 = fArr[2];
        float f9 = (fArr3[2] * f8) + f7;
        float[] fArr4 = fArr2[1];
        float f10 = (fArr4[2] * f8) + (fArr4[1] * f6) + (fArr4[0] * f4);
        float[] fArr5 = fArr2[2];
        float f11 = (f8 * fArr5[2]) + (f6 * fArr5[1]) + (f4 * fArr5[0]);
        float f12 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fC) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d4 = fExp;
        if (d4 > 1.0d) {
            fExp = 1.0f;
        } else if (d4 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f9) * fExp) + 1.0f) - fExp, (((100.0f / f10) * fExp) + 1.0f) - fExp, (((100.0f / f11) * fExp) + 1.0f) - fExp};
        float f13 = 1.0f / ((5.0f * fC) + 1.0f);
        float f14 = f13 * f13 * f13 * f13;
        float f15 = 1.0f - f14;
        float fCbrt = (0.1f * f15 * f15 * ((float) Math.cbrt(((double) fC) * 5.0d))) + (f14 * fC);
        float fC2 = b.c() / fArr[1];
        double d5 = fC2;
        float fSqrt = ((float) Math.sqrt(d5)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d5, 0.2d));
        float fPow2 = (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f11)) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f9)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f10)) / 100.0d, 0.42d), fPow2};
        float f16 = fArr7[0];
        float f17 = fArr7[1];
        f744k = new r(fC2, ((((400.0f * fPow2) / (fPow2 + 27.13f)) * 0.05f) + (((f16 * 400.0f) / (f16 + 27.13f)) * 2.0f) + ((f17 * 400.0f) / (f17 + 27.13f))) * fPow, fPow, fPow, f12, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public r(float f4, float f5, float f6, float f7, float f8, float f9, float[] fArr, float f10, float f11, float f12) {
        this.f750f = f4;
        this.f745a = f5;
        this.f746b = f6;
        this.f747c = f7;
        this.f748d = f8;
        this.f749e = f9;
        this.f751g = fArr;
        this.f752h = f10;
        this.f753i = f11;
        this.f754j = f12;
    }
}
