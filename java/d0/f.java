package d0;

import android.graphics.Path;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f1218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f1219b;

    public static void a(Path path, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, boolean z4) {
        double d4;
        double d5;
        double radians = Math.toRadians(f10);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d6 = f4;
        double d7 = f5;
        double d8 = (d7 * dSin) + (d6 * dCos);
        double d9 = d6;
        double d10 = f8;
        double d11 = d8 / d10;
        double d12 = f9;
        double d13 = ((d7 * dCos) + (((double) (-f4)) * dSin)) / d12;
        double d14 = d7;
        double d15 = f7;
        double d16 = ((d15 * dSin) + (((double) f6) * dCos)) / d10;
        double d17 = ((d15 * dCos) + (((double) (-f6)) * dSin)) / d12;
        double d18 = d11 - d16;
        double d19 = d13 - d17;
        double d20 = (d11 + d16) / 2.0d;
        double d21 = (d13 + d17) / 2.0d;
        double d22 = (d19 * d19) + (d18 * d18);
        if (d22 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d22);
            float fSqrt = (float) (Math.sqrt(d22) / 1.99999d);
            a(path, f4, f5, f6, f7, f8 * fSqrt, f9 * fSqrt, f10, z3, z4);
            return;
        }
        double dSqrt = Math.sqrt(d23);
        double d24 = d18 * dSqrt;
        double d25 = dSqrt * d19;
        if (z3 == z4) {
            d4 = d20 - d25;
            d5 = d21 + d24;
        } else {
            d4 = d20 + d25;
            d5 = d21 - d24;
        }
        double dAtan2 = Math.atan2(d13 - d5, d11 - d4);
        double dAtan3 = Math.atan2(d17 - d5, d16 - d4) - dAtan2;
        if (z4 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d26 = d4 * d10;
        double d27 = d5 * d12;
        double d28 = (d26 * dCos) - (d27 * dSin);
        double d29 = (d27 * dCos) + (d26 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d30 = -d10;
        double d31 = d30 * dCos2;
        double d32 = d12 * dSin2;
        double d33 = (d31 * dSin3) - (d32 * dCos3);
        double d34 = d30 * dSin2;
        double d35 = d12 * dCos2;
        double d36 = (dCos3 * d35) + (dSin3 * d34);
        double d37 = d35;
        double d38 = dAtan3 / ((double) iCeil);
        int i4 = 0;
        while (i4 < iCeil) {
            double d39 = dAtan2 + d38;
            double dSin4 = Math.sin(d39);
            double dCos4 = Math.cos(d39);
            double d40 = d38;
            double d41 = (((d10 * dCos2) * dCos4) + d28) - (d32 * dSin4);
            double d42 = d37;
            double d43 = d28;
            double d44 = (d42 * dSin4) + (d10 * dSin2 * dCos4) + d29;
            double d45 = (d31 * dSin4) - (d32 * dCos4);
            double d46 = (dCos4 * d42) + (dSin4 * d34);
            double d47 = d39 - dAtan2;
            double dTan = Math.tan(d47 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d33 * dSqrt2) + d9), (float) ((d36 * dSqrt2) + d14), (float) (d41 - (dSqrt2 * d45)), (float) (d44 - (dSqrt2 * d46)), (float) d41, (float) d44);
            i4++;
            dAtan2 = d39;
            d34 = d34;
            dCos2 = dCos2;
            iCeil = iCeil;
            d36 = d46;
            d10 = d10;
            d33 = d45;
            d9 = d41;
            d14 = d44;
            d28 = d43;
            d38 = d40;
            d37 = d42;
        }
    }

    public static void b(f[] fVarArr, Path path) {
        int i4;
        int i5;
        float[] fArr;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i6 = 6;
        float[] fArr2 = new float[6];
        char c4 = 'm';
        int i7 = 0;
        char c5 = 'm';
        int i8 = 0;
        while (i8 < fVarArr.length) {
            f fVar = fVarArr[i8];
            char c6 = fVar.f1218a;
            float[] fArr3 = fVar.f1219b;
            float f18 = fArr2[i7];
            float f19 = fArr2[1];
            float f20 = fArr2[2];
            float f21 = fArr2[3];
            float f22 = fArr2[4];
            float f23 = fArr2[5];
            switch (c6) {
                case 'A':
                case 'a':
                    i4 = 7;
                    break;
                case 'C':
                case 'c':
                    i4 = i6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i4 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i4 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f22, f23);
                    f18 = f22;
                    f20 = f18;
                    f19 = f23;
                    f21 = f19;
                default:
                    i4 = 2;
                    break;
            }
            float f24 = f22;
            float f25 = f23;
            float f26 = f18;
            float f27 = f19;
            int i9 = i7;
            while (i9 < fArr3.length) {
                if (c6 != 'A') {
                    if (c6 != 'C') {
                        if (c6 == 'H') {
                            i5 = i9;
                            fArr = fArr3;
                            c6 = c6;
                            i8 = i8;
                            path.lineTo(fArr[i5], f27);
                            f26 = fArr[i5];
                        } else if (c6 == 'Q') {
                            i5 = i9;
                            fArr = fArr3;
                            int i10 = i5 + 1;
                            int i11 = i5 + 2;
                            int i12 = i5 + 3;
                            path.quadTo(fArr[i5], fArr[i10], fArr[i11], fArr[i12]);
                            f4 = fArr[i5];
                            f5 = fArr[i10];
                            f26 = fArr[i11];
                            f27 = fArr[i12];
                        } else if (c6 == 'V') {
                            i5 = i9;
                            fArr = fArr3;
                            c6 = c6;
                            i8 = i8;
                            path.lineTo(f26, fArr[i5]);
                            f27 = fArr[i5];
                        } else if (c6 != 'a') {
                            if (c6 != 'c') {
                                if (c6 == 'h') {
                                    i5 = i9;
                                    path.rLineTo(fArr3[i5], 0.0f);
                                    f26 += fArr3[i5];
                                } else if (c6 == 'q') {
                                    i5 = i9;
                                    float f28 = f27;
                                    float f29 = f26;
                                    int i13 = i5 + 1;
                                    int i14 = i5 + 2;
                                    int i15 = i5 + 3;
                                    path.rQuadTo(fArr3[i5], fArr3[i13], fArr3[i14], fArr3[i15]);
                                    float f30 = f29 + fArr3[i5];
                                    float f31 = fArr3[i13] + f28;
                                    float f32 = f29 + fArr3[i14];
                                    f27 = f28 + fArr3[i15];
                                    f21 = f31;
                                    f20 = f30;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i8 = i8;
                                    f26 = f32;
                                } else if (c6 == 'v') {
                                    i5 = i9;
                                    path.rLineTo(0.0f, fArr3[i5]);
                                    f27 += fArr3[i5];
                                } else if (c6 == 'L') {
                                    i5 = i9;
                                    int i16 = i5 + 1;
                                    path.lineTo(fArr3[i5], fArr3[i16]);
                                    f26 = fArr3[i5];
                                    f27 = fArr3[i16];
                                } else if (c6 == 'M') {
                                    i5 = i9;
                                    f26 = fArr3[i5];
                                    f27 = fArr3[i5 + 1];
                                    if (i5 > 0) {
                                        path.lineTo(f26, f27);
                                    } else {
                                        path.moveTo(f26, f27);
                                        f25 = f27;
                                        f24 = f26;
                                    }
                                } else if (c6 == 'S') {
                                    i5 = i9;
                                    float f33 = f27;
                                    float f34 = f26;
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f12 = (f33 * 2.0f) - f21;
                                        f13 = (f34 * 2.0f) - f20;
                                    } else {
                                        f13 = f34;
                                        f12 = f33;
                                    }
                                    int i17 = i5 + 1;
                                    int i18 = i5 + 2;
                                    int i19 = i5 + 3;
                                    path.cubicTo(f13, f12, fArr3[i5], fArr3[i17], fArr3[i18], fArr3[i19]);
                                    float f35 = fArr3[i5];
                                    float f36 = fArr3[i17];
                                    f26 = fArr3[i18];
                                    f27 = fArr3[i19];
                                    f21 = f36;
                                    f20 = f35;
                                } else if (c6 == 'T') {
                                    i5 = i9;
                                    float f37 = f27;
                                    float f38 = f26;
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f7 = (f38 * 2.0f) - f20;
                                        f8 = (f37 * 2.0f) - f21;
                                    } else {
                                        f7 = f38;
                                        f8 = f37;
                                    }
                                    int i20 = i5 + 1;
                                    path.quadTo(f7, f8, fArr3[i5], fArr3[i20]);
                                    f9 = fArr3[i5];
                                    f11 = fArr3[i20];
                                    f21 = f8;
                                    f20 = f7;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i8 = i8;
                                    f26 = f9;
                                    f27 = f11;
                                } else if (c6 == 'l') {
                                    i5 = i9;
                                    int i21 = i5 + 1;
                                    path.rLineTo(fArr3[i5], fArr3[i21]);
                                    f26 += fArr3[i5];
                                    f27 += fArr3[i21];
                                } else if (c6 == c4) {
                                    i5 = i9;
                                    float f39 = fArr3[i5];
                                    f26 += f39;
                                    float f40 = fArr3[i5 + 1];
                                    f27 += f40;
                                    if (i5 > 0) {
                                        path.rLineTo(f39, f40);
                                    } else {
                                        path.rMoveTo(f39, f40);
                                        f25 = f27;
                                        f24 = f26;
                                    }
                                } else if (c6 == 's') {
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f14 = f27 - f21;
                                        f15 = f26 - f20;
                                    } else {
                                        f15 = 0.0f;
                                        f14 = 0.0f;
                                    }
                                    int i22 = i9 + 1;
                                    int i23 = i9 + 2;
                                    int i24 = i9 + 3;
                                    i5 = i9;
                                    f6 = f27;
                                    float f41 = f26;
                                    path.rCubicTo(f15, f14, fArr3[i9], fArr3[i22], fArr3[i23], fArr3[i24]);
                                    f7 = f41 + fArr3[i5];
                                    f8 = f6 + fArr3[i22];
                                    f9 = f41 + fArr3[i23];
                                    f10 = fArr3[i24];
                                } else if (c6 != 't') {
                                    i5 = i9;
                                } else {
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f16 = f26 - f20;
                                        f17 = f27 - f21;
                                    } else {
                                        f17 = 0.0f;
                                        f16 = 0.0f;
                                    }
                                    int i25 = i9 + 1;
                                    path.rQuadTo(f16, f17, fArr3[i9], fArr3[i25]);
                                    float f42 = f16 + f26;
                                    float f43 = f17 + f27;
                                    f26 += fArr3[i9];
                                    f27 += fArr3[i25];
                                    f21 = f43;
                                    i5 = i9;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i8 = i8;
                                    f20 = f42;
                                }
                                fArr = fArr3;
                                c6 = c6;
                                i8 = i8;
                            } else {
                                i5 = i9;
                                f6 = f27;
                                float f44 = f26;
                                int i26 = i5 + 2;
                                int i27 = i5 + 3;
                                int i28 = i5 + 4;
                                int i29 = i5 + 5;
                                path.rCubicTo(fArr3[i5], fArr3[i5 + 1], fArr3[i26], fArr3[i27], fArr3[i28], fArr3[i29]);
                                f7 = f44 + fArr3[i26];
                                f8 = f6 + fArr3[i27];
                                f9 = f44 + fArr3[i28];
                                f10 = fArr3[i29];
                            }
                            f11 = f10 + f6;
                            f21 = f8;
                            f20 = f7;
                            fArr = fArr3;
                            c6 = c6;
                            i8 = i8;
                            f26 = f9;
                            f27 = f11;
                        } else {
                            i5 = i9;
                            float f45 = f27;
                            float f46 = f26;
                            int i30 = i5 + 5;
                            int i31 = i5 + 6;
                            fArr = fArr3;
                            a(path, f46, f45, fArr3[i30] + f46, fArr3[i31] + f45, fArr3[i5], fArr3[i5 + 1], fArr3[i5 + 2], fArr3[i5 + 3] != 0.0f, fArr3[i5 + 4] != 0.0f);
                            f26 = f46 + fArr[i30];
                            f27 = f45 + fArr[i31];
                        }
                        i9 = i5 + i4;
                        c5 = c6;
                        c6 = c5;
                        fArr3 = fArr;
                        i8 = i8;
                        c4 = 'm';
                        i7 = 0;
                    } else {
                        i5 = i9;
                        fArr = fArr3;
                        int i32 = i5 + 2;
                        int i33 = i5 + 3;
                        int i34 = i5 + 4;
                        int i35 = i5 + 5;
                        path.cubicTo(fArr[i5], fArr[i5 + 1], fArr[i32], fArr[i33], fArr[i34], fArr[i35]);
                        f26 = fArr[i34];
                        f27 = fArr[i35];
                        f4 = fArr[i32];
                        f5 = fArr[i33];
                    }
                    f20 = f4;
                    f21 = f5;
                    i9 = i5 + i4;
                    c5 = c6;
                    c6 = c5;
                    fArr3 = fArr;
                    i8 = i8;
                    c4 = 'm';
                    i7 = 0;
                } else {
                    i5 = i9;
                    fArr = fArr3;
                    int i36 = i5 + 5;
                    int i37 = i5 + 6;
                    a(path, f26, f27, fArr[i36], fArr[i37], fArr[i5], fArr[i5 + 1], fArr[i5 + 2], fArr[i5 + 3] != 0.0f, fArr[i5 + 4] != 0.0f);
                    f26 = fArr[i36];
                    f27 = fArr[i37];
                }
                f21 = f27;
                f20 = f26;
                i9 = i5 + i4;
                c5 = c6;
                c6 = c5;
                fArr3 = fArr;
                i8 = i8;
                c4 = 'm';
                i7 = 0;
            }
            int i38 = i8;
            int i39 = i7;
            fArr2[i39] = f26;
            fArr2[1] = f27;
            fArr2[2] = f20;
            fArr2[3] = f21;
            fArr2[4] = f24;
            fArr2[5] = f25;
            i8 = i38 + 1;
            i6 = 6;
            c4 = 'm';
            i7 = i39;
            c5 = fVarArr[i38].f1218a;
        }
    }
}
