package com.nexa_kitsune;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import c3.a;
import com.nexa_kitsune.SettingPresetDialog;
import g2.j;
import j3.k;
import j3.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import o2.h2;
import o2.s0;
import top.niunaijun.blackbox.R;
import z0.l;

/* JADX INFO: loaded from: classes.dex */
public final class SettingPresetDialog extends l {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f1179o0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public s0 f1180j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public a f1181k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public LinearLayout f1182l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public LinearLayout f1183m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final ArrayList f1184n0 = new ArrayList();

    public static void M(SettingPresetDialog settingPresetDialog) {
        j.q(settingPresetDialog, "this$0");
        s0 s0Var = settingPresetDialog.f1180j0;
        if (s0Var == null) {
            return;
        }
        ArrayList arrayList = settingPresetDialog.f1184n0;
        try {
            int size = arrayList.size();
            String[] strArr = new String[size];
            for (int i4 = 0; i4 < size; i4++) {
                strArr[i4] = "";
            }
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                h2 h2Var = (h2) arrayList.get(i5);
                Double dZ0 = k.z0(h2Var.f3724c.getText().toString());
                double dDoubleValue = dZ0 != null ? dZ0.doubleValue() : 0.0d;
                strArr[i5] = h2Var.f3722a + "|" + h2Var.f3723b + "|" + dDoubleValue;
            }
            String strNativeUpdatePresetConfig = settingPresetDialog.nativeUpdatePresetConfig(s0Var.f3852c, strArr);
            j.q(strNativeUpdatePresetConfig, "<set-?>");
            s0Var.f3852c = strNativeUpdatePresetConfig;
            e2.a.p0(new File(s0Var.f3850a), s0Var.f3852c);
            Toast.makeText(settingPresetDialog.i(), "Setting Dinamis Tersimpan!", 0).show();
            a aVar = settingPresetDialog.f1181k0;
            if (aVar != null) {
                aVar.a();
            }
            settingPresetDialog.J(false, false);
        } catch (Exception e4) {
            Toast.makeText(settingPresetDialog.i(), "Gagal menyimpan JSON", 0).show();
            e4.printStackTrace();
        }
    }

    private final native String[] nativeGetPresetConfig(String str);

    private final native String nativeUpdatePresetConfig(String str, String[] strArr);

    public final EditText N(LinearLayout linearLayout, String str, double d4) {
        LinearLayout linearLayout2 = new LinearLayout(i());
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 16);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(i());
        textView.setText(str);
        textView.setTextColor(Color.parseColor("#DDDDDD"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        EditText editText = new EditText(i());
        editText.setText(String.valueOf(d4));
        editText.setTextColor(-1);
        editText.setBackgroundColor(Color.parseColor("#333333"));
        editText.setPadding(16, 16, 16, 16);
        editText.setTextSize(12.0f);
        editText.setInputType(12290);
        editText.setLayoutParams(new LinearLayout.LayoutParams(250, -2));
        linearLayout2.addView(textView);
        linearLayout2.addView(editText);
        linearLayout.addView(linearLayout2);
        return editText;
    }

    @Override // z0.r
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String str;
        String str2;
        LinearLayout linearLayout;
        Window window;
        j.q(layoutInflater, "inflater");
        int i4 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.dialog_setting_preset, viewGroup, false);
        Dialog dialog = this.f5162e0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewFindViewById = viewInflate.findViewById(R.id.containerBaseValues);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1182l0 = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.containerCoreSettings);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1183m0 = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tvJudulPreset);
        j.p(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        s0 s0Var = this.f1180j0;
        if (s0Var == null || (str = s0Var.f3851b) == null) {
            str = "Setting Preset";
        }
        textView.setText(str);
        s0 s0Var2 = this.f1180j0;
        int i5 = 1;
        if (s0Var2 != null && (str2 = s0Var2.f3852c) != null) {
            ArrayList arrayList = this.f1184n0;
            arrayList.clear();
            LinearLayout linearLayout2 = this.f1182l0;
            if (linearLayout2 == null) {
                j.K0("containerBaseValues");
                throw null;
            }
            linearLayout2.removeAllViews();
            LinearLayout linearLayout3 = this.f1183m0;
            if (linearLayout3 == null) {
                j.K0("containerCoreSettings");
                throw null;
            }
            linearLayout3.removeAllViews();
            try {
                String[] strArrNativeGetPresetConfig = nativeGetPresetConfig(str2);
                int length = strArrNativeGetPresetConfig.length;
                int i6 = 0;
                while (i6 < length) {
                    String str3 = strArrNativeGetPresetConfig[i6];
                    String[] strArr = new String[i5];
                    strArr[i4] = "|";
                    List listT0 = m.T0(str3, strArr);
                    if (listT0.size() == 4) {
                        String str4 = (String) listT0.get(i4);
                        String str5 = (String) listT0.get(i5);
                        String str6 = (String) listT0.get(2);
                        Double dZ0 = k.z0((String) listT0.get(3));
                        double dDoubleValue = dZ0 != null ? dZ0.doubleValue() : 0.0d;
                        if (j.d(str4, "base_values")) {
                            linearLayout = this.f1182l0;
                            if (linearLayout == null) {
                                j.K0("containerBaseValues");
                                throw null;
                            }
                        } else {
                            linearLayout = this.f1183m0;
                            if (linearLayout == null) {
                                j.K0("containerCoreSettings");
                                throw null;
                            }
                        }
                        arrayList.add(new h2(str4, str5, N(linearLayout, str6, dDoubleValue)));
                    }
                    i6++;
                    i4 = 0;
                    i5 = 1;
                }
                if (arrayList.isEmpty()) {
                    TextView textView2 = new TextView(i());
                    textView2.setText("Tidak ada parameter yang bisa diubah (Statis).");
                    textView2.setTextColor(Color.parseColor("#AAAAAA"));
                    LinearLayout linearLayout4 = this.f1183m0;
                    if (linearLayout4 == null) {
                        j.K0("containerCoreSettings");
                        throw null;
                    }
                    linearLayout4.addView(textView2);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        final int i7 = 0;
        ((TextView) viewInflate.findViewById(R.id.btnBatalSetting)).setOnClickListener(new View.OnClickListener(this) { // from class: o2.g2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SettingPresetDialog f3717b;

            {
                this.f3717b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i7;
                SettingPresetDialog settingPresetDialog = this.f3717b;
                switch (i8) {
                    case 0:
                        int i9 = SettingPresetDialog.f1179o0;
                        g2.j.q(settingPresetDialog, "this$0");
                        settingPresetDialog.J(false, false);
                        break;
                    default:
                        SettingPresetDialog.M(settingPresetDialog);
                        break;
                }
            }
        });
        final int i8 = 1;
        ((TextView) viewInflate.findViewById(R.id.btnSimpanSetting)).setOnClickListener(new View.OnClickListener(this) { // from class: o2.g2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SettingPresetDialog f3717b;

            {
                this.f3717b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i8;
                SettingPresetDialog settingPresetDialog = this.f3717b;
                switch (i9) {
                    case 0:
                        int i10 = SettingPresetDialog.f1179o0;
                        g2.j.q(settingPresetDialog, "this$0");
                        settingPresetDialog.J(false, false);
                        break;
                    default:
                        SettingPresetDialog.M(settingPresetDialog);
                        break;
                }
            }
        });
        return viewInflate;
    }

    @Override // z0.l, z0.r
    public final void y() {
        Window window;
        super.y();
        Dialog dialog = this.f5162e0;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, (int) (((double) m().getDisplayMetrics().heightPixels) * 0.75d));
        window.setGravity(80);
    }
}
