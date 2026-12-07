package com.nexa_kitsune.amTcc;

import android.R;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.f;
import com.google.android.material.datepicker.n;
import com.nexa_kitsune.amTcc.AmActivity;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import d.b;
import e2.a;
import f.m;
import g2.j;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import o2.m0;
import p2.c;
import p2.o0;
import p2.q0;
import p2.r0;
import s2.d;
import t2.l;
import y.h;

/* JADX INFO: loaded from: classes.dex */
public final class AmActivity extends m {
    public static final /* synthetic */ int H = 0;
    public final d C;
    public final d D;
    public final f G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayout f1197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f1198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f1199y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SimpleDateFormat f1200z = new SimpleDateFormat("dd MMM yyyy, HH:mm", new Locale("id", "ID"));
    public final d A = new d(new c(this, 4));
    public final d B = new d(new c(this, 2));
    public final d E = new d(new c(this, 5));
    public final d F = new d(new c(this, 6));

    public AmActivity() {
        int i4 = 0;
        this.C = new d(new c(this, i4));
        int i5 = 3;
        this.D = new d(new c(this, i5));
        this.G = l(new n0.d(i5, this), new b(i4));
    }

    public static final String p(AmActivity amActivity, Uri uri) {
        String string;
        amActivity.getClass();
        try {
            Cursor cursorQuery = amActivity.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                    try {
                        a.k(cursorQuery, null);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        a.k(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                string = null;
            }
        } catch (Exception unused2) {
            string = null;
        }
        if (string == null) {
            String lastPathSegment = uri.getLastPathSegment();
            String strY0 = lastPathSegment != null ? j3.m.Y0(lastPathSegment) : null;
            string = strY0 == null ? "" : strY0;
        }
        String strB1 = j3.m.b1(string, ".", string);
        return j3.m.K0(strB1) ? "Proyek Baru" : strB1;
    }

    public final void A(LinearLayout linearLayout, String str, String str2) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(x());
        textView.setTextSize(17.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(str2 != null ? str2 : "");
        textView2.setVisibility(str2 == null ? 8 : 0);
        textView2.setTextColor(y());
        textView2.setTextSize(11.5f);
        textView2.setPadding(0, u(2.0f), 0, 0);
        linearLayout.addView(textView2);
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, u(12.0f)));
        linearLayout.addView(view);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final void B() {
        List<o0> listB0;
        Bitmap bitmapDecodeFile;
        ?? r3 = 1;
        File[] fileArrListFiles = q0.u(this).listFiles(new m0(1 == true ? 1 : 0));
        final int i4 = 0;
        if (fileArrListFiles == null) {
            listB0 = l.f4569c;
        } else {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                p2.m mVar = q0.f4124a;
                String name = file.getName();
                j.p(name, "getName(...)");
                o0 o0VarI = q0.i(this, name);
                if (o0VarI != null) {
                    arrayList.add(o0VarI);
                }
            }
            listB0 = t2.j.B0(arrayList, new h(3));
        }
        LinearLayout linearLayout = this.f1197w;
        if (linearLayout == null) {
            j.K0("wadahProyek");
            throw null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.f1199y;
        if (textView == null) {
            j.K0("txtJumlah");
            throw null;
        }
        textView.setText(String.valueOf(listB0.size()));
        View view = this.f1198x;
        if (view == null) {
            j.K0("emptyState");
            throw null;
        }
        view.setVisibility(listB0.isEmpty() ? 0 : 8);
        for (final o0 o0Var : listB0) {
            LinearLayout linearLayout2 = this.f1197w;
            if (linearLayout2 == null) {
                j.K0("wadahProyek");
                throw null;
            }
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            linearLayout3.setPadding(u(12.0f), u(12.0f), u(6.0f), u(12.0f));
            linearLayout3.setBackground(r0.a(this, ((Number) this.A.a()).intValue(), 14.0f));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = u(10.0f);
            linearLayout3.setLayoutParams(layoutParams);
            linearLayout3.setClickable(r3);
            linearLayout3.setFocusable((boolean) r3);
            linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: p2.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ AmActivity f4027b;

                {
                    this.f4027b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i5 = i4;
                    o0 o0Var2 = o0Var;
                    AmActivity amActivity = this.f4027b;
                    switch (i5) {
                        case 0:
                            int i6 = AmActivity.H;
                            g2.j.q(amActivity, "this$0");
                            g2.j.q(o0Var2, "$p");
                            amActivity.startActivity(new Intent(amActivity, (Class<?>) AmProjectActivity.class).putExtra("EXTRA_PROJECT_ID", o0Var2.f4111a));
                            break;
                        default:
                            int i7 = AmActivity.H;
                            g2.j.q(amActivity, "this$0");
                            g2.j.q(o0Var2, "$p");
                            LinearLayout linearLayoutT = amActivity.t();
                            amActivity.A(linearLayoutT, o0Var2.f4112b, o0Var2.f4113c + "  |  " + o0Var2.f4115e + " slot media");
                            Dialog dialog = new Dialog(amActivity);
                            int i8 = 1;
                            dialog.requestWindowFeature(1);
                            dialog.setContentView(linearLayoutT);
                            Window window = dialog.getWindow();
                            if (window != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setColor(0);
                                window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                                window.setLayout(-1, -2);
                            }
                            linearLayoutT.addView(amActivity.q(null, "Ganti Nama", null, amActivity.x(), new j(dialog, amActivity, o0Var2, i8)));
                            linearLayoutT.addView(amActivity.q(null, "Hapus Proyek", null, ((Number) amActivity.D.a()).intValue(), new j(dialog, amActivity, o0Var2, 2)));
                            TextView textViewC = amActivity.C("Tutup", amActivity.v(), new i(dialog, 3));
                            textViewC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            linearLayoutT.addView(textViewC);
                            dialog.show();
                            break;
                    }
                }
            });
            ImageView imageView = new ImageView(this);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(u(56.0f), u(56.0f));
            layoutParams2.setMarginEnd(u(14.0f));
            imageView.setLayoutParams(layoutParams2);
            imageView.setBackground(r0.a(this, w(), 10.0f));
            imageView.setClipToOutline(r3);
            if (o0Var.f4116f.length() > 0) {
                String str = o0Var.f4116f;
                if (new File(str).exists()) {
                    try {
                        bitmapDecodeFile = BitmapFactory.decodeFile(str);
                    } catch (Exception unused) {
                        bitmapDecodeFile = null;
                    }
                } else {
                    bitmapDecodeFile = null;
                }
            } else {
                bitmapDecodeFile = null;
            }
            String str2 = o0Var.f4113c;
            if (bitmapDecodeFile != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setImageBitmap(bitmapDecodeFile);
            } else {
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(imageView.getResources().getIdentifier(j.d(str2, "LINK") ? "ic_link" : "ic_code_xml", "drawable", getPackageName()));
                imageView.setImageTintList(ColorStateList.valueOf(y()));
            }
            linearLayout3.addView(imageView);
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(r3);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams3.setMarginEnd(u(4.0f));
            linearLayout4.setLayoutParams(layoutParams3);
            TextView textView2 = new TextView(this);
            textView2.setText(o0Var.f4112b);
            textView2.setTextColor(x());
            textView2.setTextSize(14.5f);
            textView2.setTypeface(textView2.getTypeface(), r3);
            textView2.setMaxLines(r3);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout4.addView(textView2);
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            linearLayout5.setPadding(0, u(6.0f), 0, 0);
            TextView textView3 = new TextView(this);
            textView3.setText(str2);
            textView3.setTextColor(v());
            textView3.setTextSize(9.5f);
            textView3.setTypeface(Typeface.create(Typeface.MONOSPACE, (int) r3));
            textView3.setPadding(u(6.0f), u(2.0f), u(6.0f), u(2.0f));
            textView3.setBackground(r0.a(this, w(), 5.0f));
            linearLayout5.addView(textView3);
            TextView textView4 = new TextView(this);
            textView4.setText(o0Var.f4115e + " slot media");
            textView4.setTextColor(y());
            textView4.setTextSize(11.5f);
            textView4.setPadding(u(8.0f), 0, 0, 0);
            linearLayout5.addView(textView4);
            linearLayout4.addView(linearLayout5);
            TextView textView5 = new TextView(this);
            textView5.setText(this.f1200z.format(new Date(o0Var.f4114d)));
            textView5.setTextColor(y());
            textView5.setTextSize(11.0f);
            textView5.setPadding(0, u(4.0f), 0, 0);
            linearLayout4.addView(textView5);
            linearLayout3.addView(linearLayout4);
            ImageButton imageButton = new ImageButton(this);
            imageButton.setLayoutParams(new LinearLayout.LayoutParams(u(40.0f), u(40.0f)));
            imageButton.setPadding(u(9.0f), u(9.0f), u(9.0f), u(9.0f));
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
            imageButton.setBackgroundResource(typedValue.resourceId);
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setContentDescription("Opsi proyek");
            imageButton.setImageResource(imageButton.getResources().getIdentifier("ic_more_vert", "drawable", getPackageName()));
            imageButton.setImageTintList(ColorStateList.valueOf(y()));
            final int i5 = 1;
            imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: p2.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ AmActivity f4027b;

