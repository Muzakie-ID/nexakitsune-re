package f;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends z0.l {
    @Override // z0.l
    public Dialog K() {
        return new i0(i(), this.Y);
    }

    @Override // z0.l
    public final void L(Dialog dialog, int i4) {
        if (!(dialog instanceof i0)) {
            super.L(dialog, i4);
            return;
        }
        i0 i0Var = (i0) dialog;
        if (i4 != 1 && i4 != 2) {
            if (i4 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        i0Var.f().i(1);
    }
}
