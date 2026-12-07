package o1;

import android.view.View;
import java.util.WeakHashMap;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3626d;

    public e(View view) {
        this.f3623a = view;
    }

    public final void a() {
        int i4 = this.f3626d;
        View view = this.f3623a;
        int top2 = i4 - (view.getTop() - this.f3624b);
        WeakHashMap weakHashMap = w0.f3122a;
        view.offsetTopAndBottom(top2);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f3625c));
    }
}
