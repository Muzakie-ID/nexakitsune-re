package com.nexa_kitsune.amTcc;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.x;
import b3.k;
import c.c;
import c.f;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import d.b;
import e2.a;
import f.m;
import g2.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import o2.m0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.j0;
import p2.l0;
import p2.n;
import p2.o0;
import p2.q;
import p2.q0;
import p2.r0;
import p2.t;
import p2.u;
import p2.y;
import s2.d;
import t2.l;
import top.niunaijun.blackbox.utils.ShellUtils;
import y.h;

/* JADX INFO: loaded from: classes.dex */
public final class AmProjectActivity extends m {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f1201c0 = 0;
    public TextView A;
    public LinearLayout B;
    public LinearLayout M;
    public final d P;
    public final d Q;
    public y X;
    public final f Y;
    public final f Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public volatile boolean f1203b0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1204w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o0 f1205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f1206y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f1207z;
    public final ArrayList C = new ArrayList();
    public final ArrayList D = new ArrayList();
    public int E = -1;
    public String F = "";
    public boolean G = true;
    public String[] H = new String[0];
    public int I = -1;
    public boolean[] J = new boolean[0];
    public final LinkedHashMap K = new LinkedHashMap();
    public final LinkedHashMap L = new LinkedHashMap();
    public final d N = new d(new t(this, 4));
    public final d O = new d(new t(this, 2));
    public final d R = new d(new t(this, 5));
    public final d S = new d(new t(this, 8));
    public final d T = new d(new t(this, 3));
    public final d U = new d(new t(this, 6));
    public final d V = new d(new t(this, 7));
    public final d W = new d(new t(this, 9));

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f1202a0 = new d(new t(this, 10));

