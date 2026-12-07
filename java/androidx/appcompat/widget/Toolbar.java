package androidx.appcompat.widget;

import a.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.x;
import d3.g;
import i.l;
import j.o;
import j.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.a4;
import k.b4;
import k.c0;
import k.e0;
import k.i1;
import k.i4;
import k.m;
import k.t1;
import k.u3;
import k.v3;
import k.w3;
import k.x3;
import k.y3;
import k.z2;
import k.z3;
import k0.f0;
import k0.g0;
import k0.i0;
import k0.n;
import k0.w0;
import k3.p;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final f.c G;
    public ArrayList H;
    public final v3 I;
    public b4 J;
    public m K;
    public x3 L;
    public boolean M;
    public OnBackInvokedCallback N;
    public OnBackInvokedDispatcher O;
    public boolean P;
    public final k Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i1 f320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i1 f321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c0 f326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f334p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z2 f338t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f339u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f340v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f344z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i4 = 0; i4 < menu.size(); i4++) {
            arrayList.add(menu.getItem(i4));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new l(getContext());
    }

    public static y3 h() {
        y3 y3Var = new y3(-2, -2);
        y3Var.f2993b = 0;
        y3Var.f1357a = 8388627;
        return y3Var;
    }

    public static y3 i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof y3) {
            y3 y3Var = (y3) layoutParams;
            y3 y3Var2 = new y3(y3Var);
            y3Var2.f2993b = 0;
            y3Var2.f2993b = y3Var.f2993b;
            return y3Var2;
        }
        if (layoutParams instanceof f.a) {
            y3 y3Var3 = new y3((f.a) layoutParams);
            y3Var3.f2993b = 0;
            return y3Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            y3 y3Var4 = new y3(layoutParams);
            y3Var4.f2993b = 0;
            return y3Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        y3 y3Var5 = new y3(marginLayoutParams);
        y3Var5.f2993b = 0;
        ((ViewGroup.MarginLayoutParams) y3Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) y3Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) y3Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) y3Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return y3Var5;
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return n.b(marginLayoutParams) + n.c(marginLayoutParams);
    }

    public static int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i4) {
        WeakHashMap weakHashMap = w0.f3122a;
        boolean z3 = g0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, g0.d(this));
        arrayList.clear();
        if (!z3) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                y3 y3Var = (y3) childAt.getLayoutParams();
                if (y3Var.f2993b == 0 && u(childAt) && j(y3Var.f1357a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt2 = getChildAt(i6);
            y3 y3Var2 = (y3) childAt2.getLayoutParams();
            if (y3Var2.f2993b == 0 && u(childAt2) && j(y3Var2.f1357a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z3) {
        y3 y3VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            y3VarI = h();
        } else {
            y3VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (y3) layoutParams;
        }
        y3VarI.f2993b = 1;
        if (!z3 || this.f327i == null) {
            addView(view, y3VarI);
        } else {
            view.setLayoutParams(y3VarI);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.f326h == null) {
            c0 c0Var = new c0(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f326h = c0Var;
            c0Var.setImageDrawable(this.f324f);
            this.f326h.setContentDescription(this.f325g);
            y3 y3VarH = h();
            y3VarH.f1357a = (this.f332n & 112) | 8388611;
            y3VarH.f2993b = 2;
            this.f326h.setLayoutParams(y3VarH);
            this.f326h.setOnClickListener(new f.b(1, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof y3);
    }

    public final void d() {
        if (this.f338t == null) {
            z2 z2Var = new z2();
            z2Var.f3004a = 0;
            z2Var.f3005b = 0;
            z2Var.f3006c = Integer.MIN_VALUE;
            z2Var.f3007d = Integer.MIN_VALUE;
            z2Var.f3008e = 0;
            z2Var.f3009f = 0;
            z2Var.f3010g = false;
            z2Var.f3011h = false;
            this.f338t = z2Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f319a;
        if (actionMenuView.f272p == null) {
            o oVar = (o) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new x3(this);
            }
            this.f319a.setExpandedActionViewsExclusive(true);
            oVar.b(this.L, this.f328j);
            v();
        }
    }

    public final void f() {
        if (this.f319a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f319a = actionMenuView;
            actionMenuView.setPopupTheme(this.f329k);
            this.f319a.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.f319a;
            v3 v3Var = new v3(this);
            actionMenuView2.f277u = null;
            actionMenuView2.f278v = v3Var;
            y3 y3VarH = h();
            y3VarH.f1357a = (this.f332n & 112) | 8388613;
            this.f319a.setLayoutParams(y3VarH);
            b(this.f319a, false);
        }
    }

    public final void g() {
        if (this.f322d == null) {
            this.f322d = new c0(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            y3 y3VarH = h();
            y3VarH.f1357a = (this.f332n & 112) | 8388611;
            this.f322d.setLayoutParams(y3VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        c0 c0Var = this.f326h;
        if (c0Var != null) {
            return c0Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        c0 c0Var = this.f326h;
        if (c0Var != null) {
            return c0Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        z2 z2Var = this.f338t;
        if (z2Var != null) {
            return z2Var.f3010g ? z2Var.f3004a : z2Var.f3005b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f340v;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        z2 z2Var = this.f338t;
        if (z2Var != null) {
            return z2Var.f3004a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        z2 z2Var = this.f338t;
        if (z2Var != null) {
            return z2Var.f3005b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        z2 z2Var = this.f338t;
        if (z2Var != null) {
            return z2Var.f3010g ? z2Var.f3005b : z2Var.f3004a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f339u;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        o oVar;
        ActionMenuView actionMenuView = this.f319a;
        return (actionMenuView == null || (oVar = actionMenuView.f272p) == null || !oVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f340v, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = w0.f3122a;
        return g0.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = w0.f3122a;
        return g0.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f339u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        e0 e0Var = this.f323e;
        if (e0Var != null) {
            return e0Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        e0 e0Var = this.f323e;
        if (e0Var != null) {
            return e0Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f319a.getMenu();
    }

    public View getNavButtonView() {
        return this.f322d;
    }

    public CharSequence getNavigationContentDescription() {
        c0 c0Var = this.f322d;
        if (c0Var != null) {
            return c0Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        c0 c0Var = this.f322d;
        if (c0Var != null) {
            return c0Var.getDrawable();
        }
        return null;
    }

    public m getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f319a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f328j;
    }

    public int getPopupTheme() {
        return this.f329k;
    }

    public CharSequence getSubtitle() {
        return this.f343y;
    }

    public final TextView getSubtitleTextView() {
        return this.f321c;
    }

    public CharSequence getTitle() {
        return this.f342x;
    }

    public int getTitleMarginBottom() {
        return this.f337s;
    }

    public int getTitleMarginEnd() {
        return this.f335q;
    }

    public int getTitleMarginStart() {
        return this.f334p;
    }

    public int getTitleMarginTop() {
        return this.f336r;
    }

    public final TextView getTitleTextView() {
        return this.f320b;
    }

    public t1 getWrapper() {
        Drawable drawable;
        if (this.J == null) {
            b4 b4Var = new b4();
            b4Var.f2653n = 0;
            b4Var.f2640a = this;
            b4Var.f2647h = getTitle();
            b4Var.f2648i = getSubtitle();
            b4Var.f2646g = b4Var.f2647h != null;
            b4Var.f2645f = getNavigationIcon();
            f.c cVarW = f.c.w(getContext(), null, e.a.f1322a, R.attr.actionBarStyle);
            b4Var.f2654o = cVarW.m(15);
            CharSequence charSequenceT = cVarW.t(27);
            if (!TextUtils.isEmpty(charSequenceT)) {
                b4Var.f2646g = true;
                b4Var.f2647h = charSequenceT;
                if ((b4Var.f2641b & 8) != 0) {
                    Toolbar toolbar = b4Var.f2640a;
                    toolbar.setTitle(charSequenceT);
                    if (b4Var.f2646g) {
                        w0.m(toolbar.getRootView(), charSequenceT);
                    }
                }
            }
            CharSequence charSequenceT2 = cVarW.t(25);
            if (!TextUtils.isEmpty(charSequenceT2)) {
                b4Var.f2648i = charSequenceT2;
                if ((b4Var.f2641b & 8) != 0) {
                    setSubtitle(charSequenceT2);
                }
            }
            Drawable drawableM = cVarW.m(20);
            if (drawableM != null) {
                b4Var.f2644e = drawableM;
                b4Var.c();
            }
            Drawable drawableM2 = cVarW.m(17);
            if (drawableM2 != null) {
                b4Var.f2643d = drawableM2;
                b4Var.c();
            }
            if (b4Var.f2645f == null && (drawable = b4Var.f2654o) != null) {
                b4Var.f2645f = drawable;
                int i4 = b4Var.f2641b & 4;
                Toolbar toolbar2 = b4Var.f2640a;
                if (i4 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            b4Var.a(cVarW.p(10, 0));
            int iR = cVarW.r(9, 0);
            if (iR != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(iR, (ViewGroup) this, false);
                View view = b4Var.f2642c;
                if (view != null && (b4Var.f2641b & 16) != 0) {
                    removeView(view);
                }
                b4Var.f2642c = viewInflate;
                if (viewInflate != null && (b4Var.f2641b & 16) != 0) {
                    addView(viewInflate);
                }
                b4Var.a(b4Var.f2641b | 16);
            }
            int layoutDimension = ((TypedArray) cVarW.f1371c).getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int iK = cVarW.k(7, -1);
            int iK2 = cVarW.k(3, -1);
            if (iK >= 0 || iK2 >= 0) {
                int iMax = Math.max(iK, 0);
                int iMax2 = Math.max(iK2, 0);
                d();
                this.f338t.a(iMax, iMax2);
            }
            int iR2 = cVarW.r(28, 0);
            if (iR2 != 0) {
                Context context = getContext();
                this.f330l = iR2;
                i1 i1Var = this.f320b;
                if (i1Var != null) {
                    i1Var.setTextAppearance(context, iR2);
                }
            }
            int iR3 = cVarW.r(26, 0);
            if (iR3 != 0) {
                Context context2 = getContext();
                this.f331m = iR3;
                i1 i1Var2 = this.f321c;
                if (i1Var2 != null) {
                    i1Var2.setTextAppearance(context2, iR3);
                }
            }
            int iR4 = cVarW.r(22, 0);
            if (iR4 != 0) {
                setPopupTheme(iR4);
            }
            cVarW.x();
            if (R.string.abc_action_bar_up_description != b4Var.f2653n) {
                b4Var.f2653n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i5 = b4Var.f2653n;
                    b4Var.f2649j = i5 != 0 ? getContext().getString(i5) : null;
                    b4Var.b();
                }
            }
            b4Var.f2649j = getNavigationContentDescription();
            setNavigationOnClickListener(new k.c(b4Var));
            this.J = b4Var;
        }
        return this.J;
    }

    public final int j(int i4) {
        WeakHashMap weakHashMap = w0.f3122a;
        int iD = g0.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, iD) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iD == 1 ? 5 : 3;
    }

    public final int k(View view, int i4) {
        y3 y3Var = (y3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int i6 = y3Var.f1357a & 112;
        if (i6 != 16 && i6 != 48 && i6 != 80) {
            i6 = this.f341w & 112;
        }
        if (i6 == 48) {
            return getPaddingTop() - i5;
        }
        if (i6 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) y3Var).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) y3Var).topMargin;
        if (iMax < i7) {
            iMax = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) y3Var).bottomMargin;
            if (i8 < i9) {
                iMax = Math.max(0, iMax - (i9 - i8));
            }
        }
        return paddingTop + iMax;
    }

    public void n(int i4) {
        getMenuInflater().inflate(i4, getMenu());
    }

    public final void o() {
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.G.f1371c).iterator();
        if (it2.hasNext()) {
            x.q(it2.next());
            throw null;
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.Q);
        v();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0281  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293 A[LOOP:0: B:104:0x0291->B:105:0x0293, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02af A[LOOP:1: B:107:0x02ad->B:108:0x02af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ce A[LOOP:2: B:110:0x02cc->B:111:0x02ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x030f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0311  */
    /* JADX WARN: Code duplicated, block: B:117:0x0315  */
    /* JADX WARN: Code duplicated, block: B:120:0x031c A[LOOP:3: B:119:0x031a->B:120:0x031c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:89:0x0217  */
    /* JADX WARN: Code duplicated, block: B:90:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0223  */
    /* JADX WARN: Code duplicated, block: B:96:0x0236  */
    /* JADX WARN: Code duplicated, block: B:97:0x0259  */
    /* JADX WARN: Code duplicated, block: B:99:0x025c  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        i1 i1Var;
        i1 i1Var2;
        y3 y3Var;
        y3 y3Var2;
        boolean z4;
        int i8;
        int i9;
        int paddingTop;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iMax2;
        int i16;
        int i17;
        int i18;
        int i19;
        ArrayList arrayList;
        int size;
        int iQ2;
        int i20;
        int i21;
        int size2;
        int i22;
        int i23;
        int size3;
        int i24;
        int i25;
        int measuredWidth;
        int i26;
        int i27;
        int i28;
        int size4;
        WeakHashMap weakHashMap = w0.f3122a;
        boolean z5 = g0.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = f0.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i7 - i5) : 0;
        if (u(this.f322d)) {
            if (z5) {
                iR = r(this.f322d, i29, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(this.f322d, paddingLeft, iMin2, iArr);
            }
            if (u(this.f326h)) {
                if (z5) {
                    iR = r(this.f326h, iR, iMin2, iArr);
                } else {
                    iQ = q(this.f326h, iQ, iMin2, iArr);
                }
            }
            if (u(this.f319a)) {
                if (z5) {
                    iQ = q(this.f319a, iQ, iMin2, iArr);
                } else {
                    iR = r(this.f319a, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i29 - currentContentInsetRight);
            if (u(this.f327i)) {
                if (z5) {
                    iMin = r(this.f327i, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f327i, iMax, iMin2, iArr);
                }
            }
            if (u(this.f323e)) {
                if (z5) {
                    iMin = r(this.f323e, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f323e, iMax, iMin2, iArr);
                }
            }
            zU = u(this.f320b);
            zU2 = u(this.f321c);
            if (zU) {
                y3 y3Var3 = (y3) this.f320b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) y3Var3).bottomMargin + this.f320b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y3Var3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                y3 y3Var4 = (y3) this.f321c.getLayoutParams();
                measuredHeight += this.f321c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y3Var4).topMargin + ((ViewGroup.MarginLayoutParams) y3Var4).bottomMargin;
            }
            if (!zU || zU2) {
                if (zU) {
                    i1Var = this.f320b;
                } else {
                    i1Var = this.f321c;
                }
                if (zU2) {
                    i1Var2 = this.f321c;
                } else {
                    i1Var2 = this.f320b;
                }
                y3Var = (y3) i1Var.getLayoutParams();
                y3Var2 = (y3) i1Var2.getLayoutParams();
                z4 = (!zU && this.f320b.getMeasuredWidth() > 0) || (zU2 && this.f321c.getMeasuredWidth() > 0);
                i8 = this.f341w & 112;
                i9 = paddingLeft;
                if (i8 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
                } else if (i8 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i16 = ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
                    if (iMax2 < i16) {
                        iMax2 = i16;
                    } else {
                        i17 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i18 = ((ViewGroup.MarginLayoutParams) y3Var).bottomMargin;
                        i19 = this.f337s;
                        if (i17 < i18 + i19) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin + i19) - i17));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin) - this.f337s) - measuredHeight;
                }
                if (z5) {
                    if (z4) {
                        i13 = this.f334p;
                    } else {
                        i13 = 0;
                    }
                    int i30 = i13 - iArr[1];
                    iMin -= Math.max(0, i30);
                    iArr[1] = Math.max(0, -i30);
                    if (zU) {
                        y3 y3Var5 = (y3) this.f320b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f320b.getMeasuredWidth();
                        int measuredHeight2 = this.f320b.getMeasuredHeight() + paddingTop;
                        this.f320b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i14 = measuredWidth2 - this.f335q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) y3Var5).bottomMargin;
                    } else {
                        i14 = iMin;
                    }
                    if (zU2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                        this.f321c.layout(iMin - this.f321c.getMeasuredWidth(), i31, iMin, this.f321c.getMeasuredHeight() + i31);
                        i15 = iMin - this.f335q;
                    } else {
                        i15 = iMin;
                    }
                    if (z4) {
                        iMin = Math.min(i14, i15);
                    }
                } else {
                    if (z4) {
                        i10 = this.f334p;
                    } else {
                        i10 = 0;
                    }
                    int i32 = i10 - iArr[0];
                    iMax += Math.max(0, i32);
                    iArr[0] = Math.max(0, -i32);
                    if (zU) {
                        y3 y3Var6 = (y3) this.f320b.getLayoutParams();
                        int measuredWidth3 = this.f320b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f320b.getMeasuredHeight() + paddingTop;
                        this.f320b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i11 = measuredWidth3 + this.f335q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) y3Var6).bottomMargin;
                    } else {
                        i11 = iMax;
                    }
                    if (zU2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f321c.getMeasuredWidth() + iMax;
                        this.f321c.layout(iMax, i33, measuredWidth4, this.f321c.getMeasuredHeight() + i33);
                        i12 = measuredWidth4 + this.f335q;
                    } else {
                        i12 = iMax;
                    }
                    if (z4) {
                        iMax = Math.max(i11, i12);
                    }
                }
            } else {
                i9 = paddingLeft;
                iMin2 = iMin2;
            }
            arrayList = this.D;
            a(arrayList, 3);
            size = arrayList.size();
            iQ2 = iMax;
            for (i20 = 0; i20 < size; i20++) {
                iQ2 = q((View) arrayList.get(i20), iQ2, iMin2, iArr);
            }
            i21 = iMin2;
            a(arrayList, 5);
            size2 = arrayList.size();
            for (i22 = 0; i22 < size2; i22++) {
                iMin = r((View) arrayList.get(i22), iMin, i21, iArr);
            }
            a(arrayList, 1);
            int i34 = iArr[0];
            i23 = iArr[1];
            size3 = arrayList.size();
            i24 = i34;
            i25 = 0;
            measuredWidth = 0;
            while (i25 < size3) {
                View view = (View) arrayList.get(i25);
                y3 y3Var7 = (y3) view.getLayoutParams();
                int i35 = ((ViewGroup.MarginLayoutParams) y3Var7).leftMargin - i24;
                int i36 = ((ViewGroup.MarginLayoutParams) y3Var7).rightMargin - i23;
                int iMax3 = Math.max(0, i35);
                int iMax4 = Math.max(0, i36);
                int iMax5 = Math.max(0, -i35);
                int iMax6 = Math.max(0, -i36);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i25++;
                i23 = iMax6;
                i24 = iMax5;
            }
            i27 = ((((width - i9) - paddingRight) / 2) + i9) - (measuredWidth / 2);
            i28 = measuredWidth + i27;
            if (i27 >= iQ2) {
                if (i28 > iMin) {
                    iQ2 = i27 - (i28 - iMin);
                } else {
                    iQ2 = i27;
                }
            }
            size4 = arrayList.size();
            for (i26 = 0; i26 < size4; i26++) {
                iQ2 = q((View) arrayList.get(i26), iQ2, i21, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i29;
        if (u(this.f326h)) {
            if (z5) {
                iR = r(this.f326h, iR, iMin2, iArr);
            } else {
                iQ = q(this.f326h, iQ, iMin2, iArr);
            }
        }
        if (u(this.f319a)) {
            if (z5) {
                iQ = q(this.f319a, iQ, iMin2, iArr);
            } else {
                iR = r(this.f319a, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i29 - currentContentInsetRight2);
        if (u(this.f327i)) {
            if (z5) {
                iMin = r(this.f327i, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f327i, iMax, iMin2, iArr);
            }
        }
        if (u(this.f323e)) {
            if (z5) {
                iMin = r(this.f323e, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f323e, iMax, iMin2, iArr);
            }
        }
        zU = u(this.f320b);
        zU2 = u(this.f321c);
        if (zU) {
            y3 y3Var8 = (y3) this.f320b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) y3Var8).bottomMargin + this.f320b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y3Var8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            y3 y3Var9 = (y3) this.f321c.getLayoutParams();
            measuredHeight += this.f321c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y3Var9).topMargin + ((ViewGroup.MarginLayoutParams) y3Var9).bottomMargin;
        }
        if (zU) {
            if (zU) {
                i1Var = this.f320b;
            } else {
                i1Var = this.f321c;
            }
            if (zU2) {
                i1Var2 = this.f321c;
            } else {
                i1Var2 = this.f320b;
            }
            y3Var = (y3) i1Var.getLayoutParams();
            y3Var2 = (y3) i1Var2.getLayoutParams();
            if (zU) {
            }
            i8 = this.f341w & 112;
            i9 = paddingLeft;
            if (i8 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
            } else if (i8 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i16 = ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
                if (iMax2 < i16) {
                    iMax2 = i16;
                } else {
                    i17 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) y3Var).bottomMargin;
                    i19 = this.f337s;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin) - this.f337s) - measuredHeight;
            }
            if (z5) {
                if (z4) {
                    i13 = this.f334p;
                } else {
                    i13 = 0;
                }
                int i37 = i13 - iArr[1];
                iMin -= Math.max(0, i37);
                iArr[1] = Math.max(0, -i37);
                if (zU) {
                    y3 y3Var10 = (y3) this.f320b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f320b.getMeasuredWidth();
                    int measuredHeight4 = this.f320b.getMeasuredHeight() + paddingTop;
                    this.f320b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i14 = measuredWidth5 - this.f335q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) y3Var10).bottomMargin;
                } else {
                    i14 = iMin;
                }
                if (zU2) {
                    int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                    this.f321c.layout(iMin - this.f321c.getMeasuredWidth(), i38, iMin, this.f321c.getMeasuredHeight() + i38);
                    i15 = iMin - this.f335q;
                } else {
                    i15 = iMin;
                }
                if (z4) {
                    iMin = Math.min(i14, i15);
                }
            } else {
                if (z4) {
                    i10 = this.f334p;
                } else {
                    i10 = 0;
                }
                int i39 = i10 - iArr[0];
                iMax += Math.max(0, i39);
                iArr[0] = Math.max(0, -i39);
                if (zU) {
                    y3 y3Var11 = (y3) this.f320b.getLayoutParams();
                    int measuredWidth6 = this.f320b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f320b.getMeasuredHeight() + paddingTop;
                    this.f320b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i11 = measuredWidth6 + this.f335q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) y3Var11).bottomMargin;
                } else {
                    i11 = iMax;
                }
                if (zU2) {
                    int i310 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f321c.getMeasuredWidth() + iMax;
                    this.f321c.layout(iMax, i310, measuredWidth7, this.f321c.getMeasuredHeight() + i310);
                    i12 = measuredWidth7 + this.f335q;
                } else {
                    i12 = iMax;
                }
                if (z4) {
                    iMax = Math.max(i11, i12);
                }
            }
        } else {
            if (zU) {
                i1Var = this.f320b;
            } else {
                i1Var = this.f321c;
            }
            if (zU2) {
                i1Var2 = this.f321c;
            } else {
                i1Var2 = this.f320b;
            }
            y3Var = (y3) i1Var.getLayoutParams();
            y3Var2 = (y3) i1Var2.getLayoutParams();
            if (zU) {
            }
            i8 = this.f341w & 112;
            i9 = paddingLeft;
            if (i8 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
            } else if (i8 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i16 = ((ViewGroup.MarginLayoutParams) y3Var).topMargin + this.f336r;
                if (iMax2 < i16) {
                    iMax2 = i16;
                } else {
                    i17 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) y3Var).bottomMargin;
                    i19 = this.f337s;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) y3Var2).bottomMargin) - this.f337s) - measuredHeight;
            }
            if (z5) {
                if (z4) {
                    i13 = this.f334p;
                } else {
                    i13 = 0;
                }
                int i311 = i13 - iArr[1];
                iMin -= Math.max(0, i311);
                iArr[1] = Math.max(0, -i311);
                if (zU) {
                    y3 y3Var12 = (y3) this.f320b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f320b.getMeasuredWidth();
                    int measuredHeight6 = this.f320b.getMeasuredHeight() + paddingTop;
                    this.f320b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i14 = measuredWidth8 - this.f335q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) y3Var12).bottomMargin;
                } else {
                    i14 = iMin;
                }
                if (zU2) {
                    int i312 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                    this.f321c.layout(iMin - this.f321c.getMeasuredWidth(), i312, iMin, this.f321c.getMeasuredHeight() + i312);
                    i15 = iMin - this.f335q;
                } else {
                    i15 = iMin;
                }
                if (z4) {
                    iMin = Math.min(i14, i15);
                }
            } else {
                if (z4) {
                    i10 = this.f334p;
                } else {
                    i10 = 0;
                }
                int i313 = i10 - iArr[0];
                iMax += Math.max(0, i313);
                iArr[0] = Math.max(0, -i313);
                if (zU) {
                    y3 y3Var13 = (y3) this.f320b.getLayoutParams();
                    int measuredWidth9 = this.f320b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f320b.getMeasuredHeight() + paddingTop;
                    this.f320b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i11 = measuredWidth9 + this.f335q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) y3Var13).bottomMargin;
                } else {
                    i11 = iMax;
                }
                if (zU2) {
                    int i314 = paddingTop + ((ViewGroup.MarginLayoutParams) ((y3) this.f321c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f321c.getMeasuredWidth() + iMax;
                    this.f321c.layout(iMax, i314, measuredWidth10, this.f321c.getMeasuredHeight() + i314);
                    i12 = measuredWidth10 + this.f335q;
                } else {
                    i12 = iMax;
                }
                if (z4) {
                    iMax = Math.max(i11, i12);
                }
            }
        }
        arrayList = this.D;
        a(arrayList, 3);
        size = arrayList.size();
        iQ2 = iMax;
        while (i20 < size) {
            iQ2 = q((View) arrayList.get(i20), iQ2, iMin2, iArr);
        }
        i21 = iMin2;
        a(arrayList, 5);
        size2 = arrayList.size();
        while (i22 < size2) {
            iMin = r((View) arrayList.get(i22), iMin, i21, iArr);
        }
        a(arrayList, 1);
        int i315 = iArr[0];
        i23 = iArr[1];
        size3 = arrayList.size();
        i24 = i315;
        i25 = 0;
        measuredWidth = 0;
        while (i25 < size3) {
            View view2 = (View) arrayList.get(i25);
            y3 y3Var14 = (y3) view2.getLayoutParams();
            int i316 = ((ViewGroup.MarginLayoutParams) y3Var14).leftMargin - i24;
            int i317 = ((ViewGroup.MarginLayoutParams) y3Var14).rightMargin - i23;
            int iMax7 = Math.max(0, i316);
            int iMax8 = Math.max(0, i317);
            int iMax9 = Math.max(0, -i316);
            int iMax10 = Math.max(0, -i317);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i25++;
            i23 = iMax10;
            i24 = iMax9;
        }
        i27 = ((((width - i9) - paddingRight) / 2) + i9) - (measuredWidth / 2);
        i28 = measuredWidth + i27;
        if (i27 >= iQ2) {
            if (i28 > iMin) {
                iQ2 = i27 - (i28 - iMin);
            } else {
                iQ2 = i27;
            }
        }
        size4 = arrayList.size();
        while (i26 < size4) {
            iQ2 = q((View) arrayList.get(i26), iQ2, i21, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iM;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = i4.a(this);
        int i6 = !zA ? 1 : 0;
        int i7 = 0;
        if (u(this.f322d)) {
            t(this.f322d, i4, 0, i5, this.f333o);
            iL = l(this.f322d) + this.f322d.getMeasuredWidth();
            iMax = Math.max(0, m(this.f322d) + this.f322d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f322d.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f326h)) {
            t(this.f326h, i4, 0, i5, this.f333o);
            iL = l(this.f326h) + this.f326h.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f326h) + this.f326h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f326h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL);
        int iMax4 = Math.max(0, currentContentInsetStart - iL);
        int[] iArr = this.F;
        iArr[zA ? 1 : 0] = iMax4;
        if (u(this.f319a)) {
            t(this.f319a, i4, iMax3, i5, this.f333o);
            iL2 = l(this.f319a) + this.f319a.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f319a) + this.f319a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f319a.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = Math.max(currentContentInsetEnd, iL2) + iMax3;
        iArr[i6] = Math.max(0, currentContentInsetEnd - iL2);
        if (u(this.f327i)) {
            iMax5 += s(this.f327i, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, m(this.f327i) + this.f327i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f327i.getMeasuredState());
        }
        if (u(this.f323e)) {
            iMax5 += s(this.f323e, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, m(this.f323e) + this.f323e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f323e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((y3) childAt.getLayoutParams()).f2993b == 0 && u(childAt)) {
                iMax5 += s(childAt, i4, iMax5, i5, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i9 = this.f336r + this.f337s;
        int i10 = this.f334p + this.f335q;
        if (u(this.f320b)) {
            s(this.f320b, i4, iMax5 + i10, i5, i9, iArr);
            int iL3 = l(this.f320b) + this.f320b.getMeasuredWidth();
            iM = m(this.f320b) + this.f320b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f320b.getMeasuredState());
            iMax2 = iL3;
        } else {
            iM = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f321c)) {
            iMax2 = Math.max(iMax2, s(this.f321c, i4, iMax5 + i10, i5, iM + i9, iArr));
            iM += m(this.f321c) + this.f321c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f321c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16);
        if (!this.M) {
            i7 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i7 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof a4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a4 a4Var = (a4) parcelable;
        super.onRestoreInstanceState(a4Var.f4315c);
        ActionMenuView actionMenuView = this.f319a;
        o oVar = actionMenuView != null ? actionMenuView.f272p : null;
        int i4 = a4Var.f2633e;
        if (i4 != 0 && this.L != null && oVar != null && (menuItemFindItem = oVar.findItem(i4)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (a4Var.f2634f) {
            k kVar = this.Q;
            removeCallbacks(kVar);
            post(kVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        d();
        z2 z2Var = this.f338t;
        boolean z3 = i4 == 1;
        if (z3 == z2Var.f3010g) {
            return;
        }
        z2Var.f3010g = z3;
        if (!z2Var.f3011h) {
            z2Var.f3004a = z2Var.f3008e;
            z2Var.f3005b = z2Var.f3009f;
            return;
        }
        if (z3) {
            int i5 = z2Var.f3007d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = z2Var.f3008e;
            }
            z2Var.f3004a = i5;
            int i6 = z2Var.f3006c;
            if (i6 == Integer.MIN_VALUE) {
                i6 = z2Var.f3009f;
            }
            z2Var.f3005b = i6;
            return;
        }
        int i7 = z2Var.f3006c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = z2Var.f3008e;
        }
        z2Var.f3004a = i7;
        int i8 = z2Var.f3007d;
        if (i8 == Integer.MIN_VALUE) {
            i8 = z2Var.f3009f;
        }
        z2Var.f3005b = i8;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        m mVar;
        q qVar;
        a4 a4Var = new a4(super.onSaveInstanceState());
        x3 x3Var = this.L;
        if (x3Var != null && (qVar = x3Var.f2985b) != null) {
            a4Var.f2633e = qVar.f2456a;
        }
        ActionMenuView actionMenuView = this.f319a;
        a4Var.f2634f = (actionMenuView == null || (mVar = actionMenuView.f276t) == null || !mVar.f()) ? false : true;
        return a4Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public final int q(View view, int i4, int i5, int[] iArr) {
        y3 y3Var = (y3) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) y3Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i6) + i4;
        iArr[0] = Math.max(0, -i6);
        int iK = k(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) y3Var).rightMargin + iMax;
    }

    public final int r(View view, int i4, int i5, int[] iArr) {
        y3 y3Var = (y3) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) y3Var).rightMargin - iArr[1];
        int iMax = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int iK = k(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) y3Var).leftMargin);
    }

    public final int s(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i9) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + iMax + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z3) {
        if (this.P != z3) {
            this.P = z3;
            v();
        }
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(g.j(getContext(), i4));
    }

    public void setCollapsible(boolean z3) {
        this.M = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f340v) {
            this.f340v = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f339u) {
            this.f339u = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(g.j(getContext(), i4));
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(g.j(getContext(), i4));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f322d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(z3 z3Var) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f319a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.f329k != i4) {
            this.f329k = i4;
            if (i4 == 0) {
                this.f328j = getContext();
            } else {
                this.f328j = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitleMarginBottom(int i4) {
        this.f337s = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f335q = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f334p = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.f336r = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    public final void t(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = w3.a(this);
            x3 x3Var = this.L;
            boolean z3 = false;
            int i4 = 1;
            if (((x3Var == null || x3Var.f2985b == null) ? false : true) && onBackInvokedDispatcherA != null) {
                WeakHashMap weakHashMap = w0.f3122a;
                if (i0.b(this) && this.P) {
                    z3 = true;
                }
            }
            if (z3 && this.O == null) {
                if (this.N == null) {
                    this.N = w3.b(new u3(this, i4));
                }
                w3.c(onBackInvokedDispatcherA, this.N);
                this.O = onBackInvokedDispatcherA;
                return;
            }
            if (z3 || (onBackInvokedDispatcher = this.O) == null) {
                return;
            }
            w3.d(onBackInvokedDispatcher, this.N);
            this.O = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f341w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        this.G = new f.c(new u3(this, 0));
        this.H = new ArrayList();
        this.I = new v3(this);
        this.Q = new k(3, this);
        Context context2 = getContext();
        int[] iArr = e.a.f1345x;
        f.c cVarW = f.c.w(context2, attributeSet, iArr, R.attr.toolbarStyle);
        w0.k(this, context, iArr, attributeSet, (TypedArray) cVarW.f1371c, R.attr.toolbarStyle);
        this.f330l = cVarW.r(28, 0);
        this.f331m = cVarW.r(19, 0);
        this.f341w = ((TypedArray) cVarW.f1371c).getInteger(0, 8388627);
        this.f332n = ((TypedArray) cVarW.f1371c).getInteger(2, 48);
        int iK = cVarW.k(22, 0);
        iK = cVarW.u(27) ? cVarW.k(27, iK) : iK;
        this.f337s = iK;
        this.f336r = iK;
        this.f335q = iK;
        this.f334p = iK;
        int iK2 = cVarW.k(25, -1);
        if (iK2 >= 0) {
            this.f334p = iK2;
        }
        int iK3 = cVarW.k(24, -1);
        if (iK3 >= 0) {
            this.f335q = iK3;
        }
        int iK4 = cVarW.k(26, -1);
        if (iK4 >= 0) {
            this.f336r = iK4;
        }
        int iK5 = cVarW.k(23, -1);
        if (iK5 >= 0) {
            this.f337s = iK5;
        }
        this.f333o = cVarW.l(13, -1);
        int iK6 = cVarW.k(9, Integer.MIN_VALUE);
        int iK7 = cVarW.k(5, Integer.MIN_VALUE);
        int iL = cVarW.l(7, 0);
        int iL2 = cVarW.l(8, 0);
        d();
        z2 z2Var = this.f338t;
        z2Var.f3011h = false;
        if (iL != Integer.MIN_VALUE) {
            z2Var.f3008e = iL;
            z2Var.f3004a = iL;
        }
        if (iL2 != Integer.MIN_VALUE) {
            z2Var.f3009f = iL2;
            z2Var.f3005b = iL2;
        }
        if (iK6 != Integer.MIN_VALUE || iK7 != Integer.MIN_VALUE) {
            z2Var.a(iK6, iK7);
        }
        this.f339u = cVarW.k(10, Integer.MIN_VALUE);
        this.f340v = cVarW.k(6, Integer.MIN_VALUE);
        this.f324f = cVarW.m(4);
        this.f325g = cVarW.t(3);
        CharSequence charSequenceT = cVarW.t(21);
        if (!TextUtils.isEmpty(charSequenceT)) {
            setTitle(charSequenceT);
        }
        CharSequence charSequenceT2 = cVarW.t(18);
        if (!TextUtils.isEmpty(charSequenceT2)) {
            setSubtitle(charSequenceT2);
        }
        this.f328j = getContext();
        setPopupTheme(cVarW.r(17, 0));
        Drawable drawableM = cVarW.m(16);
        if (drawableM != null) {
            setNavigationIcon(drawableM);
        }
        CharSequence charSequenceT3 = cVarW.t(15);
        if (!TextUtils.isEmpty(charSequenceT3)) {
            setNavigationContentDescription(charSequenceT3);
        }
        Drawable drawableM2 = cVarW.m(11);
        if (drawableM2 != null) {
            setLogo(drawableM2);
        }
        CharSequence charSequenceT4 = cVarW.t(12);
        if (!TextUtils.isEmpty(charSequenceT4)) {
            setLogoDescription(charSequenceT4);
        }
        if (cVarW.u(29)) {
            setTitleTextColor(cVarW.j(29));
        }
        if (cVarW.u(20)) {
            setSubtitleTextColor(cVarW.j(20));
        }
        if (cVarW.u(14)) {
            n(cVarW.r(14, 0));
        }
        cVarW.x();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        y3 y3Var = new y3(context, attributeSet);
        y3Var.f1357a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f1323b);
        y3Var.f1357a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        y3Var.f2993b = 0;
        return y3Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        c0 c0Var = this.f326h;
        if (c0Var != null) {
            c0Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f326h.setImageDrawable(drawable);
        } else {
            c0 c0Var = this.f326h;
            if (c0Var != null) {
                c0Var.setImageDrawable(this.f324f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f323e == null) {
                this.f323e = new e0(getContext(), null, 0);
            }
            if (!p(this.f323e)) {
                b(this.f323e, true);
            }
        } else {
            e0 e0Var = this.f323e;
            if (e0Var != null && p(e0Var)) {
                removeView(this.f323e);
                this.E.remove(this.f323e);
            }
        }
        e0 e0Var2 = this.f323e;
        if (e0Var2 != null) {
            e0Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f323e == null) {
            this.f323e = new e0(getContext(), null, 0);
        }
        e0 e0Var = this.f323e;
        if (e0Var != null) {
            e0Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        c0 c0Var = this.f322d;
        if (c0Var != null) {
            c0Var.setContentDescription(charSequence);
            p.r(this.f322d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!p(this.f322d)) {
                b(this.f322d, true);
            }
        } else {
            c0 c0Var = this.f322d;
            if (c0Var != null && p(c0Var)) {
                removeView(this.f322d);
                this.E.remove(this.f322d);
            }
        }
        c0 c0Var2 = this.f322d;
        if (c0Var2 != null) {
            c0Var2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            i1 i1Var = this.f321c;
            if (i1Var != null && p(i1Var)) {
                removeView(this.f321c);
                this.E.remove(this.f321c);
            }
        } else {
            if (this.f321c == null) {
                Context context = getContext();
                i1 i1Var2 = new i1(context, null);
                this.f321c = i1Var2;
                i1Var2.setSingleLine();
                this.f321c.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f331m;
                if (i4 != 0) {
                    this.f321c.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f321c.setTextColor(colorStateList);
                }
            }
            if (!p(this.f321c)) {
                b(this.f321c, true);
            }
        }
        i1 i1Var3 = this.f321c;
        if (i1Var3 != null) {
            i1Var3.setText(charSequence);
        }
        this.f343y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        i1 i1Var = this.f321c;
        if (i1Var != null) {
            i1Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            i1 i1Var = this.f320b;
            if (i1Var != null && p(i1Var)) {
                removeView(this.f320b);
                this.E.remove(this.f320b);
            }
        } else {
            if (this.f320b == null) {
                Context context = getContext();
                i1 i1Var2 = new i1(context, null);
                this.f320b = i1Var2;
                i1Var2.setSingleLine();
                this.f320b.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f330l;
                if (i4 != 0) {
                    this.f320b.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.f344z;
                if (colorStateList != null) {
                    this.f320b.setTextColor(colorStateList);
                }
            }
            if (!p(this.f320b)) {
                b(this.f320b, true);
            }
        }
        i1 i1Var3 = this.f320b;
        if (i1Var3 != null) {
            i1Var3.setText(charSequence);
        }
        this.f342x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f344z = colorStateList;
        i1 i1Var = this.f320b;
        if (i1Var != null) {
            i1Var.setTextColor(colorStateList);
        }
    }
}
