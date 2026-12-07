package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import f.c;
import f.h;
import g2.j;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.f0;
import k0.l0;
import k0.p;
import k0.r;
import k0.s;
import k0.w0;
import o0.e;
import o0.i;
import o0.k;
import o0.l;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements r {
    public static final float B = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final i C = new i(0);
    public static final int[] D = {R.attr.fillViewport};
    public k A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f432n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f433o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f434p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f435q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f436r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f437s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f438t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f439u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f440v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l f441w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final s f442x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p f443y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f444z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, top.niunaijun.blackbox.R.attr.nestedScrollViewStyle);
        this.f421c = new Rect();
        this.f426h = true;
        this.f427i = false;
        this.f428j = null;
        this.f429k = false;
        this.f432n = true;
        this.f436r = -1;
        this.f437s = new int[2];
        this.f438t = new int[2];
        int i4 = Build.VERSION.SDK_INT;
        this.f423e = i4 >= 31 ? e.a(context, attributeSet) : new EdgeEffect(context);
        this.f424f = i4 >= 31 ? e.a(context, attributeSet) : new EdgeEffect(context);
        this.f419a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f422d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f433o = viewConfiguration.getScaledTouchSlop();
        this.f434p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f435q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D, top.niunaijun.blackbox.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f442x = new s();
        this.f443y = new p(this);
        setNestedScrollingEnabled(true);
        w0.l(this, C);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f444z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f444z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f444z;
    }

    public static boolean l(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && l((View) parent, view2);
    }

    @Override // k0.q
    public final void a(View view, View view2, int i4, int i5) {
        s sVar = this.f442x;
        if (i5 == 1) {
            sVar.f3103b = i4;
        } else {
            sVar.f3102a = i4;
        }
        this.f443y.h(2, i5);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // k0.q
    public final void b(View view, int i4) {
        s sVar = this.f442x;
        if (i4 == 1) {
            sVar.f3103b = 0;
        } else {
            sVar.f3102a = 0;
        }
        w(i4);
    }

    @Override // k0.q
    public final void c(View view, int i4, int i5, int[] iArr, int i6) {
        this.f443y.c(i4, i5, iArr, null, i6);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i4;
        int scrollRange;
        int overScrollMode;
        if (this.f422d.isFinished()) {
            return;
        }
        this.f422d.computeScrollOffset();
        int currY = this.f422d.getCurrY();
        int i5 = currY - this.f440v;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f424f;
        EdgeEffect edgeEffect2 = this.f423e;
        if (i5 <= 0 || j.M(edgeEffect2) == 0.0f) {
            if (i5 < 0 && j.M(edgeEffect) != 0.0f) {
                float f4 = height;
                iRound = Math.round(j.o0(edgeEffect, (i5 * 4.0f) / f4, 0.5f) * (f4 / 4.0f));
                if (iRound != i5) {
                    edgeEffect.finish();
                }
            }
            this.f440v = currY;
            iArr = this.f438t;
            iArr[1] = 0;
            this.f443y.c(0, i5, iArr, null, 1);
            i4 = i5 - iArr[1];
            scrollRange = getScrollRange();
            if (i4 != 0) {
                int scrollY = getScrollY();
                p(i4, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i6 = i4 - scrollY2;
                iArr[1] = 0;
                this.f443y.e(0, scrollY2, 0, i6, this.f437s, 1, iArr);
                i4 = i6 - iArr[1];
            }
            if (i4 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i4 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f422d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f422d.getCurrVelocity());
                    }
                }
                this.f422d.abortAnimation();
                w(1);
            }
            if (!this.f422d.isFinished()) {
                w(1);
            } else {
                WeakHashMap weakHashMap = w0.f3122a;
                f0.k(this);
            }
        }
        iRound = Math.round(j.o0(edgeEffect2, ((-i5) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i5) {
            edgeEffect2.finish();
        }
        i5 -= iRound;
        this.f440v = currY;
        iArr = this.f438t;
        iArr[1] = 0;
        this.f443y.c(0, i5, iArr, null, 1);
        i4 = i5 - iArr[1];
        scrollRange = getScrollRange();
        if (i4 != 0) {
            int scrollY3 = getScrollY();
            p(i4, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i7 = i4 - scrollY4;
            iArr[1] = 0;
            this.f443y.e(0, scrollY4, 0, i7, this.f437s, 1, iArr);
            i4 = i7 - iArr[1];
        }
        if (i4 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i4 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f422d.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f422d.getCurrVelocity());
                }
            } else if (i4 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f422d.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.f422d.getCurrVelocity());
            }
            this.f422d.abortAnimation();
            w(1);
        }
        if (!this.f422d.isFinished()) {
            w(1);
        } else {
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.k(this);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // k0.r
    public final void d(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        n(i7, i8, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || i(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return this.f443y.a(f4, f5, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f4, float f5) {
        return this.f443y.b(f4, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return this.f443y.c(i4, i5, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return this.f443y.e(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f423e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (o0.j.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (o0.j.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap weakHashMap = w0.f3122a;
                f0.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f424f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (o0.j.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (o0.j.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // k0.q
    public final void e(View view, int i4, int i5, int i6, int i7, int i8) {
        n(i7, i8, null);
    }

    @Override // k0.q
    public final boolean f(View view, View view2, int i4, int i5) {
        return (i4 & 2) != 0;
    }

    public final boolean g(int i4) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i4);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i4 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i4 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i4 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            s(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f421c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            s(h(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i4);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!m(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        s sVar = this.f442x;
        return sVar.f3103b | sVar.f3102a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final int h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i5 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i4 - verticalFadingEdgeLength : i4;
        int i6 = rect.bottom;
        if (i6 > i5 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i5, (childAt.getBottom() + layoutParams.bottomMargin) - i4);
        }
        if (rect.top >= scrollY || i6 >= i5) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i5 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f443y.g(0);
    }

    public final boolean i(KeyEvent keyEvent) {
        this.f421c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return keyEvent.isAltPressed() ? k(33) : g(33);
                }
                if (keyCode == 20) {
                    return keyEvent.isAltPressed() ? k(130) : g(130);
                }
                if (keyCode == 62) {
                    q(keyEvent.isShiftPressed() ? 33 : 130);
                    return false;
                }
                if (keyCode == 92) {
                    return k(33);
                }
                if (keyCode == 93) {
                    return k(130);
                }
                if (keyCode == 122) {
                    q(33);
                    return false;
                }
                if (keyCode != 123) {
                    return false;
                }
                q(130);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f443y.f3091d;
    }

    public final void j(int i4) {
        if (getChildCount() > 0) {
            this.f422d.fling(getScrollX(), getScrollY(), 0, i4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f443y.h(2, 1);
            this.f440v = getScrollY();
            WeakHashMap weakHashMap = w0.f3122a;
            f0.k(this);
        }
    }

    public final boolean k(int i4) {
        int childCount;
        boolean z3 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f421c;
        rect.top = 0;
        rect.bottom = height;
        if (z3 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return r(i4, rect.top, rect.bottom);
    }

    public final boolean m(View view, int i4, int i5) {
        Rect rect = this.f421c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i4 >= getScrollY() && rect.top - i4 <= getScrollY() + i5;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(int i4, int i5, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f443y.d(scrollY2, i4 - scrollY2, i5, iArr);
    }

    public final void o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f436r) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.f425g = (int) motionEvent.getY(i4);
            this.f436r = motionEvent.getPointerId(i4);
            VelocityTracker velocityTracker = this.f430l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f427i = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f429k) {
            if ((motionEvent.getSource() & 2) == 2) {
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                axisValue = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
            } else {
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                s(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, (motionEvent.getSource() & 8194) == 8194);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action == 2 && this.f429k) {
            return true;
        }
        int i4 = action & 255;
        if (i4 == 0) {
            int y3 = (int) motionEvent.getY();
            int x3 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y3 < childAt.getTop() - scrollY || y3 >= childAt.getBottom() - scrollY || x3 < childAt.getLeft() || x3 >= childAt.getRight()) {
                    if (!v(motionEvent) && this.f422d.isFinished()) {
                        z3 = false;
                    }
                    this.f429k = z3;
                    velocityTracker = this.f430l;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f430l = null;
                    }
                } else {
                    this.f425g = y3;
                    this.f436r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f430l;
                    if (velocityTracker3 == null) {
                        this.f430l = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f430l.addMovement(motionEvent);
                    this.f422d.computeScrollOffset();
                    if (!v(motionEvent) && this.f422d.isFinished()) {
                        z3 = false;
                    }
                    this.f429k = z3;
                    this.f443y.h(2, 0);
                }
            } else {
                if (!v(motionEvent)) {
                    z3 = false;
                }
                this.f429k = z3;
                velocityTracker = this.f430l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f430l = null;
                }
            }
        } else if (i4 == 1) {
            this.f429k = false;
            this.f436r = -1;
            velocityTracker2 = this.f430l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f430l = null;
            }
            if (this.f422d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = w0.f3122a;
                f0.k(this);
            }
            w(0);
        } else if (i4 == 2) {
            int i5 = this.f436r;
            if (i5 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i5 + " in onInterceptTouchEvent");
                } else {
                    int y4 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y4 - this.f425g) > this.f433o && (2 & getNestedScrollAxes()) == 0) {
                        this.f429k = true;
                        this.f425g = y4;
                        if (this.f430l == null) {
                            this.f430l = VelocityTracker.obtain();
                        }
                        this.f430l.addMovement(motionEvent);
                        this.f439u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i4 == 3) {
            this.f429k = false;
            this.f436r = -1;
            velocityTracker2 = this.f430l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f430l = null;
            }
            if (this.f422d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap2 = w0.f3122a;
                f0.k(this);
            }
            w(0);
        } else if (i4 == 6) {
            o(motionEvent);
        }
        return this.f429k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int measuredHeight;
        super.onLayout(z3, i4, i5, i6, i7);
        int i8 = 0;
        this.f426h = false;
        View view = this.f428j;
        if (view != null && l(view, this)) {
            View view2 = this.f428j;
            Rect rect = this.f421c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        this.f428j = null;
        if (!this.f427i) {
            if (this.f441w != null) {
                scrollTo(getScrollX(), this.f441w.f3602c);
                this.f441w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i8 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i8 != scrollY) {
                scrollTo(getScrollX(), i8);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f427i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.f431m && View.MeasureSpec.getMode(i5) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        if (z3) {
            return false;
        }
        dispatchNestedFling(0.0f, f5, true);
        j((int) f5);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f4, float f5) {
        return dispatchNestedPreFling(f4, f5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        this.f443y.c(i4, i5, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        n(i7, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        a(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i4, int i5, boolean z3, boolean z4) {
        super.scrollTo(i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (i4 == 2) {
            i4 = 130;
        } else if (i4 == 1) {
            i4 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i4) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i4);
        if (viewFindNextFocus == null || (true ^ m(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i4, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.getSuperState());
        this.f441w = lVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f3602c = getScrollY();
        return lVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i4, int i5, int i6, int i7) {
        super.onScrollChanged(i4, i5, i6, i7);
        k kVar = this.A;
        if (kVar != null) {
            c cVar = (c) kVar;
            h.b(this, (View) cVar.f1370b, (View) cVar.f1371c);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m(viewFindFocus, 0, i7)) {
            return;
        }
        Rect rect = this.f421c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iH = h(rect);
        if (iH != 0) {
            if (this.f432n) {
                u(0, iH, false);
            } else {
                scrollBy(0, iH);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return f(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f430l == null) {
            this.f430l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f439u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f4 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f439u);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f424f;
            EdgeEffect edgeEffect2 = this.f423e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f430l;
                velocityTracker.computeCurrentVelocity(1000, this.f435q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f436r);
                if (Math.abs(yVelocity) >= this.f434p) {
                    if (j.M(edgeEffect2) != 0.0f) {
                        if (t(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            j(-yVelocity);
                        }
                    } else if (j.M(edgeEffect) != 0.0f) {
                        int i4 = -yVelocity;
                        if (t(edgeEffect, i4)) {
                            edgeEffect.onAbsorb(i4);
                        } else {
                            j(i4);
                        }
                    } else {
                        int i5 = -yVelocity;
                        float f5 = i5;
                        if (!dispatchNestedPreFling(0.0f, f5)) {
                            dispatchNestedFling(0.0f, f5, true);
                            j(i5);
                        }
                    }
                } else if (this.f422d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap = w0.f3122a;
                    f0.k(this);
                }
                this.f436r = -1;
                this.f429k = false;
                VelocityTracker velocityTracker2 = this.f430l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f430l = null;
                }
                w(0);
                this.f423e.onRelease();
                this.f424f.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f436r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f436r + " in onTouchEvent");
                } else {
                    int y3 = (int) motionEvent.getY(iFindPointerIndex);
                    int i6 = this.f425g - y3;
                    float x3 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i6 / getHeight();
                    if (j.M(edgeEffect2) != 0.0f) {
                        float f6 = -j.o0(edgeEffect2, -height, x3);
                        if (j.M(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f4 = f6;
                    } else if (j.M(edgeEffect) != 0.0f) {
                        float fO0 = j.o0(edgeEffect, height, 1.0f - x3);
                        if (j.M(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f4 = fO0;
                    }
                    int iRound = Math.round(f4 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i7 = i6 - iRound;
                    if (!this.f429k && Math.abs(i7) > this.f433o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f429k = true;
                        i7 = i7 > 0 ? i7 - this.f433o : i7 + this.f433o;
                    }
                    if (this.f429k) {
                        int iS = s(i7, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f425g = y3 - iS;
                        this.f439u += iS;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f429k && getChildCount() > 0 && this.f422d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap2 = w0.f3122a;
                    f0.k(this);
                }
                this.f436r = -1;
                this.f429k = false;
                VelocityTracker velocityTracker3 = this.f430l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f430l = null;
                }
                w(0);
                this.f423e.onRelease();
                this.f424f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f425g = (int) motionEvent.getY(actionIndex);
                this.f436r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                o(motionEvent);
                this.f425g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f436r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f429k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f422d.isFinished()) {
                this.f422d.abortAnimation();
                w(1);
            }
            int y4 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f425g = y4;
            this.f436r = pointerId;
            this.f443y.h(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f430l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final boolean p(int i4, int i5, int i6, int i7) {
        boolean z3;
        boolean z4;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i8 = i6 + i4;
        if (i5 <= 0 && i5 >= 0) {
            z3 = false;
        } else {
            i5 = 0;
            z3 = true;
        }
        if (i8 > i7) {
            z4 = true;
        } else if (i8 < 0) {
            i7 = 0;
            z4 = true;
        } else {
            i7 = i8;
            z4 = false;
        }
        if (z4 && !this.f443y.g(1)) {
            this.f422d.springBack(i5, i7, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i5, i7, z3, z4);
        return z3 || z4;
    }

    public final void q(int i4) {
        boolean z3 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f421c;
        if (z3) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i5 = rect.top;
        int i6 = height + i5;
        rect.bottom = i6;
        r(i4, i5, i6);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean r(int i4, int i5, int i6) {
        boolean z3;
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = height + scrollY;
        boolean z4 = i4 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z5 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top2 = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top2 < i6) {
                boolean z6 = i5 < top2 && bottom < i6;
                if (view == null) {
                    view = view2;
                    z5 = z6;
                } else {
                    boolean z7 = (z4 && top2 < view.getTop()) || (!z4 && bottom > view.getBottom());
                    if (z5) {
                        if (z6 && z7) {
                            view = view2;
                        }
                    } else if (z6) {
                        view = view2;
                        z5 = true;
                    } else if (z7) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i5 < scrollY || i6 > i7) {
            s(z4 ? i5 - scrollY : i6 - i7, 0, 1, true);
            z3 = true;
        } else {
            z3 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i4);
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f426h) {
            this.f428j = view2;
        } else {
            Rect rect = this.f421c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iH = h(rect);
            if (iH != 0) {
                scrollBy(0, iH);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iH = h(rect);
        boolean z4 = iH != 0;
        if (z4) {
            if (z3) {
                scrollBy(0, iH);
            } else {
                u(0, iH, false);
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        VelocityTracker velocityTracker;
        if (z3 && (velocityTracker = this.f430l) != null) {
            velocityTracker.recycle();
            this.f430l = null;
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f426h = true;
        super.requestLayout();
    }

    public final int s(int i4, int i5, int i6, boolean z3) {
        int i7;
        int i8;
        p pVar = this.f443y;
        if (i6 == 1) {
            pVar.h(2, i6);
        }
        boolean zC = this.f443y.c(0, i4, this.f438t, this.f437s, i6);
        int[] iArr = this.f438t;
        int[] iArr2 = this.f437s;
        if (zC) {
            i7 = i4 - iArr[1];
            i8 = iArr2[1];
        } else {
            i7 = i4;
            i8 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z3;
        boolean z5 = p(i7, 0, scrollY, scrollRange) && !pVar.g(i6);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.f443y.e(0, scrollY2, 0, i7 - scrollY2, this.f437s, i6, iArr);
        int i9 = i8 + iArr2[1];
        int i10 = i7 - iArr[1];
        int i11 = scrollY + i10;
        EdgeEffect edgeEffect = this.f424f;
        EdgeEffect edgeEffect2 = this.f423e;
        if (i11 < 0) {
            if (z4) {
                j.o0(edgeEffect2, (-i10) / getHeight(), i5 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i11 > scrollRange && z4) {
            j.o0(edgeEffect, i10 / getHeight(), 1.0f - (i5 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (!edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
            WeakHashMap weakHashMap = w0.f3122a;
            f0.k(this);
        } else if (z5 && i6 == 0) {
            this.f430l.clear();
        }
        if (i6 == 1) {
            w(i6);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i9;
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i4 < 0) {
                i4 = 0;
            } else if (width + i4 > width2) {
                i4 = width2 - width;
            }
            if (height >= height2 || i5 < 0) {
                i5 = 0;
            } else if (height + i5 > height2) {
                i5 = height2 - height;
            }
            if (i4 == getScrollX() && i5 == getScrollY()) {
                return;
            }
            super.scrollTo(i4, i5);
        }
    }

    public void setFillViewport(boolean z3) {
        if (z3 != this.f431m) {
            this.f431m = z3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        p pVar = this.f443y;
        if (pVar.f3091d) {
            WeakHashMap weakHashMap = w0.f3122a;
            l0.z(pVar.f3090c);
        }
        pVar.f3091d = z3;
    }

    public void setOnScrollChangeListener(k kVar) {
        this.A = kVar;
    }

    public void setSmoothScrollingEnabled(boolean z3) {
        this.f432n = z3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return this.f443y.h(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final boolean t(EdgeEffect edgeEffect, int i4) {
        if (i4 > 0) {
            return true;
        }
        float fM = j.M(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i4) * 0.35f;
        float f4 = this.f419a * 0.015f;
        double dLog = Math.log(fAbs / f4);
        double d4 = B;
        return ((float) (Math.exp((d4 / (d4 - 1.0d)) * dLog) * ((double) f4))) < fM;
    }

    public final void u(int i4, int i5, boolean z3) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f420b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f422d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i5 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z3) {
                this.f443y.h(2, 1);
            } else {
                w(1);
            }
            this.f440v = getScrollY();
            WeakHashMap weakHashMap = w0.f3122a;
            f0.k(this);
        } else {
            if (!this.f422d.isFinished()) {
                this.f422d.abortAnimation();
                w(1);
            }
            scrollBy(i4, i5);
        }
        this.f420b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z3;
        EdgeEffect edgeEffect = this.f423e;
        if (j.M(edgeEffect) != 0.0f) {
            j.o0(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z3 = true;
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = this.f424f;
        if (j.M(edgeEffect2) == 0.0f) {
            return z3;
        }
        j.o0(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i4) {
        this.f443y.i(i4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        if (getChildCount() <= 0) {
            super.addView(view, i4);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i4, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
