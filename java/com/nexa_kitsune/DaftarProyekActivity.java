package com.nexa_kitsune;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import e2.a;
import f.m;
import g2.j;
import java.util.ArrayList;
import k3.v;
import o2.b;
import o2.d0;
import o2.h0;
import o2.j0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class DaftarProyekActivity extends m {
    public static String A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ListView f1114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f1115x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f1116y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j0 f1117z;

    static {
        System.loadLibrary("myapplication");
        A = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean initRootWarmup();

    /* JADX INFO: Access modifiers changed from: private */
    public final native String[] scanTargets();

    @Override // z0.v, a.o, android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        Uri data;
        super.onActivityResult(i4, i5, intent);
        if (i4 != 999 || i5 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        MediaHelper mediaHelper = MediaHelper.f1140a;
        MediaHelper.b(this, data);
    }

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i4 = RootEngine.f1178a;
        setContentView(R.layout.activity_daftar_proyek);
        new Thread(new d0()).start();
        View viewFindViewById = findViewById(R.id.listViewProyek);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1114w = (ListView) viewFindViewById;
        j0 j0Var = new j0(this, this.f1116y);
        this.f1117z = j0Var;
        ListView listView = this.f1114w;
        if (listView == null) {
            j.K0("listViewProyek");
            throw null;
        }
        listView.setAdapter((ListAdapter) j0Var);
        ListView listView2 = this.f1114w;
        if (listView2 == null) {
            j.K0("listViewProyek");
            throw null;
        }
        listView2.setOnItemClickListener(new b(this, 2));
        k().a(this, new z0.d0(this, 1));
        Toast.makeText(this, "Memindai draf CapCut...", 0).show();
        a.H(j.P(this), v.f3438b, new h0(this, null), 2);
    }
}
