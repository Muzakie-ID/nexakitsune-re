package j1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f2588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f2589b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f2588a = new e0();
        } else {
            f2588a = new d0();
        }
        f2589b = new c(Float.class, "translationAlpha", 5);
        new c(Rect.class, "clipBounds", 6);
    }

    public static void a(View view, int i4, int i5, int i6, int i7) {
        f2588a.h(view, i4, i5, i6, i7);
    }
}
