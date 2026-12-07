package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.lifecycle.x;
import d0.c;
import f.r0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.h2;
import k0.l0;
import k0.w0;
import o0.i;
import s0.e;
import u0.a;
import u0.b;
import u0.d;
import u0.f;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] C = {R.attr.colorPrimaryDark};
    public static final int[] D = {R.attr.layout_gravity};
    public static final boolean E;
    public static final boolean F;
    public static final boolean G;
    public Matrix A;
    public final r0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f457m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f458n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f464t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f467w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f468x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f469y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f470z;

    static {
        int i4 = Build.VERSION.SDK_INT;
        E = true;
        F = true;
        G = i4 >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, top.niunaijun.blackbox.R.attr.drawerLayoutStyle);
        this.f445a = new i(1);
        this.f448d = -1728053248;
        this.f450f = new Paint();
        this.f457m = true;
        this.f458n = 3;
        this.f459o = 3;
        this.f460p = 3;
        this.f461q = 3;
        this.B = new r0(17, this);
        setDescendantFocusability(262144);
        float f4 = getResources().getDisplayMetrics().density;
        this.f447c = (int) ((64.0f * f4) + 0.5f);
        float f5 = f4 * 400.0f;
        f fVar = new f(this, 3);
        this.f453i = fVar;
        f fVar2 = new f(this, 5);
        this.f454j = fVar2;
        e eVar = new e(getContext(), this, fVar);
        eVar.f4375b = (int) (eVar.f4375b * 1.0f);
        this.f451g = eVar;
        eVar.f4390q = 1;
        eVar.f4387n = f5;
        fVar.f4658g = eVar;
        e eVar2 = new e(getContext(), this, fVar2);
        eVar2.f4375b = (int) (1.0f * eVar2.f4375b);
        this.f452h = eVar2;
        eVar2.f4390q = 2;
        eVar2.f4387n = f5;
        fVar2.f4658g = eVar2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = w0.f3122a;
        f0.s(this, 1);
        w0.l(this, new b(this));
        setMotionEventSplittingEnabled(false);
        if (f0.b(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C);
            try {
                this.f466v = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, t0.a.f4532a, top.niunaijun.blackbox.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f446b = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f446b = getResources().getDimension(top.niunaijun.blackbox.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f469y = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static String i(int i4) {
        if ((i4 & 3) == 3) {
            return "LEFT";
        }
        return (i4 & 5) == 5 ? "RIGHT" : Integer.toHexString(i4);
    }

    public static boolean j(View view) {
        WeakHashMap weakHashMap = w0.f3122a;
        return (f0.c(view) == 4 || f0.c(view) == 2) ? false : true;
    }

    public static boolean k(View view) {
        return ((d) view.getLayoutParams()).f4648a == 0;
    }

    public static boolean l(View view) {
        if (m(view)) {
            return (((d) view.getLayoutParams()).f4651d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean m(View view) {
        int i4 = ((d) view.getLayoutParams()).f4648a;
        WeakHashMap weakHashMap = w0.f3122a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, g0.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i4) {
        return (h(view) & i4) == i4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i4, int i5) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i6 = 0;
        boolean z3 = false;
        while (true) {
            arrayList2 = this.f469y;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (!m(childAt)) {
                arrayList2.add(childAt);
            } else if (l(childAt)) {
                childAt.addFocusables(arrayList, i4, i5);
                z3 = true;
            }
            i6++;
        }
        if (!z3) {
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = (View) arrayList2.get(i7);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i4, i5);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
        if (e() != null || m(view)) {
            WeakHashMap weakHashMap = w0.f3122a;
            f0.s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.s(view, 1);
        }
        if (E) {
            return;
        }
        w0.l(view, this.f445a);
    }

    public final void b(View view) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        d dVar = (d) view.getLayoutParams();
        if (this.f457m) {
            dVar.f4649b = 0.0f;
            dVar.f4651d = 0;
        } else {
            dVar.f4651d |= 4;
            if (a(view, 3)) {
                this.f451g.s(view, -view.getWidth(), view.getTop());
            } else {
                this.f452h.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z3) {
        int childCount = getChildCount();
        boolean zS = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            d dVar = (d) childAt.getLayoutParams();
            if (m(childAt) && (!z3 || dVar.f4650c)) {
                zS |= a(childAt, 3) ? this.f451g.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.f452h.s(childAt, getWidth(), childAt.getTop());
                dVar.f4650c = false;
            }
        }
        f fVar = this.f453i;
        fVar.f4660i.removeCallbacks(fVar.f4659h);
        f fVar2 = this.f454j;
        fVar2.f4660i.removeCallbacks(fVar2.f4659h);
        if (zS) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i4 = 0; i4 < childCount; i4++) {
            fMax = Math.max(fMax, ((d) getChildAt(i4).getLayoutParams()).f4649b);
        }
        this.f449e = fMax;
        boolean zG = this.f451g.g();
        boolean zG2 = this.f452h.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = w0.f3122a;
            f0.k(this);
        }
    }

    public final View d(int i4) {
        WeakHashMap weakHashMap = w0.f3122a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, g0.d(this)) & 7;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if ((h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f449e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt = getChildAt(i4);
            if (this.f470z == null) {
                this.f470z = new Rect();
            }
            childAt.getHitRect(this.f470z);
            if (this.f470z.contains((int) x3, (int) y3) && !k(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.A == null) {
                            this.A = new Matrix();
                        }
                        matrix.invert(this.A);
                        motionEventObtain.transform(this.A);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        Drawable background;
        int height = getHeight();
        boolean zK = k(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i4 = 0;
        if (zK) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && m(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i5) {
                            i5 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i5, 0, width, getHeight());
            i4 = i5;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j4);
        canvas.restoreToCount(iSave);
        float f4 = this.f449e;
        if (f4 > 0.0f && zK) {
            int i7 = this.f448d;
            Paint paint = this.f450f;
            paint.setColor((((int) ((((-16777216) & i7) >>> 24) * f4)) << 24) | (i7 & 16777215));
            canvas.drawRect(i4, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((((d) childAt.getLayoutParams()).f4651d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (m(childAt)) {
                if (!m(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((d) childAt.getLayoutParams()).f4649b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int g(View view) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i4 = ((d) view.getLayoutParams()).f4648a;
        WeakHashMap weakHashMap = w0.f3122a;
        int iD = g0.d(this);
        if (i4 == 3) {
            int i5 = this.f458n;
            if (i5 != 3) {
                return i5;
            }
            int i6 = iD == 0 ? this.f460p : this.f461q;
            if (i6 != 3) {
                return i6;
            }
        } else if (i4 == 5) {
            int i7 = this.f459o;
            if (i7 != 3) {
                return i7;
            }
            int i8 = iD == 0 ? this.f461q : this.f460p;
            if (i8 != 3) {
                return i8;
            }
        } else if (i4 == 8388611) {
            int i9 = this.f460p;
            if (i9 != 3) {
                return i9;
            }
            int i10 = iD == 0 ? this.f458n : this.f459o;
            if (i10 != 3) {
                return i10;
            }
        } else if (i4 == 8388613) {
            int i11 = this.f461q;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iD == 0 ? this.f459o : this.f458n;
            if (i12 != 3) {
                return i12;
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        d dVar = new d(-1, -1);
        dVar.f4648a = 0;
        return dVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof d) {
            d dVar = (d) layoutParams;
            d dVar2 = new d(dVar);
            dVar2.f4648a = 0;
            dVar2.f4648a = dVar.f4648a;
            return dVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            d dVar3 = new d((ViewGroup.MarginLayoutParams) layoutParams);
            dVar3.f4648a = 0;
            return dVar3;
        }
        d dVar4 = new d(layoutParams);
        dVar4.f4648a = 0;
        return dVar4;
    }

    public float getDrawerElevation() {
        if (F) {
            return this.f446b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f466v;
    }

    public final int h(View view) {
        int i4 = ((d) view.getLayoutParams()).f4648a;
        WeakHashMap weakHashMap = w0.f3122a;
        return Gravity.getAbsoluteGravity(i4, g0.d(this));
    }

    public final void n(View view) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        d dVar = (d) view.getLayoutParams();
        if (this.f457m) {
            dVar.f4649b = 1.0f;
            dVar.f4651d = 1;
            r(view, true);
            q(view);
        } else {
            dVar.f4651d |= 2;
            if (a(view, 3)) {
                this.f451g.s(view, 0, view.getTop());
            } else {
                this.f452h.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void o(int i4, int i5) {
        View viewD;
        WeakHashMap weakHashMap = w0.f3122a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, g0.d(this));
        if (i5 == 3) {
            this.f458n = i4;
        } else if (i5 == 5) {
            this.f459o = i4;
        } else if (i5 == 8388611) {
            this.f460p = i4;
        } else if (i5 == 8388613) {
            this.f461q = i4;
        }
        if (i4 != 0) {
            (absoluteGravity == 3 ? this.f451g : this.f452h).a();
        }
        if (i4 != 1) {
            if (i4 == 2 && (viewD = d(absoluteGravity)) != null) {
                n(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f457m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f457m = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f468x || this.f466v == null) {
            return;
        }
        Object obj = this.f467w;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f466v.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f466v.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        e eVar = this.f451g;
        boolean zR = eVar.r(motionEvent) | this.f452h.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.f462r = false;
            } else if (actionMasked == 2) {
                int length = eVar.f4377d.length;
                for (int i4 = 0; i4 < length; i4++) {
                    if ((eVar.f4384k & (1 << i4)) != 0) {
                        float f4 = eVar.f4379f[i4] - eVar.f4377d[i4];
                        float f5 = eVar.f4380g[i4] - eVar.f4378e[i4];
                        float f6 = (f5 * f5) + (f4 * f4);
                        int i5 = eVar.f4375b;
                        if (f6 > i5 * i5) {
                            f fVar = this.f453i;
                            fVar.f4660i.removeCallbacks(fVar.f4659h);
                            f fVar2 = this.f454j;
                            fVar2.f4660i.removeCallbacks(fVar2.f4659h);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.f462r = false;
            }
            z3 = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.f464t = x3;
            this.f465u = y3;
            z3 = this.f449e > 0.0f && (viewH = eVar.h((int) x3, (int) y3)) != null && k(viewH);
            this.f462r = false;
        }
        if (zR || z3) {
            return true;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((d) getChildAt(i6).getLayoutParams()).f4650c) {
                return true;
            }
        }
        return this.f462r;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        if (i4 != 4 || f() == null) {
            return super.onKeyDown(i4, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i4, KeyEvent keyEvent) {
        if (i4 != 4) {
            return super.onKeyUp(i4, keyEvent);
        }
        View viewF = f();
        if (viewF != null && g(viewF) == 0) {
            c(false);
        }
        return viewF != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        WindowInsets rootWindowInsets;
        float f4;
        int i8;
        boolean z4 = true;
        this.f456l = true;
        int i9 = i6 - i4;
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (k(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) dVar).topMargin, childAt.getMeasuredWidth() + i11, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f5 = measuredWidth;
                        i8 = (-measuredWidth) + ((int) (dVar.f4649b * f5));
                        f4 = (measuredWidth + i8) / f5;
                    } else {
                        float f6 = measuredWidth;
                        int i12 = i9 - ((int) (dVar.f4649b * f6));
                        f4 = (i9 - i12) / f6;
                        i8 = i12;
                    }
                    boolean z5 = f4 != dVar.f4649b ? z4 : false;
                    int i13 = dVar.f4648a & 112;
                    if (i13 == 16) {
                        int i14 = i7 - i5;
                        int i15 = (i14 - measuredHeight) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight;
                            int i18 = i14 - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                            if (i17 > i18) {
                                i15 = i18 - measuredHeight;
                            }
                        }
                        childAt.layout(i8, i15, measuredWidth + i8, measuredHeight + i15);
                    } else if (i13 != 80) {
                        int i19 = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                        childAt.layout(i8, i19, measuredWidth + i8, measuredHeight + i19);
                    } else {
                        int i20 = i7 - i5;
                        childAt.layout(i8, (i20 - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i8, i20 - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    }
                    if (z5) {
                        p(childAt, f4);
                    }
                    int i21 = dVar.f4649b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i21) {
                        childAt.setVisibility(i21);
                    }
                }
            }
            i10++;
            z4 = true;
        }
        if (G && (rootWindowInsets = getRootWindowInsets()) != null) {
            c cVarI = h2.g(null, rootWindowInsets).f3068a.i();
            e eVar = this.f451g;
            eVar.f4388o = Math.max(eVar.f4389p, cVarI.f1213a);
            e eVar2 = this.f452h;
            eVar2.f4388o = Math.max(eVar2.f4389p, cVarI.f1215c);
        }
        this.f456l = false;
        this.f457m = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        boolean z3;
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.f467w != null) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (f0.b(this)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        WeakHashMap weakHashMap2 = w0.f3122a;
        int iD = g0.d(this);
        int childCount = getChildCount();
        boolean z4 = false;
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (z3) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(dVar.f4648a, iD);
                    if (f0.b(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f467w;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f467w;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) dVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) dVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (k(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) dVar).leftMargin) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) dVar).topMargin) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin, 1073741824));
                } else {
                    if (!m(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i6 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (F) {
                        float fI = l0.i(childAt);
                        float f4 = this.f446b;
                        if (fI != f4) {
                            l0.s(childAt, f4);
                        }
                    }
                    int iH = h(childAt) & 7;
                    boolean z6 = iH == 3;
                    if ((z6 && z4) || (!z6 && z5)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + i(iH) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z6) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i4, this.f447c + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin, ((ViewGroup.MarginLayoutParams) dVar).width), ViewGroup.getChildMeasureSpec(i5, ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin, ((ViewGroup.MarginLayoutParams) dVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof u0.e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        u0.e eVar = (u0.e) parcelable;
        super.onRestoreInstanceState(eVar.f4315c);
        int i4 = eVar.f4652e;
        if (i4 != 0 && (viewD = d(i4)) != null) {
            n(viewD);
        }
        int i5 = eVar.f4653f;
        if (i5 != 3) {
            o(i5, 3);
        }
        int i6 = eVar.f4654g;
        if (i6 != 3) {
            o(i6, 5);
        }
        int i7 = eVar.f4655h;
        if (i7 != 3) {
            o(i7, 8388611);
        }
        int i8 = eVar.f4656i;
        if (i8 != 3) {
            o(i8, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        if (F) {
            return;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        g0.d(this);
        g0.d(this);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        u0.e eVar = new u0.e(super.onSaveInstanceState());
        eVar.f4652e = 0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            d dVar = (d) getChildAt(i4).getLayoutParams();
            int i5 = dVar.f4651d;
            boolean z3 = i5 == 1;
            boolean z4 = i5 == 2;
            if (z3 || z4) {
                eVar.f4652e = dVar.f4648a;
                break;
            }
        }
        eVar.f4653f = this.f458n;
        eVar.f4654g = this.f459o;
        eVar.f4655h = this.f460p;
        eVar.f4656i = this.f461q;
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        View viewE;
        e eVar = this.f451g;
        eVar.k(motionEvent);
        this.f452h.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.f464t = x3;
            this.f465u = y3;
            this.f462r = false;
        } else if (action == 1) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            View viewH = eVar.h((int) x4, (int) y4);
            if (viewH != null && k(viewH)) {
                float f4 = x4 - this.f464t;
                float f5 = y4 - this.f465u;
                int i4 = eVar.f4375b;
                z3 = (f5 * f5) + (f4 * f4) >= ((float) (i4 * i4)) || (viewE = e()) == null || g(viewE) == 2;
            }
            c(z3);
        } else if (action == 3) {
            c(true);
            this.f462r = false;
        }
        return true;
    }

    public final void p(View view, float f4) {
        int size;
        d dVar = (d) view.getLayoutParams();
        if (f4 == dVar.f4649b) {
            return;
        }
        dVar.f4649b = f4;
        ArrayList arrayList = this.f463s;
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        x.q(this.f463s.get(size));
        throw null;
    }

    public final void q(View view) {
        l0.i iVar = l0.i.f3461l;
        w0.i(view, iVar.a());
        w0.g(view, 0);
        if (!l(view) || g(view) == 2) {
            return;
        }
        w0.j(view, iVar, this.B);
    }

    public final void r(View view, boolean z3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((z3 || m(childAt)) && !(z3 && childAt == view)) {
                WeakHashMap weakHashMap = w0.f3122a;
                f0.s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = w0.f3122a;
                f0.s(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (z3) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f456l) {
            return;
        }
        super.requestLayout();
    }

    public final void s(View view, int i4) {
        int i5;
        int size;
        int size2;
        View rootView;
        int size3;
        int i6 = this.f451g.f4374a;
        int i7 = this.f452h.f4374a;
        if (i6 == 1 || i7 == 1) {
            i5 = 1;
        } else {
            i5 = 2;
            if (i6 != 2 && i7 != 2) {
                i5 = 0;
            }
        }
        if (view != null && i4 == 0) {
            float f4 = ((d) view.getLayoutParams()).f4649b;
            if (f4 == 0.0f) {
                d dVar = (d) view.getLayoutParams();
                if ((dVar.f4651d & 1) == 1) {
                    dVar.f4651d = 0;
                    ArrayList arrayList = this.f463s;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        x.q(this.f463s.get(size3));
                        throw null;
                    }
                    r(view, false);
                    q(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f4 == 1.0f) {
                d dVar2 = (d) view.getLayoutParams();
                if ((dVar2.f4651d & 1) == 0) {
                    dVar2.f4651d = 1;
                    ArrayList arrayList2 = this.f463s;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        x.q(this.f463s.get(size2));
                        throw null;
                    }
                    r(view, true);
                    q(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i5 != this.f455k) {
            this.f455k = i5;
            ArrayList arrayList3 = this.f463s;
            if (arrayList3 == null || (size = arrayList3.size() - 1) < 0) {
                return;
            }
            x.q(this.f463s.get(size));
            throw null;
        }
    }

    public void setDrawerElevation(float f4) {
        this.f446b = f4;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (m(childAt)) {
                float f5 = this.f446b;
                WeakHashMap weakHashMap = w0.f3122a;
                l0.s(childAt, f5);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(u0.c cVar) {
        if (cVar != null) {
            if (this.f463s == null) {
                this.f463s = new ArrayList();
            }
            this.f463s.add(cVar);
        }
    }

    public void setDrawerLockMode(int i4) {
        o(i4, 3);
        o(i4, 5);
    }

    public void setScrimColor(int i4) {
        this.f448d = i4;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f466v = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i4) {
        this.f466v = new ColorDrawable(i4);
        invalidate();
    }

    public void setStatusBarBackground(int i4) {
        Drawable drawableB;
        if (i4 != 0) {
            Context context = getContext();
            Object obj = b0.e.f632a;
            drawableB = b0.c.b(context, i4);
        } else {
            drawableB = null;
        }
        this.f466v = drawableB;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        d dVar = new d(context, attributeSet);
        dVar.f4648a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        dVar.f4648a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return dVar;
    }
}
