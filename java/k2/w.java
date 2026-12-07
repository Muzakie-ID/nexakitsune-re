package k2;

import android.view.View;
import com.nexa_kitsune.BoxActivity;
import k0.f2;
import k0.h2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements y, k0.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3353a;

    public /* synthetic */ w(int i4) {
        this.f3353a = i4;
    }

    @Override // k0.t
    public final h2 m(View view, h2 h2Var) {
        f2 f2Var = h2Var.f3068a;
        switch (this.f3353a) {
            case 1:
                int i4 = BoxActivity.f1094x;
                g2.j.q(view, "v");
                view.setPadding(view.getPaddingLeft(), f2Var.f(1).f1214b, view.getPaddingRight(), view.getPaddingBottom());
                break;
            default:
                g2.j.q(view, "v");
                view.setPadding(view.getPaddingLeft(), f2Var.f(1).f1214b, view.getPaddingRight(), view.getPaddingBottom());
                break;
        }
        return h2Var;
    }
}
