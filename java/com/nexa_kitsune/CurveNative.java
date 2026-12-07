package com.nexa_kitsune;

import e2.a;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CurveNative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CurveNative f1096a = new CurveNative();

    static {
        System.loadLibrary("myapplication");
    }

    public static float[] a(List list) {
        float[] fArr = new float[list.size() * 2];
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a.l0();
                throw null;
            }
            s2.a aVar = (s2.a) obj;
            float fFloatValue = ((Number) aVar.f4404c).floatValue();
            float fFloatValue2 = ((Number) aVar.f4405d).floatValue();
            int i6 = i4 * 2;
            fArr[i6] = fFloatValue;
            fArr[i6 + 1] = fFloatValue2;
            i4 = i5;
        }
        return fArr;
    }

    public final native float[] evaluateNative(int i4, float[] fArr, float f4, float f5);

    public final native float[] sampleNative(int i4, float[] fArr, int i5, float f4);
}
