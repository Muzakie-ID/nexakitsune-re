package o2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends f1.l1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f3648x = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f3649u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f3650v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c1 f3651w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, View view) {
        super(view);
        this.f3651w = c1Var;
        View viewFindViewById = view.findViewById(R.id.imgIcon);
        g2.j.p(viewFindViewById, "findViewById(...)");
        this.f3649u = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.txtTitle);
        g2.j.p(viewFindViewById2, "findViewById(...)");
        this.f3650v = (TextView) viewFindViewById2;
    }
}
