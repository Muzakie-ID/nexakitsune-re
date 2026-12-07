package o2;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends f1.l1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f3668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final EditText f3669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f3670w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f3671x;

    public c2(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvNamaParameter);
        g2.j.p(viewFindViewById, "findViewById(...)");
        this.f3668u = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.etNilaiParameter);
        g2.j.p(viewFindViewById2, "findViewById(...)");
        this.f3669v = (EditText) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.areaSliderScrub);
        g2.j.p(viewFindViewById3, "findViewById(...)");
        this.f3670w = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.viewGarisSlider);
        g2.j.p(viewFindViewById4, "findViewById(...)");
        this.f3671x = viewFindViewById4;
    }
}
