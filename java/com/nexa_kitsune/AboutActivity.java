package com.nexa_kitsune;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.n;
import d3.g;
import f.m;
import f.r;
import o2.a;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class AboutActivity extends m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f1089w = 0;

    public static final void p(AboutActivity aboutActivity, LinearLayout linearLayout, String str, String str2, String str3) {
        View viewInflate = LayoutInflater.from(aboutActivity).inflate(R.layout.about_item, (ViewGroup) linearLayout, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.subtitle);
        textView.setText(str);
        textView2.setText(str2);
        viewInflate.setOnClickListener(new a(aboutActivity, 0, str3));
        linearLayout.addView(viewInflate);
    }

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i4 = getSharedPreferences("settings", 0).getInt("theme", 0);
        if (i4 == 0) {
            r.m(-1);
        } else if (i4 == 1) {
            r.m(1);
        } else if (i4 == 2) {
            r.m(2);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_about);
        g.u(getWindow(), false);
        getWindow().setStatusBarColor(0);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layoutDeveloper);
        p(this, linearLayout, "Email", "delthakitsune01@gmail.com", "mailto:delthakitsune01@gmail.com");
        p(this, linearLayout, "Instagram", "@nickname_is_hid", "https://www.instagram.com/nickname_is_hid");
        p(this, linearLayout, "TikTok", "@nexaqueent", "https://www.tiktok.com/@nexaqueent");
        p(this, linearLayout, "CapCut", "@nexanext", "https://mobile.capcutshare.com/sv2/ZSp4ewTMc/");
        p(this, linearLayout, "GitHub", "Vexa queent", "https://github.com/vexaqueent");
        ((ImageButton) findViewById(R.id.btnBack)).setOnClickListener(new n(4, this));
    }
}
