package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import f1.h0;
import f1.h1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ m F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, int i4, int i5) {
        super(i4);
        this.F = mVar;
        this.E = i5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final void B0(RecyclerView recyclerView, int i4) {
        h0 h0Var = new h0(this, recyclerView.getContext(), 2);
        h0Var.f1607a = i4;
        C0(h0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(h1 h1Var, int[] iArr) {
        int i4 = this.E;
        m mVar = this.F;
        if (i4 == 0) {
            iArr[0] = mVar.f887a0.getWidth();
            iArr[1] = mVar.f887a0.getWidth();
        } else {
            iArr[0] = mVar.f887a0.getHeight();
            iArr[1] = mVar.f887a0.getHeight();
        }
    }
}
