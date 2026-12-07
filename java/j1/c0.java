package j1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2501f = true;

    public void h(View view, int i4, int i5, int i6, int i7) {
        if (f2501f) {
            try {
                view.setLeftTopRightBottom(i4, i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                f2501f = false;
            }
        }
    }
}
