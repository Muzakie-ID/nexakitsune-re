package com.nexa_kitsune;

import android.app.Dialog;
import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.Window;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Toast;
import b3.k;
import e2.a;
import f.m;
import g2.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import k3.f0;
import k3.v;
import o2.e1;
import o2.h1;
import o2.j0;
import o2.j1;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class MediaHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MediaHelper f1140a = new MediaHelper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f1141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f1142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String[] f1143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashMap f1144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f1145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j0 f1146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f1147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f1148i;

    static {
        System.loadLibrary("myapplication");
        f1141b = "";
        f1142c = "";
        f1143d = new String[0];
        f1144e = new LinkedHashMap();
        f1145f = new ArrayList();
        f1147h = "";
        f1148i = "";
    }

    public static void a(String str) {
        j.q(str, "drafId");
        if (j.d(f1141b, str)) {
            return;
        }
        a.H(f0.f3378c, v.f3438b, new h1(str, null), 2);
    }

    public static void b(Context context, Uri uri) {
        String string;
        j.q(context, "context");
        String str = "";
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst() && (string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"))) != null) {
                    str = string;
                }
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        if (str.length() == 0) {
            Toast.makeText(context, "Gagal mendapatkan lokasi foto!", 0).show();
            return;
        }
        f1144e.put(f1147h, str);
        ArrayList arrayList = f1145f;
        int iIndexOf = arrayList.indexOf(f1147h);
        if (iIndexOf != -1) {
            arrayList.set(iIndexOf, str);
            j0 j0Var = f1146g;
            if (j0Var != null) {
                j0Var.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    public static void c(m mVar, String str) {
        j.q(str, "idDraf");
        f1148i = str;
        f1144e.clear();
        Dialog dialog = new Dialog(mVar);
        dialog.setContentView(R.layout.dialog_media_list);
        Window window = dialog.getWindow();
        int i4 = 0;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        Button button = (Button) dialog.findViewById(R.id.btnBatalDialog);
        Button button2 = (Button) dialog.findViewById(R.id.btnSimpanDialog);
        button.setOnClickListener(new e1(dialog, i4));
        if (j.d(f1141b, str)) {
            String[] strArr = f1143d;
            if (!(strArr.length == 0)) {
                d(dialog, mVar, strArr);
            } else {
                Toast.makeText(mVar, "Memuat data...", 0).show();
                a.H(f0.f3378c, v.f3438b, new j1(str, dialog, mVar, null), 2);
            }
        } else {
            Toast.makeText(mVar, "Memuat data...", 0).show();
            a.H(f0.f3378c, v.f3438b, new j1(str, dialog, mVar, null), 2);
        }
        button2.setOnClickListener(new o2.a(dialog, 3, mVar));
    }

    public static final void d(Dialog dialog, Context context, String[] strArr) {
        ArrayList arrayList = f1145f;
        arrayList.clear();
        j.q(arrayList, "<this>");
        j.q(strArr, "elements");
        arrayList.addAll(k.s0(strArr));
        GridView gridView = (GridView) dialog.findViewById(R.id.gridMediaPreview);
        j0 j0Var = new j0(context, arrayList);
        f1146g = j0Var;
        gridView.setAdapter((ListAdapter) j0Var);
        dialog.show();
    }

    public final native boolean nativeExecuteRoot(String str);

    public final native String[] nativeGetMediaPaths(String str);

    public final native String nativeReadRootFile(String str);

    public final native String nativeReplaceMediaBatch(String str, String str2);
}
