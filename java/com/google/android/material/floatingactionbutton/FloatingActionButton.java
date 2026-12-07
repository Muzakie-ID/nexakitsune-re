package com.google.android.material.floatingactionbutton;

import a2.l;
import a2.o;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g2.g;
import g2.h;
import g2.j;
import g2.w;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import k.d0;
import k.x;
import k0.i0;
import k0.w0;
import n1.c;
import p.k;
import top.niunaijun.blackbox.R;
import y.b;
import y.e;
import y1.a;
import z1.f;
import z1.n;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends o implements a, w, y.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d0 f945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i0.a f946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f947p;

    public static class BaseBehavior<T extends FloatingActionButton> extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f948a;

        public BaseBehavior() {
            this.f948a = true;
        }

        @Override // y.b
        public final boolean e(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f943l;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // y.b
        public final void g(e eVar) {
            if (eVar.f5008h == 0) {
                eVar.f5008h = 80;
            }
        }

        @Override // y.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (!(layoutParams instanceof e) || !(((e) layoutParams).f5001a instanceof BottomSheetBehavior)) {
                return false;
            }
            w(view2, floatingActionButton);
            return false;
        }

        @Override // y.b
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListJ = coordinatorLayout.j(floatingActionButton);
            int size = arrayListJ.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                View view2 = (View) arrayListJ.get(i6);
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if ((layoutParams instanceof e) && (((e) layoutParams).f5001a instanceof BottomSheetBehavior) && w(view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.q(floatingActionButton, i4);
            Rect rect = floatingActionButton.f943l;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            e eVar = (e) floatingActionButton.getLayoutParams();
            int i7 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) eVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) eVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) {
                i5 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) eVar).topMargin) {
                i5 = -rect.top;
            }
            if (i5 != 0) {
                WeakHashMap weakHashMap = w0.f3122a;
                floatingActionButton.offsetTopAndBottom(i5);
            }
            if (i7 == 0) {
                return true;
            }
            WeakHashMap weakHashMap2 = w0.f3122a;
            floatingActionButton.offsetLeftAndRight(i7);
            return true;
        }

        public final boolean w(View view, FloatingActionButton floatingActionButton) {
            if (!(this.f948a && ((e) floatingActionButton.getLayoutParams()).f5006f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.d();
            } else {
                floatingActionButton.f();
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3513h);
            this.f948a = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(m2.a.a(context, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton), attributeSet, R.attr.floatingActionButtonStyle);
        this.f183a = getVisibility();
        this.f943l = new Rect();
        this.f944m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayE = l.e(context2, attributeSet, m1.a.f3512g, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f933b = j.J(context2, typedArrayE, 1);
        this.f934c = e2.a.U(typedArrayE.getInt(2, -1), null);
        this.f937f = j.J(context2, typedArrayE, 12);
        this.f938g = typedArrayE.getInt(7, -1);
        this.f939h = typedArrayE.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayE.getDimensionPixelSize(3, 0);
        float dimension = typedArrayE.getDimension(4, 0.0f);
        float dimension2 = typedArrayE.getDimension(9, 0.0f);
        float dimension3 = typedArrayE.getDimension(11, 0.0f);
        this.f942k = typedArrayE.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayE.getDimensionPixelSize(10, 0));
        c cVarA = c.a(context2, typedArrayE, 15);
        c cVarA2 = c.a(context2, typedArrayE, 8);
        h hVar = g2.l.f2079m;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, m1.a.f3522q, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        g2.l lVarA = g2.l.a(context2, resourceId, resourceId2, hVar).a();
        boolean z3 = typedArrayE.getBoolean(5, false);
        setEnabled(typedArrayE.getBoolean(0, true));
        typedArrayE.recycle();
        d0 d0Var = new d0(this);
        this.f945n = d0Var;
        d0Var.b(attributeSet, R.attr.floatingActionButtonStyle);
        i0.a aVar = new i0.a();
        aVar.f2250a = false;
        aVar.f2251b = 0;
        aVar.f2252c = this;
        this.f946o = aVar;
        getImpl().n(lVarA);
        getImpl().g(this.f933b, this.f934c, this.f937f, dimensionPixelSize);
        getImpl().f5360k = dimensionPixelSize2;
        z1.l impl = getImpl();
        if (impl.f5357h != dimension) {
            impl.f5357h = dimension;
            impl.k(dimension, impl.f5358i, impl.f5359j);
        }
        z1.l impl2 = getImpl();
        if (impl2.f5358i != dimension2) {
            impl2.f5358i = dimension2;
            impl2.k(impl2.f5357h, dimension2, impl2.f5359j);
        }
        z1.l impl3 = getImpl();
        if (impl3.f5359j != dimension3) {
            impl3.f5359j = dimension3;
            impl3.k(impl3.f5357h, impl3.f5358i, dimension3);
        }
        getImpl().f5362m = cVarA;
        getImpl().f5363n = cVarA2;
        getImpl().f5355f = z3;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private z1.l getImpl() {
        if (this.f947p == null) {
            this.f947p = new n(this, new z1.c(0, this));
        }
        return this.f947p;
    }

    public final int c(int i4) {
        int i5 = this.f939h;
        if (i5 != 0) {
            return i5;
        }
        Resources resources = getResources();
        if (i4 != -1) {
            return i4 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? c(1) : c(0);
    }

    public final void d() {
        z1.l impl = getImpl();
        FloatingActionButton floatingActionButton = impl.f5368s;
        if (floatingActionButton.getVisibility() == 0) {
            if (impl.f5367r == 1) {
                return;
            }
        } else if (impl.f5367r != 2) {
            return;
        }
        Animator animator = impl.f5361l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = w0.f3122a;
        FloatingActionButton floatingActionButton2 = impl.f5368s;
        if (!i0.c(floatingActionButton2) || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(4, false);
            return;
        }
        c cVar = impl.f5363n;
        AnimatorSet animatorSetB = cVar != null ? impl.b(cVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f, z1.l.C, z1.l.D);
        animatorSetB.addListener(new z1.e(impl));
        impl.getClass();
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f935d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f936e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(x.c(colorForState, mode));
    }

    public final void f() {
        z1.l impl = getImpl();
        if (impl.f5368s.getVisibility() != 0) {
            if (impl.f5367r == 2) {
                return;
            }
        } else if (impl.f5367r != 1) {
            return;
        }
        Animator animator = impl.f5361l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z3 = impl.f5362m == null;
        WeakHashMap weakHashMap = w0.f3122a;
        FloatingActionButton floatingActionButton = impl.f5368s;
        boolean z4 = i0.c(floatingActionButton) && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.f5373x;
        if (!z4) {
            floatingActionButton.a(0, false);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f5365p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z3 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z3 ? 0.4f : 0.0f);
            float f4 = z3 ? 0.4f : 0.0f;
            impl.f5365p = f4;
            impl.a(f4, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        c cVar = impl.f5362m;
        AnimatorSet animatorSetB = cVar != null ? impl.b(cVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f, z1.l.A, z1.l.B);
        animatorSetB.addListener(new f(impl));
        impl.getClass();
        animatorSetB.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f933b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f934c;
    }

    @Override // y.a
    public b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f5358i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f5359j;
    }

    public Drawable getContentBackground() {
        return getImpl().f5354e;
    }

    public int getCustomSize() {
        return this.f939h;
    }

    public int getExpandedComponentIdHint() {
        return this.f946o.f2251b;
    }

    public c getHideMotionSpec() {
        return getImpl().f5363n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f937f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f937f;
    }

    public g2.l getShapeAppearanceModel() {
        g2.l lVar = getImpl().f5350a;
        lVar.getClass();
        return lVar;
    }

    public c getShowMotionSpec() {
        return getImpl().f5362m;
    }

    public int getSize() {
        return this.f938g;
    }

    public int getSizeDimension() {
        return c(this.f938g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f935d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f936e;
    }

    public boolean getUseCompatPadding() {
        return this.f942k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z1.l impl = getImpl();
        g gVar = impl.f5351b;
        FloatingActionButton floatingActionButton = impl.f5368s;
        if (gVar != null) {
            e2.a.i0(floatingActionButton, gVar);
        }
        int i4 = 1;
        if (!(impl instanceof n)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.f5374y == null) {
                impl.f5374y = new y.f(i4, impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.f5374y);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z1.l impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f5368s.getViewTreeObserver();
        y.f fVar = impl.f5374y;
        if (fVar != null) {
            viewTreeObserver.removeOnPreDrawListener(fVar);
            impl.f5374y = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int sizeDimension = getSizeDimension();
        this.f940i = (sizeDimension - this.f941j) / 2;
        getImpl().q();
        int iMin = Math.min(View.resolveSize(sizeDimension, i4), View.resolveSize(sizeDimension, i5));
        Rect rect = this.f943l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j2.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j2.a aVar = (j2.a) parcelable;
        super.onRestoreInstanceState(aVar.f4315c);
        Bundle bundle = (Bundle) aVar.f2590e.getOrDefault("expandableWidgetHelper", null);
        bundle.getClass();
        i0.a aVar2 = this.f946o;
        aVar2.getClass();
        aVar2.f2250a = bundle.getBoolean("expanded", false);
        aVar2.f2251b = bundle.getInt("expandedComponentIdHint", 0);
        if (aVar2.f2250a) {
            ViewParent parent = ((View) aVar2.f2252c).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                View view = (View) aVar2.f2252c;
                List list = (List) ((k) coordinatorLayout.f384b.f2202d).getOrDefault(view, null);
                if (list == null || list.isEmpty()) {
                    return;
                }
                for (int i4 = 0; i4 < list.size(); i4++) {
                    View view2 = (View) list.get(i4);
                    b bVar = ((e) view2.getLayoutParams()).f5001a;
                    if (bVar != null) {
                        bVar.h(coordinatorLayout, view2, view);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        j2.a aVar = new j2.a(parcelableOnSaveInstanceState);
        k kVar = aVar.f2590e;
        i0.a aVar2 = this.f946o;
        aVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", aVar2.f2250a);
        bundle.putInt("expandedComponentIdHint", aVar2.f2251b);
        kVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f944m;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i4 = rect.left;
            Rect rect2 = this.f943l;
            rect.left = i4 + rect2.left;
            rect.top += rect2.top;
            rect.right -= rect2.right;
            rect.bottom -= rect2.bottom;
            n nVar = this.f947p;
            int i5 = -(nVar.f5355f ? Math.max((nVar.f5360k - nVar.f5368s.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i5, i5);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f933b != colorStateList) {
            this.f933b = colorStateList;
            z1.l impl = getImpl();
            g gVar = impl.f5351b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            z1.a aVar = impl.f5353d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f5313m = colorStateList.getColorForState(aVar.getState(), aVar.f5313m);
                }
                aVar.f5316p = colorStateList;
                aVar.f5314n = true;
                aVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f934c != mode) {
            this.f934c = mode;
            g gVar = getImpl().f5351b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f4) {
        z1.l impl = getImpl();
        if (impl.f5357h != f4) {
            impl.f5357h = f4;
            impl.k(f4, impl.f5358i, impl.f5359j);
        }
    }

    public void setCompatElevationResource(int i4) {
        setCompatElevation(getResources().getDimension(i4));
    }

    public void setCompatHoveredFocusedTranslationZ(float f4) {
        z1.l impl = getImpl();
        if (impl.f5358i != f4) {
            impl.f5358i = f4;
            impl.k(impl.f5357h, f4, impl.f5359j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i4) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i4));
    }

    public void setCompatPressedTranslationZ(float f4) {
        z1.l impl = getImpl();
        if (impl.f5359j != f4) {
            impl.f5359j = f4;
            impl.k(impl.f5357h, impl.f5358i, f4);
        }
    }

    public void setCompatPressedTranslationZResource(int i4) {
        setCompatPressedTranslationZ(getResources().getDimension(i4));
    }

    public void setCustomSize(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i4 != this.f939h) {
            this.f939h = i4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        g gVar = getImpl().f5351b;
        if (gVar != null) {
            gVar.j(f4);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        if (z3 != getImpl().f5355f) {
            getImpl().f5355f = z3;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i4) {
        this.f946o.f2251b = i4;
    }

    public void setHideMotionSpec(c cVar) {
        getImpl().f5363n = cVar;
    }

    public void setHideMotionSpecResource(int i4) {
        setHideMotionSpec(c.b(getContext(), i4));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            z1.l impl = getImpl();
            float f4 = impl.f5365p;
            impl.f5365p = f4;
            Matrix matrix = impl.f5373x;
            impl.a(f4, matrix);
            impl.f5368s.setImageMatrix(matrix);
            if (this.f935d != null) {
                e();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i4) {
        this.f945n.d(i4);
        e();
    }

    public void setMaxImageSize(int i4) {
        this.f941j = i4;
        z1.l impl = getImpl();
        if (impl.f5366q != i4) {
            impl.f5366q = i4;
            float f4 = impl.f5365p;
            impl.f5365p = f4;
            Matrix matrix = impl.f5373x;
            impl.a(f4, matrix);
            impl.f5368s.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i4) {
        setRippleColor(ColorStateList.valueOf(i4));
    }

    @Override // android.view.View
    public void setScaleX(float f4) {
        super.setScaleX(f4);
        getImpl().getClass();
    }

    @Override // android.view.View
    public void setScaleY(float f4) {
        super.setScaleY(f4);
        getImpl().getClass();
    }

    public void setShadowPaddingEnabled(boolean z3) {
        z1.l impl = getImpl();
        impl.f5356g = z3;
        impl.q();
    }

    @Override // g2.w
    public void setShapeAppearanceModel(g2.l lVar) {
        getImpl().n(lVar);
    }

    public void setShowMotionSpec(c cVar) {
        getImpl().f5362m = cVar;
    }

    public void setShowMotionSpecResource(int i4) {
        setShowMotionSpec(c.b(getContext(), i4));
    }

    public void setSize(int i4) {
        this.f939h = 0;
        if (i4 != this.f938g) {
            this.f938g = i4;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f935d != colorStateList) {
            this.f935d = colorStateList;
            e();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f936e != mode) {
            this.f936e = mode;
            e();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f4) {
        super.setTranslationX(f4);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationY(float f4) {
        super.setTranslationY(f4);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationZ(float f4) {
        super.setTranslationZ(f4);
        getImpl().l();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f942k != z3) {
            this.f942k = z3;
            getImpl().i();
        }
    }

    @Override // a2.o, android.widget.ImageView, android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f937f != colorStateList) {
            this.f937f = colorStateList;
            getImpl().m(this.f937f);
        }
    }
}
