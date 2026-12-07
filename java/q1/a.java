package q1;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4224b;

    public /* synthetic */ a(int i4, Object obj) {
        this.f4223a = i4;
        this.f4224b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i4 = this.f4223a;
        Object obj = this.f4224b;
        switch (i4) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g2.g gVar = ((BottomSheetBehavior) obj).f790i;
                if (gVar != null) {
                    g2.f fVar = gVar.f2039a;
                    if (fVar.f2026j != fFloatValue) {
                        fVar.f2026j = fFloatValue;
                        gVar.f2043e = true;
                        gVar.invalidateSelf();
                    }
                }
                break;
            default:
                ((TextInputLayout) obj).f1030u0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
