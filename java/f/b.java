package f;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import k.x3;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1364b;

    public /* synthetic */ b(int i4, Object obj) {
        this.f1363a = i4;
        this.f1364b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message messageObtain = null;
        messageObtain = null;
        int i4 = this.f1363a;
        Object obj = this.f1364b;
        switch (i4) {
            case 0:
                h hVar = (h) obj;
                if (view == hVar.f1450j) {
                    hVar.getClass();
                }
                if (view == hVar.f1451k && (message = hVar.f1453m) != null) {
                    messageObtain = Message.obtain(message);
                } else if (view == hVar.f1455o) {
                    hVar.getClass();
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                hVar.D.obtainMessage(1, hVar.f1442b).sendToTarget();
                break;
            case 1:
                x3 x3Var = ((Toolbar) obj).L;
                j.q qVar = x3Var != null ? x3Var.f2985b : null;
                if (qVar != null) {
                    qVar.collapseActionView();
                }
                break;
            case 2:
                q1.h hVar2 = (q1.h) obj;
                if (hVar2.f4245j && hVar2.isShowing()) {
                    if (!hVar2.f4247l) {
                        TypedArray typedArrayObtainStyledAttributes = hVar2.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        hVar2.f4246k = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        hVar2.f4247l = true;
                    }
                    if (hVar2.f4246k) {
                        hVar2.cancel();
                    }
                    break;
                }
                break;
            default:
                com.google.android.material.datepicker.m mVar = (com.google.android.material.datepicker.m) obj;
                int i5 = mVar.X;
                if (i5 == 2) {
                    mVar.K(1);
                } else if (i5 == 1) {
                    mVar.K(2);
                }
                break;
        }
    }
}
