package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import f.r0;
import g2.e;
import j.b0;
import j.e0;
import j.n;
import j.o;
import j.q;
import k.e2;
import k.f2;
import k.h;
import k.i4;
import k.l;
import k.m;
import k.p;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends f2 implements n, e0 {
    public p A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public o f272p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f273q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m f276t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b0 f277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j.m f278v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f279w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f280x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f281y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f282z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.f281y = (int) (56.0f * f4);
        this.f282z = (int) (f4 * 4.0f);
        this.f273q = context;
        this.f274r = 0;
    }

    public static k.o l() {
        k.o oVar = new k.o(-2, -2);
        oVar.f2848a = false;
        ((LinearLayout.LayoutParams) oVar).gravity = 16;
        return oVar;
    }

    public static k.o m(ViewGroup.LayoutParams layoutParams) {
        k.o oVar;
        if (layoutParams == null) {
            return l();
        }
        if (layoutParams instanceof k.o) {
            k.o oVar2 = (k.o) layoutParams;
            oVar = new k.o(oVar2);
            oVar.f2848a = oVar2.f2848a;
        } else {
            oVar = new k.o(layoutParams);
        }
        if (((LinearLayout.LayoutParams) oVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) oVar).gravity = 16;
        }
        return oVar;
    }

    @Override // j.e0
    public final void a(o oVar) {
        this.f272p = oVar;
    }

    @Override // k.f2, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof k.o;
    }

    @Override // j.n
    public final boolean d(q qVar) {
        return this.f272p.q(qVar, null, 0);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // k.f2, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // k.f2, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f272p == null) {
            Context context = getContext();
            o oVar = new o(context);
            this.f272p = oVar;
            oVar.f2433e = new r0(5, this);
            m mVar = new m(context);
            this.f276t = mVar;
            mVar.f2795l = true;
            mVar.f2796m = true;
            b0 eVar = this.f277u;
            if (eVar == null) {
                eVar = new e(6);
            }
            mVar.f2788e = eVar;
            this.f272p.b(mVar, this.f273q);
            m mVar2 = this.f276t;
            mVar2.f2791h = this;
            this.f272p = mVar2.f2786c;
        }
        return this.f272p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        m mVar = this.f276t;
        l lVar = mVar.f2792i;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        if (mVar.f2794k) {
            return mVar.f2793j;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f274r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // k.f2
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ e2 generateDefaultLayoutParams() {
        return l();
    }

    @Override // k.f2
    /* JADX INFO: renamed from: i */
    public final e2 generateLayoutParams(AttributeSet attributeSet) {
        return new k.o(getContext(), attributeSet);
    }

    @Override // k.f2
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ e2 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i4) {
        boolean zA = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof k.n)) {
            zA = ((k.n) childAt).a();
        }
        return (i4 <= 0 || !(childAt2 instanceof k.n)) ? zA : zA | ((k.n) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m mVar = this.f276t;
        if (mVar != null) {
            mVar.e();
            if (this.f276t.f()) {
                this.f276t.c();
                this.f276t.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f276t;
        if (mVar != null) {
            mVar.c();
            h hVar = mVar.f2803t;
            if (hVar == null || !hVar.b()) {
                return;
            }
            hVar.f2348j.dismiss();
        }
    }

    @Override // k.f2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int width;
        int paddingLeft;
        if (!this.f279w) {
            super.onLayout(z3, i4, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i8 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i9 = i6 - i4;
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        boolean zA = i4.a(this);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                k.o oVar = (k.o) childAt.getLayoutParams();
                if (oVar.f2848a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i12)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) oVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) oVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i13 = i8 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i13, width, measuredHeight + i13);
                    paddingRight -= measuredWidth;
                    i10 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) oVar).leftMargin) + ((LinearLayout.LayoutParams) oVar).rightMargin;
                    n(i12);
                    i11++;
                }
            }
        }
        if (childCount == 1 && i10 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i14 = (i9 / 2) - (measuredWidth2 / 2);
            int i15 = i8 - (measuredHeight2 / 2);
            childAt2.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
            return;
        }
        int i16 = i11 - (i10 ^ 1);
        int iMax = Math.max(0, i16 > 0 ? paddingRight / i16 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt3 = getChildAt(i17);
                k.o oVar2 = (k.o) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !oVar2.f2848a) {
                    int i18 = width2 - ((LinearLayout.LayoutParams) oVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i8 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width2 = i18 - ((measuredWidth3 + ((LinearLayout.LayoutParams) oVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt4 = getChildAt(i20);
            k.o oVar3 = (k.o) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !oVar3.f2848a) {
                int i21 = paddingLeft2 + ((LinearLayout.LayoutParams) oVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i22 = i8 - (measuredHeight4 / 2);
                childAt4.layout(i21, i22, i21 + measuredWidth4, measuredHeight4 + i22);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) oVar3).rightMargin + iMax + i21;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // k.f2, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        ?? r3;
        int i10;
        o oVar;
        boolean z4 = this.f279w;
        boolean z5 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.f279w = z5;
        if (z4 != z5) {
            this.f280x = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.f279w && (oVar = this.f272p) != null && size != this.f280x) {
            this.f280x = size;
            oVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f279w || childCount <= 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                k.o oVar2 = (k.o) getChildAt(i11).getLayoutParams();
                ((LinearLayout.LayoutParams) oVar2).rightMargin = 0;
                ((LinearLayout.LayoutParams) oVar2).leftMargin = 0;
            }
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i4);
        int size3 = View.MeasureSpec.getSize(i5);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingBottom, -2);
        int i12 = size2 - paddingRight;
        int i13 = this.f281y;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = (i15 / i14) + i13;
        int childCount2 = getChildCount();
        int i17 = 0;
        int iMax = 0;
        int i18 = 0;
        boolean z6 = false;
        int i19 = 0;
        int iMax2 = 0;
        long j4 = 0;
        while (true) {
            i6 = this.f282z;
            if (i18 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i18);
            int i20 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z7 = childAt instanceof ActionMenuItemView;
                int i21 = i17 + 1;
                if (z7) {
                    childAt.setPadding(i6, 0, i6, 0);
                }
                k.o oVar3 = (k.o) childAt.getLayoutParams();
                oVar3.f2853f = false;
                oVar3.f2850c = 0;
                oVar3.f2849b = 0;
                oVar3.f2851d = false;
                ((LinearLayout.LayoutParams) oVar3).leftMargin = 0;
                ((LinearLayout.LayoutParams) oVar3).rightMargin = 0;
                oVar3.f2852e = z7 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i22 = oVar3.f2848a ? 1 : i14;
                k.o oVar4 = (k.o) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z7 ? (ActionMenuItemView) childAt : null;
                boolean z8 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i22 <= 0 || (z8 && i22 < 2)) {
                    i10 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i22 * i16, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i10 = measuredWidth / i16;
                    if (measuredWidth % i16 != 0) {
                        i10++;
                    }
                    if (z8 && i10 < 2) {
                        i10 = 2;
                    }
                }
                oVar4.f2851d = !oVar4.f2848a && z8;
                oVar4.f2849b = i10;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i16, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i10);
                if (oVar3.f2851d) {
                    i19++;
                }
                if (oVar3.f2848a) {
                    z6 = true;
                }
                i14 -= i10;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i10 == 1) {
                    j4 |= (long) (1 << i18);
                }
                i17 = i21;
            }
            i18++;
            size3 = i20;
            paddingBottom = paddingBottom;
            i12 = i12;
        }
        int i23 = i12;
        int i24 = size3;
        int i25 = iMax2;
        boolean z9 = z6 && i17 == 2;
        boolean z10 = false;
        while (true) {
            if (i19 <= 0 || i14 <= 0) {
                i7 = i25;
                z3 = z10;
                break;
            }
            int i26 = Integer.MAX_VALUE;
            int i27 = 0;
            int i28 = 0;
            long j5 = 0;
            while (i28 < childCount2) {
                int i29 = i25;
                k.o oVar5 = (k.o) getChildAt(i28).getLayoutParams();
                boolean z11 = z10;
                if (oVar5.f2851d) {
                    int i30 = oVar5.f2849b;
                    if (i30 < i26) {
                        j5 = 1 << i28;
                        i26 = i30;
                        i27 = 1;
                    } else if (i30 == i26) {
                        i27++;
                        j5 |= 1 << i28;
                    }
                }
                i28++;
                z10 = z11;
                i25 = i29;
            }
            i7 = i25;
            z3 = z10;
            j4 |= j5;
            if (i27 > i14) {
                break;
            }
            int i31 = i26 + 1;
            int i32 = 0;
            while (i32 < childCount2) {
                View childAt2 = getChildAt(i32);
                k.o oVar6 = (k.o) childAt2.getLayoutParams();
                int i33 = mode;
                int i34 = childMeasureSpec;
                int i35 = childCount2;
                long j6 = 1 << i32;
                if ((j5 & j6) != 0) {
                    if (z9 && oVar6.f2852e) {
                        r3 = 1;
                        r3 = 1;
                        if (i14 == 1) {
                            childAt2.setPadding(i6 + i16, 0, i6, 0);
                        }
                    } else {
                        r3 = 1;
                    }
                    oVar6.f2849b += r3;
                    oVar6.f2853f = r3;
                    i14--;
                } else if (oVar6.f2849b == i31) {
                    j4 |= j6;
                }
                i32++;
                childMeasureSpec = i34;
                mode = i33;
                childCount2 = i35;
            }
            i25 = i7;
            z10 = true;
        }
        int i36 = childMeasureSpec;
        int i37 = childCount2;
        boolean z12 = !z6 && i17 == 1;
        if (i14 <= 0 || j4 == 0 || (i14 >= i17 - 1 && !z12 && iMax <= 1)) {
            i8 = i37;
        } else {
            float fBitCount = Long.bitCount(j4);
            if (!z12) {
                if ((j4 & 1) != 0 && !((k.o) getChildAt(0).getLayoutParams()).f2852e) {
                    fBitCount -= 0.5f;
                }
                int i38 = i37 - 1;
                if ((j4 & ((long) (1 << i38))) != 0 && !((k.o) getChildAt(i38).getLayoutParams()).f2852e) {
                    fBitCount -= 0.5f;
                }
            }
            int i39 = fBitCount > 0.0f ? (int) ((i14 * i16) / fBitCount) : 0;
            i8 = i37;
            for (int i40 = 0; i40 < i8; i40++) {
                if ((j4 & ((long) (1 << i40))) != 0) {
                    View childAt3 = getChildAt(i40);
                    k.o oVar7 = (k.o) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        oVar7.f2850c = i39;
                        oVar7.f2853f = true;
                        if (i40 == 0 && !oVar7.f2852e) {
                            ((LinearLayout.LayoutParams) oVar7).leftMargin = (-i39) / 2;
                        }
                        z3 = true;
                    } else if (oVar7.f2848a) {
                        oVar7.f2850c = i39;
                        oVar7.f2853f = true;
                        ((LinearLayout.LayoutParams) oVar7).rightMargin = (-i39) / 2;
                        z3 = true;
                    } else {
                        if (i40 != 0) {
                            ((LinearLayout.LayoutParams) oVar7).leftMargin = i39 / 2;
                        }
                        if (i40 != i8 - 1) {
                            ((LinearLayout.LayoutParams) oVar7).rightMargin = i39 / 2;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i41 = 0;
            while (i41 < i8) {
                View childAt4 = getChildAt(i41);
                k.o oVar8 = (k.o) childAt4.getLayoutParams();
                if (oVar8.f2853f) {
                    i9 = i36;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((oVar8.f2849b * i16) + oVar8.f2850c, 1073741824), i9);
                } else {
                    i9 = i36;
                }
                i41++;
                i36 = i9;
            }
        }
        setMeasuredDimension(i23, mode != 1073741824 ? i7 : i24);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f276t.f2800q = z3;
    }

    public void setOnMenuItemClickListener(p pVar) {
        this.A = pVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        m mVar = this.f276t;
        l lVar = mVar.f2792i;
        if (lVar != null) {
            lVar.setImageDrawable(drawable);
        } else {
            mVar.f2794k = true;
            mVar.f2793j = drawable;
        }
    }

    public void setOverflowReserved(boolean z3) {
        this.f275s = z3;
    }

    public void setPopupTheme(int i4) {
        if (this.f274r != i4) {
            this.f274r = i4;
            if (i4 == 0) {
                this.f273q = getContext();
            } else {
                this.f273q = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(m mVar) {
        this.f276t = mVar;
        mVar.f2791h = this;
        this.f272p = mVar.f2786c;
    }

    @Override // k.f2, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new k.o(getContext(), attributeSet);
    }
}
