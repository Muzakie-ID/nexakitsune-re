package k0;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class i2 extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f3069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.r0 f3070d;

    public i2(Window window, f.r0 r0Var) {
        super(8);
        this.f3069c = window;
        this.f3070d = r0Var;
    }

    @Override // g2.e
    public final void q() {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((8 & i4) != 0) {
                if (i4 == 1) {
                    r(4);
                    this.f3069c.clearFlags(1024);
                } else if (i4 == 2) {
                    r(2);
                } else if (i4 == 8) {
                    ((g2.e) this.f3070d.f1508b).p();
                }
            }
        }
    }

    public final void r(int i4) {
        View decorView = this.f3069c.getDecorView();
        decorView.setSystemUiVisibility((~i4) & decorView.getSystemUiVisibility());
    }
}
