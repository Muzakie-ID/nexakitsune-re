package o2;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.nexa_kitsune.DaftarProyekActivity;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f.m f3729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3730d;

    public /* synthetic */ i0(f.m mVar, int i4, Object obj, int i5) {
        this.f3727a = i5;
        this.f3729c = mVar;
        this.f3728b = i4;
        this.f3730d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f3727a;
        int i5 = this.f3728b;
        Object obj = this.f3730d;
        f.m mVar = this.f3729c;
        switch (i4) {
            case 0:
                final DaftarProyekActivity daftarProyekActivity = (DaftarProyekActivity) mVar;
                final String str = (String) obj;
                g2.j.q(daftarProyekActivity, "this$0");
                g2.j.q(str, "$idProyek");
                final String str2 = (String) daftarProyekActivity.f1116y.get(i5);
                View viewInflate = daftarProyekActivity.getLayoutInflater().inflate(R.layout.dialog_opsi_proyek, (ViewGroup) null);
                final AlertDialog alertDialogCreate = new AlertDialog.Builder(daftarProyekActivity).setView(viewInflate).create();
                Window window = alertDialogCreate.getWindow();
                final int i6 = 0;
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                TextView textView = (TextView) viewInflate.findViewById(R.id.teksJudulOpsi);
                Button button = (Button) viewInflate.findViewById(R.id.btnLihatEfek);
                Button button2 = (Button) viewInflate.findViewById(R.id.btnLihatMedia);
                textView.setText(str2);
                button.setOnClickListener(new View.OnClickListener() { // from class: o2.e0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i7 = i6;
                        AlertDialog alertDialog = alertDialogCreate;
                        String str3 = str2;
                        DaftarProyekActivity daftarProyekActivity2 = daftarProyekActivity;
                        switch (i7) {
                            case 0:
                                String str4 = DaftarProyekActivity.A;
                                g2.j.q(daftarProyekActivity2, "this$0");
                                g2.j.q(str3, "$namaProyek");
                                alertDialog.dismiss();
                                Toast.makeText(daftarProyekActivity2, "Buka daftar efek untuk: ".concat(str3), 0).show();
                                break;
                            default:
                                String str5 = DaftarProyekActivity.A;
                                g2.j.q(daftarProyekActivity2, "this$0");
                                g2.j.q(str3, "$idProyek");
                                alertDialog.dismiss();
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(daftarProyekActivity2, str3);
                                break;
                        }
                    }
                });
                final int i7 = 1;
                button2.setOnClickListener(new View.OnClickListener() { // from class: o2.e0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i8 = i7;
                        AlertDialog alertDialog = alertDialogCreate;
                        String str3 = str;
                        DaftarProyekActivity daftarProyekActivity2 = daftarProyekActivity;
                        switch (i8) {
                            case 0:
                                String str4 = DaftarProyekActivity.A;
                                g2.j.q(daftarProyekActivity2, "this$0");
                                g2.j.q(str3, "$namaProyek");
                                alertDialog.dismiss();
                                Toast.makeText(daftarProyekActivity2, "Buka daftar efek untuk: ".concat(str3), 0).show();
                                break;
                            default:
                                String str5 = DaftarProyekActivity.A;
                                g2.j.q(daftarProyekActivity2, "this$0");
                                g2.j.q(str3, "$idProyek");
                                alertDialog.dismiss();
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(daftarProyekActivity2, str3);
                                break;
                        }
                    }
                });
                alertDialogCreate.show();
                break;
            default:
                AmProjectActivity amProjectActivity = (AmProjectActivity) mVar;
                Dialog dialog = (Dialog) obj;
                int i8 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity, "this$0");
                g2.j.q(dialog, "$dialog");
                amProjectActivity.K(i5);
                dialog.dismiss();
                break;
        }
    }
}
