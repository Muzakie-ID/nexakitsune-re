package g;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1947a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1948b;

    public f() {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f1947a) {
            case 0:
                break;
            default:
                ((k1.e) this.f1948b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        switch (this.f1947a) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.f1948b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j4);
                }
                break;
            default:
                ((k1.e) this.f1948b).scheduleSelf(runnable, j4);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f1947a) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.f1948b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                }
                break;
            default:
                ((k1.e) this.f1948b).unscheduleSelf(runnable);
                break;
        }
    }

    public f(k1.e eVar) {
        this.f1948b = eVar;
    }
}
