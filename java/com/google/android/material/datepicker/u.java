package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import f.r0;
import f1.l0;
import f1.l1;
import f1.v0;
import java.util.Calendar;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class u extends l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r0 f928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f929f;

    public u(ContextThemeWrapper contextThemeWrapper, c cVar, r0 r0Var) {
        q qVar = cVar.f861c;
        q qVar2 = cVar.f864f;
        if (qVar.f911c.compareTo(qVar2.f911c) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (qVar2.f911c.compareTo(cVar.f862d.f911c) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i4 = r.f918d;
        int i5 = m.f886f0;
        this.f929f = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i4) + (o.O(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f927d = cVar;
        this.f928e = r0Var;
        if (this.f1707a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f1708b = true;
    }

    @Override // f1.l0
    public final int a() {
        return this.f927d.f867i;
    }

    @Override // f1.l0
    public final long b(int i4) {
        Calendar calendarB = x.b(this.f927d.f861c.f911c);
        calendarB.add(2, i4);
        return new q(calendarB).f911c.getTimeInMillis();
    }

    @Override // f1.l0
    public final void d(l1 l1Var, int i4) {
        t tVar = (t) l1Var;
        c cVar = this.f927d;
        Calendar calendarB = x.b(cVar.f861c.f911c);
        calendarB.add(2, i4);
        q qVar = new q(calendarB);
        tVar.f925u.setText(qVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) tVar.f926v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !qVar.equals(materialCalendarGridView.a().f920a)) {
            new r(qVar, cVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // f1.l0
    public final l1 e(RecyclerView recyclerView) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, (ViewGroup) recyclerView, false);
        if (!o.O(recyclerView.getContext(), android.R.attr.windowFullscreen)) {
            return new t(linearLayout, false);
        }
        linearLayout.setLayoutParams(new v0(-1, this.f929f));
        return new t(linearLayout, true);
    }
}
