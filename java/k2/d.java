package k2;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class d extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f3240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f3241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f3242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.datepicker.n f3243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f3244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f3245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f3246m;

    public d(n nVar) {
        super(nVar);
        this.f3243j = new com.google.android.material.datepicker.n(1, this);
        this.f3244k = new b(this, 0);
        this.f3238e = g2.j.A0(nVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f3239f = g2.j.A0(nVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f3240g = g2.j.B0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, n1.a.f3543a);
        this.f3241h = g2.j.B0(nVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, n1.a.f3546d);
    }

    @Override // k2.o
    public final void a() {
        if (this.f3294b.f3286p != null) {
            return;
        }
        t(u());
    }

    @Override // k2.o
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // k2.o
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // k2.o
    public final View.OnFocusChangeListener e() {
        return this.f3244k;
    }

    @Override // k2.o
    public final View.OnClickListener f() {
        return this.f3243j;
    }

    @Override // k2.o
    public final View.OnFocusChangeListener g() {
        return this.f3244k;
    }

    @Override // k2.o
    public final void m(EditText editText) {
        this.f3242i = editText;
        this.f3293a.setEndIconVisible(u());
    }

    @Override // k2.o
    public final void p(boolean z3) {
        if (this.f3294b.f3286p == null) {
            return;
        }
        t(z3);
    }

    @Override // k2.o
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f3241h);
        valueAnimatorOfFloat.setDuration(this.f3239f);
        valueAnimatorOfFloat.addUpdateListener(new a(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f3240g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i4 = this.f3238e;
        valueAnimatorOfFloat2.setDuration(i4);
        valueAnimatorOfFloat2.addUpdateListener(new a(this, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3245l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f3245l.addListener(new c(this, 0));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i4);
        valueAnimatorOfFloat3.addUpdateListener(new a(this, 1));
        this.f3246m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new c(this, 1));
    }

    @Override // k2.o
    public final void s() {
        EditText editText = this.f3242i;
        if (editText != null) {
            editText.post(new a.d(10, this));
        }
    }

    public final void t(boolean z3) {
        boolean z4 = this.f3294b.d() == z3;
        if (z3 && !this.f3245l.isRunning()) {
            this.f3246m.cancel();
            this.f3245l.start();
            if (z4) {
                this.f3245l.end();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f3245l.cancel();
        this.f3246m.start();
        if (z4) {
            this.f3246m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f3242i;
        return editText != null && (editText.hasFocus() || this.f3296d.hasFocus()) && this.f3242i.getText().length() > 0;
    }
}
