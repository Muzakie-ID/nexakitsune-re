package n1;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f3543a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1.b f3544b = new a1.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1.a f3545c = new a1.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1.c f3546d = new a1.c();

    static {
        new DecelerateInterpolator();
    }

    public static float a(float f4, float f5, float f6) {
        return ((f5 - f4) * f6) + f4;
    }

    public static float b(float f4, float f5, float f6, float f7, float f8) {
        if (f8 <= f6) {
            return f4;
        }
        return f8 >= f7 ? f5 : a(f4, f5, (f8 - f6) / (f7 - f6));
    }

    public static int c(float f4, int i4, int i5) {
        return Math.round(f4 * (i5 - i4)) + i4;
    }
}
