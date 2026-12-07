package com.google.android.material.button;

import a2.l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.lifecycle.x;
import b0.e;
import d3.g;
import e0.b;
import f.r0;
import g2.j;
import g2.k;
import g2.w;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k.s;
import k0.g0;
import k0.w0;
import o0.p;
import r1.a;
import r1.c;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends s implements Checkable, w {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f808r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f809s = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f815i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f817k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f818l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f819m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f820n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f821o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f822p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f823q;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(m2.a.a(context, attributeSet, top.niunaijun.blackbox.R.attr.materialButtonStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Button), attributeSet, top.niunaijun.blackbox.R.attr.materialButtonStyle);
        this.f811e = new LinkedHashSet();
        this.f821o = false;
        this.f822p = false;
        Context context2 = getContext();
        TypedArray typedArrayE = l.e(context2, attributeSet, m1.a.f3516k, top.niunaijun.blackbox.R.attr.materialButtonStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f820n = typedArrayE.getDimensionPixelSize(12, 0);
        int i4 = typedArrayE.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f813g = e2.a.U(i4, mode);
        this.f814h = j.J(getContext(), typedArrayE, 14);
        this.f815i = j.N(getContext(), typedArrayE, 10);
        this.f823q = typedArrayE.getInteger(11, 1);
        this.f817k = typedArrayE.getDimensionPixelSize(13, 0);
        c cVar = new c(this, g2.l.b(context2, attributeSet, top.niunaijun.blackbox.R.attr.materialButtonStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Button).a());
        this.f810d = cVar;
        cVar.f4319c = typedArrayE.getDimensionPixelOffset(1, 0);
        cVar.f4320d = typedArrayE.getDimensionPixelOffset(2, 0);
        cVar.f4321e = typedArrayE.getDimensionPixelOffset(3, 0);
        cVar.f4322f = typedArrayE.getDimensionPixelOffset(4, 0);
        if (typedArrayE.hasValue(8)) {
            int dimensionPixelSize = typedArrayE.getDimensionPixelSize(8, -1);
            cVar.f4323g = dimensionPixelSize;
            float f4 = dimensionPixelSize;
            k kVarE = cVar.f4318b.e();
            kVarE.f2071e = new g2.a(f4);
            kVarE.f2072f = new g2.a(f4);
            kVarE.f2073g = new g2.a(f4);
            kVarE.f2074h = new g2.a(f4);
            cVar.c(kVarE.a());
            cVar.f4332p = true;
        }
        cVar.f4324h = typedArrayE.getDimensionPixelSize(20, 0);
        cVar.f4325i = e2.a.U(typedArrayE.getInt(7, -1), mode);
        cVar.f4326j = j.J(getContext(), typedArrayE, 6);
        cVar.f4327k = j.J(getContext(), typedArrayE, 19);
        cVar.f4328l = j.J(getContext(), typedArrayE, 16);
        cVar.f4333q = typedArrayE.getBoolean(5, false);
        cVar.f4336t = typedArrayE.getDimensionPixelSize(9, 0);
        cVar.f4334r = typedArrayE.getBoolean(21, true);
        WeakHashMap weakHashMap = w0.f3122a;
        int iF = g0.f(this);
        int paddingTop = getPaddingTop();
        int iE = g0.e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayE.hasValue(0)) {
            cVar.f4331o = true;
            setSupportBackgroundTintList(cVar.f4326j);
            setSupportBackgroundTintMode(cVar.f4325i);
        } else {
            cVar.e();
        }
        g0.k(this, iF + cVar.f4319c, paddingTop + cVar.f4321e, iE + cVar.f4320d, paddingBottom + cVar.f4322f);
        typedArrayE.recycle();
        setCompoundDrawablePadding(this.f820n);
        d(this.f815i != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i4 = 0; i4 < lineCount; i4++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i4));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.f810d;
        return cVar != null && cVar.f4333q;
    }

    public final boolean b() {
        c cVar = this.f810d;
        return (cVar == null || cVar.f4331o) ? false : true;
    }

    public final void c() {
        int i4 = this.f823q;
        boolean z3 = true;
        if (i4 != 1 && i4 != 2) {
            z3 = false;
        }
        if (z3) {
            p.e(this, this.f815i, null, null, null);
            return;
        }
        if (i4 == 3 || i4 == 4) {
            p.e(this, null, null, this.f815i, null);
        } else if (i4 == 16 || i4 == 32) {
            p.e(this, null, this.f815i, null, null);
        }
    }

    public final void d(boolean z3) {
        Drawable drawable = this.f815i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f815i = drawableMutate;
            b.h(drawableMutate, this.f814h);
            PorterDuff.Mode mode = this.f813g;
            if (mode != null) {
                b.i(this.f815i, mode);
            }
            int intrinsicWidth = this.f817k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f815i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f817k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f815i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f815i;
            int i4 = this.f818l;
            int i5 = this.f819m;
            drawable2.setBounds(i4, i5, intrinsicWidth + i4, intrinsicHeight + i5);
            this.f815i.setVisible(true, z3);
        }
        if (z3) {
            c();
            return;
        }
        Drawable[] drawableArrA = p.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        int i6 = this.f823q;
        if (((i6 == 1 || i6 == 2) && drawable3 != this.f815i) || (((i6 == 3 || i6 == 4) && drawable5 != this.f815i) || ((i6 == 16 || i6 == 32) && drawable4 != this.f815i))) {
            c();
        }
    }

    public final void e(int i4, int i5) {
        if (this.f815i == null || getLayout() == null) {
            return;
        }
        int i6 = this.f823q;
        if (!(i6 == 1 || i6 == 2) && i6 != 3 && i6 != 4) {
            if (i6 == 16 || i6 == 32) {
                this.f818l = 0;
                if (i6 == 16) {
                    this.f819m = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.f817k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f815i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i5 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f820n) - getPaddingBottom()) / 2);
                if (this.f819m != iMax) {
                    this.f819m = iMax;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f819m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i7 = this.f823q;
        if (i7 == 1 || i7 == 3 || ((i7 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i7 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f818l = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.f817k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f815i.getIntrinsicWidth();
        }
        int textLayoutWidth = i4 - getTextLayoutWidth();
        WeakHashMap weakHashMap = w0.f3122a;
        int iE = (((textLayoutWidth - g0.e(this)) - intrinsicWidth) - this.f820n) - g0.f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            iE /= 2;
        }
        if ((g0.d(this) == 1) != (this.f823q == 4)) {
            iE = -iE;
        }
        if (this.f818l != iE) {
            this.f818l = iE;
            d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f816j)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f816j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.f810d.f4323g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f815i;
    }

    public int getIconGravity() {
        return this.f823q;
    }

    public int getIconPadding() {
        return this.f820n;
    }

    public int getIconSize() {
        return this.f817k;
    }

    public ColorStateList getIconTint() {
        return this.f814h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f813g;
    }

    public int getInsetBottom() {
        return this.f810d.f4322f;
    }

    public int getInsetTop() {
        return this.f810d.f4321e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f810d.f4328l;
        }
        return null;
    }

    public g2.l getShapeAppearanceModel() {
        if (b()) {
            return this.f810d.f4318b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f810d.f4327k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f810d.f4324h;
        }
        return 0;
    }

    @Override // k.s
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f810d.f4326j : super.getSupportBackgroundTintList();
    }

    @Override // k.s
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f810d.f4325i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f821o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            e2.a.i0(this, this.f810d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f808r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f809s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // k.s, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // k.s, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // k.s, android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof r1.b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        r1.b bVar = (r1.b) parcelable;
        super.onRestoreInstanceState(bVar.f4315c);
        setChecked(bVar.f4316e);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        r1.b bVar = new r1.b(super.onSaveInstanceState());
        bVar.f4316e = this.f821o;
        return bVar;
    }

    @Override // k.s, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f810d.f4334r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f815i != null) {
            if (this.f815i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f816j = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        if (!b()) {
            super.setBackgroundColor(i4);
            return;
        }
        c cVar = this.f810d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i4);
        }
    }

    @Override // k.s, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f810d;
        cVar.f4331o = true;
        ColorStateList colorStateList = cVar.f4326j;
        MaterialButton materialButton = cVar.f4317a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.f4325i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // k.s, android.view.View
    public void setBackgroundResource(int i4) {
        setBackgroundDrawable(i4 != 0 ? g.j(getContext(), i4) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z3) {
        if (b()) {
            this.f810d.f4333q = z3;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (a() && isEnabled() && this.f821o != z3) {
            this.f821o = z3;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z4 = this.f821o;
                if (!materialButtonToggleGroup.f830f) {
                    materialButtonToggleGroup.b(getId(), z4);
                }
            }
            if (this.f822p) {
                return;
            }
            this.f822p = true;
            Iterator it = this.f811e.iterator();
            if (it.hasNext()) {
                x.q(it.next());
                throw null;
            }
            this.f822p = false;
        }
    }

    public void setCornerRadius(int i4) {
        if (b()) {
            c cVar = this.f810d;
            if (cVar.f4332p && cVar.f4323g == i4) {
                return;
            }
            cVar.f4323g = i4;
            cVar.f4332p = true;
            float f4 = i4;
            k kVarE = cVar.f4318b.e();
            kVarE.f2071e = new g2.a(f4);
            kVarE.f2072f = new g2.a(f4);
            kVarE.f2073g = new g2.a(f4);
            kVarE.f2074h = new g2.a(f4);
            cVar.c(kVarE.a());
        }
    }

    public void setCornerRadiusResource(int i4) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i4));
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        if (b()) {
            this.f810d.b(false).j(f4);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f815i != drawable) {
            this.f815i = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i4) {
        if (this.f823q != i4) {
            this.f823q = i4;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i4) {
        if (this.f820n != i4) {
            this.f820n = i4;
            setCompoundDrawablePadding(i4);
        }
    }

    public void setIconResource(int i4) {
        setIcon(i4 != 0 ? g.j(getContext(), i4) : null);
    }

    public void setIconSize(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f817k != i4) {
            this.f817k = i4;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f814h != colorStateList) {
            this.f814h = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f813g != mode) {
            this.f813g = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i4) {
        setIconTint(e.b(getContext(), i4));
    }

    public void setInsetBottom(int i4) {
        c cVar = this.f810d;
        cVar.d(cVar.f4321e, i4);
    }

    public void setInsetTop(int i4) {
        c cVar = this.f810d;
        cVar.d(i4, cVar.f4322f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f812f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        a aVar = this.f812f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((r0) aVar).f1508b).invalidate();
        }
        super.setPressed(z3);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f810d;
            if (cVar.f4328l != colorStateList) {
                cVar.f4328l = colorStateList;
                MaterialButton materialButton = cVar.f4317a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(e2.b.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i4) {
        if (b()) {
            setRippleColor(e.b(getContext(), i4));
        }
    }

    @Override // g2.w
    public void setShapeAppearanceModel(g2.l lVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f810d.c(lVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z3) {
        if (b()) {
            c cVar = this.f810d;
            cVar.f4330n = z3;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f810d;
            if (cVar.f4327k != colorStateList) {
                cVar.f4327k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i4) {
        if (b()) {
            setStrokeColor(e.b(getContext(), i4));
        }
    }

    public void setStrokeWidth(int i4) {
        if (b()) {
            c cVar = this.f810d;
            if (cVar.f4324h != i4) {
                cVar.f4324h = i4;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i4) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i4));
        }
    }

    @Override // k.s
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f810d;
        if (cVar.f4326j != colorStateList) {
            cVar.f4326j = colorStateList;
            if (cVar.b(false) != null) {
                b.h(cVar.b(false), cVar.f4326j);
            }
        }
    }

    @Override // k.s
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f810d;
        if (cVar.f4325i != mode) {
            cVar.f4325i = mode;
            if (cVar.b(false) == null || cVar.f4325i == null) {
                return;
            }
            b.i(cVar.b(false), cVar.f4325i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i4) {
        super.setTextAlignment(i4);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z3) {
        this.f810d.f4334r = z3;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f821o);
    }
}
