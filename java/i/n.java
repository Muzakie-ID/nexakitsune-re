package i;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import k0.j1;
import k0.k1;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f2246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k1 f2247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2248e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2245b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f2249f = new m(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2244a = new ArrayList();

    public final void a() {
        if (this.f2248e) {
            Iterator it = this.f2244a.iterator();
            while (it.hasNext()) {
                ((j1) it.next()).b();
            }
            this.f2248e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f2248e) {
            return;
        }
        for (j1 j1Var : this.f2244a) {
            long j4 = this.f2245b;
            if (j4 >= 0) {
                j1Var.c(j4);
            }
            Interpolator interpolator = this.f2246c;
            if (interpolator != null && (view = (View) j1Var.f3072a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f2247d != null) {
                j1Var.d(this.f2249f);
            }
            View view2 = (View) j1Var.f3072a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f2248e = true;
    }
}
