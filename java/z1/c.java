package z1;

import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5321b;

    public /* synthetic */ c(int i4, Object obj) {
        this.f5320a = i4;
        this.f5321b = obj;
    }

    public final String toString() {
        switch (this.f5320a) {
            case 4:
                return "<" + ((String) this.f5321b) + '>';
            default:
                return super.toString();
        }
    }

    public c(SwipeDismissBehavior swipeDismissBehavior) {
        this.f5320a = 3;
        swipeDismissBehavior.getClass();
        swipeDismissBehavior.f774f = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        swipeDismissBehavior.f775g = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        swipeDismissBehavior.f772d = 0;
    }
}
