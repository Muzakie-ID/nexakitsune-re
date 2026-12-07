package z0;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5282d;

    public /* synthetic */ w(int i4, Object obj) {
        this.f5281c = i4;
        this.f5282d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f5281c;
        Object obj = this.f5282d;
        switch (i4) {
            case 0:
                d dVar = (d) obj;
                Object obj2 = dVar.f5085c;
                q qVar = ((r) obj2).H;
                if ((qVar == null ? null : qVar.f5203a) != null) {
                    ((r) obj2).e().f5203a = null;
                    ((c0) dVar.f5086d).c((r) dVar.f5085c, (g0.d) dVar.f5087e);
                }
                break;
            case 1:
                d dVar2 = (d) obj;
                dVar2.f5084b.endViewTransition((View) dVar2.f5085c);
                ((f) dVar2.f5086d).b();
                break;
            case 2:
                l lVar = (l) obj;
                lVar.W.onDismiss(lVar.f5162e0);
                break;
            case 3:
                ((j0) obj).x(true);
                break;
            default:
                s0.b((ArrayList) obj, 4);
                break;
        }
    }
}
