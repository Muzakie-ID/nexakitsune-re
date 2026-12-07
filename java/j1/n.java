package j1;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class n implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0.f[] f2544b;

    public /* synthetic */ n(int i4) {
        this.f2543a = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f4, Object obj, Object obj2) {
        switch (this.f2543a) {
            case 0:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i4 = rect.left;
                int i5 = i4 + ((int) ((rect2.left - i4) * f4));
                int i6 = rect.top;
                int i7 = i6 + ((int) ((rect2.top - i6) * f4));
                int i8 = rect.right;
                int i9 = i8 + ((int) ((rect2.right - i8) * f4));
                int i10 = rect.bottom;
                int i11 = i10 + ((int) ((rect2.bottom - i10) * f4));
                Rect rect3 = (Rect) this.f2544b;
                if (rect3 == null) {
                    return new Rect(i5, i7, i9, i11);
                }
                rect3.set(i5, i7, i9, i11);
                return (Rect) this.f2544b;
            default:
                d0.f[] fVarArr = (d0.f[]) obj;
                d0.f[] fVarArr2 = (d0.f[]) obj2;
                if (!k3.p.b(fVarArr, fVarArr2)) {
                    throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
                }
                if (!k3.p.b(this.f2544b, fVarArr)) {
                    this.f2544b = k3.p.f(fVarArr);
                }
                for (int i12 = 0; i12 < fVarArr.length; i12++) {
                    d0.f fVar = this.f2544b[i12];
                    d0.f fVar2 = fVarArr[i12];
                    d0.f fVar3 = fVarArr2[i12];
                    fVar.getClass();
                    fVar.f1218a = fVar2.f1218a;
                    int i13 = 0;
                    while (true) {
                        float[] fArr = fVar2.f1219b;
                        if (i13 < fArr.length) {
                            fVar.f1219b[i13] = (fVar3.f1219b[i13] * f4) + ((1.0f - f4) * fArr[i13]);
                            i13++;
                        }
                    }
                }
                return this.f2544b;
        }
    }
}
