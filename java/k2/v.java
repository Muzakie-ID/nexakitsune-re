package k2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import k.i1;
import k0.g0;
import k0.i0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class v extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f3343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i1 f3344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f3345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f3346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f3347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f3348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f3350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f3351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3352j;

    public v(TextInputLayout textInputLayout, f.c cVar) {
        CharSequence charSequenceT;
        super(textInputLayout.getContext());
        this.f3343a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f3346d = checkableImageButton;
        i1 i1Var = new i1(getContext(), null);
        this.f3344b = i1Var;
        if (g2.j.a0(getContext())) {
            k0.n.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f3351i;
        checkableImageButton.setOnClickListener(null);
        e2.a.f0(checkableImageButton, onLongClickListener);
        this.f3351i = null;
        checkableImageButton.setOnLongClickListener(null);
        e2.a.f0(checkableImageButton, null);
        if (cVar.u(69)) {
            this.f3347e = g2.j.K(getContext(), cVar, 69);
        }
        if (cVar.u(70)) {
            this.f3348f = e2.a.U(cVar.p(70, -1), null);
        }
        if (cVar.u(66)) {
            b(cVar.m(66));
            if (cVar.u(65) && checkableImageButton.getContentDescription() != (charSequenceT = cVar.t(65))) {
                checkableImageButton.setContentDescription(charSequenceT);
            }
            checkableImageButton.setCheckable(cVar.i(64, true));
        }
        int iL = cVar.l(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iL < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (iL != this.f3349g) {
            this.f3349g = iL;
            checkableImageButton.setMinimumWidth(iL);
            checkableImageButton.setMinimumHeight(iL);
        }
        if (cVar.u(68)) {
            ImageView.ScaleType scaleTypeP = e2.a.p(cVar.p(68, -1));
            this.f3350h = scaleTypeP;
            checkableImageButton.setScaleType(scaleTypeP);
        }
        i1Var.setVisibility(8);
        i1Var.setId(R.id.textinput_prefix_text);
        i1Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = w0.f3122a;
        i0.f(i1Var, 1);
        i1Var.setTextAppearance(cVar.r(60, 0));
        if (cVar.u(61)) {
            i1Var.setTextColor(cVar.j(61));
        }
        CharSequence charSequenceT2 = cVar.t(59);
        this.f3345c = TextUtils.isEmpty(charSequenceT2) ? null : charSequenceT2;
        i1Var.setText(charSequenceT2);
        e();
        addView(checkableImageButton);
        addView(i1Var);
    }

    public final int a() {
        int iB;
        CheckableImageButton checkableImageButton = this.f3346d;
        if (checkableImageButton.getVisibility() == 0) {
            iB = k0.n.b((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        } else {
            iB = 0;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        return g0.f(this.f3344b) + g0.f(this) + iB;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3346d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f3347e;
            PorterDuff.Mode mode = this.f3348f;
            TextInputLayout textInputLayout = this.f3343a;
            e2.a.e(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            e2.a.b0(textInputLayout, checkableImageButton, this.f3347e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f3351i;
        checkableImageButton.setOnClickListener(null);
        e2.a.f0(checkableImageButton, onLongClickListener);
        this.f3351i = null;
        checkableImageButton.setOnLongClickListener(null);
        e2.a.f0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z3) {
        CheckableImageButton checkableImageButton = this.f3346d;
        if ((checkableImageButton.getVisibility() == 0) != z3) {
            checkableImageButton.setVisibility(z3 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int iF;
        EditText editText = this.f3343a.f995d;
        if (editText == null) {
            return;
        }
        if (this.f3346d.getVisibility() == 0) {
            iF = 0;
        } else {
            WeakHashMap weakHashMap = w0.f3122a;
            iF = g0.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = w0.f3122a;
        g0.k(this.f3344b, iF, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i4 = (this.f3345c == null || this.f3352j) ? 8 : 0;
        setVisibility((this.f3346d.getVisibility() == 0 || i4 == 0) ? 0 : 8);
        this.f3344b.setVisibility(i4);
        this.f3343a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        d();
    }
}
