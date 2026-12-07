package f;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.b4;
import k.t1;
import k0.i1;
import k0.j1;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends g2.j implements k.f {
    public static final AccelerateInterpolator D = new AccelerateInterpolator();
    public static final DecelerateInterpolator E = new DecelerateInterpolator();
    public final v0 A;
    public final v0 B;
    public final r0 C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f1530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f1531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionBarOverlayLayout f1532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContainer f1533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t1 f1534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ActionBarContextView f1535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f1536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w0 f1538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public w0 f1539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i.b f1540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f1542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i.n f1548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1550z;

    public x0(Activity activity, boolean z3) {
        new ArrayList();
        this.f1542r = new ArrayList();
        this.f1543s = 0;
        int i4 = 1;
        this.f1544t = true;
        this.f1547w = true;
        this.A = new v0(this, 0);
        this.B = new v0(this, i4);
        this.C = new r0(i4, this);
        View decorView = activity.getWindow().getDecorView();
        R0(decorView);
        if (z3) {
            return;
        }
        this.f1536l = decorView.findViewById(R.id.content);
    }

    public final void P0(boolean z3) {
        j1 j1VarL;
        j1 j1VarL2;
        if (z3) {
            if (!this.f1546v) {
                this.f1546v = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1532h;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                V0(false);
            }
        } else if (this.f1546v) {
            this.f1546v = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f1532h;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            V0(false);
        }
        ActionBarContainer actionBarContainer = this.f1533i;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        if (!k0.i0.c(actionBarContainer)) {
            if (z3) {
                ((b4) this.f1534j).f2640a.setVisibility(4);
                this.f1535k.setVisibility(0);
                return;
            } else {
                ((b4) this.f1534j).f2640a.setVisibility(0);
                this.f1535k.setVisibility(8);
                return;
            }
        }
        if (z3) {
            b4 b4Var = (b4) this.f1534j;
            j1VarL = k0.w0.a(b4Var.f2640a);
            j1VarL.a(0.0f);
            j1VarL.c(100L);
            j1VarL.d(new i.m(b4Var, 4));
            j1VarL2 = this.f1535k.l(0, 200L);
        } else {
            b4 b4Var2 = (b4) this.f1534j;
            j1 j1VarA = k0.w0.a(b4Var2.f2640a);
            j1VarA.a(1.0f);
            j1VarA.c(200L);
            j1VarA.d(new i.m(b4Var2, 0));
            j1VarL = this.f1535k.l(8, 100L);
            j1VarL2 = j1VarA;
        }
        i.n nVar = new i.n();
        ArrayList arrayList = nVar.f2244a;
        arrayList.add(j1VarL);
        View view = (View) j1VarL.f3072a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) j1VarL2.f3072a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(j1VarL2);
        nVar.b();
    }

    public final Context Q0() {
        if (this.f1531g == null) {
            TypedValue typedValue = new TypedValue();
            this.f1530f.getTheme().resolveAttribute(top.niunaijun.blackbox.R.attr.actionBarWidgetTheme, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                this.f1531g = new ContextThemeWrapper(this.f1530f, i4);
            } else {
                this.f1531g = this.f1530f;
            }
        }
        return this.f1531g;
    }

    public final void R0(View view) {
        t1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(top.niunaijun.blackbox.R.id.decor_content_parent);
        this.f1532h = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(top.niunaijun.blackbox.R.id.action_bar);
        if (callbackFindViewById instanceof t1) {
            wrapper = (t1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f1534j = wrapper;
        this.f1535k = (ActionBarContextView) view.findViewById(top.niunaijun.blackbox.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(top.niunaijun.blackbox.R.id.action_bar_container);
        this.f1533i = actionBarContainer;
        t1 t1Var = this.f1534j;
        if (t1Var == null || this.f1535k == null || actionBarContainer == null) {
            throw new IllegalStateException(x0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((b4) t1Var).f2640a.getContext();
        this.f1530f = context;
        if ((((b4) this.f1534j).f2641b & 4) != 0) {
            this.f1537m = true;
        }
        int i4 = context.getApplicationInfo().targetSdkVersion;
        this.f1534j.getClass();
        T0(context.getResources().getBoolean(top.niunaijun.blackbox.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f1530f.obtainStyledAttributes(null, e.a.f1322a, top.niunaijun.blackbox.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f1532h;
            if (!actionBarOverlayLayout2.f253h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f1550z = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f1533i;
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.l0.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void S0(boolean z3) {
        if (this.f1537m) {
            return;
        }
        int i4 = z3 ? 4 : 0;
        b4 b4Var = (b4) this.f1534j;
        int i5 = b4Var.f2641b;
        this.f1537m = true;
        b4Var.a((i4 & 4) | (i5 & (-5)));
    }

    public final void T0(boolean z3) {
        if (z3) {
            this.f1533i.setTabContainer(null);
            ((b4) this.f1534j).getClass();
        } else {
            ((b4) this.f1534j).getClass();
            this.f1533i.setTabContainer(null);
        }
        this.f1534j.getClass();
        ((b4) this.f1534j).f2640a.setCollapsible(false);
        this.f1532h.setHasNonEmbeddedTabs(false);
    }

    public final void U0(CharSequence charSequence) {
        b4 b4Var = (b4) this.f1534j;
        if (b4Var.f2646g) {
            return;
        }
        b4Var.f2647h = charSequence;
        if ((b4Var.f2641b & 8) != 0) {
            Toolbar toolbar = b4Var.f2640a;
            toolbar.setTitle(charSequence);
            if (b4Var.f2646g) {
                k0.w0.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void V0(boolean z3) {
        boolean z4 = this.f1546v || !this.f1545u;
        final r0 r0Var = this.C;
        View view = this.f1536l;
        if (!z4) {
            if (this.f1547w) {
                this.f1547w = false;
                i.n nVar = this.f1548x;
                if (nVar != null) {
                    nVar.a();
                }
                int i4 = this.f1543s;
                v0 v0Var = this.A;
                if (i4 != 0 || (!this.f1549y && !z3)) {
                    v0Var.a();
                    return;
                }
                this.f1533i.setAlpha(1.0f);
                this.f1533i.setTransitioning(true);
                i.n nVar2 = new i.n();
                float f4 = -this.f1533i.getHeight();
                if (z3) {
                    int[] iArr = {0, 0};
                    this.f1533i.getLocationInWindow(iArr);
                    f4 -= iArr[1];
                }
                j1 j1VarA = k0.w0.a(this.f1533i);
                j1VarA.e(f4);
                final View view2 = (View) j1VarA.f3072a.get();
                if (view2 != null) {
                    i1.a(view2.animate(), r0Var != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: k0.g1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((f.x0) this.f3061a.f1508b).f1533i.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z5 = nVar2.f2248e;
                ArrayList arrayList = nVar2.f2244a;
                if (!z5) {
                    arrayList.add(j1VarA);
                }
                if (this.f1544t && view != null) {
                    j1 j1VarA2 = k0.w0.a(view);
                    j1VarA2.e(f4);
                    if (!nVar2.f2248e) {
                        arrayList.add(j1VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = D;
                boolean z6 = nVar2.f2248e;
                if (!z6) {
                    nVar2.f2246c = accelerateInterpolator;
                }
                if (!z6) {
                    nVar2.f2245b = 250L;
                }
                if (!z6) {
                    nVar2.f2247d = v0Var;
                }
                this.f1548x = nVar2;
                nVar2.b();
                return;
            }
            return;
        }
        if (this.f1547w) {
            return;
        }
        this.f1547w = true;
        i.n nVar3 = this.f1548x;
        if (nVar3 != null) {
            nVar3.a();
        }
        this.f1533i.setVisibility(0);
        int i5 = this.f1543s;
        v0 v0Var2 = this.B;
        if (i5 == 0 && (this.f1549y || z3)) {
            this.f1533i.setTranslationY(0.0f);
            float f5 = -this.f1533i.getHeight();
            if (z3) {
                int[] iArr2 = {0, 0};
                this.f1533i.getLocationInWindow(iArr2);
                f5 -= iArr2[1];
            }
            this.f1533i.setTranslationY(f5);
            i.n nVar4 = new i.n();
            j1 j1VarA3 = k0.w0.a(this.f1533i);
            j1VarA3.e(0.0f);
            final View view3 = (View) j1VarA3.f3072a.get();
            if (view3 != null) {
                i1.a(view3.animate(), r0Var != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: k0.g1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((f.x0) this.f3061a.f1508b).f1533i.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z7 = nVar4.f2248e;
            ArrayList arrayList2 = nVar4.f2244a;
            if (!z7) {
                arrayList2.add(j1VarA3);
            }
            if (this.f1544t && view != null) {
                view.setTranslationY(f5);
                j1 j1VarA4 = k0.w0.a(view);
                j1VarA4.e(0.0f);
                if (!nVar4.f2248e) {
                    arrayList2.add(j1VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = E;
            boolean z8 = nVar4.f2248e;
            if (!z8) {
                nVar4.f2246c = decelerateInterpolator;
            }
            if (!z8) {
                nVar4.f2245b = 250L;
            }
            if (!z8) {
                nVar4.f2247d = v0Var2;
            }
            this.f1548x = nVar4;
            nVar4.b();
        } else {
            this.f1533i.setAlpha(1.0f);
            this.f1533i.setTranslationY(0.0f);
            if (this.f1544t && view != null) {
                view.setTranslationY(0.0f);
            }
            v0Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1532h;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.j0.c(actionBarOverlayLayout);
        }
    }

    public x0(Dialog dialog) {
        new ArrayList();
        this.f1542r = new ArrayList();
        this.f1543s = 0;
        int i4 = 1;
        this.f1544t = true;
        this.f1547w = true;
        this.A = new v0(this, 0);
        this.B = new v0(this, i4);
        this.C = new r0(i4, this);
        R0(dialog.getWindow().getDecorView());
    }
}
