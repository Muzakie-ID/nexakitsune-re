package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import f.r0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f924b;

    public s(u uVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f924b = uVar;
        this.f923a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        MaterialCalendarGridView materialCalendarGridView = this.f923a;
        r rVarA = materialCalendarGridView.a();
        if (i4 < rVarA.a() || i4 > rVarA.c()) {
            return;
        }
        r0 r0Var = this.f924b.f928e;
        long jLongValue = materialCalendarGridView.a().getItem(i4).longValue();
        Object obj = r0Var.f1508b;
        if (jLongValue < ((e) ((m) obj).V.f863e).f870c) {
            return;
        }
        ((m) obj).getClass();
        throw null;
    }
}
