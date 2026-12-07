package k;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j.o f2786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f2787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j.b0 f2788e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j.e0 f2791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f2792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2800q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f2802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public h f2803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j f2804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f2805v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2789f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2790g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseBooleanArray f2801r = new SparseBooleanArray();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f.r0 f2806w = new f.r0(4, this);

    public m(Context context) {
        this.f2784a = context;
        this.f2787d = LayoutInflater.from(context);
    }

    @Override // j.c0
    public final void a(j.o oVar, boolean z3) {
        c();
        h hVar = this.f2803t;
        if (hVar != null && hVar.b()) {
            hVar.f2348j.dismiss();
        }
        j.b0 b0Var = this.f2788e;
        if (b0Var != null) {
            b0Var.a(oVar, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(j.q qVar, View view, ViewGroup viewGroup) {
        View actionView = qVar.getActionView();
        if (actionView == null || qVar.e()) {
            j.d0 d0Var = view instanceof j.d0 ? (j.d0) view : (j.d0) this.f2787d.inflate(this.f2790g, viewGroup, false);
            d0Var.c(qVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) d0Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f2791h);
            if (this.f2805v == null) {
                this.f2805v = new i(this);
            }
            actionMenuItemView.setPopupCallback(this.f2805v);
            actionView = (View) d0Var;
        }
        actionView.setVisibility(qVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    public final boolean c() {
        Object obj;
        j jVar = this.f2804u;
        if (jVar != null && (obj = this.f2791h) != null) {
            ((View) obj).removeCallbacks(jVar);
            this.f2804u = null;
            return true;
        }
        h hVar = this.f2802s;
        if (hVar == null) {
            return false;
        }
        if (hVar.b()) {
            hVar.f2348j.dismiss();
        }
        return true;
    }

    @Override // j.c0
    public final /* bridge */ /* synthetic */ boolean d(j.q qVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.c0
    public final void e() {
        int size;
        int i4;
        ViewGroup viewGroup = (ViewGroup) this.f2791h;
        ArrayList arrayList = null;
        if (viewGroup != null) {
            j.o oVar = this.f2786c;
            if (oVar != null) {
                oVar.i();
                ArrayList arrayListL = this.f2786c.l();
                int size2 = arrayListL.size();
                i4 = 0;
                for (int i5 = 0; i5 < size2; i5++) {
                    j.q qVar = (j.q) arrayListL.get(i5);
                    if (qVar.f()) {
                        View childAt = viewGroup.getChildAt(i4);
                        j.q itemData = childAt instanceof j.d0 ? ((j.d0) childAt).getItemData() : null;
                        View viewB = b(qVar, childAt, viewGroup);
                        if (qVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.f2791h).addView(viewB, i4);
                        }
                        i4++;
                    }
                }
            } else {
                i4 = 0;
            }
            while (i4 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i4) == this.f2792i) {
                    i4++;
                } else {
                    viewGroup.removeViewAt(i4);
                }
            }
        }
        ((View) this.f2791h).requestLayout();
        j.o oVar2 = this.f2786c;
        if (oVar2 != null) {
            oVar2.i();
            ArrayList arrayList2 = oVar2.f2437i;
            int size3 = arrayList2.size();
            for (int i6 = 0; i6 < size3; i6++) {
                j.r rVar = ((j.q) arrayList2.get(i6)).A;
            }
        }
        j.o oVar3 = this.f2786c;
        if (oVar3 != null) {
            oVar3.i();
            arrayList = oVar3.f2438j;
        }
        if (!this.f2795l || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!((j.q) arrayList.get(0)).C))) {
            l lVar = this.f2792i;
            if (lVar != null) {
                Object parent = lVar.getParent();
                Object obj = this.f2791h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2792i);
                }
            }
        } else {
            if (this.f2792i == null) {
                this.f2792i = new l(this, this.f2784a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f2792i.getParent();
            if (viewGroup3 != this.f2791h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f2792i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2791h;
                l lVar2 = this.f2792i;
                actionMenuView.getClass();
                o oVarL = ActionMenuView.l();
                oVarL.f2848a = true;
                actionMenuView.addView(lVar2, oVarL);
            }
        }
        ((ActionMenuView) this.f2791h).setOverflowReserved(this.f2795l);
    }

    public final boolean f() {
        h hVar = this.f2802s;
        return hVar != null && hVar.b();
    }

    @Override // j.c0
    public final void g(Context context, j.o oVar) {
        this.f2785b = context;
        LayoutInflater.from(context);
        this.f2786c = oVar;
        Resources resources = context.getResources();
        if (!this.f2796m) {
            this.f2795l = true;
        }
        int i4 = 2;
        this.f2797n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
            i4 = 5;
        } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
            i4 = 4;
        } else if (i5 >= 360) {
            i4 = 3;
        }
        this.f2799p = i4;
        int measuredWidth = this.f2797n;
        if (this.f2795l) {
            if (this.f2792i == null) {
                l lVar = new l(this, this.f2784a);
                this.f2792i = lVar;
                if (this.f2794k) {
                    lVar.setImageDrawable(this.f2793j);
                    this.f2793j = null;
                    this.f2794k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2792i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2792i.getMeasuredWidth();
        } else {
            this.f2792i = null;
        }
        this.f2798o = measuredWidth;
        float f4 = resources.getDisplayMetrics().density;
    }

    @Override // j.c0
    public final boolean h() {
        int size;
        ArrayList arrayListL;
        int i4;
        boolean z3;
        j.o oVar = this.f2786c;
        if (oVar != null) {
            arrayListL = oVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i5 = this.f2799p;
        int i6 = this.f2798o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f2791h;
        int i7 = 0;
        boolean z4 = false;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i4 = 2;
            z3 = true;
            if (i7 >= size) {
                break;
            }
            j.q qVar = (j.q) arrayListL.get(i7);
            int i10 = qVar.f2480y;
            if ((i10 & 2) == 2) {
                i8++;
            } else if ((i10 & 1) == 1) {
                i9++;
            } else {
                z4 = true;
            }
            if (this.f2800q && qVar.C) {
                i5 = 0;
            }
            i7++;
        }
        if (this.f2795l && (z4 || i9 + i8 > i5)) {
            i5--;
        }
        int i11 = i5 - i8;
        SparseBooleanArray sparseBooleanArray = this.f2801r;
        sparseBooleanArray.clear();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            j.q qVar2 = (j.q) arrayListL.get(i12);
            int i14 = qVar2.f2480y;
            boolean z5 = (i14 & 2) == i4 ? z3 : false;
            int i15 = qVar2.f2457b;
            if (z5) {
                View viewB = b(qVar2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                if (i15 != 0) {
                    sparseBooleanArray.put(i15, z3);
                }
                qVar2.g(z3);
            } else {
                if ((i14 & 1) == z3) {
                    boolean z6 = sparseBooleanArray.get(i15);
                    boolean z7 = ((i11 > 0 || z6) && i6 > 0) ? z3 : false;
                    if (z7) {
                        View viewB2 = b(qVar2, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i6 -= measuredWidth2;
                        if (i13 == 0) {
                            i13 = measuredWidth2;
                        }
                        z7 &= i6 + i13 > 0;
                    }
                    if (z7 && i15 != 0) {
                        sparseBooleanArray.put(i15, true);
                    } else if (z6) {
                        sparseBooleanArray.put(i15, false);
                        for (int i16 = 0; i16 < i12; i16++) {
                            j.q qVar3 = (j.q) arrayListL.get(i16);
                            if (qVar3.f2457b == i15) {
                                if (qVar3.f()) {
                                    i11++;
                                }
                                qVar3.g(false);
                            }
                        }
                    }
                    if (z7) {
                        i11--;
                    }
                    qVar2.g(z7);
                } else {
                    qVar2.g(false);
                }
                i12++;
                i4 = 2;
                z3 = true;
            }
            i12++;
            i4 = 2;
            z3 = true;
        }
        return z3;
    }

    @Override // j.c0
    public final /* bridge */ /* synthetic */ boolean i(j.q qVar) {
        return false;
    }

    @Override // j.c0
    public final void j(j.b0 b0Var) {
        this.f2788e = b0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.c0
    public final boolean k(j.i0 i0Var) {
        boolean z3;
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        j.i0 i0Var2 = i0Var;
        while (true) {
            j.o oVar = i0Var2.f2413z;
            if (oVar == this.f2786c) {
                break;
            }
            i0Var2 = (j.i0) oVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f2791h;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if ((childAt instanceof j.d0) && ((j.d0) childAt).getItemData() == i0Var2.A) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        i0Var.A.getClass();
        int size = i0Var.f2434f.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z3 = false;
                break;
            }
            MenuItem item = i0Var.getItem(i5);
            if (item.isVisible() && item.getIcon() != null) {
                z3 = true;
                break;
            }
            i5++;
        }
        h hVar = new h(this, this.f2785b, i0Var, view);
        this.f2803t = hVar;
        hVar.f2346h = z3;
        j.x xVar = hVar.f2348j;
        if (xVar != null) {
            xVar.o(z3);
        }
        h hVar2 = this.f2803t;
        if (!hVar2.b()) {
            if (hVar2.f2344f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            hVar2.d(0, 0, false, false);
        }
        j.b0 b0Var = this.f2788e;
        if (b0Var != null) {
            b0Var.f(i0Var);
        }
        return true;
    }

    public final boolean l() {
        j.o oVar;
        if (this.f2795l && !f() && (oVar = this.f2786c) != null && this.f2791h != null && this.f2804u == null) {
            oVar.i();
            if (!oVar.f2438j.isEmpty()) {
                j jVar = new j(this, 0, new h(this, this.f2785b, this.f2786c, this.f2792i));
                this.f2804u = jVar;
                ((View) this.f2791h).post(jVar);
                return true;
            }
        }
        return false;
    }
}
