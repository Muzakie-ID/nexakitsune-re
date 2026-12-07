package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import f1.l1;
import java.util.WeakHashMap;
import k0.b0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class t extends l1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f925u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final MaterialCalendarGridView f926v;

    public t(LinearLayout linearLayout, boolean z3) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f925u = textView;
        WeakHashMap weakHashMap = w0.f3122a;
        new b0(R.id.tag_accessibility_heading, 3).b(textView, Boolean.TRUE);
        this.f926v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z3) {
            return;
        }
        textView.setVisibility(8);
    }
}
