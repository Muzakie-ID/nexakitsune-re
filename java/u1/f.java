package u1;

import a2.i;
import a2.j;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import g2.g;
import g2.k;
import g2.n;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g implements Drawable.Callback, i {
    public static final int[] G0 = {R.attr.state_enabled};
    public static final ShapeDrawable H0 = new ShapeDrawable(new OvalShape());
    public float A;
    public ColorStateList A0;
    public ColorStateList B;
    public WeakReference B0;
    public float C;
    public TextUtils.TruncateAt C0;
    public ColorStateList D;
    public boolean D0;
    public CharSequence E;
    public int E0;
    public boolean F;
    public boolean F0;
    public Drawable G;
    public ColorStateList H;
    public float I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public RippleDrawable M;
    public ColorStateList N;
    public float O;
    public SpannableStringBuilder P;
    public boolean Q;
    public boolean R;
    public Drawable S;
    public ColorStateList T;
    public n1.c U;
    public n1.c V;
    public float W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4666a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f4667b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f4668c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f4669d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Context f4670e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Paint f4671f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint.FontMetrics f4672g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final RectF f4673h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final PointF f4674i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Path f4675j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final j f4676k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f4677l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f4678m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4679n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4680o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f4681p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4682q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f4683r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4684s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4685t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ColorFilter f4686u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public PorterDuffColorFilter f4687v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f4688w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f4689x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public PorterDuff.Mode f4690x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f4691y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int[] f4692y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4693z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f4694z0;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action);
        this.A = -1.0f;
        this.f4671f0 = new Paint(1);
        this.f4672g0 = new Paint.FontMetrics();
        this.f4673h0 = new RectF();
        this.f4674i0 = new PointF();
        this.f4675j0 = new Path();
        this.f4685t0 = 255;
        this.f4690x0 = PorterDuff.Mode.SRC_IN;
        this.B0 = new WeakReference(null);
        i(context);
        this.f4670e0 = context;
        j jVar = new j(this);
        this.f4676k0 = jVar;
        this.E = "";
        jVar.f171a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = G0;
        setState(iArr);
        if (!Arrays.equals(this.f4692y0, iArr)) {
            this.f4692y0 = iArr;
            if (U()) {
                w(getState(), iArr);
            }
        }
        this.D0 = true;
        int[] iArr2 = e2.b.f1352a;
        H0.setTint(-1);
    }

    public static void V(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean t(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean u(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(boolean z3) {
        if (this.R != z3) {
            boolean zS = S();
            this.R = z3;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    o(this.S);
                } else {
                    V(this.S);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void B(float f4) {
        if (this.A != f4) {
            this.A = f4;
            k kVarE = this.f2039a.f2017a.e();
            kVarE.f2071e = new g2.a(f4);
            kVarE.f2072f = new g2.a(f4);
            kVarE.f2073g = new g2.a(f4);
            kVarE.f2074h = new g2.a(f4);
            setShapeAppearanceModel(kVarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void C(Drawable drawable) {
        ?? r3;
        Object obj = this.G;
        if (obj != null) {
            boolean z3 = obj instanceof e0.e;
            r3 = obj;
            if (z3) {
                ((e0.f) ((e0.e) obj)).getClass();
                r3 = 0;
            }
        } else {
            r3 = 0;
        }
        if (r3 != drawable) {
            float fQ = q();
            this.G = drawable != null ? drawable.mutate() : null;
            float fQ2 = q();
            V(r3);
            if (T()) {
                o(this.G);
            }
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void D(float f4) {
        if (this.I != f4) {
            float fQ = q();
            this.I = f4;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void E(ColorStateList colorStateList) {
        this.J = true;
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (T()) {
                e0.b.h(this.G, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void F(boolean z3) {
        if (this.F != z3) {
            boolean zT = T();
            this.F = z3;
            boolean zT2 = T();
            if (zT != zT2) {
                if (zT2) {
                    o(this.G);
                } else {
                    V(this.G);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.F0) {
                g2.f fVar = this.f2039a;
                if (fVar.f2020d != colorStateList) {
                    fVar.f2020d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void H(float f4) {
        if (this.C != f4) {
            this.C = f4;
            this.f4671f0.setStrokeWidth(f4);
            if (this.F0) {
                this.f2039a.f2027k = f4;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void I(Drawable drawable) {
        ?? r3;
        Object obj = this.L;
        if (obj != null) {
            boolean z3 = obj instanceof e0.e;
            r3 = obj;
            if (z3) {
                ((e0.f) ((e0.e) obj)).getClass();
                r3 = 0;
            }
        } else {
            r3 = 0;
        }
        if (r3 != drawable) {
            float fR = r();
            this.L = drawable != null ? drawable.mutate() : null;
            int[] iArr = e2.b.f1352a;
            this.M = new RippleDrawable(e2.b.a(this.D), this.L, H0);
            float fR2 = r();
            V(r3);
            if (U()) {
                o(this.L);
            }
            invalidateSelf();
            if (fR != fR2) {
                v();
            }
        }
    }

    public final void J(float f4) {
        if (this.f4668c0 != f4) {
            this.f4668c0 = f4;
            invalidateSelf();
            if (U()) {
                v();
            }
        }
    }

    public final void K(float f4) {
        if (this.O != f4) {
            this.O = f4;
            invalidateSelf();
            if (U()) {
                v();
            }
        }
    }

    public final void L(float f4) {
        if (this.f4667b0 != f4) {
            this.f4667b0 = f4;
            invalidateSelf();
            if (U()) {
                v();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (U()) {
                e0.b.h(this.L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z3) {
        if (this.K != z3) {
            boolean zU = U();
            this.K = z3;
            boolean zU2 = U();
            if (zU != zU2) {
                if (zU2) {
                    o(this.L);
                } else {
                    V(this.L);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void O(float f4) {
        if (this.Y != f4) {
            float fQ = q();
            this.Y = f4;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void P(float f4) {
        if (this.X != f4) {
            float fQ = q();
            this.X = f4;
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.A0 = this.f4694z0 ? e2.b.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final void R(d2.d dVar) {
        j jVar = this.f4676k0;
        if (jVar.f176f != dVar) {
            jVar.f176f = dVar;
            if (dVar != null) {
                TextPaint textPaint = jVar.f171a;
                Context context = this.f4670e0;
                b bVar = jVar.f172b;
                dVar.f(context, textPaint, bVar);
                i iVar = (i) jVar.f175e.get();
                if (iVar != null) {
                    textPaint.drawableState = iVar.getState();
                }
                dVar.e(context, textPaint, bVar);
                jVar.f174d = true;
            }
            i iVar2 = (i) jVar.f175e.get();
            if (iVar2 != null) {
                f fVar = (f) iVar2;
                fVar.v();
                fVar.invalidateSelf();
                fVar.onStateChange(iVar2.getState());
            }
        }
    }

    public final boolean S() {
        return this.R && this.S != null && this.f4683r0;
    }

    public final boolean T() {
        return this.F && this.G != null;
    }

    public final boolean U() {
        return this.K && this.L != null;
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i4;
        RectF rectF;
        int i5;
        int i6;
        int i7;
        RectF rectF2;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i4 = this.f4685t0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i4 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i4) : 0;
        boolean z3 = this.F0;
        Paint paint = this.f4671f0;
        RectF rectF3 = this.f4673h0;
        if (!z3) {
            paint.setColor(this.f4677l0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (!this.F0) {
            paint.setColor(this.f4678m0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f4686u0;
            if (colorFilter == null) {
                colorFilter = this.f4687v0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (this.F0) {
            super.draw(canvas);
        }
        if (this.C > 0.0f && !this.F0) {
            paint.setColor(this.f4680o0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.F0) {
                ColorFilter colorFilter2 = this.f4686u0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f4687v0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f4 = bounds.left;
            float f5 = this.C / 2.0f;
            rectF3.set(f4 + f5, bounds.top + f5, bounds.right - f5, bounds.bottom - f5);
            float f6 = this.A - (this.C / 2.0f);
            canvas.drawRoundRect(rectF3, f6, f6, paint);
        }
        paint.setColor(this.f4681p0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.F0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.f4675j0;
            n nVar = this.f2056r;
            g2.f fVar = this.f2039a;
            nVar.a(fVar.f2017a, fVar.f2026j, rectF4, this.f2055q, path);
            e(canvas, paint, path, this.f2039a.f2017a, g());
        } else {
            canvas.drawRoundRect(rectF3, s(), s(), paint);
        }
        if (T()) {
            p(bounds, rectF3);
            float f7 = rectF3.left;
            float f8 = rectF3.top;
            canvas.translate(f7, f8);
            this.G.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.G.draw(canvas);
            canvas.translate(-f7, -f8);
        }
        if (S()) {
            p(bounds, rectF3);
            float f9 = rectF3.left;
            float f10 = rectF3.top;
            canvas.translate(f9, f10);
            this.S.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.S.draw(canvas);
            canvas.translate(-f9, -f10);
        }
        if (!this.D0 || this.E == null) {
            rectF = rectF3;
            i5 = iSaveLayerAlpha;
            i6 = 0;
            i7 = 255;
        } else {
            PointF pointF = this.f4674i0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.E;
            j jVar = this.f4676k0;
            if (charSequence != null) {
                float fQ = q() + this.W + this.Z;
                if (e0.c.a(this) == 0) {
                    pointF.x = bounds.left + fQ;
                } else {
                    pointF.x = bounds.right - fQ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = jVar.f171a;
                Paint.FontMetrics fontMetrics = this.f4672g0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.E != null) {
                float fQ2 = q() + this.W + this.Z;
                float fR = r() + this.f4669d0 + this.f4666a0;
                if (e0.c.a(this) == 0) {
                    rectF3.left = bounds.left + fQ2;
                    rectF3.right = bounds.right - fR;
                } else {
                    rectF3.left = bounds.left + fR;
                    rectF3.right = bounds.right - fQ2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            d2.d dVar = jVar.f176f;
            TextPaint textPaint2 = jVar.f171a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                jVar.f176f.e(this.f4670e0, textPaint2, jVar.f172b);
            }
            textPaint2.setTextAlign(align);
            boolean z4 = Math.round(jVar.a(this.E.toString())) > Math.round(rectF3.width());
            if (z4) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.E;
            if (z4 && this.C0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF3.width(), this.C0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f11 = pointF.x;
            float f12 = pointF.y;
            rectF = rectF3;
            i5 = iSaveLayerAlpha;
            i6 = 0;
            i7 = 255;
            canvas.drawText(charSequence2, 0, length, f11, f12, textPaint2);
            if (z4) {
                canvas.restoreToCount(iSave);
            }
        }
        if (U()) {
            rectF.setEmpty();
            if (U()) {
                float f13 = this.f4669d0 + this.f4668c0;
                if (e0.c.a(this) == 0) {
                    float f14 = bounds.right - f13;
                    rectF2 = rectF;
                    rectF2.right = f14;
                    rectF2.left = f14 - this.O;
                } else {
                    rectF2 = rectF;
                    float f15 = bounds.left + f13;
                    rectF2.left = f15;
                    rectF2.right = f15 + this.O;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f16 = this.O;
                float f17 = fExactCenterY - (f16 / 2.0f);
                rectF2.top = f17;
                rectF2.bottom = f17 + f16;
            } else {
                rectF2 = rectF;
            }
            float f18 = rectF2.left;
            float f19 = rectF2.top;
            canvas.translate(f18, f19);
            this.L.setBounds(i6, i6, (int) rectF2.width(), (int) rectF2.height());
            int[] iArr = e2.b.f1352a;
            this.M.setBounds(this.L.getBounds());
            this.M.jumpToCurrentState();
            this.M.draw(canvas);
            canvas.translate(-f18, -f19);
        }
        if (this.f4685t0 < i7) {
            canvas.restoreToCount(i5);
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4685t0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f4686u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f4693z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(r() + this.f4676k0.a(this.E.toString()) + q() + this.W + this.Z + this.f4666a0 + this.f4669d0), this.E0);
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f4693z, this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
        }
        outline.setAlpha(this.f4685t0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        d2.d dVar;
        ColorStateList colorStateList;
        return t(this.f4689x) || t(this.f4691y) || t(this.B) || (this.f4694z0 && t(this.A0)) || (!((dVar = this.f4676k0.f176f) == null || (colorStateList = dVar.f1298j) == null || !colorStateList.isStateful()) || ((this.R && this.S != null && this.Q) || u(this.G) || u(this.S) || t(this.f4688w0)));
    }

    public final void o(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        e0.c.b(drawable, e0.c.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.L) {
            if (drawable.isStateful()) {
                drawable.setState(this.f4692y0);
            }
            e0.b.h(drawable, this.N);
            return;
        }
        Drawable drawable2 = this.G;
        if (drawable == drawable2 && this.J) {
            e0.b.h(drawable2, this.H);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i4) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i4);
        if (T()) {
            zOnLayoutDirectionChanged |= e0.c.b(this.G, i4);
        }
        if (S()) {
            zOnLayoutDirectionChanged |= e0.c.b(this.S, i4);
        }
        if (U()) {
            zOnLayoutDirectionChanged |= e0.c.b(this.L, i4);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i4) {
        boolean zOnLevelChange = super.onLevelChange(i4);
        if (T()) {
            zOnLevelChange |= this.G.setLevel(i4);
        }
        if (S()) {
            zOnLevelChange |= this.S.setLevel(i4);
        }
        if (U()) {
            zOnLevelChange |= this.L.setLevel(i4);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.F0) {
            super.onStateChange(iArr);
        }
        return w(iArr, this.f4692y0);
    }

    public final void p(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T() || S()) {
            float f4 = this.W + this.X;
            Drawable drawable = this.f4683r0 ? this.S : this.G;
            float intrinsicWidth = this.I;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (e0.c.a(this) == 0) {
                float f5 = rect.left + f4;
                rectF.left = f5;
                rectF.right = f5 + intrinsicWidth;
            } else {
                float f6 = rect.right - f4;
                rectF.right = f6;
                rectF.left = f6 - intrinsicWidth;
            }
            Drawable drawable2 = this.f4683r0 ? this.S : this.G;
            float fCeil = this.I;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f4670e0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float q() {
        if (!T() && !S()) {
            return 0.0f;
        }
        float f4 = this.X;
        Drawable drawable = this.f4683r0 ? this.S : this.G;
        float intrinsicWidth = this.I;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f4 + this.Y;
    }

    public final float r() {
        if (U()) {
            return this.f4667b0 + this.O + this.f4668c0;
        }
        return 0.0f;
    }

    public final float s() {
        return this.F0 ? this.f2039a.f2017a.f2084e.a(g()) : this.A;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j4);
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        if (this.f4685t0 != i4) {
            this.f4685t0 = i4;
            invalidateSelf();
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f4686u0 != colorFilter) {
            this.f4686u0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f4688w0 != colorStateList) {
            this.f4688w0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // g2.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f4690x0 != mode) {
            this.f4690x0 = mode;
            ColorStateList colorStateList = this.f4688w0;
            this.f4687v0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        if (T()) {
            visible |= this.G.setVisible(z3, z4);
        }
        if (S()) {
            visible |= this.S.setVisible(z3, z4);
        }
        if (U()) {
            visible |= this.L.setVisible(z3, z4);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v() {
        e eVar = (e) this.B0.get();
        if (eVar != null) {
            Chip chip = (Chip) eVar;
            chip.b(chip.f851p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean w(int[] iArr, int[] iArr2) {
        boolean z3;
        boolean z4;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f4689x;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f4677l0) : 0);
        boolean state = true;
        if (this.f4677l0 != iC) {
            this.f4677l0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f4691y;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f4678m0) : 0);
        if (this.f4678m0 != iC2) {
            this.f4678m0 = iC2;
            zOnStateChange = true;
        }
        int iB = d0.a.b(iC2, iC);
        if ((this.f4679n0 != iB) | (this.f2039a.f2019c == null)) {
            this.f4679n0 = iB;
            k(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f4680o0) : 0;
        if (this.f4680o0 != colorForState) {
            this.f4680o0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.A0 == null || !e2.b.b(iArr)) ? 0 : this.A0.getColorForState(iArr, this.f4681p0);
        if (this.f4681p0 != colorForState2) {
            this.f4681p0 = colorForState2;
            if (this.f4694z0) {
                zOnStateChange = true;
            }
        }
        d2.d dVar = this.f4676k0.f176f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f1298j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f4682q0);
        if (this.f4682q0 != colorForState3) {
            this.f4682q0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    if (state2[i4] != 16842912) {
                        i4++;
                    } else if (this.Q) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                break;
            }
        } else {
            z3 = false;
            break;
        }
        if (this.f4683r0 == z3 || this.S == null) {
            z4 = false;
        } else {
            float fQ = q();
            this.f4683r0 = z3;
            if (fQ != q()) {
                zOnStateChange = true;
                z4 = true;
            } else {
                z4 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f4688w0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f4684s0) : 0;
        if (this.f4684s0 != colorForState4) {
            this.f4684s0 = colorForState4;
            ColorStateList colorStateList6 = this.f4688w0;
            PorterDuff.Mode mode = this.f4690x0;
            this.f4687v0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (u(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (u(this.S)) {
            state |= this.S.setState(iArr);
        }
        if (u(this.L)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.L.setState(iArr3);
        }
        int[] iArr4 = e2.b.f1352a;
        if (u(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z4) {
            v();
        }
        return state;
    }

    public final void x(boolean z3) {
        if (this.Q != z3) {
            this.Q = z3;
            float fQ = q();
            if (!z3 && this.f4683r0) {
                this.f4683r0 = false;
            }
            float fQ2 = q();
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void y(Drawable drawable) {
        if (this.S != drawable) {
            float fQ = q();
            this.S = drawable;
            float fQ2 = q();
            V(this.S);
            o(this.S);
            invalidateSelf();
            if (fQ != fQ2) {
                v();
            }
        }
    }

    public final void z(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (this.R && (drawable = this.S) != null && this.Q) {
                e0.b.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }
}
