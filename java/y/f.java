package y;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import z1.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5019b;

    public /* synthetic */ f(int i4, Object obj) {
        this.f5018a = i4;
        this.f5019b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i4 = this.f5018a;
        Object obj = this.f5019b;
        switch (i4) {
            case 0:
                ((CoordinatorLayout) obj).p(0);
                break;
            default:
                l lVar = (l) obj;
                float rotation = lVar.f5368s.getRotation();
                if (lVar.f5364o != rotation) {
                    lVar.f5364o = rotation;
                    lVar.p();
                }
                break;
        }
        return true;
    }
}
