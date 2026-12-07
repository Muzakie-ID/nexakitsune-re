package com.google.android.material.sidesheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;
import b2.h;
import b2.i;
import c0.n;
import g2.g;
import g2.j;
import g2.k;
import g2.l;
import h2.a;
import h2.d;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.i0;
import k0.l0;
import k0.w0;
import l0.d0;
import q1.e;
import top.niunaijun.blackbox.R;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends b implements b2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s0.e f968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference f976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashSet f981v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f982w;

    public SideSheetBehavior() {
        this.f964e = new e(this);
        this.f966g = true;
        this.f967h = 5;
        this.f970k = 0.1f;
        this.f977r = -1;
        this.f981v = new LinkedHashSet();
        this.f982w = new d(this);
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.f975p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        w0.i(view, 262144);
        w0.g(view, 0);
        w0.i(view, 1048576);
        w0.g(view, 0);
        final int i4 = 5;
        if (this.f967h != 5) {
            w0.j(view, l0.i.f3461l, new d0() { // from class: h2.b
                @Override // l0.d0
                public final boolean c(View view2) {
                    this.f2175a.w(i4);
                    return true;
                }
            });
        }
        final int i5 = 3;
        if (this.f967h != 3) {
            w0.j(view, l0.i.f3459j, new d0() { // from class: h2.b
                @Override // l0.d0
                public final boolean c(View view2) {
                    this.f2175a.w(i5);
                    return true;
                }
            });
        }
    }

    @Override // b2.b
    public final void a(a.b bVar) {
        i iVar = this.f979t;
        if (iVar == null) {
            return;
        }
        iVar.f640f = bVar;
    }

    @Override // b2.b
    public final void b() {
        int i4;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final int i5;
        i iVar = this.f979t;
        if (iVar == null) {
            return;
        }
        a.b bVar = iVar.f640f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        iVar.f640f = null;
        int i6 = 5;
        if (bVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        a aVar = this.f960a;
        if (aVar != null) {
            switch (aVar.f2173f) {
                case 0:
                    i6 = 3;
                    break;
            }
        }
        k.d dVar = new k.d(9, this);
        WeakReference weakReference = this.f976q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            switch (this.f960a.f2173f) {
                case 0:
                    i5 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i5 = marginLayoutParams.rightMargin;
                    break;
            }
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: h2.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    a aVar2 = this.f2177a.f960a;
                    int iC = n1.a.c(valueAnimator.getAnimatedFraction(), i5, 0);
                    int i7 = aVar2.f2173f;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                    switch (i7) {
                        case 0:
                            marginLayoutParams2.leftMargin = iC;
                            break;
                        default:
                            marginLayoutParams2.rightMargin = iC;
                            break;
                    }
                    view.requestLayout();
                }
            };
        }
        boolean z3 = bVar.f8d == 0;
        WeakHashMap weakHashMap = w0.f3122a;
        View view2 = iVar.f636b;
        boolean z4 = (Gravity.getAbsoluteGravity(i6, g0.d(view2)) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i4 = z4 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i4 = 0;
        }
        float f4 = scaleX + i4;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (z4) {
            f4 = -f4;
        }
        fArr[0] = f4;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new a1.b());
        objectAnimatorOfFloat.setDuration(n1.a.c(bVar.f7c, iVar.f637c, iVar.f638d));
        objectAnimatorOfFloat.addListener(new h(iVar, z3, i6));
        objectAnimatorOfFloat.addListener(dVar);
        objectAnimatorOfFloat.start();
    }

    @Override // b2.b
    public final void c(a.b bVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.f979t;
        if (iVar == null) {
            return;
        }
        a aVar = this.f960a;
        int i4 = 5;
        if (aVar != null) {
            switch (aVar.f2173f) {
                case 0:
                    i4 = 3;
                    break;
            }
        }
        if (iVar.f640f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        a.b bVar2 = iVar.f640f;
        iVar.f640f = bVar;
        if (bVar2 != null) {
            iVar.a(bVar.f7c, i4, bVar.f8d == 0);
        }
        WeakReference weakReference = this.f975p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f975p.get();
        WeakReference weakReference2 = this.f976q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        int scaleX = (int) ((view.getScaleX() * this.f971l) + this.f974o);
        switch (this.f960a.f2173f) {
            case 0:
                marginLayoutParams.leftMargin = scaleX;
                break;
            default:
                marginLayoutParams.rightMargin = scaleX;
                break;
        }
        view2.requestLayout();
    }

    @Override // b2.b
    public final void d() {
        i iVar = this.f979t;
        if (iVar == null) {
            return;
        }
        if (iVar.f640f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        a.b bVar = iVar.f640f;
        iVar.f640f = null;
        if (bVar == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = iVar.f636b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i4), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(iVar.f639e);
        animatorSet.start();
    }

    @Override // y.b
    public final void g(y.e eVar) {
        this.f975p = null;
        this.f968i = null;
        this.f979t = null;
    }

    @Override // y.b
    public final void j() {
        this.f975p = null;
        this.f968i = null;
        this.f979t = null;
    }

    @Override // y.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        s0.e eVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && w0.d(view) == null) || !this.f966g) {
            this.f969j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f978s) != null) {
            velocityTracker.recycle();
            this.f978s = null;
        }
        if (this.f978s == null) {
            this.f978s = VelocityTracker.obtain();
        }
        this.f978s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f980u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f969j) {
            this.f969j = false;
            return false;
        }
        return (this.f969j || (eVar = this.f968i) == null || !eVar.r(motionEvent)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0201  */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x012c  */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x0201, please report this as an issue */
    @Override // y.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        l lVar;
        y.e eVar;
        WeakReference weakReference;
        l lVarA;
        g gVar;
        View view2;
        WeakReference weakReference2;
        l lVarA2;
        g gVar2;
        View view3;
        int right;
        int left;
        int i5;
        int right2;
        int i6;
        View viewFindViewById;
        int i7;
        WeakHashMap weakHashMap = w0.f3122a;
        int i8 = 1;
        if (f0.b(coordinatorLayout) && !f0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int iR0 = 0;
        if (this.f975p == null) {
            this.f975p = new WeakReference(view);
            this.f979t = new i(view);
            g gVar3 = this.f961b;
            if (gVar3 != null) {
                f0.q(view, gVar3);
                g gVar4 = this.f961b;
                float fI = this.f965f;
                if (fI == -1.0f) {
                    fI = l0.i(view);
                }
                gVar4.j(fI);
            } else {
                ColorStateList colorStateList = this.f962c;
                if (colorStateList != null) {
                    l0.q(view, colorStateList);
                }
            }
            int i9 = this.f967h == 5 ? 4 : 0;
            if (view.getVisibility() != i9) {
                view.setVisibility(i9);
            }
            A();
            if (f0.c(view) == 0) {
                f0.s(view, 1);
            }
            if (w0.d(view) == null) {
                w0.m(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i10 = Gravity.getAbsoluteGravity(((y.e) view.getLayoutParams()).f5003c, i4) == 3 ? 1 : 0;
        a aVar = this.f960a;
        if (aVar != null) {
            switch (aVar.f2173f) {
                case 0:
                    i7 = 1;
                    break;
                default:
                    i7 = 0;
                    break;
            }
            if (i7 != i10) {
                lVar = this.f963d;
                eVar = null;
                if (i10 == 0) {
                    this.f960a = new a(this, i8);
                    if (lVar != null) {
                        weakReference2 = this.f975p;
                        if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof y.e)) {
                            eVar = (y.e) view3.getLayoutParams();
                        }
                        if (eVar != null || ((ViewGroup.MarginLayoutParams) eVar).rightMargin <= 0) {
                            k kVarE = lVar.e();
                            kVarE.f2072f = new g2.a(0.0f);
                            kVarE.f2073g = new g2.a(0.0f);
                            lVarA2 = kVarE.a();
                            gVar2 = this.f961b;
                            if (gVar2 != null) {
                                gVar2.setShapeAppearanceModel(lVarA2);
                            }
                        }
                    }
                } else {
                    if (i10 == 1) {
                        throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
                    }
                    this.f960a = new a(this, iR0);
                    if (lVar != null) {
                        weakReference = this.f975p;
                        if (weakReference != null && (view2 = (View) weakReference.get()) != null && (view2.getLayoutParams() instanceof y.e)) {
                            eVar = (y.e) view2.getLayoutParams();
                        }
                        if (eVar != null || ((ViewGroup.MarginLayoutParams) eVar).leftMargin <= 0) {
                            k kVarE2 = lVar.e();
                            kVarE2.f2071e = new g2.a(0.0f);
                            kVarE2.f2074h = new g2.a(0.0f);
                            lVarA = kVarE2.a();
                            gVar = this.f961b;
                            if (gVar != null) {
                                gVar.setShapeAppearanceModel(lVarA);
                            }
                        }
                    }
                }
            }
        } else {
            lVar = this.f963d;
            eVar = null;
            if (i10 == 0) {
                this.f960a = new a(this, i8);
                if (lVar != null) {
                    weakReference2 = this.f975p;
                    if (weakReference2 != null) {
                        eVar = (y.e) view3.getLayoutParams();
                    }
                    if (eVar != null) {
                        k kVarE3 = lVar.e();
                        kVarE3.f2072f = new g2.a(0.0f);
                        kVarE3.f2073g = new g2.a(0.0f);
                        lVarA2 = kVarE3.a();
                        gVar2 = this.f961b;
                        if (gVar2 != null) {
                            gVar2.setShapeAppearanceModel(lVarA2);
                        }
                    } else {
                        k kVarE4 = lVar.e();
                        kVarE4.f2072f = new g2.a(0.0f);
                        kVarE4.f2073g = new g2.a(0.0f);
                        lVarA2 = kVarE4.a();
                        gVar2 = this.f961b;
                        if (gVar2 != null) {
                            gVar2.setShapeAppearanceModel(lVarA2);
                        }
                    }
                }
            } else {
                if (i10 == 1) {
                    throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
                }
                this.f960a = new a(this, iR0);
                if (lVar != null) {
                    weakReference = this.f975p;
                    if (weakReference != null) {
                        eVar = (y.e) view2.getLayoutParams();
                    }
                    if (eVar != null) {
                        k kVarE5 = lVar.e();
                        kVarE5.f2071e = new g2.a(0.0f);
                        kVarE5.f2074h = new g2.a(0.0f);
                        lVarA = kVarE5.a();
                        gVar = this.f961b;
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(lVarA);
                        }
                    } else {
                        k kVarE6 = lVar.e();
                        kVarE6.f2071e = new g2.a(0.0f);
                        kVarE6.f2074h = new g2.a(0.0f);
                        lVarA = kVarE6.a();
                        gVar = this.f961b;
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(lVarA);
                        }
                    }
                }
            }
        }
        if (this.f968i == null) {
            this.f968i = new s0.e(coordinatorLayout.getContext(), coordinatorLayout, this.f982w);
        }
        a aVar2 = this.f960a;
        int i11 = aVar2.f2173f;
        SideSheetBehavior sideSheetBehavior = aVar2.f2174g;
        switch (i11) {
            case 0:
                right = view.getRight() + sideSheetBehavior.f974o;
                break;
            default:
                right = view.getLeft() - sideSheetBehavior.f974o;
                break;
        }
        coordinatorLayout.q(view, i4);
        this.f972m = coordinatorLayout.getWidth();
        switch (this.f960a.f2173f) {
            case 0:
                left = coordinatorLayout.getLeft();
                break;
            default:
                left = coordinatorLayout.getRight();
                break;
        }
        this.f973n = left;
        this.f971l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            switch (this.f960a.f2173f) {
                case 0:
                    i5 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i5 = marginLayoutParams.rightMargin;
                    break;
            }
        } else {
            i5 = 0;
        }
        this.f974o = i5;
        int i12 = this.f967h;
        if (i12 == 1 || i12 == 2) {
            a aVar3 = this.f960a;
            int i13 = aVar3.f2173f;
            SideSheetBehavior sideSheetBehavior2 = aVar3.f2174g;
            switch (i13) {
                case 0:
                    right2 = view.getRight() + sideSheetBehavior2.f974o;
                    break;
                default:
                    right2 = view.getLeft() - sideSheetBehavior2.f974o;
                    break;
            }
            iR0 = right - right2;
        } else if (i12 != 3) {
            if (i12 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f967h);
            }
            iR0 = this.f960a.R0();
        }
        view.offsetLeftAndRight(iR0);
        if (this.f976q == null && (i6 = this.f977r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i6)) != null) {
            this.f976q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f981v.iterator();
        while (it.hasNext()) {
            x.q(it.next());
        }
        return true;
    }

    @Override // y.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // y.b
    public final void r(View view, Parcelable parcelable) {
        int i4 = ((h2.e) parcelable).f2182e;
        if (i4 == 1 || i4 == 2) {
            i4 = 5;
        }
        this.f967h = i4;
    }

    @Override // y.b
    public final Parcelable s(View view) {
        return new h2.e(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // y.b
    public final boolean v(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f967h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f968i.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f978s) != null) {
            velocityTracker.recycle();
            this.f978s = null;
        }
        if (this.f978s == null) {
            this.f978s = VelocityTracker.obtain();
        }
        this.f978s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.f969j && y()) {
            float fAbs = Math.abs(this.f980u - motionEvent.getX());
            s0.e eVar = this.f968i;
            if (fAbs > eVar.f4375b) {
                eVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f969j;
    }

    public final void w(int i4) {
        if (i4 == 1 || i4 == 2) {
            throw new IllegalArgumentException(x.h(new StringBuilder("STATE_"), i4 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.f975p;
        if (weakReference == null || weakReference.get() == null) {
            x(i4);
            return;
        }
        View view = (View) this.f975p.get();
        n nVar = new n(i4, 1, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (i0.b(view)) {
                view.post(nVar);
                return;
            }
        }
        nVar.run();
    }

    public final void x(int i4) {
        View view;
        if (this.f967h == i4) {
            return;
        }
        this.f967h = i4;
        WeakReference weakReference = this.f975p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i5 = this.f967h == 5 ? 4 : 0;
        if (view.getVisibility() != i5) {
            view.setVisibility(i5);
        }
        Iterator it = this.f981v.iterator();
        if (it.hasNext()) {
            x.q(it.next());
            throw null;
        }
        A();
    }

    public final boolean y() {
        return this.f968i != null && (this.f966g || this.f967h == 1);
    }

    public final void z(View view, int i4, boolean z3) {
        int iQ0;
        if (i4 == 3) {
            iQ0 = this.f960a.Q0();
        } else {
            if (i4 != 5) {
                throw new IllegalArgumentException(x.f("Invalid state to get outer edge offset: ", i4));
            }
            iQ0 = this.f960a.R0();
        }
        s0.e eVar = this.f968i;
        if (eVar == null || (!z3 ? eVar.s(view, iQ0, view.getTop()) : eVar.q(iQ0, view.getTop()))) {
            x(i4);
        } else {
            x(2);
            this.f964e.a(i4);
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f964e = new e(this);
        this.f966g = true;
        this.f967h = 5;
        this.f970k = 0.1f;
        this.f977r = -1;
        this.f981v = new LinkedHashSet();
        this.f982w = new d(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3529x);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f962c = j.J(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f963d = l.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f977r = resourceId;
            WeakReference weakReference = this.f976q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f976q = null;
            WeakReference weakReference2 = this.f975p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = w0.f3122a;
                    if (i0.c(view)) {
                        view.requestLayout();
                    }
                }
            }
        }
        l lVar = this.f963d;
        if (lVar != null) {
            g gVar = new g(lVar);
            this.f961b = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f962c;
            if (colorStateList != null) {
                this.f961b.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f961b.setTint(typedValue.data);
            }
        }
        this.f965f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f966g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
