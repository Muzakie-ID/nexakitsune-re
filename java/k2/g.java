package k2;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {
    @Override // g2.g
    public final void f(Canvas canvas) {
        if (this.f3250x.f3248v.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f3250x.f3248v);
        } else {
            canvas.clipRect(this.f3250x.f3248v, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }
}
