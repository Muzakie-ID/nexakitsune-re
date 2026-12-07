package com.google.android.material.datepicker;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.drawerlayout.widget.DrawerLayout;
import com.nexa_kitsune.AboutActivity;
import com.nexa_kitsune.AutoJJActivity;
import com.nexa_kitsune.BoxActivity;
import com.nexa_kitsune.HomeActivity;
import com.nexa_kitsune.NexSyncActivity;
import com.nexa_kitsune.amTcc.AmActivity;
import o2.s1;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f893b;

    public /* synthetic */ n(int i4, Object obj) {
        this.f892a = i4;
        this.f893b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f892a;
        int i5 = 0;
        Object obj = this.f893b;
        switch (i4) {
            case 0:
                int i6 = o.H0;
                ((o) obj).M();
                throw null;
            case 1:
                k2.d dVar = (k2.d) obj;
                EditText editText = dVar.f3242i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                dVar.q();
                return;
            case 2:
                ((k2.k) obj).u();
                return;
            case 3:
                k2.u uVar = (k2.u) obj;
                EditText editText2 = uVar.f3341f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = uVar.f3341f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    uVar.f3341f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    uVar.f3341f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    uVar.f3341f.setSelection(selectionEnd);
                }
                uVar.q();
                return;
            case 4:
                AboutActivity aboutActivity = (AboutActivity) obj;
                int i7 = AboutActivity.f1089w;
                g2.j.q(aboutActivity, "this$0");
                aboutActivity.finish();
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                AutoJJActivity autoJJActivity = (AutoJJActivity) obj;
                int i8 = AutoJJActivity.F;
                g2.j.q(autoJJActivity, "this$0");
                String str = autoJJActivity.B;
                String str2 = autoJJActivity.C;
                if (str == null || str2 == null) {
                    return;
                }
                if (g2.j.d(str, str2)) {
                    Toast.makeText(autoJJActivity, "Master dan Target tidak boleh sama!", 0).show();
                    return;
                }
                Button button = autoJJActivity.f1092y;
                if (button == null) {
                    g2.j.K0("btnSuntikBeat");
                    throw null;
                }
                button.setEnabled(false);
                Toast.makeText(autoJJActivity, "Proses sinkronisasi (Native)...", 0).show();
                e2.a.H(g2.j.P(autoJJActivity), k3.v.f3438b, new o2.e(str, str2, autoJJActivity, null), 2);
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                BoxActivity boxActivity = (BoxActivity) obj;
                int i9 = BoxActivity.f1094x;
                g2.j.q(boxActivity, "this$0");
                boxActivity.finish();
                return;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                DrawerLayout drawerLayout = (DrawerLayout) obj;
                int i10 = HomeActivity.A;
                View viewD = drawerLayout.d(8388613);
                if (viewD != null) {
                    drawerLayout.n(viewD);
                    return;
                } else {
                    throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.i(8388613));
                }
            case 8:
                NexSyncActivity nexSyncActivity = (NexSyncActivity) obj;
                int i11 = NexSyncActivity.H;
                g2.j.q(nexSyncActivity, "this$0");
                String str3 = nexSyncActivity.D;
                String str4 = nexSyncActivity.E;
                if (str3 == null || str4 == null) {
                    return;
                }
                Button button2 = nexSyncActivity.f1176y;
                if (button2 == null) {
                    g2.j.K0("btnExecuteSync");
                    throw null;
                }
                button2.setEnabled(false);
                Toast.makeText(nexSyncActivity, "Proses sinkronisasi (Native)...", 0).show();
                e2.a.H(g2.j.P(nexSyncActivity), k3.v.f3438b, new s1(str3, str4, nexSyncActivity, null), 2);
                return;
            default:
                AmActivity amActivity = (AmActivity) obj;
                int i12 = AmActivity.H;
                g2.j.q(amActivity, "this$0");
                LinearLayout linearLayoutT = amActivity.t();
                amActivity.A(linearLayoutT, "Proyek Baru", "Pilih sumber proyek Alight Motion");
                Dialog dialog = new Dialog(amActivity);
                int i13 = 1;
                dialog.requestWindowFeature(1);
                dialog.setContentView(linearLayoutT);
                Window window = dialog.getWindow();
                if (window != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(0);
                    window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                    window.setLayout(-1, -2);
                    window.setGravity(80);
                }
                linearLayoutT.addView(amActivity.q("ic_code_xml", "Import File XML", "Pilih file XML proyek dari penyimpanan", amActivity.x(), new p2.k(dialog, amActivity, i5)));
                linearLayoutT.addView(amActivity.q("ic_link", "Import Link AM", "Tempel link proyek Alight Motion", amActivity.x(), new p2.k(dialog, amActivity, i13)));
                TextView textViewC = amActivity.C("Tutup", amActivity.v(), new p2.i(dialog, 4));
                textViewC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayoutT.addView(textViewC);
                dialog.show();
                return;
        }
    }
}
