package z1;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class g implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f5329a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f5330b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f5331c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5332d;

    public g(l lVar) {
        this.f5332d = lVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f4, Object obj, Object obj2) {
        this.f5332d.f5365p = f4;
        float[] fArr = this.f5329a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f5330b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i4 = 0; i4 < 9; i4++) {
            float f5 = fArr2[i4];
            float f6 = fArr[i4];
            fArr2[i4] = ((f5 - f6) * f4) + f6;
        }
        Matrix matrix = this.f5331c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
