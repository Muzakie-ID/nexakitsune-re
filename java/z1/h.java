package z1;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f5333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f5334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f5336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f5337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f5338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f5339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Matrix f5340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f5341i;

    public h(l lVar, float f4, float f5, float f6, float f7, float f8, float f9, float f10, Matrix matrix) {
        this.f5341i = lVar;
        this.f5333a = f4;
        this.f5334b = f5;
        this.f5335c = f6;
        this.f5336d = f7;
        this.f5337e = f8;
        this.f5338f = f9;
        this.f5339g = f10;
        this.f5340h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        l lVar = this.f5341i;
        lVar.f5368s.setAlpha(n1.a.b(this.f5333a, this.f5334b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = lVar.f5368s;
        float f4 = this.f5335c;
        float f5 = this.f5336d;
        floatingActionButton.setScaleX(n1.a.a(f4, f5, fFloatValue));
        lVar.f5368s.setScaleY(n1.a.a(this.f5337e, f5, fFloatValue));
        float f6 = this.f5338f;
        float f7 = this.f5339g;
        lVar.f5365p = n1.a.a(f6, f7, fFloatValue);
        float fA = n1.a.a(f6, f7, fFloatValue);
        Matrix matrix = this.f5340h;
        lVar.a(fA, matrix);
        lVar.f5368s.setImageMatrix(matrix);
    }
}
