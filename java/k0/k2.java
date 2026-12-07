package k0;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends j2 {
    @Override // g2.e
    public final void l(boolean z3) {
        if (!z3) {
            r(16);
            return;
        }
        Window window = this.f3069c;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
    }
}
