package o2;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1.l0 f3805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3806c;

    public /* synthetic */ p0(f1.l0 l0Var, Object obj, int i4) {
        this.f3804a = i4;
        this.f3805b = l0Var;
        this.f3806c = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i4 = this.f3804a;
        Object obj = this.f3806c;
        f1.l0 l0Var = this.f3805b;
        switch (i4) {
            case 0:
                r0 r0Var = (r0) l0Var;
                s0 s0Var = (s0) obj;
                g2.j.q(r0Var, "this$0");
                g2.j.q(s0Var, "$item");
                r0Var.f3841f.c(s0Var);
                return true;
            default:
                c1 c1Var = (c1) l0Var;
                q2 q2Var = (q2) obj;
                int i5 = b1.f3648x;
                g2.j.q(c1Var, "this$0");
                g2.j.q(q2Var, "$item");
                if (c1Var.f3667g || q2Var.f3835f == null) {
                    return false;
                }
                c1Var.f3666f.c(q2Var);
                return true;
        }
    }
}
