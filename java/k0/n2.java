package k0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2.e f3084a;

    public n2(WindowInsetsController windowInsetsController) {
        this.f3084a = new m2(windowInsetsController, new f.r0(windowInsetsController));
    }

    public n2(Window window, View view) {
        f.r0 r0Var = new f.r0(view, 14);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            m2 m2Var = new m2(window.getInsetsController(), r0Var);
            m2Var.f3078e = window;
            this.f3084a = m2Var;
        } else if (i4 >= 26) {
            this.f3084a = new k2(window, r0Var);
        } else {
            this.f3084a = new j2(window, r0Var);
        }
    }
}
