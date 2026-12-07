package j1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 extends a2.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2495c = true;

    public float d(View view) {
        if (f2495c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f2495c = false;
            }
        }
        return view.getAlpha();
    }

    public void e(View view, float f4) {
        if (f2495c) {
            try {
                view.setTransitionAlpha(f4);
                return;
            } catch (NoSuchMethodError unused) {
                f2495c = false;
            }
        }
        view.setAlpha(f4);
    }
}
