package p1;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import s0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f4024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f4025d;

    public b(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z3) {
        this.f4025d = swipeDismissBehavior;
        this.f4024c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f4025d.f769a;
        if (eVar == null || !eVar.g()) {
            return;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        f0.m(this.f4024c, this);
    }
}
