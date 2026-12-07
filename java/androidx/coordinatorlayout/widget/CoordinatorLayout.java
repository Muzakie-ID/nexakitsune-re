package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import f.r0;
import j0.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.h2;
import k0.i0;
import k0.j0;
import k0.l;
import k0.l0;
import k0.q;
import k0.r;
import k0.s;
import k0.w0;
import p.k;
import top.niunaijun.blackbox.R;
import x.a;
import y.b;
import y.d;
import y.e;
import y.f;
import y.g;
import y.h;
import y.i;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements q, r {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f378t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class[] f379u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f380v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final h f381w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c f382x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.h f384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public h2 f396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public r0 f400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s f401s;

    static {
        Package r3 = CoordinatorLayout.class.getPackage();
        f378t = r3 != null ? r3.getName() : null;
        f381w = new h(0);
        f379u = new Class[]{Context.class, AttributeSet.class};
        f380v = new ThreadLocal();
        f382x = new c();
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f383a = new ArrayList();
        this.f384b = new i.h(2);
        this.f385c = new ArrayList();
        this.f386d = new ArrayList();
        this.f387e = new int[2];
        this.f388f = new int[2];
        this.f401s = new s();
        int[] iArr = a.f4960a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f391i = intArray;
            float f4 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i4 = 0; i4 < length; i4++) {
                int[] iArr2 = this.f391i;
                iArr2[i4] = (int) (iArr2[i4] * f4);
            }
        }
        this.f398p = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        w();
        super.setOnHierarchyChangeListener(new d(this));
        WeakHashMap weakHashMap = w0.f3122a;
        if (f0.c(this) == 0) {
            f0.s(this, 1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) f382x.a();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i4, Rect rect, Rect rect2, e eVar, int i5, int i6) {
        int iWidth;
        int iHeight;
        int i7 = eVar.f5003c;
        if (i7 == 0) {
            i7 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i4);
        int i8 = eVar.f5004d;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, i4);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int i11 = absoluteGravity2 & 7;
        int i12 = absoluteGravity2 & 112;
        if (i11 != 1) {
            iWidth = i11 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i12 != 16) {
            iHeight = i12 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i9 == 1) {
            iWidth -= i5 / 2;
        } else if (i9 != 5) {
            iWidth -= i5;
        }
        if (i10 == 16) {
            iHeight -= i6 / 2;
        } else if (i10 != 80) {
            iHeight -= i6;
        }
        rect2.set(iWidth, iHeight, i5 + iWidth, i6 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e n(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f5002b) {
            if (view instanceof y.a) {
                b behavior = ((y.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                b bVar = eVar.f5001a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.j();
                    }
                    eVar.f5001a = behavior;
                    eVar.f5002b = true;
                    if (behavior != null) {
                        behavior.g(eVar);
                    }
                }
                eVar.f5002b = true;
            } else {
                y.c cVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    cVar = (y.c) superclass.getAnnotation(y.c.class);
                    if (cVar != null) {
                        break;
                    }
                }
                if (cVar != null) {
                    try {
                        b bVar2 = (b) cVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        b bVar3 = eVar.f5001a;
                        if (bVar3 != bVar2) {
                            if (bVar3 != null) {
                                bVar3.j();
                            }
                            eVar.f5001a = bVar2;
                            eVar.f5002b = true;
                            if (bVar2 != null) {
                                bVar2.g(eVar);
                            }
                        }
                    } catch (Exception e4) {
                        Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e4);
                    }
                }
                eVar.f5002b = true;
            }
        }
        return eVar;
    }

    public static void u(View view, int i4) {
        e eVar = (e) view.getLayoutParams();
        int i5 = eVar.f5009i;
        if (i5 != i4) {
            WeakHashMap weakHashMap = w0.f3122a;
            view.offsetLeftAndRight(i4 - i5);
            eVar.f5009i = i4;
        }
    }

    public static void v(View view, int i4) {
        e eVar = (e) view.getLayoutParams();
        int i5 = eVar.f5010j;
        if (i5 != i4) {
            WeakHashMap weakHashMap = w0.f3122a;
            view.offsetTopAndBottom(i4 - i5);
            eVar.f5010j = i4;
        }
    }

    @Override // k0.q
    public final void a(View view, View view2, int i4, int i5) {
        s sVar = this.f401s;
        if (i5 == 1) {
            sVar.f3103b = i4;
        } else {
            sVar.f3102a = i4;
        }
        this.f393k = view2;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((e) getChildAt(i6).getLayoutParams()).getClass();
        }
    }

    @Override // k0.q
    public final void b(View view, int i4) {
        s sVar = this.f401s;
        if (i4 == 1) {
            sVar.f3103b = 0;
        } else {
            sVar.f3102a = 0;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i4)) {
                b bVar = eVar.f5001a;
                if (bVar != null) {
                    bVar.u(childAt, view, i4);
                }
                if (i4 == 0) {
                    eVar.f5014n = false;
                } else if (i4 == 1) {
                    eVar.f5015o = false;
                }
                eVar.f5016p = false;
            }
        }
        this.f393k = null;
    }

    @Override // k0.q
    public final void c(View view, int i4, int i5, int[] iArr, int i6) {
        b bVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i6) && (bVar = eVar.f5001a) != null) {
                    int[] iArr2 = this.f387e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.o(childAt, view, i5, iArr2, i6);
                    iMax = i4 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z3) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // k0.r
    public final void d(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        boolean z3 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i8) && (bVar = eVar.f5001a) != null) {
                    int[] iArr2 = this.f387e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.p(this, childAt, i5, i6, i7, iArr2);
                    iMax = i6 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i7 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z3) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        b bVar = ((e) view.getLayoutParams()).f5001a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f398p;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // k0.q
    public final void e(View view, int i4, int i5, int i6, int i7, int i8) {
        d(view, i4, i5, i6, i7, 0, this.f388f);
    }

    @Override // k0.q
    public final boolean f(View view, View view2, int i4, int i5) {
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f5001a;
                if (bVar != null) {
                    boolean zT = bVar.t(childAt, i4, i5);
                    z3 |= zT;
                    if (i5 == 0) {
                        eVar.f5014n = zT;
                    } else if (i5 == 1) {
                        eVar.f5015o = zT;
                    }
                } else if (i5 == 0) {
                    eVar.f5014n = false;
                } else if (i5 == 1) {
                    eVar.f5015o = false;
                }
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        s();
        return Collections.unmodifiableList(this.f383a);
    }

    public final h2 getLastWindowInsets() {
        return this.f396n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        s sVar = this.f401s;
        return sVar.f3103b | sVar.f3102a;
    }

    public Drawable getStatusBarBackground() {
        return this.f398p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(e eVar, Rect rect, int i4, int i5) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i4) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i5) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i4 + iMax, i5 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z3) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z3) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        i.h hVar = this.f384b;
        int i4 = ((k) hVar.f2202d).f4006e;
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < i4; i5++) {
            ArrayList arrayList2 = (ArrayList) ((k) hVar.f2202d).j(i5);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((k) hVar.f2202d).h(i5));
            }
        }
        ArrayList arrayList3 = this.f386d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = i.f5022a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = i.f5022a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        i.a(this, view, matrix);
        ThreadLocal threadLocal3 = i.f5023b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i4) {
        int[] iArr = this.f391i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i4);
            return 0;
        }
        if (i4 >= 0 && i4 < iArr.length) {
            return iArr[i4];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i4 + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i4, int i5) {
        c cVar = f382x;
        Rect rectG = g();
        k(view, rectG);
        try {
            return rectG.contains(i4, i5);
        } finally {
            rectG.setEmpty();
            cVar.b(rectG);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i4 = 0;
        t(false);
        if (this.f395m) {
            if (this.f394l == null) {
                this.f394l = new f(i4, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f394l);
        }
        if (this.f396n == null) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (f0.b(this)) {
                j0.c(this);
            }
        }
        this.f390h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t(false);
        if (this.f395m && this.f394l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f394l);
        }
        View view = this.f393k;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f390h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f397o || this.f398p == null) {
            return;
        }
        h2 h2Var = this.f396n;
        int iD = h2Var != null ? h2Var.d() : 0;
        if (iD > 0) {
            this.f398p.setBounds(0, 0, getWidth(), iD);
            this.f398p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            t(true);
        }
        boolean zR = r(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            t(true);
        }
        return zR;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        b bVar;
        WeakHashMap weakHashMap = w0.f3122a;
        int iD = g0.d(this);
        ArrayList arrayList = this.f383a;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = (View) arrayList.get(i8);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f5001a) == null || !bVar.l(this, view, iD))) {
                q(view, iD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i8;
        ArrayList arrayList;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z4;
        s();
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        loop0: while (true) {
            if (i17 >= childCount) {
                z3 = false;
                break;
            }
            View childAt = getChildAt(i17);
            i.h hVar = this.f384b;
            int i18 = ((k) hVar.f2202d).f4006e;
            for (int i19 = 0; i19 < i18; i19++) {
                ArrayList arrayList2 = (ArrayList) ((k) hVar.f2202d).j(i19);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z3 = true;
                    break loop0;
                }
            }
            i17++;
        }
        if (z3 != this.f395m) {
            if (z3) {
                if (this.f390h) {
                    if (this.f394l == null) {
                        this.f394l = new f(i16, this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f394l);
                }
                this.f395m = true;
            } else {
                if (this.f390h && this.f394l != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f394l);
                }
                this.f395m = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = w0.f3122a;
        int iD = g0.d(this);
        boolean z5 = iD == 1;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z6 = this.f396n != null && f0.b(this);
        ArrayList arrayList3 = this.f383a;
        int size3 = arrayList3.size();
        int i22 = suggestedMinimumWidth;
        int i23 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (i24 < size3) {
            View view = (View) arrayList3.get(i24);
            int i25 = iCombineMeasuredStates;
            if (view.getVisibility() == 8) {
                i8 = size3;
                arrayList = arrayList3;
                i13 = paddingLeft;
                i9 = paddingRight;
                i10 = iD;
                iCombineMeasuredStates = i25;
                z4 = false;
                i15 = i24;
            } else {
                e eVar = (e) view.getLayoutParams();
                int i26 = eVar.f5005e;
                if (i26 < 0 || mode == 0) {
                    i6 = i24;
                    i7 = i23;
                } else {
                    int iM = m(i26);
                    i6 = i24;
                    int i27 = eVar.f5003c;
                    if (i27 == 0) {
                        i27 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i27, iD) & 7;
                    i7 = i23;
                    if ((absoluteGravity == 3 && !z5) || (absoluteGravity == 5 && z5)) {
                        iMax = Math.max(0, (size - paddingRight) - iM);
                    } else if ((absoluteGravity == 5 && !z5) || (absoluteGravity == 3 && z5)) {
                        iMax = Math.max(0, iM - paddingLeft);
                    }
                    if (z6 || f0.b(view)) {
                        iMakeMeasureSpec = i4;
                        iMakeMeasureSpec2 = i5;
                    } else {
                        int iC = this.f396n.c() + this.f396n.b();
                        int iA = this.f396n.a() + this.f396n.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                    }
                    bVar = eVar.f5001a;
                    if (bVar != null) {
                        i15 = i6;
                        i9 = paddingRight;
                        i11 = i7;
                        z4 = false;
                        i13 = paddingLeft;
                        i14 = i25;
                        i10 = iD;
                        i12 = i22;
                        i8 = size3;
                        arrayList = arrayList3;
                        if (!bVar.m(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                        }
                        int iMax2 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax3 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        i22 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                        i23 = iMax3;
                    } else {
                        i8 = size3;
                        arrayList = arrayList3;
                        i9 = paddingRight;
                        i10 = iD;
                        i11 = i7;
                        i12 = i22;
                        i13 = paddingLeft;
                        i14 = i25;
                        i15 = i6;
                        z4 = false;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax4 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax5 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    i22 = iMax4;
                    iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                    i23 = iMax5;
                }
                iMax = 0;
                if (z6) {
                    iMakeMeasureSpec = i4;
                    iMakeMeasureSpec2 = i5;
                } else {
                    iMakeMeasureSpec = i4;
                    iMakeMeasureSpec2 = i5;
                }
                bVar = eVar.f5001a;
                if (bVar != null) {
                    i15 = i6;
                    i9 = paddingRight;
                    i11 = i7;
                    z4 = false;
                    i13 = paddingLeft;
                    i14 = i25;
                    i10 = iD;
                    i12 = i22;
                    i8 = size3;
                    arrayList = arrayList3;
                    if (!bVar.m(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                    }
                    int iMax6 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax7 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    i22 = iMax6;
                    iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                    i23 = iMax7;
                } else {
                    i8 = size3;
                    arrayList = arrayList3;
                    i9 = paddingRight;
                    i10 = iD;
                    i11 = i7;
                    i12 = i22;
                    i13 = paddingLeft;
                    i14 = i25;
                    i15 = i6;
                    z4 = false;
                }
                measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                int iMax8 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax9 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                i22 = iMax8;
                iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                i23 = iMax9;
            }
            i24 = i15 + 1;
            paddingLeft = i13;
            paddingRight = i9;
            iD = i10;
            size3 = i8;
            arrayList3 = arrayList;
        }
        int i28 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i22, i4, (-16777216) & i28), View.resolveSizeAndState(i23, i5, i28 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f5001a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f4, float f5) {
        b bVar;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f5001a) != null) {
                    zN |= bVar.n(view);
                }
            }
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        c(view, i4, i5, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        e(view, i4, i5, i6, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        a(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f4315c);
        SparseArray sparseArray = gVar.f5020e;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            b bVar = n(childAt).f5001a;
            if (id != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                bVar.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        g gVar = new g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            b bVar = ((e) childAt.getLayoutParams()).f5001a;
            if (id != -1 && bVar != null && (parcelableS = bVar.s(childAt)) != null) {
                sparseArray.append(id, parcelableS);
            }
        }
        gVar.f5020e = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return f(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zR;
        boolean zV;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f392j == null) {
            zR = r(motionEvent, 1);
            if (!zR) {
                zV = false;
            }
            motionEventObtain = null;
            if (this.f392j == null) {
                zV |= super.onTouchEvent(motionEvent);
            } else if (zR) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                t(false);
            }
            return zV;
        }
        zR = false;
        b bVar = ((e) this.f392j.getLayoutParams()).f5001a;
        if (bVar != null) {
            zV = bVar.v(this.f392j, motionEvent);
        } else {
            zV = false;
        }
        motionEventObtain = null;
        if (this.f392j == null) {
            zV |= super.onTouchEvent(motionEvent);
        } else if (zR) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            t(false);
        } else {
            t(false);
        }
        return zV;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    public final void p(int i4) {
        int i5;
        Rect rect;
        int i6;
        ArrayList arrayList;
        boolean zH;
        boolean z3;
        boolean z4;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        View view;
        c cVar;
        b bVar;
        WeakHashMap weakHashMap = w0.f3122a;
        int iD = g0.d(this);
        ArrayList arrayList2 = this.f383a;
        int size = arrayList2.size();
        Rect rectG = g();
        Rect rectG2 = g();
        Rect rectG3 = g();
        int i13 = 0;
        while (true) {
            c cVar2 = f382x;
            if (i13 >= size) {
                Rect rect2 = rectG3;
                rectG.setEmpty();
                cVar2.b(rectG);
                rectG2.setEmpty();
                cVar2.b(rectG2);
                rect2.setEmpty();
                cVar2.b(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i13);
            e eVar = (e) view2.getLayoutParams();
            if (i4 != 0 || view2.getVisibility() != 8) {
                int i14 = 0;
                while (i14 < i13) {
                    if (eVar.f5012l == ((View) arrayList2.get(i14))) {
                        e eVar2 = (e) view2.getLayoutParams();
                        if (eVar2.f5011k != null) {
                            Rect rectG4 = g();
                            Rect rectG5 = g();
                            Rect rectG6 = g();
                            k(eVar2.f5011k, rectG4);
                            i(view2, rectG5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            int measuredHeight = view2.getMeasuredHeight();
                            view = view2;
                            cVar = cVar2;
                            l(iD, rectG4, rectG6, eVar2, measuredWidth, measuredHeight);
                            boolean z5 = (rectG6.left == rectG5.left && rectG6.top == rectG5.top) ? false : true;
                            h(r16, rectG6, measuredWidth, measuredHeight);
                            int i15 = rectG6.left - rectG5.left;
                            int i16 = rectG6.top - rectG5.top;
                            if (i15 != 0) {
                                WeakHashMap weakHashMap2 = w0.f3122a;
                                view.offsetLeftAndRight(i15);
                            }
                            if (i16 != 0) {
                                WeakHashMap weakHashMap3 = w0.f3122a;
                                view.offsetTopAndBottom(i16);
                            }
                            if (z5 && (bVar = r16.f5001a) != null) {
                                bVar.h(this, view, eVar2.f5011k);
                            }
                            rectG4.setEmpty();
                            cVar.b(rectG4);
                            rectG5.setEmpty();
                            cVar.b(rectG5);
                            rectG6.setEmpty();
                            cVar.b(rectG6);
                        } else {
                            view = view2;
                            cVar = cVar2;
                        }
                    } else {
                        view = view2;
                        cVar = cVar2;
                    }
                    i14++;
                    cVar2 = cVar;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i13 = i13;
                    eVar = eVar;
                    rectG3 = rectG3;
                }
                e eVar3 = eVar;
                ArrayList arrayList3 = arrayList2;
                int i17 = size;
                Rect rect3 = rectG3;
                i5 = i13;
                View view3 = view2;
                r.e eVar4 = cVar2;
                i(view3, rectG2, true);
                if (eVar3.f5007g != 0 && !rectG2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar3.f5007g, iD);
                    int i18 = absoluteGravity & 112;
                    if (i18 == 48) {
                        rectG.top = Math.max(rectG.top, rectG2.bottom);
                    } else if (i18 == 80) {
                        rectG.bottom = Math.max(rectG.bottom, getHeight() - rectG2.top);
                    }
                    int i19 = absoluteGravity & 7;
                    if (i19 == 3) {
                        rectG.left = Math.max(rectG.left, rectG2.right);
                    } else if (i19 == 5) {
                        rectG.right = Math.max(rectG.right, getWidth() - rectG2.left);
                    }
                }
                if (eVar3.f5008h != 0 && view3.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = w0.f3122a;
                    if (i0.c(view3) && view3.getWidth() > 0 && view3.getHeight() > 0) {
                        e eVar5 = (e) view3.getLayoutParams();
                        b bVar2 = eVar5.f5001a;
                        Rect rectG7 = g();
                        Rect rectG8 = g();
                        rectG8.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                        if (bVar2 == null || !bVar2.e(view3, rectG7)) {
                            rectG7.set(rectG8);
                        } else if (!rectG8.contains(rectG7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectG7.toShortString() + " | Bounds:" + rectG8.toShortString());
                        }
                        rectG8.setEmpty();
                        eVar4.b(rectG8);
                        if (rectG7.isEmpty()) {
                            rectG7.setEmpty();
                            eVar4.b(rectG7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar5.f5008h, iD);
                            if ((absoluteGravity2 & 48) != 48 || (i11 = (rectG7.top - ((ViewGroup.MarginLayoutParams) eVar5).topMargin) - eVar5.f5010j) >= (i12 = rectG.top)) {
                                z3 = false;
                            } else {
                                v(view3, i12 - i11);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectG7.bottom) - ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin) + eVar5.f5010j) < (i10 = rectG.bottom)) {
                                v(view3, height - i10);
                            } else if (!z3) {
                                v(view3, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i8 = (rectG7.left - ((ViewGroup.MarginLayoutParams) eVar5).leftMargin) - eVar5.f5009i) >= (i9 = rectG.left)) {
                                z4 = false;
                            } else {
                                u(view3, i9 - i8);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectG7.right) - ((ViewGroup.MarginLayoutParams) eVar5).rightMargin) + eVar5.f5009i) < (i7 = rectG.right)) {
                                u(view3, width - i7);
                            } else if (!z4) {
                                u(view3, 0);
                            }
                            rectG7.setEmpty();
                            eVar4.b(rectG7);
                        }
                    }
                }
                if (i4 != 2) {
                    rect = rect3;
                    rect.set(((e) view3.getLayoutParams()).f5017q);
                    if (rect.equals(rectG2)) {
                        arrayList = arrayList3;
                        i6 = i17;
                    } else {
                        ((e) view3.getLayoutParams()).f5017q.set(rectG2);
                    }
                } else {
                    rect = rect3;
                }
                int i20 = i5 + 1;
                i6 = i17;
                while (true) {
                    arrayList = arrayList3;
                    if (i20 >= i6) {
                        break;
                    }
                    View view4 = (View) arrayList.get(i20);
                    e eVar6 = (e) view4.getLayoutParams();
                    b bVar3 = eVar6.f5001a;
                    if (bVar3 != null && bVar3.f(view4, view3)) {
                        if (i4 == 0 && eVar6.f5016p) {
                            eVar6.f5016p = false;
                        } else {
                            if (i4 != 2) {
                                zH = bVar3.h(this, view4, view3);
                            } else {
                                bVar3.i();
                                zH = true;
                            }
                            if (i4 == 1) {
                                eVar6.f5016p = zH;
                            }
                        }
                    }
                    i20++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i6 = size;
                rect = rectG3;
                i5 = i13;
            }
            i13 = i5 + 1;
            rectG3 = rect;
            size = i6;
            arrayList2 = arrayList;
        }
    }

    public final void q(View view, int i4) {
        int i5;
        e eVar = (e) view.getLayoutParams();
        View view2 = eVar.f5011k;
        if (view2 == null && eVar.f5006f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        c cVar = f382x;
        if (view2 != null) {
            Rect rectG = g();
            Rect rectG2 = g();
            try {
                k(view2, rectG);
                e eVar2 = (e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i4, rectG, rectG2, eVar2, measuredWidth, measuredHeight);
                h(eVar2, rectG2, measuredWidth, measuredHeight);
                view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                return;
            } finally {
                rectG.setEmpty();
                cVar.b(rectG);
                rectG2.setEmpty();
                cVar.b(rectG2);
            }
        }
        int i6 = eVar.f5005e;
        if (i6 < 0) {
            e eVar3 = (e) view.getLayoutParams();
            Rect rectG3 = g();
            rectG3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin);
            if (this.f396n != null) {
                WeakHashMap weakHashMap = w0.f3122a;
                if (f0.b(this) && !f0.b(view)) {
                    rectG3.left = this.f396n.b() + rectG3.left;
                    rectG3.top = this.f396n.d() + rectG3.top;
                    rectG3.right -= this.f396n.c();
                    rectG3.bottom -= this.f396n.a();
                }
            }
            Rect rectG4 = g();
            int i7 = eVar3.f5003c;
            if ((i7 & 7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            l.b(i7, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG3, rectG4, i4);
            view.layout(rectG4.left, rectG4.top, rectG4.right, rectG4.bottom);
            rectG3.setEmpty();
            cVar.b(rectG3);
            rectG4.setEmpty();
            cVar.b(rectG4);
            return;
        }
        e eVar4 = (e) view.getLayoutParams();
        int i8 = eVar4.f5003c;
        if (i8 == 0) {
            i8 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, i4);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i4 == 1) {
            i6 = width - i6;
        }
        int iM = m(i6) - measuredWidth2;
        if (i9 == 1) {
            iM += measuredWidth2 / 2;
        } else if (i9 == 5) {
            iM += measuredWidth2;
        }
        if (i10 != 16) {
            i5 = i10 != 80 ? 0 : measuredHeight2;
        } else {
            i5 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final boolean r(MotionEvent motionEvent, int i4) {
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f385c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i5) : i5));
        }
        h hVar = f381w;
        if (hVar != null) {
            Collections.sort(arrayList, hVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zK = false;
        boolean z4 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            e eVar = (e) view.getLayoutParams();
            b bVar = eVar.f5001a;
            if (!(zK || z4) || actionMasked == 0) {
                if (!zK && bVar != null) {
                    if (i4 == 0) {
                        zK = bVar.k(this, view, motionEvent);
                    } else if (i4 == 1) {
                        zK = bVar.v(view, motionEvent);
                    }
                    if (zK) {
                        this.f392j = view;
                    }
                }
                if (eVar.f5001a == null) {
                    eVar.f5013m = false;
                }
                boolean z5 = eVar.f5013m;
                if (z5) {
                    z3 = true;
                } else {
                    eVar.f5013m = z5;
                    z3 = z5;
                }
                z4 = z3 && !z5;
                if (z3 && !z4) {
                    break;
                }
            } else if (bVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i4 == 0) {
                    bVar.k(this, view, motionEventObtain);
                } else if (i4 == 1) {
                    bVar.v(view, motionEventObtain);
                }
            }
        }
        arrayList.clear();
        return zK;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        b bVar = ((e) view.getLayoutParams()).f5001a;
        if (bVar != null) {
            bVar.q(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (!z3 || this.f389g) {
            return;
        }
        t(false);
        this.f389g = true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0099
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void s() {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.s():void");
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z3) {
        super.setFitsSystemWindows(z3);
        w();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f399q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f398p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f398p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f398p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f398p;
                WeakHashMap weakHashMap = w0.f3122a;
                e0.c.b(drawable3, g0.d(this));
                this.f398p.setVisible(getVisibility() == 0, false);
                this.f398p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i4) {
        setStatusBarBackground(new ColorDrawable(i4));
    }

    public void setStatusBarBackgroundResource(int i4) {
        Drawable drawableB;
        if (i4 != 0) {
            Context context = getContext();
            Object obj = b0.e.f632a;
            drawableB = b0.c.b(context, i4);
        } else {
            drawableB = null;
        }
        setStatusBarBackground(drawableB);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z3 = i4 == 0;
        Drawable drawable = this.f398p;
        if (drawable == null || drawable.isVisible() == z3) {
            return;
        }
        this.f398p.setVisible(z3, false);
    }

    public final void t(boolean z3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            b bVar = ((e) childAt.getLayoutParams()).f5001a;
            if (bVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z3) {
                    bVar.k(this, childAt, motionEventObtain);
                } else {
                    bVar.v(childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            ((e) getChildAt(i5).getLayoutParams()).f5013m = false;
        }
        this.f392j = null;
        this.f389g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f398p;
    }

    public final void w() {
        WeakHashMap weakHashMap = w0.f3122a;
        if (!f0.b(this)) {
            l0.u(this, null);
            return;
        }
        if (this.f400r == null) {
            this.f400r = new r0(7, this);
        }
        l0.u(this, this.f400r);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }
}
