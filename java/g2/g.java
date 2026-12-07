package g2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements w {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Paint f2038w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f2039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u[] f2040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u[] f2041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f2042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f2044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f2045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f2046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f2047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f2048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f2049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f2050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f2051m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f2052n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f2053o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f2.a f2054p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final z1.c f2055q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n f2056r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f2057s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f2058t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f2059u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f2060v;

    static {
        Paint paint = new Paint(1);
        f2038w = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new l());
    }

    public final void a(RectF rectF, Path path) {
        n nVar = this.f2056r;
        f fVar = this.f2039a;
        nVar.a(fVar.f2017a, fVar.f2026j, rectF, this.f2055q, path);
        if (this.f2039a.f2025i != 1.0f) {
            Matrix matrix = this.f2044f;
            matrix.reset();
            float f4 = this.f2039a.f2025i;
            matrix.setScale(f4, f4, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f2059u, true);
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z3) {
        int color;
        int iC;
        if (colorStateList == null || mode == null) {
            return (!z3 || (iC = c((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z3) {
            colorForState = c(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int c(int i4) {
        int i5;
        f fVar = this.f2039a;
        float f4 = fVar.f2030n + fVar.f2031o + fVar.f2029m;
        x1.a aVar = fVar.f2018b;
        if (aVar == null || !aVar.f4987a || d0.a.d(i4, 255) != aVar.f4990d) {
            return i4;
        }
        float f5 = aVar.f4991e;
        float fMin = (f5 <= 0.0f || f4 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f4 / f5)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i4);
        int I = e2.a.I(fMin, d0.a.d(i4, 255), aVar.f4988b);
        if (fMin > 0.0f && (i5 = aVar.f4989c) != 0) {
            I = d0.a.b(d0.a.d(i5, x1.a.f4986f), I);
        }
        return d0.a.d(I, iAlpha);
    }

    public final void d(Canvas canvas) {
        if (this.f2042d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i4 = this.f2039a.f2034r;
        Path path = this.f2045g;
        f2.a aVar = this.f2054p;
        if (i4 != 0) {
            canvas.drawPath(path, aVar.f1927a);
        }
        for (int i5 = 0; i5 < 4; i5++) {
            u uVar = this.f2040b[i5];
            int i6 = this.f2039a.f2033q;
            Matrix matrix = u.f2121b;
            uVar.a(matrix, aVar, i6, canvas);
            this.f2041c[i5].a(matrix, aVar, this.f2039a.f2033q, canvas);
        }
        if (this.f2060v) {
            f fVar = this.f2039a;
            int iSin = (int) (Math.sin(Math.toRadians(fVar.f2035s)) * ((double) fVar.f2034r));
            f fVar2 = this.f2039a;
            int iCos = (int) (Math.cos(Math.toRadians(fVar2.f2035s)) * ((double) fVar2.f2034r));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f2038w);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth;
        Paint paint = this.f2052n;
        paint.setColorFilter(this.f2057s);
        int alpha = paint.getAlpha();
        int i4 = this.f2039a.f2028l;
        paint.setAlpha(((i4 + (i4 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f2053o;
        paint2.setColorFilter(this.f2058t);
        paint2.setStrokeWidth(this.f2039a.f2027k);
        int alpha2 = paint2.getAlpha();
        int i5 = this.f2039a.f2028l;
        paint2.setAlpha(((i5 + (i5 >>> 7)) * alpha2) >>> 8);
        boolean z3 = this.f2043e;
        Path path = this.f2045g;
        if (z3) {
            float f4 = -(h() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            l lVar = this.f2039a.f2017a;
            k kVarE = lVar.e();
            c bVar = lVar.f2084e;
            if (!(bVar instanceof h)) {
                bVar = new b(f4, bVar);
            }
            kVarE.f2071e = bVar;
            c bVar2 = lVar.f2085f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new b(f4, bVar2);
            }
            kVarE.f2072f = bVar2;
            c bVar3 = lVar.f2087h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new b(f4, bVar3);
            }
            kVarE.f2074h = bVar3;
            c bVar4 = lVar.f2086g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new b(f4, bVar4);
            }
            kVarE.f2073g = bVar4;
            l lVarA = kVarE.a();
            this.f2051m = lVarA;
            n nVar = this.f2056r;
            float f5 = this.f2039a.f2026j;
            RectF rectF = this.f2048j;
            rectF.set(g());
            float strokeWidth = h() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            nVar.a(lVarA, f5, rectF, null, this.f2046h);
            a(g(), path);
            this.f2043e = false;
        }
        f fVar = this.f2039a;
        int i6 = fVar.f2032p;
        if (i6 != 1 && fVar.f2033q > 0) {
            if (i6 != 2) {
                int i7 = Build.VERSION.SDK_INT;
                if (!fVar.f2017a.d(g()) && !path.isConvex() && i7 < 29) {
                    canvas.save();
                    f fVar2 = this.f2039a;
                    int iSin = (int) (Math.sin(Math.toRadians(fVar2.f2035s)) * ((double) fVar2.f2034r));
                    f fVar3 = this.f2039a;
                    canvas.translate(iSin, (int) (Math.cos(Math.toRadians(fVar3.f2035s)) * ((double) fVar3.f2034r)));
                    if (!this.f2060v) {
                        RectF rectF2 = this.f2059u;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f2039a.f2033q * 2) + ((int) rectF2.width()) + iWidth, (this.f2039a.f2033q * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f6 = (getBounds().left - this.f2039a.f2033q) - iWidth;
                        float f7 = (getBounds().top - this.f2039a.f2033q) - iHeight;
                        canvas2.translate(-f6, -f7);
                        d(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f6, f7, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        d(canvas);
                        canvas.restore();
                    }
                }
            } else {
                canvas.save();
                f fVar4 = this.f2039a;
                int iSin2 = (int) (Math.sin(Math.toRadians(fVar4.f2035s)) * ((double) fVar4.f2034r));
                f fVar5 = this.f2039a;
                canvas.translate(iSin2, (int) (Math.cos(Math.toRadians(fVar5.f2035s)) * ((double) fVar5.f2034r)));
                if (!this.f2060v) {
                    RectF rectF3 = this.f2059u;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                d(canvas);
                canvas.restore();
            }
        }
        f fVar6 = this.f2039a;
        Paint.Style style = fVar6.f2037u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, fVar6.f2017a, g());
        }
        if (h()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, l lVar, RectF rectF) {
        if (!lVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = lVar.f2085f.a(rectF) * this.f2039a.f2026j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        Paint paint = this.f2053o;
        Path path = this.f2046h;
        l lVar = this.f2051m;
        RectF rectF = this.f2048j;
        rectF.set(g());
        float strokeWidth = h() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, path, lVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f2047i;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2039a.f2028l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f2039a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        f fVar = this.f2039a;
        if (fVar.f2032p == 2) {
            return;
        }
        if (fVar.f2017a.d(g())) {
            outline.setRoundRect(getBounds(), this.f2039a.f2017a.f2084e.a(g()) * this.f2039a.f2026j);
        } else {
            RectF rectFG = g();
            Path path = this.f2045g;
            a(rectFG, path);
            e2.a.h0(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f2039a.f2024h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f2049k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f2045g;
        a(rectFG, path);
        Region region2 = this.f2050l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f2039a.f2037u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f2053o.getStrokeWidth() > 0.0f;
    }

    public final void i(Context context) {
        this.f2039a.f2018b = new x1.a(context);
        n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f2043e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f2039a.f2022f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f2039a.f2021e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f2039a.f2020d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f2039a.f2019c) != null && colorStateList4.isStateful())));
    }

    public final void j(float f4) {
        f fVar = this.f2039a;
        if (fVar.f2030n != f4) {
            fVar.f2030n = f4;
            n();
        }
    }

    public final void k(ColorStateList colorStateList) {
        f fVar = this.f2039a;
        if (fVar.f2019c != colorStateList) {
            fVar.f2019c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean l(int[] iArr) {
        boolean z3;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f2039a.f2019c == null || color2 == (colorForState2 = this.f2039a.f2019c.getColorForState(iArr, (color2 = (paint2 = this.f2052n).getColor())))) {
            z3 = false;
        } else {
            paint2.setColor(colorForState2);
            z3 = true;
        }
        if (this.f2039a.f2020d == null || color == (colorForState = this.f2039a.f2020d.getColorForState(iArr, (color = (paint = this.f2053o).getColor())))) {
            return z3;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter = this.f2057s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f2058t;
        f fVar = this.f2039a;
        this.f2057s = b(fVar.f2022f, fVar.f2023g, this.f2052n, true);
        f fVar2 = this.f2039a;
        this.f2058t = b(fVar2.f2021e, fVar2.f2023g, this.f2053o, false);
        f fVar3 = this.f2039a;
        if (fVar3.f2036t) {
            this.f2054p.a(fVar3.f2022f.getColorForState(getState(), 0));
        }
        return (j0.b.a(porterDuffColorFilter, this.f2057s) && j0.b.a(porterDuffColorFilter2, this.f2058t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2039a = new f(this.f2039a);
        return this;
    }

    public final void n() {
        f fVar = this.f2039a;
        float f4 = fVar.f2030n + fVar.f2031o;
        fVar.f2033q = (int) Math.ceil(0.75f * f4);
        this.f2039a.f2034r = (int) Math.ceil(f4 * 0.25f);
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f2043e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z3 = l(iArr) || m();
        if (z3) {
            invalidateSelf();
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i4) {
        f fVar = this.f2039a;
        if (fVar.f2028l != i4) {
            fVar.f2028l = i4;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2039a.getClass();
        super.invalidateSelf();
    }

    @Override // g2.w
    public final void setShapeAppearanceModel(l lVar) {
        this.f2039a.f2017a = lVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i4) {
        setTintList(ColorStateList.valueOf(i4));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2039a.f2022f = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f2039a;
        if (fVar.f2023g != mode) {
            fVar.f2023g = mode;
            m();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i4, int i5) {
        this(l.b(context, attributeSet, i4, i5).a());
    }

    public g(l lVar) {
        this(new f(lVar));
    }

    public g(f fVar) {
        n nVar;
        this.f2040b = new u[4];
        this.f2041c = new u[4];
        this.f2042d = new BitSet(8);
        this.f2044f = new Matrix();
        this.f2045g = new Path();
        this.f2046h = new Path();
        this.f2047i = new RectF();
        this.f2048j = new RectF();
        this.f2049k = new Region();
        this.f2050l = new Region();
        Paint paint = new Paint(1);
        this.f2052n = paint;
        Paint paint2 = new Paint(1);
        this.f2053o = paint2;
        this.f2054p = new f2.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            nVar = m.f2092a;
        } else {
            nVar = new n();
        }
        this.f2056r = nVar;
        this.f2059u = new RectF();
        this.f2060v = true;
        this.f2039a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        l(getState());
        this.f2055q = new z1.c(2, this);
    }
}
