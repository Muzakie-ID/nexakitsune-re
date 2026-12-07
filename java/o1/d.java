package o1;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f3621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3622b = 0;

    public d() {
    }

    @Override // y.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        w(coordinatorLayout, view, i4);
        if (this.f3621a == null) {
            this.f3621a = new e(view);
        }
        e eVar = this.f3621a;
        View view2 = eVar.f3623a;
        eVar.f3624b = view2.getTop();
        eVar.f3625c = view2.getLeft();
        this.f3621a.a();
        int i5 = this.f3622b;
        if (i5 == 0) {
            return true;
        }
        e eVar2 = this.f3621a;
        if (eVar2.f3626d != i5) {
            eVar2.f3626d = i5;
            eVar2.a();
        }
        this.f3622b = 0;
        return true;
    }

    public void w(CoordinatorLayout coordinatorLayout, View view, int i4) {
        coordinatorLayout.q(view, i4);
    }

    public d(int i4) {
    }
}
