package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g {
    final /* synthetic */ h0 this$0;

    public f0(h0 h0Var) {
        this.this$0 = h0Var;
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g2.j.q(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i4 = l0.f513b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            g2.j.o(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((l0) fragmentFindFragmentByTag).f514a = this.this$0.f511h;
        }
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        g2.j.q(activity, "activity");
        h0 h0Var = this.this$0;
        int i4 = h0Var.f505b - 1;
        h0Var.f505b = i4;
        if (i4 == 0) {
            Handler handler = h0Var.f508e;
            g2.j.n(handler);
            handler.postDelayed(h0Var.f510g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        g2.j.q(activity, "activity");
        d0.a(activity, new e0(this.this$0));
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        g2.j.q(activity, "activity");
        h0 h0Var = this.this$0;
        int i4 = h0Var.f504a - 1;
        h0Var.f504a = i4;
        if (i4 == 0 && h0Var.f506c) {
            h0Var.f509f.e(l.ON_STOP);
            h0Var.f507d = true;
        }
    }
}
