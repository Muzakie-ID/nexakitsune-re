package q1;

import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.List;
import k0.h2;
import k0.u1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowInsets f4252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f4256e = new int[2];

    public j(View view) {
        this.f4253b = view;
    }

    public final void a(h2 h2Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u1 u1Var = (u1) it.next();
            if ((u1Var.f3110a.c() & 8) != 0) {
                this.f4253b.setTranslationY(n1.a.c(u1Var.f3110a.b(), this.f4255d, 0));
                return;
            }
        }
    }
}
