package i2;

import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.x;
import i.h;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f2288a;

    public e(h hVar) {
        this.f2288a = hVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        h hVar = this.f2288a;
        x.q(message.obj);
        synchronized (hVar.f2199a) {
            x.q(hVar.f2201c);
            throw null;
        }
    }
}
