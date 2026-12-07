package j;

import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import f.r0;
import z0.z0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2364g;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f2360c = i4;
        this.f2364g = obj;
        this.f2361d = obj2;
        this.f2362e = obj3;
        this.f2363f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2360c;
        Object obj = this.f2363f;
        Object obj2 = this.f2362e;
        Object obj3 = this.f2361d;
        switch (i4) {
            case 0:
                h hVar = (h) obj3;
                if (hVar != null) {
                    r0 r0Var = (r0) this.f2364g;
                    ((i) r0Var.f1508b).A = true;
                    hVar.f2366b.c(false);
                    ((i) r0Var.f1508b).A = false;
                }
                MenuItem menuItem = (MenuItem) obj2;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((o) obj).q(menuItem, null, 4);
                    break;
                }
                break;
            default:
                ((z0) obj3).getClass();
                z0.g((View) obj2, (Rect) obj);
                break;
        }
    }
}
