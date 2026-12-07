package o;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f3564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3566e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f3569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f3570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3571j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3567f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3568g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f3572k = PorterDuff.Mode.SRC_IN;

    public a(float f4, ColorStateList colorStateList) {
        this.f3562a = f4;
        Paint paint = new Paint(5);
        this.f3563b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f3569h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f3569h.getDefaultColor()));
        this.f3564c = new RectF();
        this.f3565d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f3564c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f3565d;
        rect2.set(rect);
        if (this.f3567f) {
            rect2.inset((int) Math.ceil(b.a(this.f3566e, this.f3562a, this.f3568g)), (int) Math.ceil(b.b(this.f3566e, this.f3562a, this.f3568g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z3;
        Paint paint = this.f3563b;
        if (this.f3570i == null || paint.getColorFilter() != null) {
            z3 = false;
        } else {
            paint.setColorFilter(this.f3570i);
            z3 = true;
        }
        RectF rectF = this.f3564c;
        float f4 = this.f3562a;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        if (z3) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f3565d, this.f3562a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3571j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3569h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3569h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f3563b;
        boolean z3 = colorForState != paint.getColor();
        if (z3) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3571j;
        if (colorStateList2 == null || (mode = this.f3572k) == null) {
            return z3;
        }
        this.f3570i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f3563b.setAlpha(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f3563b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f3571j = colorStateList;
        this.f3570i = a(colorStateList, this.f3572k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f3572k = mode;
        this.f3570i = a(this.f3571j, mode);
        invalidateSelf();
    }
}
