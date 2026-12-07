package f;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1395a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1396b;

    public f(DialogInterface dialogInterface) {
        this.f1396b = new WeakReference(dialogInterface);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f1395a) {
            case 0:
                int i4 = message.what;
                if (i4 == -3 || i4 == -2 || i4 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f1396b).get(), message.what);
                    return;
                } else {
                    if (i4 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                int i5 = message.what;
                if (i5 == 1) {
                    androidx.lifecycle.x.q(this.f1396b);
                    throw null;
                }
                if (i5 == 2) {
                    androidx.lifecycle.x.q(this.f1396b);
                    throw null;
                }
                if (i5 == 3) {
                    androidx.lifecycle.x.q(this.f1396b);
                    throw null;
                }
                throw new RuntimeException("Unknown message " + message);
        }
    }
}
