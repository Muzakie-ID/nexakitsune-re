package k0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c2 extends b2 {
    public c2(h2 h2Var, WindowInsets windowInsets) {
        super(h2Var, windowInsets);
    }

    @Override // k0.f2
    public h2 a() {
        return h2.g(null, this.f3018c.consumeDisplayCutout());
    }

    @Override // k0.f2
    public j e() {
        DisplayCutout displayCutout = this.f3018c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new j(displayCutout);
    }

    @Override // k0.a2, k0.f2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return Objects.equals(this.f3018c, c2Var.f3018c) && Objects.equals(this.f3022g, c2Var.f3022g);
    }

    @Override // k0.f2
    public int hashCode() {
        return this.f3018c.hashCode();
    }
}
