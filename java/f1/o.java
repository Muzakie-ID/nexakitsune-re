package f1;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class o implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1739b;

    public /* synthetic */ o(int i4, Object obj) {
        this.f1738a = i4;
        this.f1739b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i4 = this.f1738a;
        Object obj = this.f1739b;
        switch (i4) {
            case 0:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                p pVar = (p) obj;
                pVar.f1744c.setAlpha(iFloatValue);
                pVar.f1745d.setAlpha(iFloatValue);
                pVar.f1760s.invalidate();
                break;
            default:
                ((v) obj).f1862m = valueAnimator.getAnimatedFraction();
                break;
        }
    }
}
