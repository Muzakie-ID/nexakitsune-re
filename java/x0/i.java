package x0;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class i extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f4979c;

    public i(TextView textView) {
        super(19);
        this.f4979c = new h(textView);
    }

    @Override // g2.e
    public final InputFilter[] c(InputFilter[] inputFilterArr) {
        return (v0.l.f4709j != null) ^ true ? inputFilterArr : this.f4979c.c(inputFilterArr);
    }

    @Override // g2.e
    public final void k(boolean z3) {
        if (!(v0.l.f4709j != null)) {
            return;
        }
        this.f4979c.k(z3);
    }

    @Override // g2.e
    public final void o(boolean z3) {
        boolean z4 = !(v0.l.f4709j != null);
        h hVar = this.f4979c;
        if (z4) {
            hVar.f4978e = z3;
        } else {
            hVar.o(z3);
        }
    }
}
