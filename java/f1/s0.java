package f1;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f1806b;

    public /* synthetic */ s0(u0 u0Var, int i4) {
        this.f1805a = i4;
        this.f1806b = u0Var;
    }

    public final int a(View view) {
        int i4 = this.f1805a;
        u0 u0Var = this.f1806b;
        switch (i4) {
            case 0:
                v0 v0Var = (v0) view.getLayoutParams();
                u0Var.getClass();
                return u0.B(view) + ((ViewGroup.MarginLayoutParams) v0Var).rightMargin;
            default:
                v0 v0Var2 = (v0) view.getLayoutParams();
                u0Var.getClass();
                return u0.y(view) + ((ViewGroup.MarginLayoutParams) v0Var2).bottomMargin;
        }
    }

    public final int b(View view) {
        int i4 = this.f1805a;
        u0 u0Var = this.f1806b;
        switch (i4) {
            case 0:
                v0 v0Var = (v0) view.getLayoutParams();
                u0Var.getClass();
                return u0.A(view) - ((ViewGroup.MarginLayoutParams) v0Var).leftMargin;
            default:
                v0 v0Var2 = (v0) view.getLayoutParams();
                u0Var.getClass();
                return u0.C(view) - ((ViewGroup.MarginLayoutParams) v0Var2).topMargin;
        }
    }
}
