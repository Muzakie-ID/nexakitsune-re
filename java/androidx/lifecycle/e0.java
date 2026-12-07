package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g {
    final /* synthetic */ h0 this$0;

    public e0(h0 h0Var) {
        this.this$0 = h0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        g2.j.q(activity, "activity");
        this.this$0.b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        g2.j.q(activity, "activity");
        h0 h0Var = this.this$0;
        int i4 = h0Var.f504a + 1;
        h0Var.f504a = i4;
        if (i4 == 1 && h0Var.f507d) {
            h0Var.f509f.e(l.ON_START);
            h0Var.f507d = false;
        }
    }
}
