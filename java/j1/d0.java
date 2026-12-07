package j1;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends c0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f2502g = true;

    @Override // a2.f
    public void c(View view, int i4) {
        if (Build.VERSION.SDK_INT == 28) {
            super.c(view, i4);
        } else if (f2502g) {
            try {
                view.setTransitionVisibility(i4);
            } catch (NoSuchMethodError unused) {
                f2502g = false;
            }
        }
    }
}
