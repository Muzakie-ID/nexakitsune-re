package f1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(u0 u0Var, int i4) {
        super(u0Var);
        this.f1629d = i4;
    }

    @Override // f1.g0
    public final int b(View view) {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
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

    @Override // f1.g0
    public final int c(View view) {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                v0 v0Var = (v0) view.getLayoutParams();
                u0Var.getClass();
                Rect rect = ((v0) view.getLayoutParams()).f1867b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) v0Var).leftMargin + ((ViewGroup.MarginLayoutParams) v0Var).rightMargin;
            default:
                v0 v0Var2 = (v0) view.getLayoutParams();
                u0Var.getClass();
                Rect rect2 = ((v0) view.getLayoutParams()).f1867b;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) v0Var2).topMargin + ((ViewGroup.MarginLayoutParams) v0Var2).bottomMargin;
        }
    }

    @Override // f1.g0
    public final int d(View view) {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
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

    @Override // f1.g0
    public final int e() {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                return u0Var.f1843n - u0Var.H();
            default:
                return u0Var.f1844o - u0Var.F();
        }
    }

    @Override // f1.g0
    public final int f() {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                return u0Var.G();
            default:
                return u0Var.I();
        }
    }

    @Override // f1.g0
    public final int g() {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                return (u0Var.f1843n - u0Var.G()) - u0Var.H();
            default:
                return (u0Var.f1844o - u0Var.I()) - u0Var.F();
        }
    }

    @Override // f1.g0
    public final int i(View view) {
        int i4 = this.f1629d;
        Rect rect = this.f1645c;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                u0Var.M(view, rect);
                return rect.right;
            default:
                u0Var.M(view, rect);
                return rect.bottom;
        }
    }

    @Override // f1.g0
    public final int j(View view) {
        int i4 = this.f1629d;
        Rect rect = this.f1645c;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                u0Var.M(view, rect);
                return rect.left;
            default:
                u0Var.M(view, rect);
                return rect.top;
        }
    }

    @Override // f1.g0
    public final void k(int i4) {
        int i5 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i5) {
            case 0:
                u0Var.Q(i4);
                break;
            default:
                u0Var.R(i4);
                break;
        }
    }

    public final int l(View view) {
        int i4 = this.f1629d;
        u0 u0Var = this.f1643a;
        switch (i4) {
            case 0:
                v0 v0Var = (v0) view.getLayoutParams();
                u0Var.getClass();
                Rect rect = ((v0) view.getLayoutParams()).f1867b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) v0Var).topMargin + ((ViewGroup.MarginLayoutParams) v0Var).bottomMargin;
            default:
                v0 v0Var2 = (v0) view.getLayoutParams();
                u0Var.getClass();
                Rect rect2 = ((v0) view.getLayoutParams()).f1867b;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) v0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) v0Var2).rightMargin;
        }
    }
}
