package com.nexa_kitsune;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.lifecycle.x;
import b3.k;
import com.nexa_kitsune.DaftarProyekActivity;
import com.nexa_kitsune.TimeLineActivity;
import e2.a;
import f.m;
import g2.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k2.i;
import o2.d1;
import o2.m2;
import o2.n1;
import o2.p2;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class TimeLineActivity extends m {
    public static final /* synthetic */ int L = 0;
    public p2 A;
    public TextView B;
    public ScaleGestureDetector E;
    public GestureDetector F;
    public float G;
    public float H;
    public float J;
    public float K;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public FrameLayout f1189w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f1190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f1191y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f1192z;
    public float C = 4000.0f;
    public String D = "efek";
    public float[] I = new float[0];

    static {
        System.loadLibrary("myapplication");
    }

    private final native long[] getBeatsNative();

    private final native String[] getRenderDataNative(String str, float f4);

    private final native void initTimelineAsyncNative(String str);

    private final native String nativeCopyEffectData(String str);

    private final native boolean nativePasteEffectData(String str, String str2, String str3, int i4);

    public static void p(TimeLineActivity timeLineActivity, String str, String str2, int i4) {
        j.q(timeLineActivity, "this$0");
        j.q(str, "$matIdTarget");
        j.q(str2, "$namaEfek");
        if (i4 == 0) {
            String strNativeCopyEffectData = timeLineActivity.nativeCopyEffectData(str);
            if (j.d(strNativeCopyEffectData, "{}") || strNativeCopyEffectData.length() <= 0) {
                Toast.makeText(timeLineActivity, "Gagal menyalin. Wadah tidak memiliki bind_segment_id yang valid.", 1).show();
                return;
            } else {
                j.f2066e = strNativeCopyEffectData;
                Toast.makeText(timeLineActivity, "Bundle efek dari wadah disalin!", 0).show();
                return;
            }
        }
        if (j.f2066e.length() <= 0) {
            Toast.makeText(timeLineActivity, "Clipboard kosong! Ekstrak dari wadah proyek lain dulu.", 1).show();
            return;
        }
        int i5 = i4 - 1;
        if (!timeLineActivity.nativePasteEffectData(str, j.f2066e, x.g(timeLineActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"), i5)) {
            Toast.makeText(timeLineActivity, "Gagal Generate Kloning.", 0).show();
            return;
        }
        Toast.makeText(timeLineActivity, "Generate sukses! Wadah patokan diganti (" + new String[]{"Mentah", "Durasi", "Beat"}[i5] + ").", 0).show();
        timeLineActivity.q();
    }

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_time_line);
        View viewFindViewById = findViewById(R.id.canvasTimeline);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1189w = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.btnTabFoto);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1190x = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btnTabEfek);
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1191y = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.btnTabSound);
        j.p(viewFindViewById4, "findViewById(...)");
        this.f1192z = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.btnSimpanProyek);
        j.p(viewFindViewById5, "findViewById(...)");
        this.B = (TextView) viewFindViewById5;
        final int i4 = 2;
        this.A = new p2(this, getResources().getDisplayMetrics().widthPixels / 2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.f1189w;
        if (frameLayout == null) {
            j.K0("canvasTimeline");
            throw null;
        }
        p2 p2Var = this.A;
        if (p2Var == null) {
            j.K0("timelineRenderer");
            throw null;
        }
        frameLayout.addView(p2Var, layoutParams);
        final int i5 = 1;
        this.E = new ScaleGestureDetector(this, new n1(this, 1));
        this.F = new GestureDetector(this, new m2(this));
        FrameLayout frameLayout2 = this.f1189w;
        if (frameLayout2 == null) {
            j.K0("canvasTimeline");
            throw null;
        }
        frameLayout2.setOnTouchListener(new i(1, this));
        TextView textView = this.f1190x;
        if (textView == null) {
            j.K0("btnTabFoto");
            throw null;
        }
        final int i6 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o2.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimeLineActivity f3766b;

            {
                this.f3766b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                TimeLineActivity timeLineActivity = this.f3766b;
                switch (i7) {
                    case 0:
                        int i8 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "foto";
                        timeLineActivity.q();
                        break;
                    case 1:
                        int i9 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "efek";
                        timeLineActivity.q();
                        break;
                    case 2:
                        int i10 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        Toast.makeText(timeLineActivity, "Skip sound", 0).show();
                        break;
                    default:
                        int i11 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        String str = DaftarProyekActivity.A;
                        if (str.length() != 0) {
                            Toast.makeText(timeLineActivity, "Menyimpan proyek...", 0).show();
                            e2.a.H(g2.j.P(timeLineActivity), k3.v.f3438b, new o2(androidx.lifecycle.x.g(timeLineActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"), "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str + "/" + str + ".json", timeLineActivity, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView2 = this.f1191y;
        if (textView2 == null) {
            j.K0("btnTabEfek");
            throw null;
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o2.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimeLineActivity f3766b;

            {
                this.f3766b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i5;
                TimeLineActivity timeLineActivity = this.f3766b;
                switch (i7) {
                    case 0:
                        int i8 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "foto";
                        timeLineActivity.q();
                        break;
                    case 1:
                        int i9 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "efek";
                        timeLineActivity.q();
                        break;
                    case 2:
                        int i10 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        Toast.makeText(timeLineActivity, "Skip sound", 0).show();
                        break;
                    default:
                        int i11 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        String str = DaftarProyekActivity.A;
                        if (str.length() != 0) {
                            Toast.makeText(timeLineActivity, "Menyimpan proyek...", 0).show();
                            e2.a.H(g2.j.P(timeLineActivity), k3.v.f3438b, new o2(androidx.lifecycle.x.g(timeLineActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"), "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str + "/" + str + ".json", timeLineActivity, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView3 = this.f1192z;
        if (textView3 == null) {
            j.K0("btnTabSound");
            throw null;
        }
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: o2.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimeLineActivity f3766b;

            {
                this.f3766b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i4;
                TimeLineActivity timeLineActivity = this.f3766b;
                switch (i7) {
                    case 0:
                        int i8 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "foto";
                        timeLineActivity.q();
                        break;
                    case 1:
                        int i9 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "efek";
                        timeLineActivity.q();
                        break;
                    case 2:
                        int i10 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        Toast.makeText(timeLineActivity, "Skip sound", 0).show();
                        break;
                    default:
                        int i11 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        String str = DaftarProyekActivity.A;
                        if (str.length() != 0) {
                            Toast.makeText(timeLineActivity, "Menyimpan proyek...", 0).show();
                            e2.a.H(g2.j.P(timeLineActivity), k3.v.f3438b, new o2(androidx.lifecycle.x.g(timeLineActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"), "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str + "/" + str + ".json", timeLineActivity, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView4 = this.B;
        if (textView4 == null) {
            j.K0("btnSimpanProyek");
            throw null;
        }
        final int i7 = 3;
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: o2.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TimeLineActivity f3766b;

            {
                this.f3766b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i7;
                TimeLineActivity timeLineActivity = this.f3766b;
                switch (i8) {
                    case 0:
                        int i9 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "foto";
                        timeLineActivity.q();
                        break;
                    case 1:
                        int i10 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        timeLineActivity.D = "efek";
                        timeLineActivity.q();
                        break;
                    case 2:
                        int i11 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        Toast.makeText(timeLineActivity, "Skip sound", 0).show();
                        break;
                    default:
                        int i12 = TimeLineActivity.L;
                        g2.j.q(timeLineActivity, "this$0");
                        String str = DaftarProyekActivity.A;
                        if (str.length() != 0) {
                            Toast.makeText(timeLineActivity, "Menyimpan proyek...", 0).show();
                            e2.a.H(g2.j.P(timeLineActivity), k3.v.f3438b, new o2(androidx.lifecycle.x.g(timeLineActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"), "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str + "/" + str + ".json", timeLineActivity, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        if (DaftarProyekActivity.A.length() == 0) {
            return;
        }
        initTimelineAsyncNative(x.g(getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json"));
    }

    @Keep
    public final void onTimelineLoaded(boolean z3) {
        runOnUiThread(new a2.m(3, this, z3));
    }

    public final void q() {
        float[] fArrD0;
        String[] renderDataNative = getRenderDataNative(this.D, this.C);
        long[] beatsNative = getBeatsNative();
        ArrayList arrayList = new ArrayList(renderDataNative.length);
        float f4 = 0.0f;
        float f5 = 0.0f;
        for (String str : renderDataNative) {
            List listT0 = j3.m.T0(str, new String[]{"|"});
            boolean zD = j.d(listT0.get(0), "1");
            float f6 = Float.parseFloat((String) listT0.get(1));
            float f7 = Float.parseFloat((String) listT0.get(2));
            float f8 = Float.parseFloat((String) listT0.get(3));
            String str2 = (String) listT0.get(4);
            String str3 = (String) listT0.get(5);
            float f9 = f6 + f7;
            if (f9 > f4) {
                f4 = f9;
            }
            if (f8 > f5) {
                f5 = f8;
            }
            String str4 = (String) (6 <= a.A(listT0) ? listT0.get(6) : "");
            if (str4.length() > 0) {
                List listT1 = j3.m.T0(str4, new String[]{","});
                ArrayList arrayList2 = new ArrayList(k.t0(listT1, 10));
                Iterator it = listT1.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Float.valueOf(Float.parseFloat((String) it.next())));
                }
                fArrD0 = t2.j.D0(arrayList2);
            } else {
                fArrD0 = new float[0];
            }
            arrayList.add(new d1(zD, f6, f7, f8, str2, str3, fArrD0));
        }
        this.J = f4 + 0.0f;
        this.K = f5 + 0.0f;
        ArrayList arrayList3 = new ArrayList();
        for (long j4 : beatsNative) {
            if (j4 > 0) {
                arrayList3.add(Long.valueOf(j4));
            }
        }
        ArrayList arrayList4 = new ArrayList(k.t0(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Float.valueOf(((Number) it2.next()).longValue() / this.C));
        }
        float[] fArrD1 = t2.j.D0(arrayList4);
        this.I = fArrD1;
        p2 p2Var = this.A;
        if (p2Var == null) {
            j.K0("timelineRenderer");
            throw null;
        }
        p2Var.f3810b = arrayList;
        p2Var.f3811c = fArrD1;
        p2Var.invalidate();
    }
}
