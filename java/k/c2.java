package k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f2662d;

    public /* synthetic */ c2(d2 d2Var, int i4) {
        this.f2661c = i4;
        this.f2662d = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2661c;
        d2 d2Var = this.f2662d;
        switch (i4) {
            case 0:
                ViewParent parent = d2Var.f2673d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                d2Var.a();
                View view = d2Var.f2673d;
                if (view.isEnabled() && !view.isLongClickable() && d2Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    d2Var.f2676g = true;
                    break;
                }
                break;
        }
    }
}
