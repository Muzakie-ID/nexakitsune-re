package k;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends g.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2992b;

    @Override // g.i, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f2992b) {
            super.draw(canvas);
        }
    }

    @Override // g.i, android.graphics.drawable.Drawable
    public final void setHotspot(float f4, float f5) {
        if (this.f2992b) {
            super.setHotspot(f4, f5);
        }
    }

    @Override // g.i, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i4, int i5, int i6, int i7) {
        if (this.f2992b) {
            super.setHotspotBounds(i4, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (this.f2992b) {
            return this.f1988a.setState(iArr);
        }
        return false;
    }

    @Override // g.i, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        if (this.f2992b) {
            return super.setVisible(z3, z4);
        }
        return false;
    }
}
