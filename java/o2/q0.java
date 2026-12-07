package o2;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends f1.l1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f3825u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f3826v;

    public q0(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.text1);
        g2.j.p(viewFindViewById, "findViewById(...)");
        this.f3825u = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(top.niunaijun.blackbox.R.id.btnSegitigaSetting);
        g2.j.p(viewFindViewById2, "findViewById(...)");
        this.f3826v = (ImageView) viewFindViewById2;
    }
}
