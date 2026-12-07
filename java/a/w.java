package a;

import android.window.OnBackInvokedCallback;
import f.g0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f72b;

    public /* synthetic */ w(int i4, Object obj) {
        this.f71a = i4;
        this.f72b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f71a) {
            case 0:
                c3.a aVar = (c3.a) this.f72b;
                g2.j.q(aVar, "$onBackInvoked");
                aVar.a();
                break;
            case 1:
                ((g0) this.f72b).F();
                break;
            case 2:
                ((Runnable) this.f72b).run();
                break;
            default:
                ((b2.b) this.f72b).b();
                break;
        }
    }
}
