package c0;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f710f;

    public a(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f705a = f4;
        this.f706b = f5;
        this.f707c = f6;
        this.f708d = f7;
        this.f709e = f8;
        this.f710f = f9;
    }

    public static a a(int i4) {
        r rVar = r.f744k;
        float fB = b.b(Color.red(i4));
        float fB2 = b.b(Color.green(i4));
        float fB3 = b.b(Color.blue(i4));
        float[][] fArr = b.f714d;
        float[] fArr2 = fArr[0];
        float f4 = (fArr2[2] * fB3) + (fArr2[1] * fB2) + (fArr2[0] * fB);
        float[] fArr3 = fArr[1];
        float f5 = (fArr3[2] * fB3) + (fArr3[1] * fB2) + (fArr3[0] * fB);
        float[] fArr4 = fArr[2];
        float f6 = (fB3 * fArr4[2]) + (fB2 * fArr4[1]) + (fB * fArr4[0]);
        float[][] fArr5 = b.f711a;
        float[] fArr6 = fArr5[0];
        float f7 = (fArr6[2] * f6) + (fArr6[1] * f5) + (fArr6[0] * f4);
        float[] fArr7 = fArr5[1];
        float f8 = (fArr7[2] * f6) + (fArr7[1] * f5) + (fArr7[0] * f4);
        float[] fArr8 = fArr5[2];
        float f9 = (f6 * fArr8[2]) + (f5 * fArr8[1]) + (f4 * fArr8[0]);
        float[] fArr9 = rVar.f751g;
        float f10 = fArr9[0] * f7;
        float f11 = fArr9[1] * f8;
        float f12 = fArr9[2] * f9;
        float fAbs = Math.abs(f10);
        float f13 = rVar.f752h;
        float fPow = (float) Math.pow(((double) (fAbs * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d4 = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d4)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d4 * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = fAtan2;
        float f20 = (3.1415927f * f19) / 180.0f;
        float f21 = f18 * rVar.f746b;
        float f22 = rVar.f745a;
        float f23 = rVar.f748d;
        float fPow4 = ((float) Math.pow(f21 / f22, rVar.f754j * f23)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f24 = f22 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, rVar.f750f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f19) < 20.14d ? 360.0f + f19 : f19)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * rVar.f749e) * rVar.f747c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f25 = rVar.f753i * fSqrt;
        Math.sqrt((fPow5 * f23) / f24);
        float f26 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f25 * 0.0228f) + 1.0f)) * 43.85965f;
        double d5 = f20;
        return new a(f19, fSqrt, fPow4, f26, fLog * ((float) Math.cos(d5)), fLog * ((float) Math.sin(d5)));
    }

    public static a b(float f4, float f5, float f6) {
        r rVar = r.f744k;
        float f7 = rVar.f748d;
        double d4 = ((double) f4) / 100.0d;
        Math.sqrt(d4);
        float f8 = rVar.f745a + 4.0f;
        float f9 = rVar.f753i * f5;
        Math.sqrt(((f5 / ((float) Math.sqrt(d4))) * rVar.f748d) / f8);
        float f10 = (1.7f * f4) / ((0.007f * f4) + 1.0f);
        float fLog = ((float) Math.log((((double) f9) * 0.0228d) + 1.0d)) * 43.85965f;
        double d5 = (3.1415927f * f6) / 180.0f;
        return new a(f6, f5, f4, f10, fLog * ((float) Math.cos(d5)), fLog * ((float) Math.sin(d5)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int c(r rVar) {
        float fSqrt;
        float f4 = this.f706b;
        double d4 = f4;
        float f5 = this.f707c;
        if (d4 != 0.0d) {
            double d5 = f5;
            if (d5 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f4 / ((float) Math.sqrt(d5 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, rVar.f750f), 0.73d), 1.1111111111111112d);
        double d6 = (this.f705a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d6) + 3.8d)) * 0.25f;
        float fPow2 = rVar.f745a * ((float) Math.pow(((double) f5) / 100.0d, (1.0d / ((double) rVar.f748d)) / ((double) rVar.f754j)));
        float f6 = fCos * 3846.1538f * rVar.f749e * rVar.f747c;
        float f7 = fPow2 / rVar.f746b;
        float fSin = (float) Math.sin(d6);
        float fCos2 = (float) Math.cos(d6);
        float f8 = (((0.305f + f7) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f6 * 23.0f)));
        float f9 = fCos2 * f8;
        float f10 = f8 * fSin;
        float f11 = f7 * 460.0f;
        float f12 = ((288.0f * f10) + ((451.0f * f9) + f11)) / 1403.0f;
        float f13 = ((f11 - (891.0f * f9)) - (261.0f * f10)) / 1403.0f;
        float f14 = ((f11 - (f9 * 220.0f)) - (f10 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12))));
        float fSignum = Math.signum(f12);
        float f15 = 100.0f / rVar.f752h;
        float fPow3 = fSignum * f15 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f13) * f15 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f14) * f15 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float[] fArr = rVar.f751g;
        float f16 = fPow3 / fArr[0];
        float f17 = fSignum2 / fArr[1];
        float f18 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f712b;
        float[] fArr3 = fArr2[0];
        float f19 = (fArr3[2] * f18) + (fArr3[1] * f17) + (fArr3[0] * f16);
        float[] fArr4 = fArr2[1];
        float f20 = (fArr4[2] * f18) + (fArr4[1] * f17) + (fArr4[0] * f16);
        float[] fArr5 = fArr2[2];
        return d0.a.a(f19, f20, (f18 * fArr5[2]) + (f17 * fArr5[1]) + (f16 * fArr5[0]));
    }
}
