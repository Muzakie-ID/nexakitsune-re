package com.google.android.material.textfield;

import a2.b;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b0.d;
import b0.e;
import com.google.android.material.internal.CheckableImageButton;
import f.c;
import g2.f;
import g2.g;
import g2.j;
import g2.k;
import g2.l;
import i0.o;
import j1.i;
import j1.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k.b3;
import k.i1;
import k.u1;
import k0.f0;
import k0.g0;
import k0.i0;
import k0.n0;
import k0.w0;
import k2.h;
import k2.m;
import k2.n;
import k2.q;
import k2.r;
import k2.t;
import k2.v;
import k2.w;
import k2.x;
import k2.y;
import k2.z;
import m2.a;
import o0.p;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] B0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public ColorStateList A;
    public boolean A0;
    public ColorStateList B;
    public boolean C;
    public CharSequence D;
    public boolean E;
    public g F;
    public g G;
    public StateListDrawable H;
    public boolean I;
    public g J;
    public g K;
    public l L;
    public boolean M;
    public final int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Rect V;
    public final Rect W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f989a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f990a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f991b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Typeface f992b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f993c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f994c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f995d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f996d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f997e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinkedHashSet f998e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f999f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f1000f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1001g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1002g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1003h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f1004h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1005i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f1006i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f1007j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ColorStateList f1008j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1009k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f1010k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1011l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f1012l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1013m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f1014m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y f1015n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f1016n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i1 f1017o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f1018o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1019p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1020p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1021q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f1022q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f1023r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1024r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1025s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1026s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i1 f1027t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f1028t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f1029u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final b f1030u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1031v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1032v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i f1033w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f1034w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f1035x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ValueAnimator f1036x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f1037y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f1038y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f1039z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f1040z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v32 */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        ?? r4;
        super(a.a(context, attributeSet, top.niunaijun.blackbox.R.attr.textInputStyle, top.niunaijun.blackbox.R.style.Widget_Design_TextInputLayout), attributeSet, top.niunaijun.blackbox.R.attr.textInputStyle);
        this.f999f = -1;
        this.f1001g = -1;
        this.f1003h = -1;
        this.f1005i = -1;
        this.f1007j = new r(this);
        this.f1015n = new w(0);
        this.V = new Rect();
        this.W = new Rect();
        this.f990a0 = new RectF();
        this.f998e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.f1030u0 = bVar;
        this.A0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f989a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = n1.a.f3543a;
        bVar.Q = linearInterpolator;
        bVar.h(false);
        bVar.P = linearInterpolator;
        bVar.h(false);
        if (bVar.f129g != 8388659) {
            bVar.f129g = 8388659;
            bVar.h(false);
        }
        int[] iArr = m1.a.B;
        a2.l.a(context2, attributeSet, top.niunaijun.blackbox.R.attr.textInputStyle, top.niunaijun.blackbox.R.style.Widget_Design_TextInputLayout);
        a2.l.b(context2, attributeSet, iArr, top.niunaijun.blackbox.R.attr.textInputStyle, top.niunaijun.blackbox.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        c cVar = new c(context2, context2.obtainStyledAttributes(attributeSet, iArr, top.niunaijun.blackbox.R.attr.textInputStyle, top.niunaijun.blackbox.R.style.Widget_Design_TextInputLayout));
        v vVar = new v(this, cVar);
        this.f991b = vVar;
        this.C = cVar.i(48, true);
        setHint(cVar.t(4));
        this.f1034w0 = cVar.i(47, true);
        this.f1032v0 = cVar.i(42, true);
        if (cVar.u(6)) {
            setMinEms(cVar.p(6, -1));
        } else if (cVar.u(3)) {
            setMinWidth(cVar.l(3, -1));
        }
        if (cVar.u(5)) {
            setMaxEms(cVar.p(5, -1));
        } else if (cVar.u(2)) {
            setMaxWidth(cVar.l(2, -1));
        }
        this.L = l.b(context2, attributeSet, top.niunaijun.blackbox.R.attr.textInputStyle, top.niunaijun.blackbox.R.style.Widget_Design_TextInputLayout).a();
        this.N = context2.getResources().getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.P = cVar.k(9, 0);
        this.R = cVar.l(16, context2.getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.S = cVar.l(17, context2.getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.Q = this.R;
        float dimension = ((TypedArray) cVar.f1371c).getDimension(13, -1.0f);
        float dimension2 = ((TypedArray) cVar.f1371c).getDimension(12, -1.0f);
        float dimension3 = ((TypedArray) cVar.f1371c).getDimension(10, -1.0f);
        float dimension4 = ((TypedArray) cVar.f1371c).getDimension(11, -1.0f);
        k kVarE = this.L.e();
        if (dimension >= 0.0f) {
            kVarE.f2071e = new g2.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            kVarE.f2072f = new g2.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            kVarE.f2073g = new g2.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            kVarE.f2074h = new g2.a(dimension4);
        }
        this.L = kVarE.a();
        ColorStateList colorStateListK = j.K(context2, cVar, 7);
        if (colorStateListK != null) {
            int defaultColor = colorStateListK.getDefaultColor();
            this.f1018o0 = defaultColor;
            this.U = defaultColor;
            if (colorStateListK.isStateful()) {
                this.f1020p0 = colorStateListK.getColorForState(new int[]{-16842910}, -1);
                this.f1022q0 = colorStateListK.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f1024r0 = colorStateListK.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f1022q0 = this.f1018o0;
                ColorStateList colorStateListB = e.b(context2, top.niunaijun.blackbox.R.color.mtrl_filled_background_color);
                this.f1020p0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f1024r0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.U = 0;
            this.f1018o0 = 0;
            this.f1020p0 = 0;
            this.f1022q0 = 0;
            this.f1024r0 = 0;
        }
        if (cVar.u(1)) {
            ColorStateList colorStateListJ = cVar.j(1);
            this.f1008j0 = colorStateListJ;
            this.f1006i0 = colorStateListJ;
        }
        ColorStateList colorStateListK2 = j.K(context2, cVar, 14);
        this.f1014m0 = ((TypedArray) cVar.f1371c).getColor(14, 0);
        Object obj = e.f632a;
        this.f1010k0 = d.a(context2, top.niunaijun.blackbox.R.color.mtrl_textinput_default_box_stroke_color);
        this.f1026s0 = d.a(context2, top.niunaijun.blackbox.R.color.mtrl_textinput_disabled_color);
        this.f1012l0 = d.a(context2, top.niunaijun.blackbox.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListK2 != null) {
            setBoxStrokeColorStateList(colorStateListK2);
        }
        if (cVar.u(15)) {
            setBoxStrokeErrorColor(j.K(context2, cVar, 15));
        }
        if (cVar.r(49, -1) != -1) {
            r4 = 0;
            setHintTextAppearance(cVar.r(49, 0));
        } else {
            r4 = 0;
        }
        this.A = cVar.j(24);
        this.B = cVar.j(25);
        int iR = cVar.r(40, r4);
        CharSequence charSequenceT = cVar.t(35);
        int iP = cVar.p(34, 1);
        boolean zI = cVar.i(36, r4);
        int iR2 = cVar.r(45, r4);
        boolean zI2 = cVar.i(44, r4);
        CharSequence charSequenceT2 = cVar.t(43);
        int iR3 = cVar.r(57, r4);
        CharSequence charSequenceT3 = cVar.t(56);
        boolean zI3 = cVar.i(18, r4);
        setCounterMaxLength(cVar.p(19, -1));
        this.f1021q = cVar.r(22, 0);
        this.f1019p = cVar.r(20, 0);
        setBoxBackgroundMode(cVar.p(8, 0));
        setErrorContentDescription(charSequenceT);
        setErrorAccessibilityLiveRegion(iP);
        setCounterOverflowTextAppearance(this.f1019p);
        setHelperTextTextAppearance(iR2);
        setErrorTextAppearance(iR);
        setCounterTextAppearance(this.f1021q);
        setPlaceholderText(charSequenceT3);
        setPlaceholderTextAppearance(iR3);
        if (cVar.u(41)) {
            setErrorTextColor(cVar.j(41));
        }
        if (cVar.u(46)) {
            setHelperTextColor(cVar.j(46));
        }
        if (cVar.u(50)) {
            setHintTextColor(cVar.j(50));
        }
        if (cVar.u(23)) {
            setCounterTextColor(cVar.j(23));
        }
        if (cVar.u(21)) {
            setCounterOverflowTextColor(cVar.j(21));
        }
        if (cVar.u(58)) {
            setPlaceholderTextColor(cVar.j(58));
        }
        n nVar = new n(this, cVar);
        this.f993c = nVar;
        boolean zI4 = cVar.i(0, true);
        cVar.x();
        f0.s(this, 2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26 && i4 >= 26) {
            n0.m(this, 1);
        }
        frameLayout.addView(vVar);
        frameLayout.addView(nVar);
        addView(frameLayout);
        setEnabled(zI4);
        setHelperTextEnabled(zI2);
        setErrorEnabled(zI);
        setCounterEnabled(zI3);
        setHelperText(charSequenceT2);
    }

    private Drawable getEditTextBoxBackground() {
        int iA;
        EditText editText = this.f995d;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.F;
        }
        int iX = e2.a.x(this.f995d, top.niunaijun.blackbox.R.attr.colorControlHighlight);
        int i4 = this.O;
        int[][] iArr = B0;
        if (i4 != 2) {
            if (i4 != 1) {
                return null;
            }
            g gVar = this.F;
            int i5 = this.U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{e2.a.I(0.1f, iX, i5), i5}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.F;
        TypedValue typedValueE0 = e2.a.e0(context, "TextInputLayout", top.niunaijun.blackbox.R.attr.colorSurface);
        int i6 = typedValueE0.resourceId;
        if (i6 != 0) {
            Object obj = e.f632a;
            iA = d.a(context, i6);
        } else {
            iA = typedValueE0.data;
        }
        g gVar3 = new g(gVar2.f2039a.f2017a);
        int I = e2.a.I(0.1f, iX, iA);
        gVar3.k(new ColorStateList(iArr, new int[]{I, 0}));
        gVar3.setTint(iA);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{I, iA});
        g gVar4 = new g(gVar2.f2039a.f2017a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.H.addState(new int[0], f(false));
        }
        return this.H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.G == null) {
            this.G = f(true);
        }
        return this.G;
    }

    public static void k(ViewGroup viewGroup, boolean z3) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            childAt.setEnabled(z3);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z3);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f995d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f995d = editText;
        int i4 = this.f999f;
        if (i4 != -1) {
            setMinEms(i4);
        } else {
            setMinWidth(this.f1003h);
        }
        int i5 = this.f1001g;
        if (i5 != -1) {
            setMaxEms(i5);
        } else {
            setMaxWidth(this.f1005i);
        }
        this.I = false;
        i();
        setTextInputAccessibilityDelegate(new x(this));
        Typeface typeface = this.f995d.getTypeface();
        b bVar = this.f1030u0;
        bVar.m(typeface);
        float textSize = this.f995d.getTextSize();
        if (bVar.f130h != textSize) {
            bVar.f130h = textSize;
            bVar.h(false);
        }
        int i6 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f995d.getLetterSpacing();
        if (bVar.W != letterSpacing) {
            bVar.W = letterSpacing;
            bVar.h(false);
        }
        int gravity = this.f995d.getGravity();
        int i7 = (gravity & (-113)) | 48;
        if (bVar.f129g != i7) {
            bVar.f129g = i7;
            bVar.h(false);
        }
        if (bVar.f127f != gravity) {
            bVar.f127f = gravity;
            bVar.h(false);
        }
        this.f995d.addTextChangedListener(new b3(this, 1));
        if (this.f1006i0 == null) {
            this.f1006i0 = this.f995d.getHintTextColors();
        }
        if (this.C) {
            if (TextUtils.isEmpty(this.D)) {
                CharSequence hint = this.f995d.getHint();
                this.f997e = hint;
                setHint(hint);
                this.f995d.setHint((CharSequence) null);
            }
            this.E = true;
        }
        if (i6 >= 29) {
            p();
        }
        if (this.f1017o != null) {
            n(this.f995d.getText());
        }
        r();
        this.f1007j.b();
        this.f991b.bringToFront();
        n nVar = this.f993c;
        nVar.bringToFront();
        Iterator it = this.f998e0.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(this);
        }
        nVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.D)) {
            return;
        }
        this.D = charSequence;
        b bVar = this.f1030u0;
        if (charSequence == null || !TextUtils.equals(bVar.A, charSequence)) {
            bVar.A = charSequence;
            bVar.B = null;
            Bitmap bitmap = bVar.E;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.E = null;
            }
            bVar.h(false);
        }
        if (this.f1028t0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z3) {
        if (this.f1025s == z3) {
            return;
        }
        if (z3) {
            i1 i1Var = this.f1027t;
            if (i1Var != null) {
                this.f989a.addView(i1Var);
                this.f1027t.setVisibility(0);
            }
        } else {
            i1 i1Var2 = this.f1027t;
            if (i1Var2 != null) {
                i1Var2.setVisibility(8);
            }
            this.f1027t = null;
        }
        this.f1025s = z3;
    }

    public final void a(float f4) {
        b bVar = this.f1030u0;
        if (bVar.f119b == f4) {
            return;
        }
        int i4 = 1;
        if (this.f1036x0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f1036x0 = valueAnimator;
            valueAnimator.setInterpolator(j.B0(getContext(), top.niunaijun.blackbox.R.attr.motionEasingEmphasizedInterpolator, n1.a.f3544b));
            this.f1036x0.setDuration(j.A0(getContext(), top.niunaijun.blackbox.R.attr.motionDurationMedium4, 167));
            this.f1036x0.addUpdateListener(new q1.a(i4, this));
        }
        this.f1036x0.setFloatValues(bVar.f119b, f4);
        this.f1036x0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i4, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f989a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i4;
        int i5;
        g gVar = this.F;
        if (gVar == null) {
            return;
        }
        l lVar = gVar.f2039a.f2017a;
        l lVar2 = this.L;
        if (lVar != lVar2) {
            gVar.setShapeAppearanceModel(lVar2);
        }
        if (this.O == 2 && (i4 = this.Q) > -1 && (i5 = this.T) != 0) {
            g gVar2 = this.F;
            gVar2.f2039a.f2027k = i4;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i5);
            f fVar = gVar2.f2039a;
            if (fVar.f2020d != colorStateListValueOf) {
                fVar.f2020d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iB = this.U;
        if (this.O == 1) {
            iB = d0.a.b(this.U, e2.a.w(getContext(), top.niunaijun.blackbox.R.attr.colorSurface, 0));
        }
        this.U = iB;
        this.F.k(ColorStateList.valueOf(iB));
        g gVar3 = this.J;
        if (gVar3 != null && this.K != null) {
            if (this.Q > -1 && this.T != 0) {
                gVar3.k(this.f995d.isFocused() ? ColorStateList.valueOf(this.f1010k0) : ColorStateList.valueOf(this.T));
                this.K.k(ColorStateList.valueOf(this.T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.C) {
            return 0;
        }
        int i4 = this.O;
        b bVar = this.f1030u0;
        if (i4 == 0) {
            fD = bVar.d();
        } else {
            if (i4 != 2) {
                return 0;
            }
            fD = bVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final i d() {
        i iVar = new i();
        iVar.f2532z = 3;
        iVar.f2557e = j.A0(getContext(), top.niunaijun.blackbox.R.attr.motionDurationShort2, 87);
        iVar.f2558f = j.B0(getContext(), top.niunaijun.blackbox.R.attr.motionEasingLinearInterpolator, n1.a.f3543a);
        return iVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i4) {
        EditText editText = this.f995d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i4);
            return;
        }
        if (this.f997e != null) {
            boolean z3 = this.E;
            this.E = false;
            CharSequence hint = editText.getHint();
            this.f995d.setHint(this.f997e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i4);
                return;
            } finally {
                this.f995d.setHint(hint);
                this.E = z3;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i4);
        onProvideAutofillVirtualStructure(viewStructure, i4);
        FrameLayout frameLayout = this.f989a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i5 = 0; i5 < frameLayout.getChildCount(); i5++) {
            View childAt = frameLayout.getChildAt(i5);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i5);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i4);
            if (childAt == this.f995d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f1040z0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f1040z0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        int i4;
        super.draw(canvas);
        boolean z3 = this.C;
        b bVar = this.f1030u0;
        if (z3) {
            bVar.getClass();
            int iSave = canvas.save();
            if (bVar.B != null) {
                RectF rectF = bVar.f125e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.N;
                    textPaint.setTextSize(bVar.G);
                    float f4 = bVar.f138p;
                    float f5 = bVar.f139q;
                    float f6 = bVar.F;
                    if (f6 != 1.0f) {
                        canvas.scale(f6, f6, f4, f5);
                    }
                    if (bVar.f124d0 <= 1 || bVar.C) {
                        canvas.translate(f4, f5);
                        bVar.Y.draw(canvas);
                    } else {
                        float lineStart = bVar.f138p - bVar.Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f5);
                        float f7 = alpha;
                        textPaint.setAlpha((int) (bVar.f120b0 * f7));
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 31) {
                            float f8 = bVar.H;
                            float f9 = bVar.I;
                            float f10 = bVar.J;
                            int i6 = bVar.K;
                            textPaint.setShadowLayer(f8, f9, f10, d0.a.d(i6, (textPaint.getAlpha() * Color.alpha(i6)) / 255));
                        }
                        bVar.Y.draw(canvas);
                        textPaint.setAlpha((int) (bVar.f118a0 * f7));
                        if (i5 >= 31) {
                            float f11 = bVar.H;
                            float f12 = bVar.I;
                            float f13 = bVar.J;
                            int i7 = bVar.K;
                            textPaint.setShadowLayer(f11, f12, f13, d0.a.d(i7, (Color.alpha(i7) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = bVar.Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f122c0;
                        float f14 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f14, textPaint);
                        if (i5 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.I, bVar.J, bVar.K);
                        }
                        String strTrim = bVar.f122c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            i4 = 0;
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        } else {
                            i4 = 0;
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(bVar.Y.getLineEnd(i4), str.length()), 0.0f, f14, (Paint) textPaint);
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.K == null || (gVar = this.J) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f995d.isFocused()) {
            Rect bounds = this.K.getBounds();
            Rect bounds2 = this.J.getBounds();
            float f15 = bVar.f119b;
            int iCenterX = bounds2.centerX();
            bounds.left = n1.a.c(f15, iCenterX, bounds2.left);
            bounds.right = n1.a.c(f15, iCenterX, bounds2.right);
            this.K.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z3;
        ColorStateList colorStateList;
        if (this.f1038y0) {
            return;
        }
        this.f1038y0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        b bVar = this.f1030u0;
        if (bVar != null) {
            bVar.L = drawableState;
            ColorStateList colorStateList2 = bVar.f133k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = bVar.f132j) == null || !colorStateList.isStateful())) {
                z3 = false;
            } else {
                bVar.h(false);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (this.f995d != null) {
            WeakHashMap weakHashMap = w0.f3122a;
            u(i0.c(this) && isEnabled(), false);
        }
        r();
        x();
        if (z3) {
            invalidate();
        }
        this.f1038y0 = false;
    }

    public final boolean e() {
        return this.C && !TextUtils.isEmpty(this.D) && (this.F instanceof h);
    }

    public final g f(boolean z3) {
        int iA;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_shape_corner_size_small_component);
        float f4 = z3 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f995d;
        float popupElevation = editText instanceof t ? ((t) editText).getPopupElevation() : getResources().getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        g2.i iVar = new g2.i();
        g2.i iVar2 = new g2.i();
        g2.i iVar3 = new g2.i();
        g2.i iVar4 = new g2.i();
        g2.e eVarR = e2.a.r();
        g2.e eVarR2 = e2.a.r();
        g2.e eVarR3 = e2.a.r();
        g2.e eVarR4 = e2.a.r();
        g2.a aVar = new g2.a(f4);
        g2.a aVar2 = new g2.a(f4);
        g2.a aVar3 = new g2.a(dimensionPixelOffset);
        g2.a aVar4 = new g2.a(dimensionPixelOffset);
        l lVar = new l();
        lVar.f2080a = iVar;
        lVar.f2081b = iVar2;
        lVar.f2082c = iVar3;
        lVar.f2083d = iVar4;
        lVar.f2084e = aVar;
        lVar.f2085f = aVar2;
        lVar.f2086g = aVar4;
        lVar.f2087h = aVar3;
        lVar.f2088i = eVarR;
        lVar.f2089j = eVarR2;
        lVar.f2090k = eVarR3;
        lVar.f2091l = eVarR4;
        EditText editText2 = this.f995d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof t ? ((t) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g.f2038w;
            TypedValue typedValueE0 = e2.a.e0(context, g.class.getSimpleName(), top.niunaijun.blackbox.R.attr.colorSurface);
            int i4 = typedValueE0.resourceId;
            if (i4 != 0) {
                Object obj = e.f632a;
                iA = d.a(context, i4);
            } else {
                iA = typedValueE0.data;
            }
            dropDownBackgroundTintList = ColorStateList.valueOf(iA);
        }
        g gVar = new g();
        gVar.i(context);
        gVar.k(dropDownBackgroundTintList);
        gVar.j(popupElevation);
        gVar.setShapeAppearanceModel(lVar);
        f fVar = gVar.f2039a;
        if (fVar.f2024h == null) {
            fVar.f2024h = new Rect();
        }
        gVar.f2039a.f2024h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i4, boolean z3) {
        int compoundPaddingLeft;
        if (z3 || getPrefixText() == null) {
            compoundPaddingLeft = (!z3 || getSuffixText() == null) ? this.f995d.getCompoundPaddingLeft() : this.f993c.c();
        } else {
            compoundPaddingLeft = this.f991b.a();
        }
        return compoundPaddingLeft + i4;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f995d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i4 = this.O;
        if (i4 == 1 || i4 == 2) {
            return this.F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.U;
    }

    public int getBoxBackgroundMode() {
        return this.O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zG = e2.a.G(this);
        RectF rectF = this.f990a0;
        return zG ? this.L.f2087h.a(rectF) : this.L.f2086g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zG = e2.a.G(this);
        RectF rectF = this.f990a0;
        return zG ? this.L.f2086g.a(rectF) : this.L.f2087h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zG = e2.a.G(this);
        RectF rectF = this.f990a0;
        return zG ? this.L.f2084e.a(rectF) : this.L.f2085f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zG = e2.a.G(this);
        RectF rectF = this.f990a0;
        return zG ? this.L.f2085f.a(rectF) : this.L.f2084e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f1014m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f1016n0;
    }

    public int getBoxStrokeWidth() {
        return this.R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.S;
    }

    public int getCounterMaxLength() {
        return this.f1011l;
    }

    public CharSequence getCounterOverflowDescription() {
        i1 i1Var;
        if (this.f1009k && this.f1013m && (i1Var = this.f1017o) != null) {
            return i1Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f1039z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f1037y;
    }

    public ColorStateList getCursorColor() {
        return this.A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f1006i0;
    }

    public EditText getEditText() {
        return this.f995d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f993c.f3277g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f993c.f3277g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f993c.f3283m;
    }

    public int getEndIconMode() {
        return this.f993c.f3279i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f993c.f3284n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f993c.f3277g;
    }

    public CharSequence getError() {
        r rVar = this.f1007j;
        if (rVar.f3319q) {
            return rVar.f3318p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f1007j.f3322t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f1007j.f3321s;
    }

    public int getErrorCurrentTextColors() {
        i1 i1Var = this.f1007j.f3320r;
        if (i1Var != null) {
            return i1Var.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f993c.f3273c.getDrawable();
    }

    public CharSequence getHelperText() {
        r rVar = this.f1007j;
        if (rVar.f3326x) {
            return rVar.f3325w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        i1 i1Var = this.f1007j.f3327y;
        if (i1Var != null) {
            return i1Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f1030u0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.f1030u0;
        return bVar.e(bVar.f133k);
    }

    public ColorStateList getHintTextColor() {
        return this.f1008j0;
    }

    public y getLengthCounter() {
        return this.f1015n;
    }

    public int getMaxEms() {
        return this.f1001g;
    }

    public int getMaxWidth() {
        return this.f1005i;
    }

    public int getMinEms() {
        return this.f999f;
    }

    public int getMinWidth() {
        return this.f1003h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f993c.f3277g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f993c.f3277g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f1025s) {
            return this.f1023r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f1031v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f1029u;
    }

    public CharSequence getPrefixText() {
        return this.f991b.f3345c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f991b.f3344b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f991b.f3344b;
    }

    public l getShapeAppearanceModel() {
        return this.L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f991b.f3346d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f991b.f3346d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f991b.f3349g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f991b.f3350h;
    }

    public CharSequence getSuffixText() {
        return this.f993c.f3286p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f993c.f3287q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f993c.f3287q;
    }

    public Typeface getTypeface() {
        return this.f992b0;
    }

    public final int h(int i4, boolean z3) {
        int compoundPaddingRight;
        if (z3 || getSuffixText() == null) {
            compoundPaddingRight = (!z3 || getPrefixText() == null) ? this.f995d.getCompoundPaddingRight() : this.f991b.a();
        } else {
            compoundPaddingRight = this.f993c.c();
        }
        return i4 - compoundPaddingRight;
    }

    public final void i() {
        int i4 = this.O;
        if (i4 == 0) {
            this.F = null;
            this.J = null;
            this.K = null;
        } else if (i4 == 1) {
            this.F = new g(this.L);
            this.J = new g();
            this.K = new g();
        } else {
            if (i4 != 2) {
                throw new IllegalArgumentException(this.O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.C || (this.F instanceof h)) {
                this.F = new g(this.L);
            } else {
                l lVar = this.L;
                int i5 = h.f3249y;
                if (lVar == null) {
                    lVar = new l();
                }
                this.F = new k2.g(new k2.f(lVar, new RectF()));
            }
            this.J = null;
            this.K = null;
        }
        s();
        x();
        if (this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.P = getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (j.a0(getContext())) {
                this.P = getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f995d != null && this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f995d;
                WeakHashMap weakHashMap = w0.f3122a;
                g0.k(editText, g0.f(editText), getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_filled_edittext_font_2_0_padding_top), g0.e(this.f995d), getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (j.a0(getContext())) {
                EditText editText2 = this.f995d;
                WeakHashMap weakHashMap2 = w0.f3122a;
                g0.k(editText2, g0.f(editText2), getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_filled_edittext_font_1_3_padding_top), g0.e(this.f995d), getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.O != 0) {
            t();
        }
        EditText editText3 = this.f995d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i6 = this.O;
                if (i6 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i6 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    public final void j() {
        float f4;
        float f5;
        float f6;
        RectF rectF;
        float f7;
        int i4;
        int i5;
        if (e()) {
            int width = this.f995d.getWidth();
            int gravity = this.f995d.getGravity();
            b bVar = this.f1030u0;
            boolean zB = bVar.b(bVar.A);
            bVar.C = zB;
            Rect rect = bVar.f123d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i5 = rect.left;
                        f6 = i5;
                    } else {
                        f4 = rect.right;
                        f5 = bVar.Z;
                    }
                } else if (zB) {
                    f4 = rect.right;
                    f5 = bVar.Z;
                } else {
                    i5 = rect.left;
                    f6 = i5;
                }
                float fMax = Math.max(f6, rect.left);
                rectF = this.f990a0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f7 = (width / 2.0f) + (bVar.Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (bVar.C) {
                        f7 = fMax + bVar.Z;
                    } else {
                        i4 = rect.right;
                        f7 = i4;
                    }
                } else if (bVar.C) {
                    i4 = rect.right;
                    f7 = i4;
                } else {
                    f7 = bVar.Z + fMax;
                }
                rectF.right = Math.min(f7, rect.right);
                rectF.bottom = bVar.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f8 = rectF.left;
                float f9 = this.N;
                rectF.left = f8 - f9;
                rectF.right += f9;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.Q);
                h hVar = (h) this.F;
                hVar.getClass();
                hVar.o(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f4 = width / 2.0f;
            f5 = bVar.Z / 2.0f;
            f6 = f4 - f5;
            float fMax2 = Math.max(f6, rect.left);
            rectF = this.f990a0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f7 = (width / 2.0f) + (bVar.Z / 2.0f);
            } else {
                f7 = (width / 2.0f) + (bVar.Z / 2.0f);
            }
            rectF.right = Math.min(f7, rect.right);
            rectF.bottom = bVar.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(TextView textView, int i4) {
        try {
            textView.setTextAppearance(i4);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(top.niunaijun.blackbox.R.style.TextAppearance_AppCompat_Caption);
        Context context = getContext();
        Object obj = e.f632a;
        textView.setTextColor(d.a(context, top.niunaijun.blackbox.R.color.design_error));
    }

    public final boolean m() {
        r rVar = this.f1007j;
        return (rVar.f3317o != 1 || rVar.f3320r == null || TextUtils.isEmpty(rVar.f3318p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((w) this.f1015n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z3 = this.f1013m;
        int i4 = this.f1011l;
        String string = null;
        if (i4 == -1) {
            this.f1017o.setText(String.valueOf(length));
            this.f1017o.setContentDescription(null);
            this.f1013m = false;
        } else {
            this.f1013m = length > i4;
            Context context = getContext();
            this.f1017o.setContentDescription(context.getString(this.f1013m ? top.niunaijun.blackbox.R.string.character_counter_overflowed_content_description : top.niunaijun.blackbox.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f1011l)));
            if (z3 != this.f1013m) {
                o();
            }
            String str = i0.c.f2258d;
            Locale locale = Locale.getDefault();
            int i5 = o.f2277a;
            i0.c cVar = i0.n.a(locale) == 1 ? i0.c.f2261g : i0.c.f2260f;
            i1 i1Var = this.f1017o;
            String string2 = getContext().getString(top.niunaijun.blackbox.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f1011l));
            if (string2 == null) {
                cVar.getClass();
            } else {
                string = cVar.c(string2, cVar.f2264c).toString();
            }
            i1Var.setText(string);
        }
        if (this.f995d == null || z3 == this.f1013m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        i1 i1Var = this.f1017o;
        if (i1Var != null) {
            l(i1Var, this.f1013m ? this.f1019p : this.f1021q);
            if (!this.f1013m && (colorStateList2 = this.f1037y) != null) {
                this.f1017o.setTextColor(colorStateList2);
            }
            if (!this.f1013m || (colorStateList = this.f1039z) == null) {
                return;
            }
            this.f1017o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1030u0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        n nVar = this.f993c;
        nVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z3 = false;
        this.A0 = false;
        if (this.f995d != null && this.f995d.getMeasuredHeight() < (iMax = Math.max(nVar.getMeasuredHeight(), this.f991b.getMeasuredHeight()))) {
            this.f995d.setMinimumHeight(iMax);
            z3 = true;
        }
        boolean zQ = q();
        if (z3 || zQ) {
            this.f995d.post(new a.d(12, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        EditText editText = this.f995d;
        if (editText != null) {
            Rect rect = this.V;
            a2.c.a(this, editText, rect);
            g gVar = this.J;
            if (gVar != null) {
                int i8 = rect.bottom;
                gVar.setBounds(rect.left, i8 - this.R, rect.right, i8);
            }
            g gVar2 = this.K;
            if (gVar2 != null) {
                int i9 = rect.bottom;
                gVar2.setBounds(rect.left, i9 - this.S, rect.right, i9);
            }
            if (this.C) {
                float textSize = this.f995d.getTextSize();
                b bVar = this.f1030u0;
                if (bVar.f130h != textSize) {
                    bVar.f130h = textSize;
                    bVar.h(false);
                }
                int gravity = this.f995d.getGravity();
                int i10 = (gravity & (-113)) | 48;
                if (bVar.f129g != i10) {
                    bVar.f129g = i10;
                    bVar.h(false);
                }
                if (bVar.f127f != gravity) {
                    bVar.f127f = gravity;
                    bVar.h(false);
                }
                if (this.f995d == null) {
                    throw new IllegalStateException();
                }
                boolean zG = e2.a.G(this);
                int i11 = rect.bottom;
                Rect rect2 = this.W;
                rect2.bottom = i11;
                int i12 = this.O;
                if (i12 == 1) {
                    rect2.left = g(rect.left, zG);
                    rect2.top = rect.top + this.P;
                    rect2.right = h(rect.right, zG);
                } else if (i12 != 2) {
                    rect2.left = g(rect.left, zG);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zG);
                } else {
                    rect2.left = this.f995d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f995d.getPaddingRight();
                }
                int i13 = rect2.left;
                int i14 = rect2.top;
                int i15 = rect2.right;
                int i16 = rect2.bottom;
                Rect rect3 = bVar.f123d;
                if (rect3.left != i13 || rect3.top != i14 || rect3.right != i15 || rect3.bottom != i16) {
                    rect3.set(i13, i14, i15, i16);
                    bVar.M = true;
                }
                if (this.f995d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = bVar.O;
                textPaint.setTextSize(bVar.f130h);
                textPaint.setTypeface(bVar.f143u);
                textPaint.setLetterSpacing(bVar.W);
                float f4 = -textPaint.ascent();
                rect2.left = this.f995d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.O != 1 || this.f995d.getMinLines() > 1) ? rect.top + this.f995d.getCompoundPaddingTop() : (int) (rect.centerY() - (f4 / 2.0f));
                rect2.right = rect.right - this.f995d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.O != 1 || this.f995d.getMinLines() > 1) ? rect.bottom - this.f995d.getCompoundPaddingBottom() : (int) (rect2.top + f4);
                rect2.bottom = compoundPaddingBottom;
                int i17 = rect2.left;
                int i18 = rect2.top;
                int i19 = rect2.right;
                Rect rect4 = bVar.f121c;
                if (rect4.left != i17 || rect4.top != i18 || rect4.right != i19 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i17, i18, i19, compoundPaddingBottom);
                    bVar.M = true;
                }
                bVar.h(false);
                if (!e() || this.f1028t0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        EditText editText;
        super.onMeasure(i4, i5);
        boolean z3 = this.A0;
        n nVar = this.f993c;
        if (!z3) {
            nVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.A0 = true;
        }
        if (this.f1027t != null && (editText = this.f995d) != null) {
            this.f1027t.setGravity(editText.getGravity());
            this.f1027t.setPadding(this.f995d.getCompoundPaddingLeft(), this.f995d.getCompoundPaddingTop(), this.f995d.getCompoundPaddingRight(), this.f995d.getCompoundPaddingBottom());
        }
        nVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        super.onRestoreInstanceState(zVar.f4315c);
        setError(zVar.f3355e);
        if (zVar.f3356f) {
            post(new a.k(9, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        boolean z3 = i4 == 1;
        if (z3 != this.M) {
            g2.c cVar = this.L.f2084e;
            RectF rectF = this.f990a0;
            float fA = cVar.a(rectF);
            float fA2 = this.L.f2085f.a(rectF);
            float fA3 = this.L.f2087h.a(rectF);
            float fA4 = this.L.f2086g.a(rectF);
            l lVar = this.L;
            j jVar = lVar.f2080a;
            j jVar2 = lVar.f2081b;
            j jVar3 = lVar.f2083d;
            j jVar4 = lVar.f2082c;
            g2.e eVarR = e2.a.r();
            g2.e eVarR2 = e2.a.r();
            g2.e eVarR3 = e2.a.r();
            g2.e eVarR4 = e2.a.r();
            k.b(jVar2);
            k.b(jVar);
            k.b(jVar4);
            k.b(jVar3);
            g2.a aVar = new g2.a(fA2);
            g2.a aVar2 = new g2.a(fA);
            g2.a aVar3 = new g2.a(fA4);
            g2.a aVar4 = new g2.a(fA3);
            l lVar2 = new l();
            lVar2.f2080a = jVar2;
            lVar2.f2081b = jVar;
            lVar2.f2082c = jVar3;
            lVar2.f2083d = jVar4;
            lVar2.f2084e = aVar;
            lVar2.f2085f = aVar2;
            lVar2.f2086g = aVar4;
            lVar2.f2087h = aVar3;
            lVar2.f2088i = eVarR;
            lVar2.f2089j = eVarR2;
            lVar2.f2090k = eVarR3;
            lVar2.f2091l = eVarR4;
            this.M = z3;
            setShapeAppearanceModel(lVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        if (m()) {
            zVar.f3355e = getError();
        }
        n nVar = this.f993c;
        zVar.f3356f = nVar.f3279i != 0 && nVar.f3277g.isChecked();
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.A;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueC0 = e2.a.c0(context, top.niunaijun.blackbox.R.attr.colorControlActivated);
            if (typedValueC0 != null) {
                int i4 = typedValueC0.resourceId;
                if (i4 != 0) {
                    colorStateListValueOf = e.b(context, i4);
                } else {
                    int i5 = typedValueC0.data;
                    if (i5 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i5);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.f995d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f995d.getTextCursorDrawable().mutate();
        if ((m() || (this.f1017o != null && this.f1013m)) && (colorStateList = this.B) != null) {
            colorStateListValueOf = colorStateList;
        }
        e0.b.h(drawableMutate, colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z3;
        if (this.f995d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z4 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            v vVar = this.f991b;
            if (vVar.getMeasuredWidth() > 0) {
                int measuredWidth = vVar.getMeasuredWidth() - this.f995d.getPaddingLeft();
                if (this.f994c0 == null || this.f996d0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f994c0 = colorDrawable;
                    this.f996d0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = p.a(this.f995d);
                Drawable drawable = drawableArrA[0];
                ColorDrawable colorDrawable2 = this.f994c0;
                if (drawable != colorDrawable2) {
                    p.e(this.f995d, colorDrawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (this.f994c0 != null) {
                Drawable[] drawableArrA2 = p.a(this.f995d);
                p.e(this.f995d, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.f994c0 = null;
                z3 = true;
            } else {
                z3 = false;
            }
        } else if (this.f994c0 != null) {
            Drawable[] drawableArrA3 = p.a(this.f995d);
            p.e(this.f995d, null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.f994c0 = null;
            z3 = true;
        } else {
            z3 = false;
        }
        n nVar = this.f993c;
        if ((nVar.e() || ((nVar.f3279i != 0 && nVar.d()) || nVar.f3286p != null)) && nVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = nVar.f3287q.getMeasuredWidth() - this.f995d.getPaddingRight();
            if (nVar.e()) {
                checkableImageButton = nVar.f3273c;
            } else if (nVar.f3279i != 0 && nVar.d()) {
                checkableImageButton = nVar.f3277g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = k0.n.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] drawableArrA4 = p.a(this.f995d);
            ColorDrawable colorDrawable3 = this.f1000f0;
            if (colorDrawable3 == null || this.f1002g0 == measuredWidth2) {
                if (colorDrawable3 == null) {
                    ColorDrawable colorDrawable4 = new ColorDrawable();
                    this.f1000f0 = colorDrawable4;
                    this.f1002g0 = measuredWidth2;
                    colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable2 = drawableArrA4[2];
                ColorDrawable colorDrawable5 = this.f1000f0;
                if (drawable2 != colorDrawable5) {
                    this.f1004h0 = drawable2;
                    p.e(this.f995d, drawableArrA4[0], drawableArrA4[1], colorDrawable5, drawableArrA4[3]);
                } else {
                    z4 = z3;
                }
            } else {
                this.f1002g0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                p.e(this.f995d, drawableArrA4[0], drawableArrA4[1], this.f1000f0, drawableArrA4[3]);
            }
        } else {
            if (this.f1000f0 == null) {
                return z3;
            }
            Drawable[] drawableArrA5 = p.a(this.f995d);
            if (drawableArrA5[2] == this.f1000f0) {
                p.e(this.f995d, drawableArrA5[0], drawableArrA5[1], this.f1004h0, drawableArrA5[3]);
            } else {
                z4 = z3;
            }
            this.f1000f0 = null;
        }
        return z4;
    }

    public final void r() {
        Drawable background;
        i1 i1Var;
        EditText editText = this.f995d;
        if (editText == null || this.O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = u1.f2939a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(k.x.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f1013m && (i1Var = this.f1017o) != null) {
            drawableMutate.setColorFilter(k.x.c(i1Var.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f995d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f995d;
        if (editText == null || this.F == null) {
            return;
        }
        if ((this.I || editText.getBackground() == null) && this.O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f995d;
            WeakHashMap weakHashMap = w0.f3122a;
            f0.q(editText2, editTextBoxBackground);
            this.I = true;
        }
    }

    public void setBoxBackgroundColor(int i4) {
        if (this.U != i4) {
            this.U = i4;
            this.f1018o0 = i4;
            this.f1022q0 = i4;
            this.f1024r0 = i4;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i4) {
        Context context = getContext();
        Object obj = e.f632a;
        setBoxBackgroundColor(d.a(context, i4));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f1018o0 = defaultColor;
        this.U = defaultColor;
        this.f1020p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f1022q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f1024r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i4) {
        if (i4 == this.O) {
            return;
        }
        this.O = i4;
        if (this.f995d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i4) {
        this.P = i4;
    }

    public void setBoxCornerFamily(int i4) {
        k kVarE = this.L.e();
        g2.c cVar = this.L.f2084e;
        j jVarQ = e2.a.q(i4);
        kVarE.f2067a = jVarQ;
        k.b(jVarQ);
        kVarE.f2071e = cVar;
        g2.c cVar2 = this.L.f2085f;
        j jVarQ2 = e2.a.q(i4);
        kVarE.f2068b = jVarQ2;
        k.b(jVarQ2);
        kVarE.f2072f = cVar2;
        g2.c cVar3 = this.L.f2087h;
        j jVarQ3 = e2.a.q(i4);
        kVarE.f2070d = jVarQ3;
        k.b(jVarQ3);
        kVarE.f2074h = cVar3;
        g2.c cVar4 = this.L.f2086g;
        j jVarQ4 = e2.a.q(i4);
        kVarE.f2069c = jVarQ4;
        k.b(jVarQ4);
        kVarE.f2073g = cVar4;
        this.L = kVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i4) {
        if (this.f1014m0 != i4) {
            this.f1014m0 = i4;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f1010k0 = colorStateList.getDefaultColor();
            this.f1026s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f1012l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f1014m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f1014m0 != colorStateList.getDefaultColor()) {
            this.f1014m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f1016n0 != colorStateList) {
            this.f1016n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i4) {
        this.R = i4;
        x();
    }

    public void setBoxStrokeWidthFocused(int i4) {
        this.S = i4;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i4) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i4));
    }

    public void setBoxStrokeWidthResource(int i4) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i4));
    }

    public void setCounterEnabled(boolean z3) {
        if (this.f1009k != z3) {
            r rVar = this.f1007j;
            if (z3) {
                i1 i1Var = new i1(getContext(), null);
                this.f1017o = i1Var;
                i1Var.setId(top.niunaijun.blackbox.R.id.textinput_counter);
                Typeface typeface = this.f992b0;
                if (typeface != null) {
                    this.f1017o.setTypeface(typeface);
                }
                this.f1017o.setMaxLines(1);
                rVar.a(this.f1017o, 2);
                k0.n.h((ViewGroup.MarginLayoutParams) this.f1017o.getLayoutParams(), getResources().getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f1017o != null) {
                    EditText editText = this.f995d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                rVar.g(this.f1017o, 2);
                this.f1017o = null;
            }
            this.f1009k = z3;
        }
    }

    public void setCounterMaxLength(int i4) {
        if (this.f1011l != i4) {
            if (i4 > 0) {
                this.f1011l = i4;
            } else {
                this.f1011l = -1;
            }
            if (!this.f1009k || this.f1017o == null) {
                return;
            }
            EditText editText = this.f995d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i4) {
        if (this.f1019p != i4) {
            this.f1019p = i4;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f1039z != colorStateList) {
            this.f1039z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i4) {
        if (this.f1021q != i4) {
            this.f1021q = i4;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f1037y != colorStateList) {
            this.f1037y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (m() || (this.f1017o != null && this.f1013m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f1006i0 = colorStateList;
        this.f1008j0 = colorStateList;
        if (this.f995d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        k(this, z3);
        super.setEnabled(z3);
    }

    public void setEndIconActivated(boolean z3) {
        this.f993c.f3277g.setActivated(z3);
    }

    public void setEndIconCheckable(boolean z3) {
        this.f993c.f3277g.setCheckable(z3);
    }

    public void setEndIconContentDescription(int i4) {
        n nVar = this.f993c;
        CharSequence text = i4 != 0 ? nVar.getResources().getText(i4) : null;
        CheckableImageButton checkableImageButton = nVar.f3277g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i4) {
        n nVar = this.f993c;
        Drawable drawableJ = i4 != 0 ? d3.g.j(nVar.getContext(), i4) : null;
        CheckableImageButton checkableImageButton = nVar.f3277g;
        checkableImageButton.setImageDrawable(drawableJ);
        if (drawableJ != null) {
            ColorStateList colorStateList = nVar.f3281k;
            PorterDuff.Mode mode = nVar.f3282l;
            TextInputLayout textInputLayout = nVar.f3271a;
            e2.a.e(textInputLayout, checkableImageButton, colorStateList, mode);
            e2.a.b0(textInputLayout, checkableImageButton, nVar.f3281k);
        }
    }

    public void setEndIconMinSize(int i4) {
        n nVar = this.f993c;
        if (i4 < 0) {
            nVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i4 != nVar.f3283m) {
            nVar.f3283m = i4;
            CheckableImageButton checkableImageButton = nVar.f3277g;
            checkableImageButton.setMinimumWidth(i4);
            checkableImageButton.setMinimumHeight(i4);
            CheckableImageButton checkableImageButton2 = nVar.f3273c;
            checkableImageButton2.setMinimumWidth(i4);
            checkableImageButton2.setMinimumHeight(i4);
        }
    }

    public void setEndIconMode(int i4) {
        this.f993c.g(i4);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f993c;
        View.OnLongClickListener onLongClickListener = nVar.f3285o;
        CheckableImageButton checkableImageButton = nVar.f3277g;
        checkableImageButton.setOnClickListener(onClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f993c;
        nVar.f3285o = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f3277g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.f993c;
        nVar.f3284n = scaleType;
        nVar.f3277g.setScaleType(scaleType);
        nVar.f3273c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        n nVar = this.f993c;
        if (nVar.f3281k != colorStateList) {
            nVar.f3281k = colorStateList;
            e2.a.e(nVar.f3271a, nVar.f3277g, colorStateList, nVar.f3282l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f993c;
        if (nVar.f3282l != mode) {
            nVar.f3282l = mode;
            e2.a.e(nVar.f3271a, nVar.f3277g, nVar.f3281k, mode);
        }
    }

    public void setEndIconVisible(boolean z3) {
        this.f993c.h(z3);
    }

    public void setError(CharSequence charSequence) {
        r rVar = this.f1007j;
        if (!rVar.f3319q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            rVar.f();
            return;
        }
        rVar.c();
        rVar.f3318p = charSequence;
        rVar.f3320r.setText(charSequence);
        int i4 = rVar.f3316n;
        if (i4 != 1) {
            rVar.f3317o = 1;
        }
        rVar.i(i4, rVar.f3317o, rVar.h(rVar.f3320r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i4) {
        r rVar = this.f1007j;
        rVar.f3322t = i4;
        i1 i1Var = rVar.f3320r;
        if (i1Var != null) {
            WeakHashMap weakHashMap = w0.f3122a;
            i0.f(i1Var, i4);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        r rVar = this.f1007j;
        rVar.f3321s = charSequence;
        i1 i1Var = rVar.f3320r;
        if (i1Var != null) {
            i1Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z3) {
        r rVar = this.f1007j;
        if (rVar.f3319q == z3) {
            return;
        }
        rVar.c();
        TextInputLayout textInputLayout = rVar.f3310h;
        if (z3) {
            i1 i1Var = new i1(rVar.f3309g, null);
            rVar.f3320r = i1Var;
            i1Var.setId(top.niunaijun.blackbox.R.id.textinput_error);
            rVar.f3320r.setTextAlignment(5);
            Typeface typeface = rVar.B;
            if (typeface != null) {
                rVar.f3320r.setTypeface(typeface);
            }
            int i4 = rVar.f3323u;
            rVar.f3323u = i4;
            i1 i1Var2 = rVar.f3320r;
            if (i1Var2 != null) {
                textInputLayout.l(i1Var2, i4);
            }
            ColorStateList colorStateList = rVar.f3324v;
            rVar.f3324v = colorStateList;
            i1 i1Var3 = rVar.f3320r;
            if (i1Var3 != null && colorStateList != null) {
                i1Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = rVar.f3321s;
            rVar.f3321s = charSequence;
            i1 i1Var4 = rVar.f3320r;
            if (i1Var4 != null) {
                i1Var4.setContentDescription(charSequence);
            }
            int i5 = rVar.f3322t;
            rVar.f3322t = i5;
            i1 i1Var5 = rVar.f3320r;
            if (i1Var5 != null) {
                WeakHashMap weakHashMap = w0.f3122a;
                i0.f(i1Var5, i5);
            }
            rVar.f3320r.setVisibility(4);
            rVar.a(rVar.f3320r, 0);
        } else {
            rVar.f();
            rVar.g(rVar.f3320r, 0);
            rVar.f3320r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.f3319q = z3;
    }

    public void setErrorIconDrawable(int i4) {
        n nVar = this.f993c;
        nVar.i(i4 != 0 ? d3.g.j(nVar.getContext(), i4) : null);
        e2.a.b0(nVar.f3271a, nVar.f3273c, nVar.f3274d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f993c;
        CheckableImageButton checkableImageButton = nVar.f3273c;
        View.OnLongClickListener onLongClickListener = nVar.f3276f;
        checkableImageButton.setOnClickListener(onClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f993c;
        nVar.f3276f = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f3273c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        n nVar = this.f993c;
        if (nVar.f3274d != colorStateList) {
            nVar.f3274d = colorStateList;
            e2.a.e(nVar.f3271a, nVar.f3273c, colorStateList, nVar.f3275e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f993c;
        if (nVar.f3275e != mode) {
            nVar.f3275e = mode;
            e2.a.e(nVar.f3271a, nVar.f3273c, nVar.f3274d, mode);
        }
    }

    public void setErrorTextAppearance(int i4) {
        r rVar = this.f1007j;
        rVar.f3323u = i4;
        i1 i1Var = rVar.f3320r;
        if (i1Var != null) {
            rVar.f3310h.l(i1Var, i4);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        r rVar = this.f1007j;
        rVar.f3324v = colorStateList;
        i1 i1Var = rVar.f3320r;
        if (i1Var == null || colorStateList == null) {
            return;
        }
        i1Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z3) {
        if (this.f1032v0 != z3) {
            this.f1032v0 = z3;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        r rVar = this.f1007j;
        if (zIsEmpty) {
            if (rVar.f3326x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!rVar.f3326x) {
            setHelperTextEnabled(true);
        }
        rVar.c();
        rVar.f3325w = charSequence;
        rVar.f3327y.setText(charSequence);
        int i4 = rVar.f3316n;
        if (i4 != 2) {
            rVar.f3317o = 2;
        }
        rVar.i(i4, rVar.f3317o, rVar.h(rVar.f3327y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        r rVar = this.f1007j;
        rVar.A = colorStateList;
        i1 i1Var = rVar.f3327y;
        if (i1Var == null || colorStateList == null) {
            return;
        }
        i1Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z3) {
        r rVar = this.f1007j;
        if (rVar.f3326x == z3) {
            return;
        }
        rVar.c();
        if (z3) {
            i1 i1Var = new i1(rVar.f3309g, null);
            rVar.f3327y = i1Var;
            i1Var.setId(top.niunaijun.blackbox.R.id.textinput_helper_text);
            rVar.f3327y.setTextAlignment(5);
            Typeface typeface = rVar.B;
            if (typeface != null) {
                rVar.f3327y.setTypeface(typeface);
            }
            rVar.f3327y.setVisibility(4);
            i0.f(rVar.f3327y, 1);
            int i4 = rVar.f3328z;
            rVar.f3328z = i4;
            i1 i1Var2 = rVar.f3327y;
            if (i1Var2 != null) {
                i1Var2.setTextAppearance(i4);
            }
            ColorStateList colorStateList = rVar.A;
            rVar.A = colorStateList;
            i1 i1Var3 = rVar.f3327y;
            if (i1Var3 != null && colorStateList != null) {
                i1Var3.setTextColor(colorStateList);
            }
            rVar.a(rVar.f3327y, 1);
            rVar.f3327y.setAccessibilityDelegate(new q(rVar));
        } else {
            rVar.c();
            int i5 = rVar.f3316n;
            if (i5 == 2) {
                rVar.f3317o = 0;
            }
            rVar.i(i5, rVar.f3317o, rVar.h(rVar.f3327y, ""));
            rVar.g(rVar.f3327y, 1);
            rVar.f3327y = null;
            TextInputLayout textInputLayout = rVar.f3310h;
            textInputLayout.r();
            textInputLayout.x();
        }
        rVar.f3326x = z3;
    }

    public void setHelperTextTextAppearance(int i4) {
        r rVar = this.f1007j;
        rVar.f3328z = i4;
        i1 i1Var = rVar.f3327y;
        if (i1Var != null) {
            i1Var.setTextAppearance(i4);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(FileUtils.FileMode.MODE_ISUID);
        }
    }

    public void setHintAnimationEnabled(boolean z3) {
        this.f1034w0 = z3;
    }

    public void setHintEnabled(boolean z3) {
        if (z3 != this.C) {
            this.C = z3;
            if (z3) {
                CharSequence hint = this.f995d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.D)) {
                        setHint(hint);
                    }
                    this.f995d.setHint((CharSequence) null);
                }
                this.E = true;
            } else {
                this.E = false;
                if (!TextUtils.isEmpty(this.D) && TextUtils.isEmpty(this.f995d.getHint())) {
                    this.f995d.setHint(this.D);
                }
                setHintInternal(null);
            }
            if (this.f995d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i4) {
        b bVar = this.f1030u0;
        View view = bVar.f117a;
        d2.d dVar = new d2.d(view.getContext(), i4);
        ColorStateList colorStateList = dVar.f1298j;
        if (colorStateList != null) {
            bVar.f133k = colorStateList;
        }
        float f4 = dVar.f1299k;
        if (f4 != 0.0f) {
            bVar.f131i = f4;
        }
        ColorStateList colorStateList2 = dVar.f1289a;
        if (colorStateList2 != null) {
            bVar.U = colorStateList2;
        }
        bVar.S = dVar.f1293e;
        bVar.T = dVar.f1294f;
        bVar.R = dVar.f1295g;
        bVar.V = dVar.f1297i;
        d2.a aVar = bVar.f147y;
        if (aVar != null) {
            aVar.f1282h = true;
        }
        z1.c cVar = new z1.c(1, bVar);
        dVar.a();
        bVar.f147y = new d2.a(cVar, dVar.f1302n);
        dVar.c(view.getContext(), bVar.f147y);
        bVar.h(false);
        this.f1008j0 = bVar.f133k;
        if (this.f995d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f1008j0 != colorStateList) {
            if (this.f1006i0 == null) {
                b bVar = this.f1030u0;
                if (bVar.f133k != colorStateList) {
                    bVar.f133k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f1008j0 = colorStateList;
            if (this.f995d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(y yVar) {
        this.f1015n = yVar;
    }

    public void setMaxEms(int i4) {
        this.f1001g = i4;
        EditText editText = this.f995d;
        if (editText == null || i4 == -1) {
            return;
        }
        editText.setMaxEms(i4);
    }

    public void setMaxWidth(int i4) {
        this.f1005i = i4;
        EditText editText = this.f995d;
        if (editText == null || i4 == -1) {
            return;
        }
        editText.setMaxWidth(i4);
    }

    public void setMaxWidthResource(int i4) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i4));
    }

    public void setMinEms(int i4) {
        this.f999f = i4;
        EditText editText = this.f995d;
        if (editText == null || i4 == -1) {
            return;
        }
        editText.setMinEms(i4);
    }

    public void setMinWidth(int i4) {
        this.f1003h = i4;
        EditText editText = this.f995d;
        if (editText == null || i4 == -1) {
            return;
        }
        editText.setMinWidth(i4);
    }

    public void setMinWidthResource(int i4) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i4));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i4) {
        n nVar = this.f993c;
        nVar.f3277g.setContentDescription(i4 != 0 ? nVar.getResources().getText(i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i4) {
        n nVar = this.f993c;
        nVar.f3277g.setImageDrawable(i4 != 0 ? d3.g.j(nVar.getContext(), i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z3) {
        n nVar = this.f993c;
        if (z3 && nVar.f3279i != 1) {
            nVar.g(1);
        } else if (z3) {
            nVar.getClass();
        } else {
            nVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        n nVar = this.f993c;
        nVar.f3281k = colorStateList;
        e2.a.e(nVar.f3271a, nVar.f3277g, colorStateList, nVar.f3282l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        n nVar = this.f993c;
        nVar.f3282l = mode;
        e2.a.e(nVar.f3271a, nVar.f3277g, nVar.f3281k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f1027t == null) {
            i1 i1Var = new i1(getContext(), null);
            this.f1027t = i1Var;
            i1Var.setId(top.niunaijun.blackbox.R.id.textinput_placeholder);
            f0.s(this.f1027t, 2);
            i iVarD = d();
            this.f1033w = iVarD;
            iVarD.f2556d = 67L;
            this.f1035x = d();
            setPlaceholderTextAppearance(this.f1031v);
            setPlaceholderTextColor(this.f1029u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f1025s) {
                setPlaceholderTextEnabled(true);
            }
            this.f1023r = charSequence;
        }
        EditText editText = this.f995d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i4) {
        this.f1031v = i4;
        i1 i1Var = this.f1027t;
        if (i1Var != null) {
            i1Var.setTextAppearance(i4);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f1029u != colorStateList) {
            this.f1029u = colorStateList;
            i1 i1Var = this.f1027t;
            if (i1Var == null || colorStateList == null) {
                return;
            }
            i1Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        v vVar = this.f991b;
        vVar.getClass();
        vVar.f3345c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        vVar.f3344b.setText(charSequence);
        vVar.e();
    }

    public void setPrefixTextAppearance(int i4) {
        this.f991b.f3344b.setTextAppearance(i4);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f991b.f3344b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(l lVar) {
        g gVar = this.F;
        if (gVar == null || gVar.f2039a.f2017a == lVar) {
            return;
        }
        this.L = lVar;
        b();
    }

    public void setStartIconCheckable(boolean z3) {
        this.f991b.f3346d.setCheckable(z3);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f991b.f3346d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i4) {
        setStartIconDrawable(i4 != 0 ? d3.g.j(getContext(), i4) : null);
    }

    public void setStartIconMinSize(int i4) {
        v vVar = this.f991b;
        if (i4 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i4 != vVar.f3349g) {
            vVar.f3349g = i4;
            CheckableImageButton checkableImageButton = vVar.f3346d;
            checkableImageButton.setMinimumWidth(i4);
            checkableImageButton.setMinimumHeight(i4);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f991b;
        View.OnLongClickListener onLongClickListener = vVar.f3351i;
        CheckableImageButton checkableImageButton = vVar.f3346d;
        checkableImageButton.setOnClickListener(onClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f991b;
        vVar.f3351i = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f3346d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        e2.a.f0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        v vVar = this.f991b;
        vVar.f3350h = scaleType;
        vVar.f3346d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        v vVar = this.f991b;
        if (vVar.f3347e != colorStateList) {
            vVar.f3347e = colorStateList;
            e2.a.e(vVar.f3343a, vVar.f3346d, colorStateList, vVar.f3348f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f991b;
        if (vVar.f3348f != mode) {
            vVar.f3348f = mode;
            e2.a.e(vVar.f3343a, vVar.f3346d, vVar.f3347e, mode);
        }
    }

    public void setStartIconVisible(boolean z3) {
        this.f991b.c(z3);
    }

    public void setSuffixText(CharSequence charSequence) {
        n nVar = this.f993c;
        nVar.getClass();
        nVar.f3286p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        nVar.f3287q.setText(charSequence);
        nVar.n();
    }

    public void setSuffixTextAppearance(int i4) {
        this.f993c.f3287q.setTextAppearance(i4);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f993c.f3287q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(x xVar) {
        EditText editText = this.f995d;
        if (editText != null) {
            w0.l(editText, xVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f992b0) {
            this.f992b0 = typeface;
            this.f1030u0.m(typeface);
            r rVar = this.f1007j;
            if (typeface != rVar.B) {
                rVar.B = typeface;
                i1 i1Var = rVar.f3320r;
                if (i1Var != null) {
                    i1Var.setTypeface(typeface);
                }
                i1 i1Var2 = rVar.f3327y;
                if (i1Var2 != null) {
                    i1Var2.setTypeface(typeface);
                }
            }
            i1 i1Var3 = this.f1017o;
            if (i1Var3 != null) {
                i1Var3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.O != 1) {
            FrameLayout frameLayout = this.f989a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z3, boolean z4) {
        ColorStateList colorStateList;
        i1 i1Var;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f995d;
        boolean z5 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f995d;
        boolean z6 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f1006i0;
        b bVar = this.f1030u0;
        if (colorStateList2 != null) {
            bVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f1006i0;
            bVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f1026s0) : this.f1026s0));
        } else if (m()) {
            i1 i1Var2 = this.f1007j.f3320r;
            bVar.i(i1Var2 != null ? i1Var2.getTextColors() : null);
        } else if (this.f1013m && (i1Var = this.f1017o) != null) {
            bVar.i(i1Var.getTextColors());
        } else if (z6 && (colorStateList = this.f1008j0) != null && bVar.f133k != colorStateList) {
            bVar.f133k = colorStateList;
            bVar.h(false);
        }
        n nVar = this.f993c;
        v vVar = this.f991b;
        if (z5 || !this.f1032v0 || (isEnabled() && z6)) {
            if (z4 || this.f1028t0) {
                ValueAnimator valueAnimator = this.f1036x0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f1036x0.cancel();
                }
                if (z3 && this.f1034w0) {
                    a(1.0f);
                } else {
                    bVar.k(1.0f);
                }
                this.f1028t0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f995d;
                v(editText3 != null ? editText3.getText() : null);
                vVar.f3352j = false;
                vVar.e();
                nVar.f3288r = false;
                nVar.n();
                return;
            }
            return;
        }
        if (z4 || !this.f1028t0) {
            ValueAnimator valueAnimator2 = this.f1036x0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f1036x0.cancel();
            }
            if (z3 && this.f1034w0) {
                a(0.0f);
            } else {
                bVar.k(0.0f);
            }
            if (e() && (!((h) this.F).f3250x.f3248v.isEmpty()) && e()) {
                ((h) this.F).o(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f1028t0 = true;
            i1 i1Var3 = this.f1027t;
            if (i1Var3 != null && this.f1025s) {
                i1Var3.setText((CharSequence) null);
                u.a(this.f989a, this.f1035x);
                this.f1027t.setVisibility(4);
            }
            vVar.f3352j = true;
            vVar.e();
            nVar.f3288r = true;
            nVar.n();
        }
    }

    public final void v(Editable editable) {
        ((w) this.f1015n).getClass();
        FrameLayout frameLayout = this.f989a;
        if ((editable != null && editable.length() != 0) || this.f1028t0) {
            i1 i1Var = this.f1027t;
            if (i1Var == null || !this.f1025s) {
                return;
            }
            i1Var.setText((CharSequence) null);
            u.a(frameLayout, this.f1035x);
            this.f1027t.setVisibility(4);
            return;
        }
        if (this.f1027t == null || !this.f1025s || TextUtils.isEmpty(this.f1023r)) {
            return;
        }
        this.f1027t.setText(this.f1023r);
        u.a(frameLayout, this.f1033w);
        this.f1027t.setVisibility(0);
        this.f1027t.bringToFront();
        announceForAccessibility(this.f1023r);
    }

    public final void w(boolean z3, boolean z4) {
        int defaultColor = this.f1016n0.getDefaultColor();
        int colorForState = this.f1016n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f1016n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z3) {
            this.T = colorForState2;
        } else if (z4) {
            this.T = colorForState;
        } else {
            this.T = defaultColor;
        }
    }

    public final void x() {
        i1 i1Var;
        EditText editText;
        EditText editText2;
        if (this.F == null || this.O == 0) {
            return;
        }
        boolean z3 = false;
        boolean z4 = isFocused() || ((editText2 = this.f995d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f995d) != null && editText.isHovered())) {
            z3 = true;
        }
        if (!isEnabled()) {
            this.T = this.f1026s0;
        } else if (m()) {
            if (this.f1016n0 != null) {
                w(z4, z3);
            } else {
                this.T = getErrorCurrentTextColors();
            }
        } else if (!this.f1013m || (i1Var = this.f1017o) == null) {
            if (z4) {
                this.T = this.f1014m0;
            } else if (z3) {
                this.T = this.f1012l0;
            } else {
                this.T = this.f1010k0;
            }
        } else if (this.f1016n0 != null) {
            w(z4, z3);
        } else {
            this.T = i1Var.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        n nVar = this.f993c;
        nVar.l();
        CheckableImageButton checkableImageButton = nVar.f3273c;
        ColorStateList colorStateList = nVar.f3274d;
        TextInputLayout textInputLayout = nVar.f3271a;
        e2.a.b0(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = nVar.f3281k;
        CheckableImageButton checkableImageButton2 = nVar.f3277g;
        e2.a.b0(textInputLayout, checkableImageButton2, colorStateList2);
        if (nVar.b() instanceof k2.k) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                e2.a.e(textInputLayout, checkableImageButton2, nVar.f3281k, nVar.f3282l);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                e0.b.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        v vVar = this.f991b;
        e2.a.b0(vVar.f3343a, vVar.f3346d, vVar.f3347e);
        if (this.O == 2) {
            int i4 = this.Q;
            if (z4 && isEnabled()) {
                this.Q = this.S;
            } else {
                this.Q = this.R;
            }
            if (this.Q != i4 && e() && !this.f1028t0) {
                if (e()) {
                    ((h) this.F).o(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.O == 1) {
            if (!isEnabled()) {
                this.U = this.f1020p0;
            } else if (z3 && !z4) {
                this.U = this.f1024r0;
            } else if (z4) {
                this.U = this.f1022q0;
            } else {
                this.U = this.f1018o0;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f991b.b(drawable);
    }

    public void setHint(int i4) {
        setHint(i4 != 0 ? getResources().getText(i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f993c.f3277g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f993c.f3277g.setImageDrawable(drawable);
    }

    public void setStartIconContentDescription(int i4) {
        setStartIconContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f993c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f993c.f3277g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        n nVar = this.f993c;
        CheckableImageButton checkableImageButton = nVar.f3277g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = nVar.f3281k;
            PorterDuff.Mode mode = nVar.f3282l;
            TextInputLayout textInputLayout = nVar.f3271a;
            e2.a.e(textInputLayout, checkableImageButton, colorStateList, mode);
            e2.a.b0(textInputLayout, checkableImageButton, nVar.f3281k);
        }
    }
}
