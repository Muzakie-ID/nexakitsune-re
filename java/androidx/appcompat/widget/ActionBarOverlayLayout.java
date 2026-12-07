package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import f.t;
import f.x0;
import i.n;
import j.o;
import java.util.WeakHashMap;
import k.b4;
import k.e;
import k.f;
import k.g;
import k.m;
import k.s1;
import k.t1;
import k.x3;
import k0.f0;
import k0.f2;
import k0.h2;
import k0.j0;
import k0.l0;
import k0.q;
import k0.r;
import k0.s;
import k0.w0;
import k0.w1;
import k0.x1;
import k0.y1;
import k0.z1;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements s1, q, r {
    public static final int[] B = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final s A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t1 f250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h2 f262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h2 f263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h2 f264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public h2 f265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final k.d f269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f270y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e f271z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f247b = 0;
        this.f259n = new Rect();
        this.f260o = new Rect();
        this.f261p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        h2 h2Var = h2.f3067b;
        this.f262q = h2Var;
        this.f263r = h2Var;
        this.f264s = h2Var;
        this.f265t = h2Var;
        this.f269x = new k.d(0, this);
        this.f270y = new e(this, 0);
        this.f271z = new e(this, 1);
        i(context);
        this.A = new s();
    }

    public static boolean g(FrameLayout frameLayout, Rect rect, boolean z3) {
        boolean z4;
        g gVar = (g) frameLayout.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin;
        int i5 = rect.left;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) gVar).leftMargin = i5;
            z4 = true;
        } else {
            z4 = false;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        int i7 = rect.top;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) gVar).topMargin = i7;
            z4 = true;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
        int i9 = rect.right;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) gVar).rightMargin = i9;
            z4 = true;
        }
        if (z3) {
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            int i11 = rect.bottom;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) gVar).bottomMargin = i11;
                return true;
            }
        }
        return z4;
    }

    @Override // k0.q
    public final void a(View view, View view2, int i4, int i5) {
        if (i5 == 0) {
            onNestedScrollAccepted(view, view2, i4);
        }
    }

    @Override // k0.q
    public final void b(View view, int i4) {
        if (i4 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // k0.q
    public final void c(View view, int i4, int i5, int[] iArr, int i6) {
        if (i6 == 0) {
            onNestedPreScroll(view, i4, i5, iArr);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g;
    }

    @Override // k0.r
    public final void d(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        e(view, i4, i5, i6, i7, i8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f251f == null || this.f252g) {
            return;
        }
        if (this.f249d.getVisibility() == 0) {
            translationY = (int) (this.f249d.getTranslationY() + this.f249d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f251f.setBounds(0, translationY, getWidth(), this.f251f.getIntrinsicHeight() + translationY);
        this.f251f.draw(canvas);
    }

    @Override // k0.q
    public final void e(View view, int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            onNestedScroll(view, i4, i5, i6, i7);
        }
    }

    @Override // k0.q
    public final boolean f(View view, View view2, int i4, int i5) {
        return i5 == 0 && onStartNestedScroll(view, view2, i4);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f249d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        s sVar = this.A;
        return sVar.f3103b | sVar.f3102a;
    }

    public CharSequence getTitle() {
        k();
        return ((b4) this.f250e).f2640a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f270y);
        removeCallbacks(this.f271z);
        ViewPropertyAnimator viewPropertyAnimator = this.f268w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(B);
        this.f246a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f251f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f252g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f267v = new OverScroller(context);
    }

    public final void j(int i4) {
        k();
        if (i4 == 2) {
            ((b4) this.f250e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i4 == 5) {
            ((b4) this.f250e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i4 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        t1 wrapper;
        if (this.f248c == null) {
            this.f248c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f249d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof t1) {
                wrapper = (t1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f250e = wrapper;
        }
    }

    public final void l(o oVar, t tVar) {
        k();
        b4 b4Var = (b4) this.f250e;
        m mVar = b4Var.f2652m;
        Toolbar toolbar = b4Var.f2640a;
        if (mVar == null) {
            b4Var.f2652m = new m(toolbar.getContext());
        }
        m mVar2 = b4Var.f2652m;
        mVar2.f2788e = tVar;
        if (oVar == null && toolbar.f319a == null) {
            return;
        }
        toolbar.f();
        o oVar2 = toolbar.f319a.f272p;
        if (oVar2 == oVar) {
            return;
        }
        if (oVar2 != null) {
            oVar2.r(toolbar.K);
            oVar2.r(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = new x3(toolbar);
        }
        mVar2.f2800q = true;
        if (oVar != null) {
            oVar.b(mVar2, toolbar.f328j);
            oVar.b(toolbar.L, toolbar.f328j);
        } else {
            mVar2.g(toolbar.f328j, null);
            toolbar.L.g(toolbar.f328j, null);
            mVar2.e();
            toolbar.L.e();
        }
        toolbar.f319a.setPopupTheme(toolbar.f329k);
        toolbar.f319a.setPresenter(mVar2);
        toolbar.K = mVar2;
        toolbar.v();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        h2 h2VarG = h2.g(this, windowInsets);
        boolean zG = g(this.f249d, new Rect(h2VarG.b(), h2VarG.d(), h2VarG.c(), h2VarG.a()), false);
        WeakHashMap weakHashMap = w0.f3122a;
        Rect rect = this.f259n;
        l0.b(this, h2VarG, rect);
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        f2 f2Var = h2VarG.f3068a;
        h2 h2VarL = f2Var.l(i4, i5, i6, i7);
        this.f262q = h2VarL;
        if (!this.f263r.equals(h2VarL)) {
            this.f263r = this.f262q;
            zG = true;
        }
        Rect rect2 = this.f260o;
        if (rect2.equals(rect)) {
            if (zG) {
            }
            return f2Var.a().f3068a.c().f3068a.b().f();
        }
        rect2.set(rect);
        requestLayout();
        return f2Var.a().f3068a.c().f3068a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = w0.f3122a;
        j0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin + paddingLeft;
                int i10 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + paddingTop;
                childAt.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int measuredHeight;
        z1 x1Var;
        k();
        measureChildWithMargins(this.f249d, i4, 0, i5, 0);
        g gVar = (g) this.f249d.getLayoutParams();
        int iMax = Math.max(0, this.f249d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar).leftMargin + ((ViewGroup.MarginLayoutParams) gVar).rightMargin);
        int iMax2 = Math.max(0, this.f249d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f249d.getMeasuredState());
        WeakHashMap weakHashMap = w0.f3122a;
        boolean z3 = (f0.g(this) & 256) != 0;
        if (z3) {
            measuredHeight = this.f246a;
            if (this.f254i && this.f249d.getTabContainer() != null) {
                measuredHeight += this.f246a;
            }
        } else {
            measuredHeight = this.f249d.getVisibility() != 8 ? this.f249d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f259n;
        Rect rect2 = this.f261p;
        rect2.set(rect);
        h2 h2Var = this.f262q;
        this.f264s = h2Var;
        if (this.f253h || z3) {
            d0.c cVarB = d0.c.b(h2Var.b(), this.f264s.d() + measuredHeight, this.f264s.c(), this.f264s.a());
            h2 h2Var2 = this.f264s;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                x1Var = new y1(h2Var2);
            } else {
                x1Var = i6 >= 29 ? new x1(h2Var2) : new w1(h2Var2);
            }
            x1Var.g(cVarB);
            this.f264s = x1Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f264s = h2Var.f3068a.l(0, measuredHeight, 0, 0);
        }
        g(this.f248c, rect2, true);
        if (!this.f265t.equals(this.f264s)) {
            h2 h2Var3 = this.f264s;
            this.f265t = h2Var3;
            ContentFrameLayout contentFrameLayout = this.f248c;
            WindowInsets windowInsetsF = h2Var3.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsA = j0.a(contentFrameLayout, windowInsetsF);
                if (!windowInsetsA.equals(windowInsetsF)) {
                    h2.g(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.f248c, i4, 0, i5, 0);
        g gVar2 = (g) this.f248c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f248c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar2).leftMargin + ((ViewGroup.MarginLayoutParams) gVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f248c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).topMargin + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f248c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i4, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        if (!this.f255j || !z3) {
            return false;
        }
        this.f267v.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f267v.getFinalY() > this.f249d.getHeight()) {
            h();
            this.f271z.run();
        } else {
            h();
            this.f270y.run();
        }
        this.f256k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f4, float f5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        int i8 = this.f257l + i5;
        this.f257l = i8;
        setActionBarHideOffset(i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        x0 x0Var;
        n nVar;
        this.A.f3102a = i4;
        this.f257l = getActionBarHideOffset();
        h();
        f fVar = this.f266u;
        if (fVar == null || (nVar = (x0Var = (x0) fVar).f1548x) == null) {
            return;
        }
        nVar.a();
        x0Var.f1548x = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        if ((i4 & 2) == 0 || this.f249d.getVisibility() != 0) {
            return false;
        }
        return this.f255j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f255j || this.f256k) {
            return;
        }
        if (this.f257l <= this.f249d.getHeight()) {
            h();
            postDelayed(this.f270y, 600L);
        } else {
            h();
            postDelayed(this.f271z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i4) {
        super.onWindowSystemUiVisibilityChanged(i4);
        k();
        int i5 = this.f258m ^ i4;
        this.f258m = i4;
        boolean z3 = (i4 & 4) == 0;
        boolean z4 = (i4 & 256) != 0;
        f fVar = this.f266u;
        if (fVar != null) {
            ((x0) fVar).f1544t = !z4;
            if (z3 || !z4) {
                x0 x0Var = (x0) fVar;
                if (x0Var.f1545u) {
                    x0Var.f1545u = false;
                    x0Var.V0(true);
                }
            } else {
                x0 x0Var2 = (x0) fVar;
                if (!x0Var2.f1545u) {
                    x0Var2.f1545u = true;
                    x0Var2.V0(true);
                }
            }
        }
        if ((i5 & 256) == 0 || this.f266u == null) {
            return;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        j0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
        this.f247b = i4;
        f fVar = this.f266u;
        if (fVar != null) {
            ((x0) fVar).f1543s = i4;
        }
    }

    public void setActionBarHideOffset(int i4) {
        h();
        this.f249d.setTranslationY(-Math.max(0, Math.min(i4, this.f249d.getHeight())));
    }

    public void setActionBarVisibilityCallback(f fVar) {
        this.f266u = fVar;
        if (getWindowToken() != null) {
            ((x0) this.f266u).f1543s = this.f247b;
            int i4 = this.f258m;
            if (i4 != 0) {
                onWindowSystemUiVisibilityChanged(i4);
                WeakHashMap weakHashMap = w0.f3122a;
                j0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f254i = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f255j) {
            this.f255j = z3;
            if (z3) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i4) {
        k();
        b4 b4Var = (b4) this.f250e;
        b4Var.f2643d = i4 != 0 ? d3.g.j(b4Var.f2640a.getContext(), i4) : null;
        b4Var.c();
    }

    public void setLogo(int i4) {
        k();
        b4 b4Var = (b4) this.f250e;
        b4Var.f2644e = i4 != 0 ? d3.g.j(b4Var.f2640a.getContext(), i4) : null;
        b4Var.c();
    }

    public void setOverlayMode(boolean z3) {
        this.f253h = z3;
        this.f252g = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i4) {
    }

    @Override // k.s1
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((b4) this.f250e).f2650k = callback;
    }

    @Override // k.s1
    public void setWindowTitle(CharSequence charSequence) {
        k();
        b4 b4Var = (b4) this.f250e;
        if (b4Var.f2646g) {
            return;
        }
        b4Var.f2647h = charSequence;
        if ((b4Var.f2641b & 8) != 0) {
            Toolbar toolbar = b4Var.f2640a;
            toolbar.setTitle(charSequence);
            if (b4Var.f2646g) {
                w0.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        b4 b4Var = (b4) this.f250e;
        b4Var.f2643d = drawable;
        b4Var.c();
    }
}
