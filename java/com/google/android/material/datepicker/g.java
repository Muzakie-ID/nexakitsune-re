package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import f1.u0;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f877c;

    public /* synthetic */ g(m mVar, u uVar, int i4) {
        this.f875a = i4;
        this.f877c = mVar;
        this.f876b = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f875a;
        u uVar = this.f876b;
        m mVar = this.f877c;
        switch (i4) {
            case 0:
                int iO0 = ((LinearLayoutManager) mVar.f887a0.getLayoutManager()).O0() - 1;
                if (iO0 >= 0) {
                    Calendar calendarB = x.b(uVar.f927d.f861c.f911c);
                    calendarB.add(2, iO0);
                    mVar.J(new q(calendarB));
                }
                break;
            default:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar.f887a0.getLayoutManager();
                View viewQ0 = linearLayoutManager.Q0(0, linearLayoutManager.v(), false);
                int iJ = (viewQ0 == null ? -1 : u0.J(viewQ0)) + 1;
                if (iJ < mVar.f887a0.getAdapter().a()) {
                    Calendar calendarB2 = x.b(uVar.f927d.f861c.f911c);
                    calendarB2.add(2, iJ);
                    mVar.J(new q(calendarB2));
                }
                break;
        }
    }
}