    public AmProjectActivity() {
        final int i4 = 1;
        final int i5 = 0;
        this.P = new d(new t(this, i4));
        this.Q = new d(new t(this, i5));
        this.Y = l(new c(this) { // from class: p2.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AmProjectActivity f4110b;

            {
                this.f4110b = this;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x005b  */
            /* JADX WARN: Code duplicated, block: B:28:0x0061  */
            /* JADX WARN: Code duplicated, block: B:29:0x0063  */
            @Override // c.c
            public final void a(Object obj) throws JSONException {
                boolean z3;
                int i6 = i5;
                AmProjectActivity amProjectActivity = this.f4110b;
                switch (i6) {
                    case 0:
                        c.b bVar = (c.b) obj;
                        int i7 = AmProjectActivity.f1201c0;
                        g2.j.q(amProjectActivity, "this$0");
                        y yVar = amProjectActivity.X;
                        amProjectActivity.X = null;
                        if (bVar.f676c == -1) {
                            Intent intent = bVar.f677d;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                if (yVar != null) {
                                    yVar.c(data);
                                    return;
                                }
                                int length = amProjectActivity.H.length;
                                int i8 = amProjectActivity.I;
                                if (i8 < 0 || i8 >= length) {
                                    return;
                                }
                                if (i8 >= 0) {
                                    boolean[] zArr = amProjectActivity.J;
                                    if (i8 < zArr.length && zArr[i8]) {
                                        z3 = true;
                                    } else if (amProjectActivity.r(data)) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if (amProjectActivity.r(data)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                String strQ = amProjectActivity.q(z3, data);
                                if (strQ == null) {
                                    amProjectActivity.N(amProjectActivity.C(), "ERR_1003", "Failed to resolve media path");
                                    Toast.makeText(amProjectActivity, "Error 1003: Media path invalid", 0).show();
                                    return;
                                }
                                amProjectActivity.H[i8] = strQ;
                                String strZ0 = j3.m.Z0(strQ, "|");
                                String strY0 = j3.m.Y0(strZ0);
                                TextView textView = (TextView) amProjectActivity.K.get(Integer.valueOf(i8));
                                if (textView != null) {
                                    textView.setText("Mapped: ".concat(strY0));
                                    textView.setTextColor(amProjectActivity.E());
                                }
                                m mVar = q0.f4124a;
                                String str = amProjectActivity.f1204w;
                                if (str == null) {
                                    g2.j.K0("projectId");
                                    throw null;
                                }
                                String[] strArr = amProjectActivity.H;
                                g2.j.q(strArr, "<this>");
                                int length2 = strArr.length;
                                q0.y(amProjectActivity, str, length2 != 0 ? length2 != 1 ? new ArrayList(new t2.f(strArr, false)) : e2.a.J(strArr[0]) : t2.l.f4569c);
                                e2.a.H(g2.j.P(amProjectActivity), null, new f0(amProjectActivity, i8, z3, data, strZ0, null), 3);
                                int i9 = 0;
                                for (String str2 : amProjectActivity.H) {
                                    if (str2.length() > 0) {
                                        i9++;
                                    }
                                }
                                amProjectActivity.N(amProjectActivity.E(), "ASSET_OK", "Assigned " + i9 + "/" + amProjectActivity.H.length + " assets");
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        Uri uri = (Uri) obj;
                        int i10 = AmProjectActivity.f1201c0;
                        g2.j.q(amProjectActivity, "this$0");
                        if (uri != null) {
                            e2.a.H(g2.j.P(amProjectActivity), null, new h0(amProjectActivity, uri, null), 3);
                            return;
                        }
                        return;
                }
            }
        }, new d.d());
        this.Z = l(new c(this) { // from class: p2.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AmProjectActivity f4110b;

            {
                this.f4110b = this;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x005b  */
            /* JADX WARN: Code duplicated, block: B:28:0x0061  */
            /* JADX WARN: Code duplicated, block: B:29:0x0063  */
            @Override // c.c
            public final void a(Object obj) throws JSONException {
                boolean z3;
                int i6 = i4;
                AmProjectActivity amProjectActivity = this.f4110b;
                switch (i6) {
                    case 0:
                        c.b bVar = (c.b) obj;
                        int i7 = AmProjectActivity.f1201c0;
                        g2.j.q(amProjectActivity, "this$0");
                        y yVar = amProjectActivity.X;
                        amProjectActivity.X = null;
                        if (bVar.f676c == -1) {
                            Intent intent = bVar.f677d;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                if (yVar != null) {
                                    yVar.c(data);
                                    return;
                                }
                                int length = amProjectActivity.H.length;
                                int i8 = amProjectActivity.I;
                                if (i8 < 0 || i8 >= length) {
                                    return;
                                }
                                if (i8 >= 0) {
                                    boolean[] zArr = amProjectActivity.J;
                                    if (i8 < zArr.length && zArr[i8]) {
                                        z3 = true;
                                    } else if (amProjectActivity.r(data)) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if (amProjectActivity.r(data)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                String strQ = amProjectActivity.q(z3, data);
                                if (strQ == null) {
                                    amProjectActivity.N(amProjectActivity.C(), "ERR_1003", "Failed to resolve media path");
                                    Toast.makeText(amProjectActivity, "Error 1003: Media path invalid", 0).show();
                                    return;
                                }
                                amProjectActivity.H[i8] = strQ;
                                String strZ0 = j3.m.Z0(strQ, "|");
                                String strY0 = j3.m.Y0(strZ0);
                                TextView textView = (TextView) amProjectActivity.K.get(Integer.valueOf(i8));
                                if (textView != null) {
                                    textView.setText("Mapped: ".concat(strY0));
                                    textView.setTextColor(amProjectActivity.E());
                                }
                                m mVar = q0.f4124a;
                                String str = amProjectActivity.f1204w;
                                if (str == null) {
                                    g2.j.K0("projectId");
                                    throw null;
                                }
                                String[] strArr = amProjectActivity.H;
                                g2.j.q(strArr, "<this>");
                                int length2 = strArr.length;
                                q0.y(amProjectActivity, str, length2 != 0 ? length2 != 1 ? new ArrayList(new t2.f(strArr, false)) : e2.a.J(strArr[0]) : t2.l.f4569c);
                                e2.a.H(g2.j.P(amProjectActivity), null, new f0(amProjectActivity, i8, z3, data, strZ0, null), 3);
                                int i9 = 0;
                                for (String str2 : amProjectActivity.H) {
                                    if (str2.length() > 0) {
                                        i9++;
                                    }
                                }
                                amProjectActivity.N(amProjectActivity.E(), "ASSET_OK", "Assigned " + i9 + "/" + amProjectActivity.H.length + " assets");
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        Uri uri = (Uri) obj;
                        int i10 = AmProjectActivity.f1201c0;
                        g2.j.q(amProjectActivity, "this$0");
                        if (uri != null) {
                            e2.a.H(g2.j.P(amProjectActivity), null, new h0(amProjectActivity, uri, null), 3);
                            return;
                        }
                        return;
                }
            }
        }, new b(i5));
    }

    public static final Bitmap p(AmProjectActivity amProjectActivity, String str, boolean z3) {
        Bitmap bitmapDecodeFile;
        amProjectActivity.getClass();
        int i4 = 1;
        try {
            if (z3) {
                bitmapDecodeFile = ThumbnailUtils.createVideoThumbnail(str, 1);
            } else {
                File fileG0 = j.g0(str, "preview_img", amProjectActivity);
                if (fileG0 == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(fileG0.getAbsolutePath(), options);
                while (true) {
                    int i5 = i4 * 2;
                    if (options.outWidth / i5 < 256 || options.outHeight / i5 < 256) {
                        break;
                    }
                    i4 = i5;
                }
                String absolutePath = fileG0.getAbsolutePath();
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i4;
                bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
            }
            return bitmapDecodeFile;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject s(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            String strOptString = jSONObject.optString("path");
            j.p(strOptString, "optString(...)");
            if (strOptString.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void t(SharedPreferences sharedPreferences, u uVar, AmProjectActivity amProjectActivity, TextView textView, TextView textView2) {
        String str = uVar.f4139a;
        amProjectActivity.getClass();
        JSONObject jSONObjectS = s(sharedPreferences, str);
        if (jSONObjectS == null) {
            textView.setText(uVar.f4142d);
            textView.setTextColor(amProjectActivity.G());
            textView2.setVisibility(8);
            return;
        }
        String strOptString = jSONObjectS.optString("path");
        j.p(strOptString, "optString(...)");
        String strY0 = j3.m.Y0(strOptString);
        textView.setText((jSONObjectS.optBoolean("isVideo", false) ? "Video" : "Photo") + ": " + strY0);
        textView.setTextColor(amProjectActivity.E());
        textView2.setVisibility(0);
    }

    public static String y(long j4) {
        long j5 = j4 / 1000;
        if (j5 < 0) {
            j5 = 0;
        }
        long j6 = 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5 / j6), Long.valueOf(j5 % j6)}, 2));
        j.p(str, "format(...)");
        return str;
    }

    public final int A() {
        return ((Number) this.P.a()).intValue();
    }

    public final int B() {
        return ((Number) this.O.a()).intValue();
    }

    public final int C() {
        return ((Number) this.T.a()).intValue();
    }

    public final int D() {
        return ((Number) this.N.a()).intValue();
    }

    public final int E() {
        return ((Number) this.R.a()).intValue();
    }

    public final int F() {
        return ((Number) this.U.a()).intValue();
    }

    public final int G() {
        return ((Number) this.V.a()).intValue();
    }

    public final int H() {
        return ((Number) this.S.a()).intValue();
    }

    public final int I(String str) {
        return getResources().getIdentifier(str, "id", getPackageName());
    }

    public final boolean J(Intent intent, String str, String str2) {
        try {
            f fVar = this.Y;
            Intent intent2 = new Intent(intent);
            intent2.setClassName(str, str2);
            fVar.a(intent2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void K(int i4) {
        if (i4 >= 0) {
            ArrayList arrayList = this.C;
            if (i4 < arrayList.size()) {
                this.E = i4;
                TextView textView = this.f1206y;
                if (textView == null) {
                    j.K0("txtDraftTerpilih");
                    throw null;
                }
                textView.setText((CharSequence) this.D.get(i4));
                getSharedPreferences("NexaPrefs", 0).edit().putString("last_draft", (String) arrayList.get(i4)).apply();
            }
        }
    }

    public final void L(String str) {
        LinearLayout linearLayout = this.B;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        float f4 = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        int i4 = (int) (28 * f4);
        linearLayout2.setPadding(i4, i4, i4, i4);
        linearLayout2.setBackground(u(14.0f, D(), A()));
        ImageView imageView = new ImageView(this);
        int i5 = (int) (24 * f4);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i5, i5));
        imageView.setImageResource(imageView.getResources().getIdentifier("ic_code_xml", "drawable", getPackageName()));
        imageView.setAlpha(0.6f);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(12.5f);
        textView.setTextColor(G());
        textView.setGravity(17);
        textView.setPadding(0, (int) (10 * f4), 0, 0);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
    }

    public final void M() {
        LinearLayout linearLayout = this.B;
        if (linearLayout == null) {
            return;
        }
        ViewParent parent = linearLayout.getParent();
        ViewGroup viewGroup = parent instanceof LinearLayout ? (LinearLayout) parent : null;
        LinearLayout linearLayout2 = this.M;
        if (linearLayout2 != null) {
            ViewParent parent2 = linearLayout2.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(linearLayout2);
            }
        }
        p2.m mVar = q0.f4124a;
        String str = this.f1204w;
        if (str == null) {
            j.K0("projectId");
            throw null;
        }
        l0 l0VarC = q0.c(this, str);
        String str2 = this.f1204w;
        if (str2 == null) {
            j.K0("projectId");
            throw null;
        }
        List<l0> listB = q0.b(this, str2);
        float f4 = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout3 = new LinearLayout(this);
        int i4 = 1;
        linearLayout3.setOrientation(1);
        int i5 = (int) (12 * f4);
        linearLayout3.setPadding(i5, i5, i5, i5);
        linearLayout3.setBackground(u(14.0f, D(), A()));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i6 = 6;
        int i7 = (int) (10 * f4);
        layoutParams.setMargins(0, (int) (6 * f4), 0, i7);
        linearLayout3.setLayoutParams(layoutParams);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        TextView textView = new TextView(this);
        textView.setText("Sound");
        textView.setTextColor(F());
        textView.setTextSize(13.5f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(textView);
        int i8 = 8;
        if (l0VarC != null) {
            View viewC = r0.c(this, "Reset", H());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginEnd((int) (8 * f4));
            viewC.setLayoutParams(layoutParams2);
            viewC.setOnClickListener(new n(this, 5));
            linearLayout4.addView(viewC);
        }
        TextView textViewC = r0.c(this, "Browse", z());
        textViewC.setOnClickListener(new n(this, i6));
        linearLayout4.addView(textViewC);
        linearLayout3.addView(linearLayout4);
        if (listB.isEmpty()) {
            TextView textView2 = new TextView(this);
            textView2.setText("Tidak ada sound bawaan. Tekan Browse untuk memilih sound.");
            textView2.setTextColor(G());
            textView2.setTextSize(11.5f);
            textView2.setPadding(0, (int) (4 * f4), 0, 0);
            linearLayout3.addView(textView2);
        } else {
            for (l0 l0Var : listB) {
                boolean zExists = new File(l0Var.f4091b).exists();
                LinearLayout linearLayout5 = new LinearLayout(this);
                linearLayout5.setOrientation(i4);
                linearLayout5.setPadding(i7, i7, i7, i7);
                linearLayout5.setBackground(u(10.0f, B(), A()));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = (int) (i8 * f4);
                linearLayout5.setLayoutParams(layoutParams3);
                TextView textView3 = new TextView(this);
                textView3.setText(l0Var.f4090a);
                textView3.setTextColor(F());
                textView3.setTextSize(13.0f);
                textView3.setTypeface(textView3.getTypeface(), i4);
                textView3.setMaxLines(i4);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout5.addView(textView3);
                long j4 = l0Var.f4094e;
                String strY = j4 > 0 ? y(j4) : "-";
                TextView textView4 = new TextView(this);
                textView4.setText("Durasi " + strY + "  |  Posisi " + y(l0Var.f4092c) + " - " + y(l0Var.f4093d));
                textView4.setTextColor(G());
                textView4.setTextSize(11.5f);
                int i9 = (int) (((float) 2) * f4);
                textView4.setPadding(0, i9, 0, 0);
                linearLayout5.addView(textView4);
                TextView textView5 = new TextView(this);
                textView5.setText(zExists ? l0VarC != null ? "Manual - dipakai saat Export" : "Preset - dipakai saat Export" : "File sound tidak ditemukan");
                textView5.setTextColor(zExists ? E() : H());
                textView5.setTextSize(11.5f);
                textView5.setPadding(0, i9, 0, 0);
                linearLayout5.addView(textView5);
                linearLayout3.addView(linearLayout5);
                i4 = 1;
                i8 = 8;
            }
        }
        if (viewGroup != null) {
            viewGroup.addView(linearLayout3, viewGroup.indexOfChild(linearLayout) + 1);
        } else {
            linearLayout.addView(linearLayout3);
        }
        this.M = linearLayout3;
    }

    public final void N(int i4, String str, String str2) {
        TextView textView = this.f1207z;
        if (textView == null) {
            j.K0("txtLog");
            throw null;
        }
        textView.setText("[" + str + "] " + str2);
        textView.setTextColor(i4);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0467  */
    /* JADX WARN: Code duplicated, block: B:109:0x046a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0470  */
    /* JADX WARN: Code duplicated, block: B:113:0x0478  */
    /* JADX WARN: Code duplicated, block: B:116:0x047f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0488  */
    /* JADX WARN: Code duplicated, block: B:120:0x0499  */
    /* JADX WARN: Code duplicated, block: B:126:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x04df  */
    /* JADX WARN: Code duplicated, block: B:131:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:132:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:135:0x0520  */
    /* JADX WARN: Code duplicated, block: B:139:0x0539  */
    /* JADX WARN: Code duplicated, block: B:141:0x0541  */
    /* JADX WARN: Code duplicated, block: B:144:0x0548  */
    /* JADX WARN: Code duplicated, block: B:147:0x057c  */
    /* JADX WARN: Code duplicated, block: B:150:0x05b2 A[LOOP:0: B:148:0x05ac->B:150:0x05b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:159:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:161:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0607  */
    /* JADX WARN: Code duplicated, block: B:166:0x0615  */
    /* JADX WARN: Code duplicated, block: B:170:0x0631 A[LOOP:3: B:168:0x062b->B:170:0x0631, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0641  */
    /* JADX WARN: Code duplicated, block: B:176:0x065a  */
    /* JADX WARN: Code duplicated, block: B:178:0x066f  */
    /* JADX WARN: Code duplicated, block: B:191:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:196:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:199:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:201:0x06db  */
    /* JADX WARN: Code duplicated, block: B:205:0x0707  */
    /* JADX WARN: Code duplicated, block: B:207:0x070b  */
    /* JADX WARN: Code duplicated, block: B:208:0x071c  */
    /* JADX WARN: Code duplicated, block: B:210:0x0721  */
    /* JADX WARN: Code duplicated, block: B:212:0x0742  */
    /* JADX WARN: Code duplicated, block: B:213:0x0744  */
    /* JADX WARN: Code duplicated, block: B:215:0x0747  */
    /* JADX WARN: Code duplicated, block: B:216:0x074c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0698 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0687 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x05cd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x06a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0654 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0654 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x0548, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:147:0x057c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x066f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strY;
        String[] strArrBacaDaftarFotoXml;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List list;
        List list2;
        int length;
        int i4;
        String str7;
        int i5;
        int i6;
        String str8;
        String str9;
        String strZ0;
        boolean z3;
        boolean zU0;
        TextView textView;
        String str10;
        String strH;
        Object[] objArrListFiles;
        ArrayList<String> arrayList;
        h hVar;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Integer numValueOf;
        Integer num;
        int iIntValue;
        TextView textView2;
        String strG;
        String strY2;
        JSONObject jSONObject;
        String str11;
        String upperCase;
        String strOptString;
        ArrayList arrayList5;
        Iterator it2;
        String str12;
        String str13 = "";
        super.onCreate(bundle);
        setContentView(getResources().getIdentifier("activity_am_project", "layout", getPackageName()));
        String stringExtra = getIntent().getStringExtra("EXTRA_PROJECT_ID");
        o0 o0VarI = stringExtra != null ? q0.i(this, stringExtra) : null;
        int i7 = 0;
        if (stringExtra == null || o0VarI == null) {
            Toast.makeText(this, "Proyek tidak ditemukan", 0).show();
            finish();
            return;
        }
        this.f1204w = stringExtra;
        this.f1205x = o0VarI;
        p2.m mVar = q0.f4124a;
        try {
            strY = a.Y(new File(q0.e(this, stringExtra), "project.xml"));
        } catch (Exception unused) {
            strY = "";
        }
        this.F = strY;
        View viewFindViewById = findViewById(I("panelDraft"));
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(u(16.0f, D(), A()));
        }
        View viewFindViewById2 = findViewById(I("boxSpinnerContainer"));
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackground(u(10.0f, B(), A()));
        }
        TextView textView3 = (TextView) findViewById(I("txtJudulProyek"));
        o0 o0Var = this.f1205x;
        if (o0Var == null) {
            j.K0("project");
            throw null;
        }
        textView3.setText(o0Var.f4112b);
        String str14 = "txtDraftTerpilih";
        View viewFindViewById3 = findViewById(I("txtDraftTerpilih"));
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1206y = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(I("txtLogEksekusi"));
        j.p(viewFindViewById4, "findViewById(...)");
        this.f1207z = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(I("txtJumlahSlot"));
        j.p(viewFindViewById5, "findViewById(...)");
        this.A = (TextView) viewFindViewById5;
        this.B = (LinearLayout) findViewById(I("wadahDaftarMedia"));
        TextView textView4 = this.f1207z;
        if (textView4 == null) {
            j.K0("txtLog");
            throw null;
        }
        textView4.setBackground(u(10.0f, D(), A()));
        String str15 = "NexaPrefs";
        int i8 = 1;
        this.G = getSharedPreferences("NexaPrefs", 0).getBoolean("zoom_diperkecil", true);
        View viewFindViewById6 = findViewById(I("btnKembaliAtas"));
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new n(this, i7));
        }
        View viewFindViewById7 = findViewById(I("btnKonfigurasi"));
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(new n(this, i8));
        }
        View viewFindViewById8 = findViewById(I("boxSpinnerContainer"));
        int i9 = 2;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new n(this, i9));
        }
        ((Button) findViewById(I("btnKembali"))).setOnClickListener(new n(this, 3));
        ((Button) findViewById(I("btnExport"))).setOnClickListener(new n(this, 4));
        new Thread(new a.d(15, this)).start();
        LinearLayout linearLayout = this.B;
        LinkedHashMap linkedHashMap = this.K;
        String str16 = "projectId";
        String str17 = "]";
        String str18 = "|";
        if (linearLayout == null) {
            str = "projectId";
            str2 = "";
            str3 = "txtDraftTerpilih";
            str4 = "NexaPrefs";
            str5 = "|";
        } else {
            linearLayout.removeAllViews();
            linkedHashMap.clear();
            LinkedHashMap linkedHashMap2 = this.L;
            linkedHashMap2.clear();
            if (this.F.length() == 0) {
                this.H = new String[0];
                this.J = new boolean[0];
                TextView textView5 = this.A;
                if (textView5 == null) {
                    j.K0("txtJumlahSlot");
                    throw null;
                }
                textView5.setText("0 slot");
                L("File XML proyek tidak ditemukan.");
                N(C(), "ERR_1001", "Project XML is empty or unreadable");
            } else {
                try {
                    strArrBacaDaftarFotoXml = NativeInjectorEngine.f1208a.bacaDaftarFotoXml(this.F);
                } catch (Exception unused2) {
                    strArrBacaDaftarFotoXml = new String[0];
                }
                TextView textView6 = this.A;
                if (textView6 == null) {
                    j.K0("txtJumlahSlot");
                    throw null;
                }
                textView6.setText(strArrBacaDaftarFotoXml.length + " slot");
                p2.m mVar2 = q0.f4124a;
                String str19 = this.f1204w;
                if (str19 == null) {
                    j.K0("projectId");
                    throw null;
                }
                int length2 = strArrBacaDaftarFotoXml.length;
                o0 o0VarI2 = q0.i(this, str19);
                if (o0VarI2 != null && o0VarI2.f4115e != length2) {
                    try {
                        q0.x(this, o0.a(o0VarI2, null, length2, null, 47));
                    } catch (Exception unused3) {
                    }
                }
                String str20 = "SYS_READY";
                if (strArrBacaDaftarFotoXml.length == 0) {
                    this.H = new String[0];
                    this.J = new boolean[0];
                    L("Keyframe/Preset mode active.\nNo replaceable media slots required.");
                    N(H(), "SYS_READY", "Preset loaded (No media slots)");
                } else {
                    int length3 = strArrBacaDaftarFotoXml.length;
                    String[] strArr = new String[length3];
                    for (int i10 = 0; i10 < length3; i10++) {
                        strArr[i10] = "";
                    }
                    this.H = strArr;
                    int length4 = strArrBacaDaftarFotoXml.length;
                    boolean[] zArr = new boolean[length4];
                    for (int i11 = 0; i11 < length4; i11++) {
                        zArr[i11] = false;
                    }
                    this.J = zArr;
                    float f4 = getResources().getDisplayMetrics().density;
                    int length5 = strArrBacaDaftarFotoXml.length;
                    final int i12 = 0;
                    while (i12 < length5) {
                        int i13 = length5;
                        List listT0 = j3.m.T0(strArrBacaDaftarFotoXml[i12], new String[]{str18});
                        String strF = (String) t2.j.z0(listT0, 0);
                        if (strF == null) {
                            strF = x.f("Slot ", i12 + 1);
                        }
                        String str21 = strF;
                        String str22 = (String) t2.j.z0(listT0, 1);
                        if (str22 == null) {
                            str22 = "Unmapped";
                        }
                        String str23 = str22;
                        String str24 = str15;
                        String str25 = (String) t2.j.z0(listT0, 2);
                        if (str25 == null) {
                            str25 = "0.0s";
                        }
                        String str26 = str25;
                        String str27 = str14;
                        String str28 = (String) t2.j.z0(listT0, 3);
                        if (str28 == null) {
                            str28 = str13;
                        }
                        this.J[i12] = j3.m.U0(str28, "TXT_");
                        LinearLayout linearLayout2 = new LinearLayout(this);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i14 = (int) (12 * f4);
                        linearLayout2.setPadding(i14, i14, i14, i14);
                        String str29 = str18;
                        String str30 = str13;
                        String str31 = str20;
                        linearLayout2.setBackground(u(14.0f, D(), A()));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.setMargins(0, 0, 0, (int) (10 * f4));
                        linearLayout2.setLayoutParams(layoutParams);
                        ImageView imageView = new ImageView(this);
                        int i15 = (int) (52 * f4);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i15, i15);
                        layoutParams2.setMarginEnd(i14);
                        imageView.setLayoutParams(layoutParams2);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        imageView.setClipToOutline(true);
                        imageView.setBackground(u(10.0f, B(), A()));
                        linkedHashMap2.put(Integer.valueOf(i12), imageView);
                        linearLayout2.addView(imageView);
                        LinearLayout linearLayout3 = new LinearLayout(this);
                        linearLayout3.setOrientation(1);
                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                        layoutParams3.setMarginEnd((int) (8 * f4));
                        linearLayout3.setLayoutParams(layoutParams3);
                        TextView textView7 = new TextView(this);
                        textView7.setText(str21 + "  [" + str26 + "]");
                        textView7.setTextColor(F());
                        textView7.setTextSize(13.0f);
                        textView7.setTypeface(textView7.getTypeface(), 1);
                        textView7.setMaxLines(1);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView7.setEllipsize(truncateAt);
                        TextView textView8 = new TextView(this);
                        textView8.setText("Ref: ".concat(str23));
                        textView8.setTextColor(G());
                        textView8.setTextSize(11.5f);
                        textView8.setMaxLines(1);
                        textView8.setEllipsize(truncateAt);
                        linkedHashMap.put(Integer.valueOf(i12), textView8);
                        linearLayout3.addView(textView7);
                        linearLayout3.addView(textView8);
                        linearLayout2.addView(linearLayout3);
                        View viewC = r0.c(this, "Browse", z());
                        final int i16 = 0;
                        viewC.setOnClickListener(new View.OnClickListener(this) { // from class: p2.p

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ AmProjectActivity f4118b;

                            {
                                this.f4118b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws Exception {
                                int i17 = i16;
                                int i18 = i12;
                                AmProjectActivity amProjectActivity = this.f4118b;
                                switch (i17) {
                                    case 0:
                                        int i19 = AmProjectActivity.f1201c0;
                                        g2.j.q(amProjectActivity, "this$0");
                                        amProjectActivity.X = null;
                                        amProjectActivity.I = i18;
                                        amProjectActivity.x(amProjectActivity.J[i18]);
                                        break;
                                    default:
                                        int i20 = AmProjectActivity.f1201c0;
                                        g2.j.q(amProjectActivity, "this$0");
                                        amProjectActivity.X = null;
                                        amProjectActivity.I = i18;
                                        amProjectActivity.x(amProjectActivity.J[i18]);
                                        break;
                                }
                            }
                        });
                        viewC.setOnLongClickListener(new q(this, i16));
                        linearLayout2.addView(viewC);
                        final int i17 = 1;
                        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: p2.p

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ AmProjectActivity f4118b;

                            {
                                this.f4118b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws Exception {
                                int i18 = i17;
                                int i19 = i12;
                                AmProjectActivity amProjectActivity = this.f4118b;
                                switch (i18) {
                                    case 0:
                                        int i110 = AmProjectActivity.f1201c0;
                                        g2.j.q(amProjectActivity, "this$0");
                                        amProjectActivity.X = null;
                                        amProjectActivity.I = i19;
                                        amProjectActivity.x(amProjectActivity.J[i19]);
                                        break;
                                    default:
                                        int i20 = AmProjectActivity.f1201c0;
                                        g2.j.q(amProjectActivity, "this$0");
                                        amProjectActivity.X = null;
                                        amProjectActivity.I = i19;
                                        amProjectActivity.x(amProjectActivity.J[i19]);
                                        break;
                                }
                            }
                        });
                        linearLayout.addView(linearLayout2);
                        i12++;
                        length5 = i13;
                        str15 = str24;
                        str16 = str16;
                        str14 = str27;
                        str18 = str29;
                        str13 = str30;
                        str20 = str31;
                        linkedHashMap2 = linkedHashMap3;
                    }
                    str = str16;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str18;
                    N(z(), str20, strArrBacaDaftarFotoXml.length + " media slots mapped");
                }
            }
            str = "projectId";
            str2 = "";
            str3 = "txtDraftTerpilih";
            str4 = "NexaPrefs";
            str5 = "|";
        }
        int length6 = this.H.length;
        l lVar = l.f4569c;
        if (length6 != 0) {
            p2.m mVar3 = q0.f4124a;
            String str32 = this.f1204w;
            if (str32 == null) {
                j.K0(str);
                throw null;
            }
            File file = new File(q0.e(this, str32), "slots.json");
            if (file.exists()) {
                try {
                    JSONArray jSONArray = new JSONArray(a.Y(file));
                    int length7 = jSONArray.length();
                    ArrayList arrayList6 = new ArrayList(length7);
                    int i18 = 0;
                    while (i18 < length7) {
                        str6 = str2;
                        try {
                            arrayList6.add(jSONArray.optString(i18, str6));
                            i18++;
                            str2 = str6;
                        } catch (Exception unused4) {
                            list = lVar;
                            list2 = list;
                            if (!list2.isEmpty()) {
                                str7 = "]";
                            } else {
                                length = this.H.length;
                                i4 = 0;
                                while (i4 < length) {
                                    str8 = (String) t2.j.z0(list2, i4);
                                    if (str8 == null) {
                                        str8 = str6;
                                    }
                                    if (str8.length() == 0) {
                                        str9 = str5;
                                    } else {
                                        str9 = str5;
                                        strZ0 = j3.m.Z0(str8, str9);
                                        if (new File(strZ0).exists()) {
                                            this.H[i4] = str8;
                                            if (this.J[i4]) {
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                            }
                                            zU0 = j3.m.U0(strZ0, q0.u(this).getAbsolutePath() + File.separator);
                                            textView = (TextView) linkedHashMap.get(Integer.valueOf(i4));
                                            if (textView != null) {
                                                String strY0 = j3.m.Y0(strZ0);
                                                if (zU0) {
                                                    str10 = "  (preset)";
                                                } else {
                                                    str10 = str6;
                                                }
                                                textView.setText("Mapped: " + strY0 + str10);
                                                textView.setTextColor(E());
                                            }
                                            lVar = lVar;
                                            boolean z4 = z3;
                                            linkedHashMap = linkedHashMap;
                                            a.H(j.P(this), null, new j0(this, i4, strZ0, z4, null), 3);
                                        }
                                        i4++;
                                        str17 = str17;
                                        str5 = str9;
                                        linkedHashMap = linkedHashMap;
                                        lVar = lVar;
                                    }
                                    i4++;
                                    str17 = str17;
                                    str5 = str9;
                                    linkedHashMap = linkedHashMap;
                                    lVar = lVar;
                                }
                                lVar = lVar;
                                str7 = str17;
                                i6 = 0;
                                for (String str33 : this.H) {
                                    if (str33.length() > 0) {
                                        i6++;
                                    }
                                }
                                if (i6 > 0) {
                                    N(E(), "ASSET_OK", "Restored " + i6 + "/" + this.H.length + " assets");
                                }
                            }
                            M();
                            strH = j.H(this);
                            if (j.c0(this)) {
                                List listT1 = j3.m.T0(j.J0("ls -t \"" + strH + "/\""), new String[]{ShellUtils.COMMAND_LINE_END});
                                arrayList5 = new ArrayList(k.t0(listT1, 10));
                                it2 = listT1.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(j3.m.c1((String) it2.next()).toString());
                                }
                                arrayList = new ArrayList();
                                while (r1.hasNext()) {
                                    str12 = (String) obj;
                                    if (str12.length() <= 0) {
                                    }
                                }
                            } else {
                                objArrListFiles = new File(strH).listFiles(new m0(2));
                                if (objArrListFiles != null) {
                                    hVar = new h(4);
                                    if (objArrListFiles.length != 0) {
                                        objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                                        j.p(objArrListFiles, "copyOf(...)");
                                        if (objArrListFiles.length > 1) {
                                            Arrays.sort(objArrListFiles, hVar);
                                        }
                                    }
                                    List listS0 = k.s0(objArrListFiles);
                                    arrayList2 = new ArrayList(k.t0(listS0, 10));
                                    it = listS0.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(((File) it.next()).getName());
                                    }
                                    arrayList = arrayList2;
                                } else {
                                    arrayList = lVar;
                                }
                            }
                            arrayList3 = this.C;
                            arrayList3.clear();
                            arrayList4 = this.D;
                            arrayList4.clear();
                            this.E = -1;
                            for (String str34 : arrayList) {
                                strG = j.G(this, str34);
                                j.q(strG, "path");
                                if (j.c0(this)) {
                                    strY2 = j.J0("cat \"" + strG + "\"");
                                } else {
                                    try {
                                        strY2 = a.Y(new File(strG));
                                    } catch (Exception unused5) {
                                        strY2 = str6;
                                    }
                                }
                                if (!j3.m.K0(strY2)) {
                                    try {
                                        jSONObject = new JSONObject(strY2);
                                    } catch (Exception unused6) {
                                        jSONObject = null;
                                    }
                                    if (jSONObject != null) {
                                        str11 = "Untitled Project";
                                        if (jSONObject.has("name")) {
                                            strOptString = jSONObject.optString("name");
                                            if (!j3.m.K0(strOptString)) {
                                                str11 = strOptString;
                                            }
                                        }
                                        if (str34.length() >= 4) {
                                            String strSubstring = str34.substring(0, 4);
                                            j.p(strSubstring, "substring(...)");
                                            upperCase = strSubstring.toUpperCase(Locale.ROOT);
                                        } else {
                                            upperCase = str34.toUpperCase(Locale.ROOT);
                                        }
                                        j.p(upperCase, "toUpperCase(...)");
                                        arrayList4.add(str11 + "  [ID: " + upperCase + str7);
                                        arrayList3.add(str34);
                                    }
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                textView2 = this.f1206y;
                                if (textView2 == null) {
                                    j.K0(str3);
                                    throw null;
                                }
                                textView2.setText("No drafts found");
                                N(C(), "ERR_1000", "No valid CapCut drafts found");
                                return;
                            }
                            String string = getSharedPreferences(str4, 0).getString("last_draft", null);
                            j.q(arrayList3, "<this>");
                            numValueOf = Integer.valueOf(arrayList3.indexOf(string));
                            if (numValueOf.intValue() >= 0) {
                                num = numValueOf;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            K(iIntValue);
                        }
                    }
                    str6 = str2;
                    list = arrayList6;
                } catch (Exception unused7) {
                    str6 = str2;
                }
                list2 = list;
            } else {
                list2 = lVar;
                str6 = str2;
            }
            if (!list2.isEmpty()) {
                length = this.H.length;
                i4 = 0;
                while (i4 < length) {
                    str8 = (String) t2.j.z0(list2, i4);
                    if (str8 == null) {
                        str8 = str6;
                    }
                    if (str8.length() == 0) {
                        str9 = str5;
                    } else {
                        str9 = str5;
                        strZ0 = j3.m.Z0(str8, str9);
                        if (new File(strZ0).exists()) {
                            this.H[i4] = str8;
                            if (this.J[i4] || j3.m.T0(str8, new String[]{str9}).size() >= 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zU0 = j3.m.U0(strZ0, q0.u(this).getAbsolutePath() + File.separator);
                            textView = (TextView) linkedHashMap.get(Integer.valueOf(i4));
                            if (textView != null) {
                                String strY1 = j3.m.Y0(strZ0);
                                if (zU0) {
                                    str10 = "  (preset)";
                                } else {
                                    str10 = str6;
                                }
                                textView.setText("Mapped: " + strY1 + str10);
                                textView.setTextColor(E());
                            }
                            lVar = lVar;
                            boolean z5 = z3;
                            linkedHashMap = linkedHashMap;
                            a.H(j.P(this), null, new j0(this, i4, strZ0, z5, null), 3);
                        }
                        i4++;
                        str17 = str17;
                        str5 = str9;
                        linkedHashMap = linkedHashMap;
                        lVar = lVar;
                    }
                    i4++;
                    str17 = str17;
                    str5 = str9;
                    linkedHashMap = linkedHashMap;
                    lVar = lVar;
                }
                lVar = lVar;
                str7 = str17;
                i6 = 0;
                while (i5 < r1) {
                    if (str33.length() > 0) {
                        i6++;
                    }
                }
                if (i6 > 0) {
                    N(E(), "ASSET_OK", "Restored " + i6 + "/" + this.H.length + " assets");
                }
            }
            M();
            strH = j.H(this);
            if (j.c0(this)) {
                List listT2 = j3.m.T0(j.J0("ls -t \"" + strH + "/\""), new String[]{ShellUtils.COMMAND_LINE_END});
                arrayList5 = new ArrayList(k.t0(listT2, 10));
                it2 = listT2.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(j3.m.c1((String) it2.next()).toString());
                }
                arrayList = new ArrayList();
                for (Object obj : arrayList5) {
                    str12 = (String) obj;
                    if (str12.length() <= 0 && !j.d(str12, "nexa_photos")) {
                        arrayList.add(obj);
                    }
                }
            } else {
                objArrListFiles = new File(strH).listFiles(new m0(2));
                if (objArrListFiles != null) {
                    hVar = new h(4);
                    if (objArrListFiles.length != 0) {
                        objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                        j.p(objArrListFiles, "copyOf(...)");
                        if (objArrListFiles.length > 1) {
                            Arrays.sort(objArrListFiles, hVar);
                        }
                    }
                    List listS1 = k.s0(objArrListFiles);
                    arrayList2 = new ArrayList(k.t0(listS1, 10));
                    it = listS1.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((File) it.next()).getName());
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = lVar;
                }
            }
            arrayList3 = this.C;
            arrayList3.clear();
            arrayList4 = this.D;
            arrayList4.clear();
            this.E = -1;
            while (r0.hasNext()) {
                strG = j.G(this, str34);
                j.q(strG, "path");
                if (j.c0(this)) {
                    strY2 = j.J0("cat \"" + strG + "\"");
                } else {
                    strY2 = a.Y(new File(strG));
                }
                if (!j3.m.K0(strY2)) {
                    jSONObject = new JSONObject(strY2);
                    if (jSONObject != null) {
                        str11 = "Untitled Project";
                        if (jSONObject.has("name") && !jSONObject.isNull("name")) {
                            strOptString = jSONObject.optString("name");
                            if (!j3.m.K0(strOptString)) {
                                str11 = strOptString;
                            }
                        }
                        if (str34.length() >= 4) {
                            String strSubstring2 = str34.substring(0, 4);
                            j.p(strSubstring2, "substring(...)");
                            upperCase = strSubstring2.toUpperCase(Locale.ROOT);
                        } else {
                            upperCase = str34.toUpperCase(Locale.ROOT);
                        }
                        j.p(upperCase, "toUpperCase(...)");
                        arrayList4.add(str11 + "  [ID: " + upperCase + str7);
                        arrayList3.add(str34);
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                textView2 = this.f1206y;
                if (textView2 == null) {
                    j.K0(str3);
                    throw null;
                }
                textView2.setText("No drafts found");
                N(C(), "ERR_1000", "No valid CapCut drafts found");
                return;
            }
            String string2 = getSharedPreferences(str4, 0).getString("last_draft", null);
            j.q(arrayList3, "<this>");
            numValueOf = Integer.valueOf(arrayList3.indexOf(string2));
            if (numValueOf.intValue() >= 0) {
                num = numValueOf;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            K(iIntValue);
        }
        str6 = str2;
        str7 = "]";
        M();
        strH = j.H(this);
        if (j.c0(this)) {
            List listT3 = j3.m.T0(j.J0("ls -t \"" + strH + "/\""), new String[]{ShellUtils.COMMAND_LINE_END});
            arrayList5 = new ArrayList(k.t0(listT3, 10));
            it2 = listT3.iterator();
            while (it2.hasNext()) {
                arrayList5.add(j3.m.c1((String) it2.next()).toString());
            }
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                str12 = (String) obj;
                if (str12.length() <= 0) {
                }
            }
        } else {
            objArrListFiles = new File(strH).listFiles(new m0(2));
            if (objArrListFiles != null) {
                hVar = new h(4);
                if (objArrListFiles.length != 0) {
                    objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                    j.p(objArrListFiles, "copyOf(...)");
                    if (objArrListFiles.length > 1) {
                        Arrays.sort(objArrListFiles, hVar);
                    }
                }
                List listS2 = k.s0(objArrListFiles);
                arrayList2 = new ArrayList(k.t0(listS2, 10));
                it = listS2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((File) it.next()).getName());
                }
                arrayList = arrayList2;
            } else {
                arrayList = lVar;
            }
        }
        arrayList3 = this.C;
        arrayList3.clear();
        arrayList4 = this.D;
        arrayList4.clear();
        this.E = -1;
        while (r0.hasNext()) {
            strG = j.G(this, str34);
            j.q(strG, "path");
            if (j.c0(this)) {
                strY2 = j.J0("cat \"" + strG + "\"");
            } else {
                strY2 = a.Y(new File(strG));
            }
            if (!j3.m.K0(strY2)) {
                jSONObject = new JSONObject(strY2);
                if (jSONObject != null) {
                    str11 = "Untitled Project";
                    if (jSONObject.has("name")) {
                        strOptString = jSONObject.optString("name");
                        if (!j3.m.K0(strOptString)) {
                            str11 = strOptString;
                        }
                    }
                    if (str34.length() >= 4) {
                        String strSubstring3 = str34.substring(0, 4);
                        j.p(strSubstring3, "substring(...)");
                        upperCase = strSubstring3.toUpperCase(Locale.ROOT);
                    } else {
                        upperCase = str34.toUpperCase(Locale.ROOT);
                    }
                    j.p(upperCase, "toUpperCase(...)");
                    arrayList4.add(str11 + "  [ID: " + upperCase + str7);
                    arrayList3.add(str34);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            textView2 = this.f1206y;
            if (textView2 == null) {
                j.K0(str3);
                throw null;
            }
            textView2.setText("No drafts found");
            N(C(), "ERR_1000", "No valid CapCut drafts found");
            return;
        }
        String string3 = getSharedPreferences(str4, 0).getString("last_draft", null);
        j.q(arrayList3, "<this>");
        numValueOf = Integer.valueOf(arrayList3.indexOf(string3));
        if (numValueOf.intValue() >= 0) {
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        K(iIntValue);
    }

    public final String q(boolean z3, Uri uri) {
        String string;
        String str = "";
        try {
            try {
                Cursor cursorQuery = getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    if (cursorQuery.moveToFirst() && (string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"))) != null) {
                        str = string;
                    }
                    cursorQuery.close();
                }
            } catch (Exception unused) {
            }
            if (str.length() == 0) {
                return null;
            }
            if (!z3) {
                s2.a aVarU = j.U(this, str);
                return str + "|" + ((Number) aVarU.f4404c).intValue() + "|" + ((Number) aVarU.f4405d).intValue();
            }
            int i4 = 720;
            int i5 = 1280;
            long j4 = 0;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(9);
                if (strExtractMetadata != null && strExtractMetadata.length() != 0) {
                    i4 = Integer.parseInt(strExtractMetadata);
                }
                if (strExtractMetadata2 != null && strExtractMetadata2.length() != 0) {
                    i5 = Integer.parseInt(strExtractMetadata2);
                }
                if (strExtractMetadata4 != null && strExtractMetadata4.length() != 0) {
                    j4 = Long.parseLong(strExtractMetadata4) * 1000;
                }
                if (j.d(strExtractMetadata3, "90") || j.d(strExtractMetadata3, "270")) {
                    int i6 = i5;
                    i5 = i4;
                    i4 = i6;
                }
                mediaMetadataRetriever.release();
            } catch (Exception unused2) {
            }
            return str + "|" + i4 + "|" + i5 + "|" + j4;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public final boolean r(Uri uri) {
        String type = getContentResolver().getType(uri);
        if (type != null) {
            return j3.m.U0(type, "video/");
        }
        String string = uri.toString();
        j.p(string, "toString(...)");
        return j3.m.D0(string, "/video/", true);
    }

    public final GradientDrawable u(float f4, int i4, int i5) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i4);
        gradientDrawable.setCornerRadius(r0.b(this, f4));
        int iB = r0.b(this, 1.0f);
        if (iB < 1) {
            iB = 1;
        }
        gradientDrawable.setStroke(iB, i5);
        return gradientDrawable;
    }

    public final Dialog v(LinearLayout linearLayout) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        if (window != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, r0.b(this, 20.0f)));
            window.setLayout(-1, -2);
        }
        return dialog;
    }

    public final LinearLayout w(p2.x xVar, float f4) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setText(xVar.b());
        textView.setTextColor(F());
        textView.setTextSize(14.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(xVar.a());
        textView2.setTextColor(G());
        textView2.setTextSize(11.5f);
        textView2.setPadding(0, (int) (2 * f4), 0, 0);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public final void x(boolean z3) throws Exception {
        Intent intent;
        if (z3) {
            intent = new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            intent.setType("video/*");
        } else {
            intent = new Intent("android.intent.action.PICK");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        String str = z3 ? "galeri_video" : "galeri_media";
        d dVar = this.f1202a0;
        String string = ((SharedPreferences) dVar.a()).getString(str, null);
        if (string != null && j3.m.D0(string, "/", false)) {
            if (J(intent, j3.m.Z0(string, "/"), j3.m.W0(string, "/"))) {
                return;
            } else {
                ((SharedPreferences) dVar.a()).edit().remove(str).apply();
            }
        }
        List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intent, 0);
        j.p(listQueryIntentActivities, "queryIntentActivities(...)");
        if (listQueryIntentActivities.isEmpty()) {
            this.Y.a(intent);
            return;
        }
        if (listQueryIntentActivities.size() != 1) {
            ArrayList arrayList = new ArrayList(k.t0(listQueryIntentActivities, 10));
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).loadLabel(getPackageManager()).toString());
            }
            new AlertDialog.Builder(this).setTitle("Pilih aplikasi galeri").setItems((String[]) arrayList.toArray(new String[0]), new o2.k(listQueryIntentActivities, this, str, intent)).show();
            return;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        ((SharedPreferences) dVar.a()).edit().putString(str, activityInfo.packageName + "/" + activityInfo.name).apply();
        String str2 = activityInfo.packageName;
        j.p(str2, "packageName");
        String str3 = activityInfo.name;
        j.p(str3, "name");
        J(intent, str2, str3);
    }

    public final int z() {
        return ((Number) this.Q.a()).intValue();
    }
}
