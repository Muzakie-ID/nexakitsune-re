package o;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f3573a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f4, float f5, boolean z3) {
        if (!z3) {
            return f4;
        }
        return (float) (((1.0d - f3573a) * ((double) f5)) + ((double) f4));
    }

    public static float b(float f4, float f5, boolean z3) {
        if (!z3) {
            return f4 * 1.5f;
        }
        return (float) (((1.0d - f3573a) * ((double) f5)) + ((double) (f4 * 1.5f)));
    }
}