                {
                    this.f4027b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i6 = i5;
                    o0 o0Var2 = o0Var;
                    AmActivity amActivity = this.f4027b;
                    switch (i6) {
                        case 0:
                            int i7 = AmActivity.H;
                            g2.j.q(amActivity, "this$0");
                            g2.j.q(o0Var2, "$p");
                            amActivity.startActivity(new Intent(amActivity, (Class<?>) AmProjectActivity.class).putExtra("EXTRA_PROJECT_ID", o0Var2.f4111a));
                            break;
                        default:
                            int i8 = AmActivity.H;
                            g2.j.q(amActivity, "this$0");
                            g2.j.q(o0Var2, "$p");
                            LinearLayout linearLayoutT = amActivity.t();
                            amActivity.A(linearLayoutT, o0Var2.f4112b, o0Var2.f4113c + "  |  " + o0Var2.f4115e + " slot media");
                            Dialog dialog = new Dialog(amActivity);
                            int i9 = 1;
                            dialog.requestWindowFeature(1);
                            dialog.setContentView(linearLayoutT);
                            Window window = dialog.getWindow();
                            if (window != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setColor(0);
                                window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                                window.setLayout(-1, -2);
                            }
                            linearLayoutT.addView(amActivity.q(null, "Ganti Nama", null, amActivity.x(), new j(dialog, amActivity, o0Var2, i9)));
                            linearLayoutT.addView(amActivity.q(null, "Hapus Proyek", null, ((Number) amActivity.D.a()).intValue(), new j(dialog, amActivity, o0Var2, 2)));
                            TextView textViewC = amActivity.C("Tutup", amActivity.v(), new i(dialog, 3));
                            textViewC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            linearLayoutT.addView(textViewC);
                            dialog.show();
                            break;
                    }
                }
            });
            linearLayout3.addView(imageButton);
            linearLayout2.addView(linearLayout3);
            r3 = 1;
        }
    }

    public final TextView C(String str, int i4, c3.a aVar) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(i4);
        textView.setTextSize(13.5f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(17);
        textView.setPadding(u(18.0f), u(12.0f), u(18.0f), u(6.0f));
        textView.setOnClickListener(new p2.b(aVar, 1));
        return textView;
    }

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getResources().getIdentifier("activity_am", "layout", getPackageName()));
        View viewFindViewById = findViewById(z("wadahDaftarProyek"));
        j.p(viewFindViewById, "findViewById(...)");
        this.f1197w = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(z("emptyState"));
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1198x = viewFindViewById2;
        View viewFindViewById3 = findViewById(z("txtJumlahProyek"));
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1199y = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(z("badgeVersion"));
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackground(r0.a(this, w(), 6.0f));
        }
        View viewFindViewById5 = findViewById(z("boxIkonKosong"));
        if (viewFindViewById5 != null) {
            viewFindViewById5.setBackground(r0.a(this, ((Number) this.A.a()).intValue(), 20.0f));
        }
        View viewFindViewById6 = findViewById(z("btnTambah"));
        if (viewFindViewById6 != null) {
            int iV = v();
            int iV2 = v();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iV);
            gradientDrawable.setCornerRadius(r0.b(this, 18.0f));
            int iB = r0.b(this, 1.0f);
            if (iB < 1) {
                iB = 1;
            }
            gradientDrawable.setStroke(iB, iV2);
            viewFindViewById6.setBackground(gradientDrawable);
            viewFindViewById6.setOnClickListener(new n(9, this));
        }
    }

    @Override // z0.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        B();
    }

    public final LinearLayout q(String str, String str2, String str3, int i4, c3.a aVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(u(14.0f), u(14.0f), u(14.0f), u(14.0f));
        linearLayout.setBackground(r0.a(this, w(), 12.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = u(8.0f);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new p2.b(aVar, 0));
        if (str != null) {
            ImageView imageView = new ImageView(this);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(u(22.0f), u(22.0f));
            layoutParams2.setMarginEnd(u(14.0f));
            imageView.setLayoutParams(layoutParams2);
            imageView.setImageResource(imageView.getResources().getIdentifier(str, "drawable", getPackageName()));
            imageView.setImageTintList(ColorStateList.valueOf(v()));
            linearLayout.addView(imageView);
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(this);
        textView.setText(str2);
        textView.setTextColor(i4);
        textView.setTextSize(14.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        linearLayout2.addView(textView);
        if (str3 != null) {
            TextView textView2 = new TextView(this);
            textView2.setText(str3);
            textView2.setTextColor(y());
            textView2.setTextSize(11.5f);
            textView2.setPadding(0, u(2.0f), 0, 0);
            linearLayout2.addView(textView2);
        }
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    public final LinearLayout r(View... viewArr) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(8388613);
        linearLayout.setPadding(0, u(10.0f), 0, 0);
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        return linearLayout;
    }

    public final EditText s(String str, String str2) {
        EditText editText = new EditText(this);
        editText.setText(str2);
        editText.setHint(str);
        editText.setTextColor(x());
        editText.setHintTextColor(y());
        editText.setTextSize(13.5f);
        editText.setMaxLines(1);
        editText.setInputType(17);
        editText.setPadding(u(14.0f), u(12.0f), u(14.0f), u(12.0f));
        editText.setBackground(r0.a(this, w(), 10.0f));
        editText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return editText;
    }

    public final LinearLayout t() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(u(20.0f), u(20.0f), u(20.0f), u(12.0f));
        linearLayout.setBackground(r0.a(this, ((Number) this.A.a()).intValue(), 20.0f));
        return linearLayout;
    }

    public final int u(float f4) {
        return (int) (f4 * getResources().getDisplayMetrics().density);
    }

    public final int v() {
        return ((Number) this.C.a()).intValue();
    }

    public final int w() {
        return ((Number) this.B.a()).intValue();
    }

    public final int x() {
        return ((Number) this.E.a()).intValue();
    }

    public final int y() {
        return ((Number) this.F.a()).intValue();
    }

    public final int z(String str) {
        return getResources().getIdentifier(str, "id", getPackageName());
    }
}
