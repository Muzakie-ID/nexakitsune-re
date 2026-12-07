package i2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import g2.g;
import g2.j;
import g2.l;
import java.util.WeakHashMap;
import k0.f0;
import k0.j0;
import k0.l0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f2278i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2286h;

    public c(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(m2.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, m1.a.f3530y);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = w0.f3122a;
            l0.s(this, dimensionPixelSize);
        }
        this.f2280b = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f2279a = l.b(context2, attributeSet, 0, 0).a();
        }
        this.f2281c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(j.J(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(e2.a.U(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f2282d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f2283e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f2284f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f2278i);
        setFocusable(true);
        if (getBackground() == null) {
            int I = e2.a.I(getBackgroundOverlayColorAlpha(), e2.a.x(this, R.attr.colorSurface), e2.a.x(this, R.attr.colorOnSurface));
            l lVar = this.f2279a;
            if (lVar != null) {
                int i4 = d.f2287a;
                g gVar = new g(lVar);
                gVar.k(ColorStateList.valueOf(I));
                drawable = gVar;
            } else {
                Resources resources = getResources();
                int i5 = d.f2287a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(I);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f2285g;
            if (colorStateList != null) {
                e0.b.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.q(this, drawable);
        }
    }

    private void setBaseTransientBottomBar(d dVar) {
    }

    public float getActionTextColorAlpha() {
        return this.f2282d;
    }

    public int getAnimationMode() {
        return this.f2280b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f2281c;
    }

    public int getMaxInlineActionWidth() {
        return this.f2284f;
    }

    public int getMaxWidth() {
        return this.f2283e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = w0.f3122a;
        j0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        int i6 = this.f2283e;
        if (i6 <= 0 || getMeasuredWidth() <= i6) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), i5);
    }

    public void setAnimationMode(int i4) {
        this.f2280b = i4;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f2285g != null) {
            drawable = drawable.mutate();
            e0.b.h(drawable, this.f2285g);
            e0.b.i(drawable, this.f2286h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f2285g = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            e0.b.h(drawableMutate, colorStateList);
            e0.b.i(drawableMutate, this.f2286h);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f2286h = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            e0.b.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f2278i);
        super.setOnClickListener(onClickListener);
    }
}
