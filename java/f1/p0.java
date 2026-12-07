package f1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1771d;

    public final void a(l1 l1Var) {
        View view = l1Var.f1711a;
        this.f1768a = view.getLeft();
        this.f1769b = view.getTop();
        this.f1770c = view.getRight();
        this.f1771d = view.getBottom();
    }
}
