package k0;

import android.view.View;
import android.view.Window;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public class j2 extends i2 {
    @Override // g2.e
    public final boolean h() {
        return (this.f3069c.getDecorView().getSystemUiVisibility() & JarConfig.DEFAULT_BUFFER_SIZE) != 0;
    }

    @Override // g2.e
    public final void m(boolean z3) {
        if (!z3) {
            r(JarConfig.DEFAULT_BUFFER_SIZE);
            return;
        }
        Window window = this.f3069c;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
    }
}
