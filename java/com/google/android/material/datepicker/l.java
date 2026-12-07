package com.google.android.material.datepicker;

import android.os.Build;
import android.text.format.DateUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import f1.u0;
import f1.y0;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f885c;

    public l(m mVar, u uVar, MaterialButton materialButton) {
        this.f885c = mVar;
        this.f883a = uVar;
        this.f884b = materialButton;
    }

    @Override // f1.y0
    public final void a(RecyclerView recyclerView, int i4) {
        if (i4 == 0) {
            recyclerView.announceForAccessibility(this.f884b.getText());
        }
    }

    @Override // f1.y0
    public final void b(RecyclerView recyclerView, int i4, int i5) {
        int iO0;
        m mVar = this.f885c;
        if (i4 < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar.f887a0.getLayoutManager();
            View viewQ0 = linearLayoutManager.Q0(0, linearLayoutManager.v(), false);
            iO0 = viewQ0 == null ? -1 : u0.J(viewQ0);
        } else {
            iO0 = ((LinearLayoutManager) mVar.f887a0.getLayoutManager()).O0();
        }
        u uVar = this.f883a;
        Calendar calendarB = x.b(uVar.f927d.f861c.f911c);
        calendarB.add(2, iO0);
        mVar.W = new q(calendarB);
        Calendar calendarB2 = x.b(uVar.f927d.f861c.f911c);
        calendarB2.add(2, iO0);
        calendarB2.set(5, 1);
        Calendar calendarB3 = x.b(calendarB2);
        calendarB3.get(2);
        calendarB3.get(1);
        calendarB3.getMaximum(7);
        calendarB3.getActualMaximum(5);
        calendarB3.getTimeInMillis();
        long timeInMillis = calendarB3.getTimeInMillis();
        this.f884b.setText(Build.VERSION.SDK_INT >= 24 ? x.a("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228));
    }
}
