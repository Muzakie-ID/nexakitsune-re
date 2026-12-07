package k2;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g2.g {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f3249y = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f f3250x;

    public h(f fVar) {
        super(fVar);
        this.f3250x = fVar;
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f3250x = new f(this.f3250x);
        return this;
    }

    public final void o(float f4, float f5, float f6, float f7) {
        RectF rectF = this.f3250x.f3248v;
        if (f4 == rectF.left && f5 == rectF.top && f6 == rectF.right && f7 == rectF.bottom) {
            return;
        }
        rectF.set(f4, f5, f6, f7);
        invalidateSelf();
    }
}
