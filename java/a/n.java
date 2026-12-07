package a;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f35d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f37f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34c = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36e = false;

    public n(z0.v vVar) {
        this.f37f = vVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f35d = runnable;
        View decorView = this.f37f.getWindow().getDecorView();
        if (!this.f36e) {
            decorView.postOnAnimation(new d(1, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f35d;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f34c) {
                this.f36e = false;
                this.f37f.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f35d = null;
        r rVar = this.f37f.f45i;
        synchronized (rVar.f56a) {
            z3 = rVar.f57b;
        }
        if (z3) {
            this.f36e = false;
            this.f37f.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f37f.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
