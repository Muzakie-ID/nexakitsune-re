package com.nexa_kitsune;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import com.google.android.material.datepicker.n;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.NexSyncActivity;
import e2.a;
import f.m;
import g2.j;
import java.util.ArrayList;
import k3.v;
import o2.y1;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class NexSyncActivity extends m {
    public static final /* synthetic */ int H = 0;
    public String D;
    public String E;
    public ArrayAdapter F;
    public ArrayAdapter G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ListView f1174w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListView f1175x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Button f1176y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f1177z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final ArrayList B = new ArrayList();
    public final ArrayList C = new ArrayList();

    static {
        System.loadLibrary("myapplication");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean initRootWarmup();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeExecuteSync(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String nativeJalankanTransplantasi(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String nativeReadRootFile(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String[] scanSources();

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
        setContentView(R.layout.activity_nex_sync);
        View viewFindViewById = findViewById(R.id.listSumber);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1174w = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.listTarget);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1175x = (ListView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btnExecuteSync);
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1176y = (Button) viewFindViewById3;
        final int i4 = 0;
        Toast.makeText(this, "Memuat data...", 0).show();
        a.H(j.P(this), v.f3438b, new y1(this, null), 2);
        ListView listView = this.f1174w;
        if (listView == null) {
            j.K0("listSumber");
            throw null;
        }
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: o2.p1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ NexSyncActivity f3808b;

            {
                this.f3808b = this;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i5, long j4) {
                boolean z3 = false;
                int i6 = i4;
                NexSyncActivity nexSyncActivity = this.f3808b;
                switch (i6) {
                    case 0:
                        int i7 = NexSyncActivity.H;
                        g2.j.q(nexSyncActivity, "this$0");
                        ArrayList arrayList = nexSyncActivity.f1177z;
                        nexSyncActivity.D = (String) arrayList.get(i5);
                        ArrayAdapter arrayAdapter = nexSyncActivity.F;
                        if (arrayAdapter != null) {
                            arrayAdapter.notifyDataSetChanged();
                        }
                        Button button = nexSyncActivity.f1176y;
                        if (button == null) {
                            g2.j.K0("btnExecuteSync");
                            throw null;
                        }
                        if (nexSyncActivity.D != null && nexSyncActivity.E != null) {
                            z3 = true;
                        }
                        button.setEnabled(z3);
                        MediaHelper mediaHelper = MediaHelper.f1140a;
                        MediaHelper.a((String) arrayList.get(i5));
                        return;
                    default:
                        int i8 = NexSyncActivity.H;
                        g2.j.q(nexSyncActivity, "this$0");
                        ArrayList arrayList2 = nexSyncActivity.A;
                        nexSyncActivity.E = (String) arrayList2.get(i5);
                        ArrayAdapter arrayAdapter2 = nexSyncActivity.G;
                        if (arrayAdapter2 != null) {
                            arrayAdapter2.notifyDataSetChanged();
                        }
                        Button button2 = nexSyncActivity.f1176y;
                        if (button2 == null) {
                            g2.j.K0("btnExecuteSync");
                            throw null;
                        }
                        if (nexSyncActivity.D != null && nexSyncActivity.E != null) {
                            z3 = true;
                        }
                        button2.setEnabled(z3);
                        MediaHelper mediaHelper2 = MediaHelper.f1140a;
                        MediaHelper.a((String) arrayList2.get(i5));
                        return;
                }
            }
        });
        ListView listView2 = this.f1175x;
        if (listView2 == null) {
            j.K0("listTarget");
            throw null;
        }
        final int i5 = 1;
        listView2.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: o2.p1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ NexSyncActivity f3808b;

            {
                this.f3808b = this;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i6, long j4) {
                boolean z3 = false;
                int i7 = i5;
                NexSyncActivity nexSyncActivity = this.f3808b;
                switch (i7) {
                    case 0:
                        int i8 = NexSyncActivity.H;
                        g2.j.q(nexSyncActivity, "this$0");
                        ArrayList arrayList = nexSyncActivity.f1177z;
                        nexSyncActivity.D = (String) arrayList.get(i6);
                        ArrayAdapter arrayAdapter = nexSyncActivity.F;
                        if (arrayAdapter != null) {
                            arrayAdapter.notifyDataSetChanged();
                        }
                        Button button = nexSyncActivity.f1176y;
                        if (button == null) {
                            g2.j.K0("btnExecuteSync");
                            throw null;
                        }
                        if (nexSyncActivity.D != null && nexSyncActivity.E != null) {
                            z3 = true;
                        }
                        button.setEnabled(z3);
                        MediaHelper mediaHelper = MediaHelper.f1140a;
                        MediaHelper.a((String) arrayList.get(i6));
                        return;
                    default:
                        int i9 = NexSyncActivity.H;
                        g2.j.q(nexSyncActivity, "this$0");
                        ArrayList arrayList2 = nexSyncActivity.A;
                        nexSyncActivity.E = (String) arrayList2.get(i6);
                        ArrayAdapter arrayAdapter2 = nexSyncActivity.G;
                        if (arrayAdapter2 != null) {
                            arrayAdapter2.notifyDataSetChanged();
                        }
                        Button button2 = nexSyncActivity.f1176y;
                        if (button2 == null) {
                            g2.j.K0("btnExecuteSync");
                            throw null;
                        }
                        if (nexSyncActivity.D != null && nexSyncActivity.E != null) {
                            z3 = true;
                        }
                        button2.setEnabled(z3);
                        MediaHelper mediaHelper2 = MediaHelper.f1140a;
                        MediaHelper.a((String) arrayList2.get(i6));
                        return;
                }
            }
        });
        Button button = this.f1176y;
        if (button != null) {
            button.setOnClickListener(new n(8, this));
        } else {
            j.K0("btnExecuteSync");
            throw null;
        }
    }
}
