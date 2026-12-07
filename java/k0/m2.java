package k0;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsetsController f3076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.r0 f3077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Window f3078e;

    public m2(WindowInsetsController windowInsetsController, f.r0 r0Var) {
        super(8);
        this.f3076c = windowInsetsController;
        this.f3077d = r0Var;
    }

    @Override // g2.e
    public final boolean h() {
        return (this.f3076c.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // g2.e
    public final void l(boolean z3) {
        Window window = this.f3078e;
        WindowInsetsController windowInsetsController = this.f3076c;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }

    @Override // g2.e
    public final void m(boolean z3) {
        Window window = this.f3078e;
        WindowInsetsController windowInsetsController = this.f3076c;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | JarConfig.DEFAULT_BUFFER_SIZE);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    @Override // g2.e
    public final void q() {
        ((g2.e) this.f3077d.f1508b).p();
        this.f3076c.show(0);
    }
}
