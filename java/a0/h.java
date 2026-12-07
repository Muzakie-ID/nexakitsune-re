package a0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f81a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f82b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f84d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f85e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f86f = false;

    public h(Activity activity) {
        this.f82b = activity;
        this.f83c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f82b == activity) {
            this.f82b = null;
            this.f85e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f85e || this.f86f || this.f84d) {
            return;
        }
        Object obj = this.f81a;
        try {
            Object obj2 = i.f89c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f83c) {
                i.f93g.postAtFrontOfQueue(new k.j(i.f88b.get(activity), obj2, 3));
                this.f86f = true;
                this.f81a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f82b == activity) {
            this.f84d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
