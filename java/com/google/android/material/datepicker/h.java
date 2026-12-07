package com.google.android.material.datepicker;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import f1.u0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f879d;

    public h(m mVar, int i4) {
        this.f879d = mVar;
        this.f878c = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f879d.f887a0;
        if (recyclerView.f612x) {
            return;
        }
        u0 u0Var = recyclerView.f592n;
        if (u0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            u0Var.B0(recyclerView, this.f878c);
        }
    }
}
