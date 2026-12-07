package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import f1.l0;
import f1.l1;
import java.util.Locale;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class z extends l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f932d;

    public z(m mVar) {
        this.f932d = mVar;
    }

    @Override // f1.l0
    public final int a() {
        return this.f932d.V.f866h;
    }

    @Override // f1.l0
    public final void d(l1 l1Var, int i4) {
        m mVar = this.f932d;
        int i5 = mVar.V.f861c.f913e + i4;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i5));
        TextView textView = ((y) l1Var).f931u;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(x.c().get(1) == i5 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i5)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i5)));
        d dVar = mVar.Y;
        if (x.c().get(1) == i5) {
            k.r rVar = dVar.f869b;
        } else {
            k.r rVar2 = dVar.f868a;
        }
        throw null;
    }

    @Override // f1.l0
    public final l1 e(RecyclerView recyclerView) {
        return new y((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_year, (ViewGroup) recyclerView, false));
    }
}
