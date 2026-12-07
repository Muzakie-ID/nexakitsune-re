package com.nexa_kitsune;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import com.google.android.material.datepicker.n;
import e2.a;
import f.m;
import g2.j;
import java.util.ArrayList;
import o2.b;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class AutoJJActivity extends m {
    public static final /* synthetic */ int F = 0;
    public String B;
    public String C;
    public ArrayAdapter D;
    public ArrayAdapter E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ListView f1090w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListView f1091x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Button f1092y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f1093z = new ArrayList();
    public final ArrayList A = new ArrayList();

    static {
        System.loadLibrary("myapplication");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeExecuteSync(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String nativeJalankanSinkronisasi(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String nativeReadRootFile(String str);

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
        setContentView(R.layout.activity_auto_jj);
        View viewFindViewById = findViewById(R.id.listMaster);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1090w = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.listTarget);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1091x = (ListView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btnSuntikBeat);
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1092y = (Button) viewFindViewById3;
        int i4 = 0;
        Toast.makeText(this, "Memuat daftar draf...", 0).show();
        a.H(j.P(this), null, new o2.j(this, null), 3);
        ListView listView = this.f1090w;
        if (listView == null) {
            j.K0("listMaster");
            throw null;
        }
        listView.setOnItemClickListener(new b(this, i4));
        ListView listView2 = this.f1091x;
        if (listView2 == null) {
            j.K0("listTarget");
            throw null;
        }
        listView2.setOnItemClickListener(new b(this, 1));
        Button button = this.f1092y;
        if (button != null) {
            button.setOnClickListener(new n(5, this));
        } else {
            j.K0("btnSuntikBeat");
            throw null;
        }
    }
}
