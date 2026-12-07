package com.nexa_kitsune;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.n;
import d3.g;
import e2.a;
import f.m;
import f.r;
import g2.j;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.l0;
import k0.w0;
import k2.w;
import k3.v;
import o2.c1;
import o2.t;
import o2.u;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class BoxActivity extends m {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f1094x = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c1 f1095w;

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i4 = 0;
        int i5 = getSharedPreferences("settings", 0).getInt("theme", 0);
        int i6 = 1;
        if (i5 == 0) {
            r.m(-1);
        } else if (i5 == 1) {
            r.m(1);
        } else if (i5 == 2) {
            r.m(2);
        }
        super.onCreate(bundle);
        g.u(getWindow(), false);
        setContentView(R.layout.activity_virtual);
        View viewFindViewById = findViewById(R.id.virtualRoot);
        w wVar = new w(1);
        WeakHashMap weakHashMap = w0.f3122a;
        l0.u(viewFindViewById, wVar);
        findViewById(R.id.btnBack).setOnClickListener(new n(6, this));
        this.f1095w = new c1(new ArrayList(), new u(this, i4), new u(this, i6));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerVirtual);
        recyclerView.setLayoutManager(new GridLayoutManager());
        c1 c1Var = this.f1095w;
        if (c1Var != null) {
            recyclerView.setAdapter(c1Var);
        } else {
            j.K0("adapter");
            throw null;
        }
    }

    @Override // z0.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        r();
    }

    public final void p(String str, String str2) {
        if (Build.VERSION.SDK_INT < 30 ? checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0 : !Environment.isExternalStorageManager()) {
            Toast.makeText(this, "Aktifkan dulu izin 'Akses Semua File' sebelum membuka " + str2 + " di ruang virtual.", 1).show();
            q();
            return;
        }
        Toast.makeText(this, "Memproses " + str2 + "...", 0).show();
        a.H(j.P(this), v.f3438b, new t(this, str, str2, null), 2);
    }

    public final void q() {
        try {
            try {
                startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION").setData(Uri.parse("package:" + getPackageName())));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
        }
        Toast.makeText(this, "Aktifkan 'Akses Semua File' dulu sebelum membuka aplikasi Virtual!\nJika tidak, penyimpanan di dalam virtual akan terbaca 0 byte.", 1).show();
    }

    public final void r() {
        a.H(j.P(this), v.f3438b, new o2.w(this, null), 2);
    }
}
