package o2;

import android.app.Dialog;
import android.view.View;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f3692b;

    public /* synthetic */ e1(Dialog dialog, int i4) {
        this.f3691a = i4;
        this.f3692b = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f3691a;
        Dialog dialog = this.f3692b;
        switch (i4) {
            case 0:
                MediaHelper mediaHelper = MediaHelper.f1140a;
                g2.j.q(dialog, "$dialog");
                dialog.dismiss();
                break;
            case 1:
                int i5 = AmProjectActivity.f1201c0;
                g2.j.q(dialog, "$dialog");
                dialog.dismiss();
                break;
            default:
                int i6 = AmProjectActivity.f1201c0;
                g2.j.q(dialog, "$dialog");
                dialog.dismiss();
                break;
        }
    }
}
