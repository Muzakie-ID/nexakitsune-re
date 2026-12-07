package k2;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g2.f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f3248v;

    public f(g2.l lVar, RectF rectF) {
        super(lVar);
        this.f3248v = rectF;
    }

    @Override // g2.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f3248v = fVar.f3248v;
    }
}
