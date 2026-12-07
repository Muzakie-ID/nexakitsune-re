package z1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f5302b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5313m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public g2.l f5315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f5316p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2.n f5301a = g2.m.f2092a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f5303c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f5304d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5305e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f5306f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k1.d f5307g = new k1.d(this, 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5314n = true;

    public a(g2.l lVar) {
        this.f5315o = lVar;
        Paint paint = new Paint(1);
        this.f5302b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z3 = this.f5314n;
        Paint paint = this.f5302b;
        Rect rect = this.f5304d;
        if (z3) {
            copyBounds(rect);
            float fHeight = this.f5308h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{d0.a.b(this.f5309i, this.f5313m), d0.a.b(this.f5310j, this.f5313m), d0.a.b(d0.a.d(this.f5310j, 0), this.f5313m), d0.a.b(d0.a.d(this.f5312l, 0), this.f5313m), d0.a.b(this.f5312l, this.f5313m), d0.a.b(this.f5311k, this.f5313m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f5314n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f5305e;
        rectF.set(rect);
        g2.c cVar = this.f5315o.f2084e;
        RectF rectF2 = this.f5306f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        g2.l lVar = this.f5315o;
        rectF2.set(getBounds());
        if (lVar.d(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f5307g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f5308h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        g2.l lVar = this.f5315o;
        RectF rectF = this.f5306f;
        rectF.set(getBounds());
        if (lVar.d(rectF)) {
            g2.c cVar = this.f5315o.f2084e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f5304d;
        copyBounds(rect);
        RectF rectF2 = this.f5305e;
        rectF2.set(rect);
        g2.n nVar = this.f5301a;
        g2.l lVar2 = this.f5315o;
        Path path = this.f5303c;
        nVar.a(lVar2, 1.0f, rectF2, null, path);
        e2.a.h0(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        g2.l lVar = this.f5315o;
        RectF rectF = this.f5306f;
        rectF.set(getBounds());
        if (!lVar.d(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f5308h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f5316p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f5314n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f5316p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f5313m)) != this.f5313m) {
            this.f5314n = true;
            this.f5313m = colorForState;
        }
        if (this.f5314n) {
            invalidateSelf();
        }
        return this.f5314n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f5302b.setAlpha(i4);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f5302b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
