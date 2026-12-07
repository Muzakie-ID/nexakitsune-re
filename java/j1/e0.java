package j1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends d0 {
    @Override // j1.d0, a2.f
    public final void c(View view, int i4) {
        view.setTransitionVisibility(i4);
    }

    @Override // j1.a0
    public final float d(View view) {
        return view.getTransitionAlpha();
    }

    @Override // j1.a0
    public final void e(View view, float f4) {
        view.setTransitionAlpha(f4);
    }

    @Override // j1.b0
    public final void f(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // j1.b0
    public final void g(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // j1.c0
    public final void h(View view, int i4, int i5, int i6, int i7) {
        view.setLeftTopRightBottom(i4, i5, i6, i7);
    }
}
