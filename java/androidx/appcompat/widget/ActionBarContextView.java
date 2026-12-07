package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import d3.g;
import j.e0;
import j.o;
import java.util.WeakHashMap;
import k.h;
import k.i4;
import k.m;
import k0.f0;
import k0.j1;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a f226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j1 f231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f244s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f245t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f226a = new k.a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f227b = context;
        } else {
            this.f227b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f1325d, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : g.j(context, resourceId);
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(this, drawable);
        this.f242q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f243r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f230e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f245t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i4, int i5) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i5);
        return Math.max(0, i4 - view.getMeasuredWidth());
    }

    public static int j(View view, int i4, int i5, int i6, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = ((i6 - measuredHeight) / 2) + i5;
        if (z3) {
            view.layout(i4 - measuredWidth, i7, i4, measuredHeight + i7);
        } else {
            view.layout(i4, i7, i4 + measuredWidth, measuredHeight + i7);
        }
        return z3 ? -measuredWidth : measuredWidth;
    }

    public final void c(i.c cVar) {
        View view = this.f236k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f245t, (ViewGroup) this, false);
            this.f236k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f236k);
        }
        View viewFindViewById = this.f236k.findViewById(R.id.action_mode_close_button);
        this.f237l = viewFindViewById;
        viewFindViewById.setOnClickListener(new k.c(this, cVar));
        o oVarC = cVar.c();
        m mVar = this.f229d;
        if (mVar != null) {
            mVar.c();
            h hVar = mVar.f2803t;
            if (hVar != null && hVar.b()) {
                hVar.f2348j.dismiss();
            }
        }
        m mVar2 = new m(getContext());
        this.f229d = mVar2;
        mVar2.f2795l = true;
        mVar2.f2796m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        oVarC.b(this.f229d, this.f227b);
        m mVar3 = this.f229d;
        e0 e0Var = mVar3.f2791h;
        if (e0Var == null) {
            e0 e0Var2 = (e0) mVar3.f2787d.inflate(mVar3.f2789f, (ViewGroup) this, false);
            mVar3.f2791h = e0Var2;
            e0Var2.a(mVar3.f2786c);
            mVar3.e();
        }
        e0 e0Var3 = mVar3.f2791h;
        if (e0Var != e0Var3) {
            ((ActionMenuView) e0Var3).setPresenter(mVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) e0Var3;
        this.f228c = actionMenuView;
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(actionMenuView, null);
        addView(this.f228c, layoutParams);
    }

    public final void d() {
        if (this.f239n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f239n = linearLayout;
            this.f240o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f241p = (TextView) this.f239n.findViewById(R.id.action_bar_subtitle);
            int i4 = this.f242q;
            if (i4 != 0) {
                this.f240o.setTextAppearance(getContext(), i4);
            }
            int i5 = this.f243r;
            if (i5 != 0) {
                this.f241p.setTextAppearance(getContext(), i5);
            }
        }
        this.f240o.setText(this.f234i);
        this.f241p.setText(this.f235j);
        boolean z3 = !TextUtils.isEmpty(this.f234i);
        boolean z4 = !TextUtils.isEmpty(this.f235j);
        this.f241p.setVisibility(z4 ? 0 : 8);
        this.f239n.setVisibility((z3 || z4) ? 0 : 8);
        if (this.f239n.getParent() == null) {
            addView(this.f239n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f238m = null;
        this.f228c = null;
        this.f229d = null;
        View view = this.f237l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void onConfigurationChanged(Configuration configuration) {
        int i4;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, e.a.f1322a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        m mVar = this.f229d;
        if (mVar != null) {
            Configuration configuration2 = mVar.f2785b.getResources().getConfiguration();
            int i5 = configuration2.screenWidthDp;
            int i6 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
                i4 = 5;
            } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
                i4 = 4;
            } else {
                i4 = i5 >= 360 ? 3 : 2;
            }
            mVar.f2799p = i4;
            o oVar = mVar.f2786c;
            if (oVar != null) {
                oVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f231f != null ? this.f226a.f2616b : getVisibility();
    }

    public int getContentHeight() {
        return this.f230e;
    }

    public CharSequence getSubtitle() {
        return this.f235j;
    }

    public CharSequence getTitle() {
        return this.f234i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f233h = false;
        }
        if (!this.f233h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f233h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f233h = false;
        }
        return true;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f232g = false;
        }
        if (!this.f232g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f232g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f232g = false;
        }
        return true;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i4) {
        if (i4 != getVisibility()) {
            j1 j1Var = this.f231f;
            if (j1Var != null) {
                j1Var.b();
            }
            super.setVisibility(i4);
        }
    }

    public final j1 l(int i4, long j4) {
        j1 j1Var = this.f231f;
        if (j1Var != null) {
            j1Var.b();
        }
        k.a aVar = this.f226a;
        if (i4 != 0) {
            j1 j1VarA = w0.a(this);
            j1VarA.a(0.0f);
            j1VarA.c(j4);
            aVar.f2617c.f231f = j1VarA;
            aVar.f2616b = i4;
            j1VarA.d(aVar);
            return j1VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        j1 j1VarA2 = w0.a(this);
        j1VarA2.a(1.0f);
        j1VarA2.c(j4);
        aVar.f2617c.f231f = j1VarA2;
        aVar.f2616b = i4;
        j1VarA2.d(aVar);
        return j1VarA2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f229d;
        if (mVar != null) {
            mVar.c();
            h hVar = this.f229d.f2803t;
            if (hVar == null || !hVar.b()) {
                return;
            }
            hVar.f2348j.dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        boolean zA = i4.a(this);
        int paddingRight = zA ? (i6 - i4) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
        View view = this.f236k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f236k.getLayoutParams();
            int i8 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i9 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i10 = zA ? paddingRight - i8 : paddingRight + i8;
            int iJ = j(this.f236k, i10, paddingTop, paddingTop2, zA) + i10;
            paddingRight = zA ? iJ - i9 : iJ + i9;
        }
        LinearLayout linearLayout = this.f239n;
        if (linearLayout != null && this.f238m == null && linearLayout.getVisibility() != 8) {
            paddingRight += j(this.f239n, paddingRight, paddingTop, paddingTop2, zA);
        }
        View view2 = this.f238m;
        if (view2 != null) {
            j(view2, paddingRight, paddingTop, paddingTop2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i6 - i4) - getPaddingRight();
        ActionMenuView actionMenuView = this.f228c;
        if (actionMenuView != null) {
            j(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (View.MeasureSpec.getMode(i4) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i5) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i4);
        int size2 = this.f230e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i5);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f236k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f236k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f228c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f228c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f239n;
        if (linearLayout != null && this.f238m == null) {
            if (this.f244s) {
                this.f239n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f239n.getMeasuredWidth();
                boolean z3 = measuredWidth <= paddingLeft;
                if (z3) {
                    paddingLeft -= measuredWidth;
                }
                this.f239n.setVisibility(z3 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f238m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i6 = layoutParams.width;
            int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i6 >= 0) {
                paddingLeft = Math.min(i6, paddingLeft);
            }
            int i8 = layoutParams.height;
            int i9 = i8 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i8 >= 0) {
                iMin = Math.min(i8, iMin);
            }
            this.f238m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(iMin, i9));
        }
        if (this.f230e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            int measuredHeight = getChildAt(i11).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i10) {
                i10 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i10);
    }

    public void setContentHeight(int i4) {
        this.f230e = i4;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f238m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f238m = view;
        if (view != null && (linearLayout = this.f239n) != null) {
            removeView(linearLayout);
            this.f239n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f235j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f234i = charSequence;
        d();
        w0.m(this, charSequence);
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.f244s) {
            requestLayout();
        }
        this.f244s = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
