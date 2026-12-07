package z0;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f5121a;

    public j(l lVar) {
        this.f5121a = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        l lVar = this.f5121a;
        Dialog dialog = lVar.f5162e0;
        if (dialog != null) {
            lVar.onDismiss(dialog);
        }
    }
}
