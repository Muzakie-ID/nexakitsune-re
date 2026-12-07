package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import f.r0;
import f1.i0;
import f1.o1;
import java.util.ArrayList;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class m<S> extends v {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f886f0 = 0;
    public int U;
    public c V;
    public q W;
    public int X;
    public d Y;
    public RecyclerView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RecyclerView f887a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f888b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public View f889c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public View f890d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f891e0;

    public final void J(q qVar) {
        u uVar = (u) this.f887a0.getAdapter();
        int iD = uVar.f927d.f861c.d(qVar);
        int iD2 = iD - uVar.f927d.f861c.d(this.W);
        boolean z3 = Math.abs(iD2) > 3;
        boolean z4 = iD2 > 0;
        this.W = qVar;
        if (z3 && z4) {
            this.f887a0.h0(iD - 3);
            this.f887a0.post(new h(this, iD));
        } else if (!z3) {
            this.f887a0.post(new h(this, iD));
        } else {
            this.f887a0.h0(iD + 3);
            this.f887a0.post(new h(this, iD));
        }
    }

    public final void K(int i4) {
        this.X = i4;
        if (i4 == 2) {
            this.Z.getLayoutManager().r0(this.W.f913e - ((z) this.Z.getAdapter()).f932d.V.f861c.f913e);
            this.f890d0.setVisibility(0);
            this.f891e0.setVisibility(8);
            this.f888b0.setVisibility(8);
            this.f889c0.setVisibility(8);
            return;
        }
        if (i4 == 1) {
            this.f890d0.setVisibility(8);
            this.f891e0.setVisibility(0);
            this.f888b0.setVisibility(0);
            this.f889c0.setVisibility(0);
            J(this.W);
        }
    }

    @Override // z0.r
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.f5231f;
        }
        this.U = bundle.getInt("THEME_RES_ID_KEY");
        androidx.lifecycle.x.k(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.V = (c) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        androidx.lifecycle.x.k(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.W = (q) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // z0.r
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i4;
        int i5;
        i0 i0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(i(), this.U);
        this.Y = new d(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        q qVar = this.V.f861c;
        int i6 = 1;
        int i7 = 0;
        if (o.O(contextThemeWrapper, R.attr.windowFullscreen)) {
            i4 = top.niunaijun.blackbox.R.layout.mtrl_calendar_vertical;
            i5 = 1;
        } else {
            i4 = top.niunaijun.blackbox.R.layout.mtrl_calendar_horizontal;
            i5 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i4, viewGroup, false);
        Resources resources = F().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.mtrl_calendar_days_of_week_height);
        int i8 = r.f918d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_calendar_month_vertical_padding) * (i8 - 1)) + (resources.getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.mtrl_calendar_day_height) * i8) + resources.getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(top.niunaijun.blackbox.R.id.mtrl_calendar_days_of_week);
        w0.l(gridView, new i(i7, this));
        int i9 = this.V.f865g;
        gridView.setAdapter((ListAdapter) (i9 > 0 ? new f(i9) : new f()));
        gridView.setNumColumns(qVar.f914f);
        gridView.setEnabled(false);
        this.f887a0 = (RecyclerView) viewInflate.findViewById(top.niunaijun.blackbox.R.id.mtrl_calendar_months);
        i();
        this.f887a0.setLayoutManager(new j(this, i5, i5));
        this.f887a0.setTag("MONTHS_VIEW_GROUP_TAG");
        u uVar = new u(contextThemeWrapper, this.V, new r0(29, this));
        this.f887a0.setAdapter(uVar);
        int integer = contextThemeWrapper.getResources().getInteger(top.niunaijun.blackbox.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(top.niunaijun.blackbox.R.id.mtrl_calendar_year_selector_frame);
        this.Z = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.Z.setLayoutManager(new GridLayoutManager(integer));
            this.Z.setAdapter(new z(this));
            this.Z.i(new k(this));
        }
        if (viewInflate.findViewById(top.niunaijun.blackbox.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(top.niunaijun.blackbox.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            w0.l(materialButton, new i(2, this));
            View viewFindViewById = viewInflate.findViewById(top.niunaijun.blackbox.R.id.month_navigation_previous);
            this.f888b0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(top.niunaijun.blackbox.R.id.month_navigation_next);
            this.f889c0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f890d0 = viewInflate.findViewById(top.niunaijun.blackbox.R.id.mtrl_calendar_year_selector_frame);
            this.f891e0 = viewInflate.findViewById(top.niunaijun.blackbox.R.id.mtrl_calendar_day_selector_frame);
            K(1);
            materialButton.setText(this.W.c());
            this.f887a0.j(new l(this, uVar, materialButton));
            materialButton.setOnClickListener(new f.b(3, this));
            this.f889c0.setOnClickListener(new g(this, uVar, i6));
            this.f888b0.setOnClickListener(new g(this, uVar, i7));
        }
        if (!o.O(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (i0Var = new i0()).f1673a) != (recyclerView = this.f887a0)) {
            o1 o1Var = i0Var.f1674b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f585j0;
                if (arrayList != null) {
                    arrayList.remove(o1Var);
                }
                i0Var.f1673a.setOnFlingListener(null);
            }
            i0Var.f1673a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                i0Var.f1673a.j(o1Var);
                i0Var.f1673a.setOnFlingListener(i0Var);
                new Scroller(i0Var.f1673a.getContext(), new DecelerateInterpolator());
                i0Var.f();
            }
        }
        this.f887a0.h0(uVar.f927d.f861c.d(this.W));
        w0.l(this.f887a0, new i(i6, this));
        return viewInflate;
    }

    @Override // z0.r
    public final void x(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.U);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.V);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.W);
    }
}
