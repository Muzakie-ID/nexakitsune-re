package z0;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class i implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f5117a;

    public i(l lVar) {
        this.f5117a = lVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l lVar = this.f5117a;
        Dialog dialog = lVar.f5162e0;
        if (dialog != null) {
            lVar.onCancel(dialog);
        }
    }
}
