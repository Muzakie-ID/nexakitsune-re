package k2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.i1;
import k0.g0;
import k0.i0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public ColorStateList A;
    public Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f3306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f3307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f3308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f3309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f3310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f3311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f3313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f3314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f3315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f3318p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i1 f3320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f3321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3322t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3323u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f3324v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f3325w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i1 f3327y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3328z;

    public r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f3309g = context;
        this.f3310h = textInputLayout;
        this.f3315m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f3303a = g2.j.A0(context, R.attr.motionDurationShort4, 217);
        this.f3304b = g2.j.A0(context, R.attr.motionDurationMedium4, 167);
        this.f3305c = g2.j.A0(context, R.attr.motionDurationShort4, 167);
        this.f3306d = g2.j.B0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, n1.a.f3546d);
        LinearInterpolator linearInterpolator = n1.a.f3543a;
        this.f3307e = g2.j.B0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f3308f = g2.j.B0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(TextView textView, int i4) {
        if (this.f3311i == null && this.f3313k == null) {
            Context context = this.f3309g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f3311i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f3311i;
            TextInputLayout textInputLayout = this.f3310h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f3313k = new FrameLayout(context);
            this.f3311i.addView(this.f3313k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i4 == 0 || i4 == 1) {
            this.f3313k.setVisibility(0);
            this.f3313k.addView(textView);
        } else {
            this.f3311i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f3311i.setVisibility(0);
        this.f3312j++;
    }

    public final void b() {
        if (this.f3311i != null) {
            TextInputLayout textInputLayout = this.f3310h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f3309g;
                boolean zA0 = g2.j.a0(context);
                LinearLayout linearLayout = this.f3311i;
                WeakHashMap weakHashMap = w0.f3122a;
                int iF = g0.f(editText);
                if (zA0) {
                    iF = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zA0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int iE = g0.e(editText);
                if (zA0) {
                    iE = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                g0.k(linearLayout, iF, dimensionPixelSize, iE, 0);
            }
        }
    }

    public final void c() {
        Animator animator = this.f3314l;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z3, TextView textView, int i4, int i5, int i6) {
        if (textView == null || !z3) {
            return;
        }
        if (i4 == i6 || i4 == i5) {
            boolean z4 = i6 == i4;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z4 ? 1.0f : 0.0f);
            int i7 = this.f3305c;
            objectAnimatorOfFloat.setDuration(z4 ? this.f3304b : i7);
            objectAnimatorOfFloat.setInterpolator(z4 ? this.f3307e : this.f3308f);
            if (i4 == i6 && i5 != 0) {
                objectAnimatorOfFloat.setStartDelay(i7);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i6 != i4 || i5 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f3315m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f3303a);
            objectAnimatorOfFloat2.setInterpolator(this.f3306d);
            objectAnimatorOfFloat2.setStartDelay(i7);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i4) {
        if (i4 == 1) {
            return this.f3320r;
        }
        if (i4 != 2) {
            return null;
        }
        return this.f3327y;
    }

    public final void f() {
        this.f3318p = null;
        c();
        if (this.f3316n == 1) {
            if (!this.f3326x || TextUtils.isEmpty(this.f3325w)) {
                this.f3317o = 0;
            } else {
                this.f3317o = 2;
            }
        }
        i(this.f3316n, this.f3317o, h(this.f3320r, ""));
    }

    public final void g(TextView textView, int i4) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f3311i;
        if (linearLayout == null) {
            return;
        }
        if ((i4 == 0 || i4 == 1) && (frameLayout = this.f3313k) != null) {
            frameLayout.removeView(textView);
        } else {
            linearLayout.removeView(textView);
        }
        int i5 = this.f3312j - 1;
        this.f3312j = i5;
        LinearLayout linearLayout2 = this.f3311i;
        if (i5 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(TextView textView, CharSequence charSequence) {
        WeakHashMap weakHashMap = w0.f3122a;
        TextInputLayout textInputLayout = this.f3310h;
        return i0.c(textInputLayout) && textInputLayout.isEnabled() && !(this.f3317o == this.f3316n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void i(int i4, int i5, boolean z3) {
        TextView textViewE;
        TextView textViewE2;
        if (i4 == i5) {
            return;
        }
        if (z3) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f3314l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f3326x, this.f3327y, 2, i4, i5);
            d(arrayList, this.f3319q, this.f3320r, 1, i4, i5);
            g2.j.t0(animatorSet, arrayList);
            animatorSet.addListener(new p(this, i5, e(i4), i4, e(i5)));
            animatorSet.start();
        } else if (i4 != i5) {
            if (i5 != 0 && (textViewE2 = e(i5)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i4 != 0 && (textViewE = e(i4)) != null) {
                textViewE.setVisibility(4);
                if (i4 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f3316n = i5;
        }
        TextInputLayout textInputLayout = this.f3310h;
        textInputLayout.r();
        textInputLayout.u(z3, false);
        textInputLayout.x();
    }
}
