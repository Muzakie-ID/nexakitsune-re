package k;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class l2 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2 f2782a;

    public l2(n2 n2Var) {
        this.f2782a = n2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i4, int i5, int i6) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i4) {
        if (i4 == 1) {
            n2 n2Var = this.f2782a;
            if (n2Var.f2841z.getInputMethodMode() == 2 || n2Var.f2841z.getContentView() == null) {
                return;
            }
            Handler handler = n2Var.f2837v;
            g2 g2Var = n2Var.f2833r;
            handler.removeCallbacks(g2Var);
            g2Var.run();
        }
    }
}
