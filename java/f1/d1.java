package f1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1603a;

    public d1(RecyclerView recyclerView) {
        this.f1603a = recyclerView;
    }

    public final void a() {
        boolean z3 = RecyclerView.G0;
        RecyclerView recyclerView = this.f1603a;
        if (z3 && recyclerView.f604t && recyclerView.f602s) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.f0.m(recyclerView, recyclerView.f582i);
        } else {
            recyclerView.A = true;
            recyclerView.requestLayout();
        }
    }
}
