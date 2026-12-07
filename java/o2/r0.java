package o2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends f1.l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c3.l f3840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c3.l f3841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3.l f3842g;

    public r0(List list, t0 t0Var, t0 t0Var2, t0 t0Var3) {
        g2.j.q(list, "listPreset");
        this.f3839d = list;
        this.f3840e = t0Var;
        this.f3841f = t0Var2;
        this.f3842g = t0Var3;
    }

    @Override // f1.l0
    public final int a() {
        return this.f3839d.size();
    }

    @Override // f1.l0
    public final void d(f1.l1 l1Var, int i4) {
        q0 q0Var = (q0) l1Var;
        final s0 s0Var = (s0) this.f3839d.get(i4);
        String str = s0Var.f3851b;
        TextView textView = q0Var.f3825u;
        textView.setText(str);
        textView.setTextColor(-1);
        final int i5 = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: o2.o0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ r0 f3793b;

            {
                this.f3793b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                s0 s0Var2 = s0Var;
                r0 r0Var = this.f3793b;
                switch (i6) {
                    case 0:
                        g2.j.q(r0Var, "this$0");
                        g2.j.q(s0Var2, "$item");
                        r0Var.f3840e.c(s0Var2);
                        break;
                    default:
                        g2.j.q(r0Var, "this$0");
                        g2.j.q(s0Var2, "$item");
                        r0Var.f3842g.c(s0Var2);
                        break;
                }
            }
        };
        View view = q0Var.f1711a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new p0(this, s0Var, 0));
        final int i6 = 1;
        q0Var.f3826v.setOnClickListener(new View.OnClickListener(this) { // from class: o2.o0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ r0 f3793b;

            {
                this.f3793b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                s0 s0Var2 = s0Var;
                r0 r0Var = this.f3793b;
                switch (i7) {
                    case 0:
                        g2.j.q(r0Var, "this$0");
                        g2.j.q(s0Var2, "$item");
                        r0Var.f3840e.c(s0Var2);
                        break;
                    default:
                        g2.j.q(r0Var, "this$0");
                        g2.j.q(s0Var2, "$item");
                        r0Var.f3842g.c(s0Var2);
                        break;
                }
            }
        });
    }

    @Override // f1.l0
    public final f1.l1 e(RecyclerView recyclerView) {
        g2.j.q(recyclerView, "parent");
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.item_preset, (ViewGroup) recyclerView, false);
        g2.j.n(viewInflate);
        return new q0(viewInflate);
    }
}
