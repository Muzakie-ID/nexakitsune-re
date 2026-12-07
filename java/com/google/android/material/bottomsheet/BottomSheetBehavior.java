package com.google.android.material.bottomsheet;

import a.h;
import a0.m;
import a2.n;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;
import b2.g;
import f.i;
import f1.p0;
import g2.f;
import g2.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import k.a0;
import k.d;
import k0.a;
import k0.f0;
import k0.g0;
import k0.i0;
import k0.j0;
import k0.l0;
import k0.p1;
import k0.q1;
import k0.r1;
import k0.w0;
import q1.c;
import q1.e;
import q1.j;
import top.niunaijun.blackbox.R;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends b implements b2.b {
    public final e A;
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public s0.e M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference U;
    public WeakReference V;
    public final ArrayList W;
    public VelocityTracker X;
    public g Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f777a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f778a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f779b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f780b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f781c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public HashMap f782c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f783d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f784d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f785e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final q1.b f786e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g2.g f790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f799r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f800s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f801t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f802u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f803v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f804w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f805x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f806y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f807z;

    public BottomSheetBehavior() {
        this.f777a = 0;
        this.f779b = true;
        this.f792k = -1;
        this.f793l = -1;
        this.A = new e(this, 0);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f778a0 = -1;
        this.f784d0 = new SparseIntArray();
        this.f786e0 = new q1.b(this);
    }

    public static View A(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        if (l0.p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View viewA = A(viewGroup.getChildAt(i4));
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        return null;
    }

    public static BottomSheetBehavior B(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof y.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        b bVar = ((y.e) layoutParams).f5001a;
        if (bVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int C(int i4, int i5, int i6, int i7) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, i5, i7);
        if (i6 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i6), 1073741824);
        }
        if (size != 0) {
            i6 = Math.min(size, i6);
        }
        return View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
    }

    public final int D() {
        if (this.f779b) {
            return this.D;
        }
        return Math.max(this.C, this.f799r ? 0 : this.f804w);
    }

    public final int E(int i4) {
        if (i4 == 3) {
            return D();
        }
        if (i4 == 4) {
            return this.G;
        }
        if (i4 == 5) {
            return this.T;
        }
        if (i4 == 6) {
            return this.E;
        }
        throw new IllegalArgumentException(x.f("Invalid state to get top offset: ", i4));
    }

    public final boolean F() {
        WeakReference weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.U.get()).getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public final void G(boolean z3) {
        if (this.I != z3) {
            this.I = z3;
            if (!z3 && this.L == 5) {
                I(4);
            }
            M();
        }
    }

    public final void H(int i4) {
        if (i4 == -1) {
            if (this.f787f) {
                return;
            } else {
                this.f787f = true;
            }
        } else {
            if (!this.f787f && this.f785e == i4) {
                return;
            }
            this.f787f = false;
            this.f785e = Math.max(0, i4);
        }
        P();
    }

    public final void I(int i4) {
        if (i4 == 1 || i4 == 2) {
            throw new IllegalArgumentException(x.h(new StringBuilder("STATE_"), i4 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.I && i4 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i4);
            return;
        }
        int i5 = 6;
        int i6 = (i4 == 6 && this.f779b && E(i4) <= this.D) ? 3 : i4;
        WeakReference weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            J(i4);
            return;
        }
        View view = (View) this.U.get();
        h hVar = new h(i6, i5, this, view);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (i0.b(view)) {
                view.post(hVar);
                return;
            }
        }
        hVar.run();
    }

    public final void J(int i4) {
        View view;
        if (this.L == i4) {
            return;
        }
        this.L = i4;
        if (i4 != 4 && i4 != 3 && i4 != 6) {
            boolean z3 = this.I;
        }
        WeakReference weakReference = this.U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i5 = 0;
        if (i4 == 3) {
            O(true);
        } else if (i4 == 6 || i4 == 5 || i4 == 4) {
            O(false);
        }
        N(i4, true);
        while (true) {
            ArrayList arrayList = this.W;
            if (i5 >= arrayList.size()) {
                M();
                return;
            } else {
                ((c) arrayList.get(i5)).c(view, i4);
                i5++;
            }
        }
    }

    public final boolean K(View view, float f4) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f4 * this.Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) y()) > 0.5f;
    }

    public final void L(View view, int i4, boolean z3) {
        int iE = E(i4);
        s0.e eVar = this.M;
        if (eVar == null || (!z3 ? eVar.s(view, view.getLeft(), iE) : eVar.q(view.getLeft(), iE))) {
            J(i4);
            return;
        }
        J(2);
        N(i4, true);
        this.A.a(i4);
    }

    public final void M() {
        View view;
        int iA;
        WeakReference weakReference = this.U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        w0.i(view, 524288);
        w0.g(view, 0);
        w0.i(view, 262144);
        w0.g(view, 0);
        w0.i(view, 1048576);
        w0.g(view, 0);
        SparseIntArray sparseIntArray = this.f784d0;
        int i4 = sparseIntArray.get(0, -1);
        if (i4 != -1) {
            w0.i(view, i4);
            w0.g(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f779b && this.L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            i iVar = new i(this, 6);
            ArrayList arrayListE = w0.e(view);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayListE.size()) {
                    int i6 = 0;
                    int i7 = -1;
                    while (true) {
                        int[] iArr = w0.f3125d;
                        if (i6 >= iArr.length || i7 != -1) {
                            break;
                        }
                        int i8 = iArr[i6];
                        boolean z3 = true;
                        for (int i9 = 0; i9 < arrayListE.size(); i9++) {
                            z3 &= ((l0.i) arrayListE.get(i9)).a() != i8;
                        }
                        if (z3) {
                            i7 = i8;
                        }
                        i6++;
                    }
                    iA = i7;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((l0.i) arrayListE.get(i5)).f3464a).getLabel())) {
                    iA = ((l0.i) arrayListE.get(i5)).a();
                    break;
                }
                i5++;
            }
            if (iA != -1) {
                l0.i iVar2 = new l0.i(null, iA, string, iVar, null);
                View.AccessibilityDelegate accessibilityDelegateC = w0.c(view);
                k0.c cVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f3012a : new k0.c(accessibilityDelegateC);
                if (cVar == null) {
                    cVar = new k0.c();
                }
                w0.l(view, cVar);
                w0.i(view, iVar2.a());
                w0.e(view).add(iVar2);
                w0.g(view, 0);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.I && this.L != 5) {
            w0.j(view, l0.i.f3461l, new i(this, 5));
        }
        int i10 = this.L;
        if (i10 == 3) {
            w0.j(view, l0.i.f3460k, new i(this, this.f779b ? 4 : 6));
            return;
        }
        if (i10 == 4) {
            w0.j(view, l0.i.f3459j, new i(this, this.f779b ? 3 : 6));
        } else {
            if (i10 != 6) {
                return;
            }
            w0.j(view, l0.i.f3460k, new i(this, 4));
            w0.j(view, l0.i.f3459j, new i(this, 3));
        }
    }

    public final void N(int i4, boolean z3) {
        ValueAnimator valueAnimator;
        if (i4 == 2) {
            return;
        }
        boolean z4 = this.L == 3 && (this.f805x || F());
        if (this.f807z == z4 || this.f790i == null) {
            return;
        }
        this.f807z = z4;
        if (z3 && (valueAnimator = this.B) != null) {
            if (valueAnimator.isRunning()) {
                this.B.reverse();
                return;
            } else {
                this.B.setFloatValues(this.f790i.f2039a.f2026j, z4 ? x() : 1.0f);
                this.B.start();
                return;
            }
        }
        ValueAnimator valueAnimator2 = this.B;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.B.cancel();
        }
        g2.g gVar = this.f790i;
        float fX = this.f807z ? x() : 1.0f;
        f fVar = gVar.f2039a;
        if (fVar.f2026j != fX) {
            fVar.f2026j = fX;
            gVar.f2043e = true;
            gVar.invalidateSelf();
        }
    }

    public final void O(boolean z3) {
        WeakReference weakReference = this.U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                if (this.f782c0 != null) {
                    return;
                } else {
                    this.f782c0 = new HashMap(childCount);
                }
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = coordinatorLayout.getChildAt(i4);
                if (childAt != this.U.get() && z3) {
                    this.f782c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z3) {
                return;
            }
            this.f782c0 = null;
        }
    }

    public final void P() {
        View view;
        if (this.U != null) {
            w();
            if (this.L != 4 || (view = (View) this.U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // b2.b
    public final void a(a.b bVar) {
        g gVar = this.Y;
        if (gVar == null) {
            return;
        }
        gVar.f640f = bVar;
    }

    @Override // b2.b
    public final void b() {
        g gVar = this.Y;
        if (gVar == null) {
            return;
        }
        a.b bVar = gVar.f640f;
        gVar.f640f = null;
        if (bVar == null || Build.VERSION.SDK_INT < 34) {
            I(this.I ? 5 : 4);
            return;
        }
        boolean z3 = this.I;
        int i4 = gVar.f638d;
        int i5 = gVar.f637c;
        float f4 = bVar.f7c;
        if (!z3) {
            AnimatorSet animatorSetA = gVar.a();
            animatorSetA.setDuration(n1.a.c(f4, i5, i4));
            animatorSetA.start();
            I(4);
            return;
        }
        d dVar = new d(5, this);
        View view = gVar.f636b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
        objectAnimatorOfFloat.setInterpolator(new a1.b());
        objectAnimatorOfFloat.setDuration(n1.a.c(f4, i5, i4));
        objectAnimatorOfFloat.addListener(new d(8, gVar));
        objectAnimatorOfFloat.addListener(dVar);
        objectAnimatorOfFloat.start();
    }

    @Override // b2.b
    public final void c(a.b bVar) {
        g gVar = this.Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f640f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        a.b bVar2 = gVar.f640f;
        gVar.f640f = bVar;
        if (bVar2 == null) {
            return;
        }
        gVar.b(bVar.f7c);
    }

    @Override // b2.b
    public final void d() {
        g gVar = this.Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f640f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        a.b bVar = gVar.f640f;
        gVar.f640f = null;
        if (bVar == null) {
            return;
        }
        AnimatorSet animatorSetA = gVar.a();
        animatorSetA.setDuration(gVar.f639e);
        animatorSetA.start();
    }

    @Override // y.b
    public final void g(y.e eVar) {
        this.U = null;
        this.M = null;
        this.Y = null;
    }

    @Override // y.b
    public final void j() {
        this.U = null;
        this.M = null;
        this.Y = null;
    }

    @Override // y.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i4;
        s0.e eVar;
        if (!view.isShown() || !this.K) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Z = -1;
            this.f778a0 = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            this.f778a0 = (int) motionEvent.getY();
            if (this.L != 2) {
                WeakReference weakReference = this.V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x3, this.f778a0)) {
                    this.Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f780b0 = true;
                }
            }
            this.N = this.Z == -1 && !coordinatorLayout.o(view, x3, this.f778a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f780b0 = false;
            this.Z = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (!this.N && (eVar = this.M) != null && eVar.r(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.V;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.N || this.L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || (i4 = this.f778a0) == -1 || Math.abs(((float) i4) - motionEvent.getY()) <= ((float) this.M.f4375b)) ? false : true;
    }

    @Override // y.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        WeakHashMap weakHashMap = w0.f3122a;
        if (f0.b(coordinatorLayout) && !f0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int i5 = 0;
        if (this.U == null) {
            this.f788g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i6 = Build.VERSION.SDK_INT;
            boolean z3 = (i6 < 29 || this.f795n || this.f787f) ? false : true;
            if (this.f796o || this.f797p || this.f798q || this.f800s || this.f801t || this.f802u || z3) {
                m mVar = new m(this, z3);
                int iF = g0.f(view);
                int paddingTop = view.getPaddingTop();
                int iE = g0.e(view);
                int paddingBottom = view.getPaddingBottom();
                p0 p0Var = new p0();
                p0Var.f1768a = iF;
                p0Var.f1769b = paddingTop;
                p0Var.f1770c = iE;
                p0Var.f1771d = paddingBottom;
                l0.u(view, new a0(mVar, 10, p0Var));
                if (i0.b(view)) {
                    j0.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new n());
                }
            }
            j jVar = new j(view);
            if (i6 >= 30) {
                view.setWindowInsetsAnimationCallback(new r1(jVar));
            } else {
                PathInterpolator pathInterpolator = q1.f3095e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener p1Var = new p1(view, jVar);
                view.setTag(R.id.tag_window_insets_animation_callback, p1Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(p1Var);
                }
            }
            this.U = new WeakReference(view);
            this.Y = new g(view);
            g2.g gVar = this.f790i;
            if (gVar != null) {
                f0.q(view, gVar);
                g2.g gVar2 = this.f790i;
                float fI = this.H;
                if (fI == -1.0f) {
                    fI = l0.i(view);
                }
                gVar2.j(fI);
            } else {
                ColorStateList colorStateList = this.f791j;
                if (colorStateList != null) {
                    l0.q(view, colorStateList);
                }
            }
            M();
            if (f0.c(view) == 0) {
                f0.s(view, 1);
            }
        }
        if (this.M == null) {
            this.M = new s0.e(coordinatorLayout.getContext(), coordinatorLayout, this.f786e0);
        }
        int top2 = view.getTop();
        coordinatorLayout.q(view, i4);
        this.S = coordinatorLayout.getWidth();
        this.T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.R = height;
        int iMin = this.T;
        int i7 = iMin - height;
        int i8 = this.f804w;
        if (i7 < i8) {
            if (this.f799r) {
                int i9 = this.f793l;
                if (i9 != -1) {
                    iMin = Math.min(iMin, i9);
                }
                this.R = iMin;
            } else {
                int iMin2 = iMin - i8;
                int i10 = this.f793l;
                if (i10 != -1) {
                    iMin2 = Math.min(iMin2, i10);
                }
                this.R = iMin2;
            }
        }
        this.D = Math.max(0, this.T - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        w();
        int i11 = this.L;
        if (i11 == 3) {
            view.offsetTopAndBottom(D());
        } else if (i11 == 6) {
            view.offsetTopAndBottom(this.E);
        } else if (this.I && i11 == 5) {
            view.offsetTopAndBottom(this.T);
        } else if (i11 == 4) {
            view.offsetTopAndBottom(this.G);
        } else if (i11 == 1 || i11 == 2) {
            view.offsetTopAndBottom(top2 - view.getTop());
        }
        N(this.L, false);
        this.V = new WeakReference(A(view));
        while (true) {
            ArrayList arrayList = this.W;
            if (i5 >= arrayList.size()) {
                return true;
            }
            ((c) arrayList.get(i5)).a(view);
            i5++;
        }
    }

    @Override // y.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(C(i4, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, this.f792k, marginLayoutParams.width), C(i6, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f793l, marginLayoutParams.height));
        return true;
    }

    @Override // y.b
    public final boolean n(View view) {
        WeakReference weakReference = this.V;
        return (weakReference == null || view != weakReference.get() || this.L == 3) ? false : true;
    }

    @Override // y.b
    public final void o(View view, View view2, int i4, int[] iArr, int i5) {
        if (i5 == 1) {
            return;
        }
        WeakReference weakReference = this.V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top2 = view.getTop();
        int i6 = top2 - i4;
        if (i4 > 0) {
            if (i6 < D()) {
                int iD = top2 - D();
                iArr[1] = iD;
                WeakHashMap weakHashMap = w0.f3122a;
                view.offsetTopAndBottom(-iD);
                J(3);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i4;
                WeakHashMap weakHashMap2 = w0.f3122a;
                view.offsetTopAndBottom(-i4);
                J(1);
            }
        } else if (i4 < 0 && !view2.canScrollVertically(-1)) {
            int i7 = this.G;
            if (i6 > i7 && !this.I) {
                int i8 = top2 - i7;
                iArr[1] = i8;
                WeakHashMap weakHashMap3 = w0.f3122a;
                view.offsetTopAndBottom(-i8);
                J(4);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i4;
                WeakHashMap weakHashMap4 = w0.f3122a;
                view.offsetTopAndBottom(-i4);
                J(1);
            }
        }
        z(view.getTop());
        this.O = i4;
        this.P = true;
    }

    @Override // y.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int[] iArr) {
    }

    @Override // y.b
    public final void r(View view, Parcelable parcelable) {
        q1.d dVar = (q1.d) parcelable;
        int i4 = this.f777a;
        if (i4 != 0) {
            if (i4 == -1 || (i4 & 1) == 1) {
                this.f785e = dVar.f4227f;
            }
            if (i4 == -1 || (i4 & 2) == 2) {
                this.f779b = dVar.f4228g;
            }
            if (i4 == -1 || (i4 & 4) == 4) {
                this.I = dVar.f4229h;
            }
            if (i4 == -1 || (i4 & 8) == 8) {
                this.J = dVar.f4230i;
            }
        }
        int i5 = dVar.f4226e;
        if (i5 == 1 || i5 == 2) {
            this.L = 4;
        } else {
            this.L = i5;
        }
    }

    @Override // y.b
    public final Parcelable s(View view) {
        return new q1.d(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // y.b
    public final boolean t(View view, int i4, int i5) {
        this.O = 0;
        this.P = false;
        return (i4 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // y.b
    public final void u(View view, View view2, int i4) {
        int top2;
        int top3;
        int i5;
        float yVelocity;
        int i6 = 3;
        if (view.getTop() == D()) {
            J(3);
            return;
        }
        WeakReference weakReference = this.V;
        if (weakReference != null && view2 == weakReference.get() && this.P) {
            if (this.O > 0) {
                if (!this.f779b && view.getTop() > this.E) {
                    i6 = 6;
                }
            } else if (this.I) {
                VelocityTracker velocityTracker = this.X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f781c);
                    yVelocity = this.X.getYVelocity(this.Z);
                }
                if (K(view, yVelocity)) {
                    i6 = 5;
                } else if (this.O == 0) {
                    top3 = view.getTop();
                    if (this.f779b) {
                        i5 = this.E;
                        if (top3 < i5) {
                            if (top3 >= Math.abs(top3 - this.G)) {
                            }
                        } else if (Math.abs(top3 - i5) < Math.abs(top3 - this.G)) {
                            i6 = 4;
                        }
                        i6 = 6;
                    } else if (Math.abs(top3 - this.D) >= Math.abs(top3 - this.G)) {
                        i6 = 4;
                    }
                } else {
                    if (!this.f779b) {
                        top2 = view.getTop();
                        if (Math.abs(top2 - this.E) < Math.abs(top2 - this.G)) {
                            i6 = 6;
                        }
                    }
                    i6 = 4;
                }
            } else if (this.O == 0) {
                top3 = view.getTop();
                if (this.f779b) {
                    i5 = this.E;
                    if (top3 < i5) {
                        if (top3 >= Math.abs(top3 - this.G)) {
                        }
                    } else if (Math.abs(top3 - i5) < Math.abs(top3 - this.G)) {
                        i6 = 4;
                    }
                    i6 = 6;
                } else if (Math.abs(top3 - this.D) >= Math.abs(top3 - this.G)) {
                    i6 = 4;
                }
            } else {
                if (!this.f779b) {
                    top2 = view.getTop();
                    if (Math.abs(top2 - this.E) < Math.abs(top2 - this.G)) {
                        i6 = 6;
                    }
                }
                i6 = 4;
            }
            L(view, i6, false);
            this.P = false;
        }
    }

    @Override // y.b
    public final boolean v(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i4 = this.L;
        if (i4 == 1 && actionMasked == 0) {
            return true;
        }
        s0.e eVar = this.M;
        if (eVar != null && (this.K || i4 == 1)) {
            eVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.Z = -1;
            this.f778a0 = -1;
            VelocityTracker velocityTracker = this.X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.X = null;
            }
        }
        if (this.X == null) {
            this.X = VelocityTracker.obtain();
        }
        this.X.addMovement(motionEvent);
        if (this.M != null && ((this.K || this.L == 1) && actionMasked == 2 && !this.N)) {
            float fAbs = Math.abs(this.f778a0 - motionEvent.getY());
            s0.e eVar2 = this.M;
            if (fAbs > eVar2.f4375b) {
                eVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.N;
    }

    public final void w() {
        int iY = y();
        if (this.f779b) {
            this.G = Math.max(this.T - iY, this.D);
        } else {
            this.G = this.T - iY;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public final float x() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f4;
        float f5 = 0.0f;
        if (this.f790i != null && (weakReference = this.U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.U.get();
            if (F() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                g2.g gVar = this.f790i;
                float fA = gVar.f2039a.f2017a.f2084e.a(gVar.g());
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fA <= 0.0f) {
                        f4 = 0.0f;
                    } else {
                        f4 = radius / fA;
                    }
                } else {
                    f4 = 0.0f;
                }
                g2.g gVar2 = this.f790i;
                float fA2 = gVar2.f2039a.f2017a.f2085f.a(gVar2.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fA2 > 0.0f) {
                        f5 = radius2 / fA2;
                    }
                }
                return Math.max(f4, f5);
            }
        }
        return 0.0f;
    }

    public final int y() {
        int i4;
        if (this.f787f) {
            return Math.min(Math.max(this.f788g, this.T - ((this.S * 9) / 16)), this.R) + this.f803v;
        }
        return (this.f795n || this.f796o || (i4 = this.f794m) <= 0) ? this.f785e + this.f803v : Math.max(this.f785e, i4 + this.f789h);
    }

    public final void z(int i4) {
        View view = (View) this.U.get();
        if (view != null) {
            ArrayList arrayList = this.W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i5 = this.G;
            if (i4 <= i5 && i5 != D()) {
                D();
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((c) arrayList.get(i6)).b(view);
            }
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i4;
        int i5 = 0;
        this.f777a = 0;
        this.f779b = true;
        this.f792k = -1;
        this.f793l = -1;
        this.A = new e(this, i5);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f778a0 = -1;
        this.f784d0 = new SparseIntArray();
        this.f786e0 = new q1.b(this);
        this.f789h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3506a);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f791j = g2.j.J(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f806y = l.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        l lVar = this.f806y;
        if (lVar != null) {
            g2.g gVar = new g2.g(lVar);
            this.f790i = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f791j;
            if (colorStateList != null) {
                this.f790i.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f790i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x(), 1.0f);
        this.B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.B.addUpdateListener(new q1.a(i5, this));
        this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f792k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f793l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i4 = typedValuePeekValue.data) == -1) {
            H(i4);
        } else {
            H(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        G(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.f795n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f779b != z3) {
            this.f779b = z3;
            if (this.U != null) {
                w();
            }
            J((this.f779b && this.L == 6) ? 3 : this.L);
            N(this.L, true);
            M();
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f777a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f4 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f4 > 0.0f && f4 < 1.0f) {
            this.F = f4;
            if (this.U != null) {
                this.E = (int) ((1.0f - f4) * this.T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i6 = typedValuePeekValue2.data;
                if (i6 >= 0) {
                    this.C = i6;
                    N(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.C = dimensionPixelOffset;
                    N(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f783d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f796o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f797p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f798q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f799r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f800s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f801t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f802u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f805x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f781c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
