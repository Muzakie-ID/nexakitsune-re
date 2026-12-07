package a2;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public CharSequence A;
    public CharSequence B;
    public boolean C;
    public Bitmap E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public int K;
    public int[] L;
    public boolean M;
    public final TextPaint N;
    public final TextPaint O;
    public TimeInterpolator P;
    public TimeInterpolator Q;
    public float R;
    public float S;
    public float T;
    public ColorStateList U;
    public float V;
    public float W;
    public float X;
    public StaticLayout Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f117a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f118a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f119b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f120b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f121c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f122c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f125e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Typeface f140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d2.a f147y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f127f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f129g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f130h = 15.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f131i = 15.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f148z = TextUtils.TruncateAt.END;
    public final boolean D = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f124d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f126e0 = 1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f128f0 = 1;

    public b(View view) {
        this.f117a = view;
        TextPaint textPaint = new TextPaint(129);
        this.N = textPaint;
        this.O = new TextPaint(textPaint);
        this.f123d = new Rect();
        this.f121c = new Rect();
        this.f125e = new RectF();
        g(view.getContext().getResources().getConfiguration());
    }

    public static int a(float f4, int i4, int i5) {
        float f5 = 1.0f - f4;
        return Color.argb(Math.round((Color.alpha(i5) * f4) + (Color.alpha(i4) * f5)), Math.round((Color.red(i5) * f4) + (Color.red(i4) * f5)), Math.round((Color.green(i5) * f4) + (Color.green(i4) * f5)), Math.round((Color.blue(i5) * f4) + (Color.blue(i4) * f5)));
    }

    public static float f(float f4, float f5, float f6, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f6 = timeInterpolator.getInterpolation(f6);
        }
        return n1.a.a(f4, f5, f6);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = w0.f3122a;
        boolean z3 = g0.d(this.f117a) == 1;
        if (this.D) {
            return (z3 ? i0.m.f2276d : i0.m.f2275c).b(charSequence, charSequence.length());
        }
        return z3;
    }

    public final void c(float f4, boolean z3) {
        float f5;
        float f6;
        Typeface typeface;
        boolean z4;
        Layout.Alignment alignment;
        if (this.A == null) {
            return;
        }
        float fWidth = this.f123d.width();
        float fWidth2 = this.f121c.width();
        if (Math.abs(f4 - 1.0f) < 1.0E-5f) {
            f5 = this.f131i;
            f6 = this.V;
            this.F = 1.0f;
            typeface = this.f140r;
        } else {
            float f7 = this.f130h;
            float f8 = this.W;
            Typeface typeface2 = this.f143u;
            if (Math.abs(f4 - 0.0f) < 1.0E-5f) {
                this.F = 1.0f;
            } else {
                this.F = f(this.f130h, this.f131i, f4, this.Q) / this.f130h;
            }
            float f9 = this.f131i / this.f130h;
            fWidth = (z3 || fWidth2 * f9 <= fWidth) ? fWidth2 : Math.min(fWidth / f9, fWidth2);
            f5 = f7;
            f6 = f8;
            typeface = typeface2;
        }
        TextPaint textPaint = this.N;
        if (fWidth > 0.0f) {
            boolean z5 = this.G != f5;
            boolean z6 = this.X != f6;
            boolean z7 = this.f146x != typeface;
            StaticLayout staticLayout = this.Y;
            boolean z8 = z5 || z6 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z7 || this.M;
            this.G = f5;
            this.X = f6;
            this.f146x = typeface;
            this.M = false;
            textPaint.setLinearText(this.F != 1.0f);
            z4 = z8;
        } else {
            z4 = false;
        }
        if (this.B == null || z4) {
            textPaint.setTextSize(this.G);
            textPaint.setTypeface(this.f146x);
            textPaint.setLetterSpacing(this.X);
            boolean zB = b(this.A);
            this.C = zB;
            int i4 = this.f124d0;
            if (i4 <= 1 || zB) {
                i4 = 1;
            }
            if (i4 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f127f, zB ? 1 : 0) & 7;
                if (absoluteGravity == 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (absoluteGravity != 5) {
                    alignment = this.C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = this.C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
            }
            h hVar = new h(this.A, textPaint, (int) fWidth);
            hVar.f170l = this.f148z;
            hVar.f169k = zB;
            hVar.f163e = alignment;
            hVar.f168j = false;
            hVar.f164f = i4;
            float f10 = this.f126e0;
            hVar.f165g = 0.0f;
            hVar.f166h = f10;
            hVar.f167i = this.f128f0;
            StaticLayout staticLayoutA = hVar.a();
            staticLayoutA.getClass();
            this.Y = staticLayoutA;
            this.B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.O;
        textPaint.setTextSize(this.f131i);
        textPaint.setTypeface(this.f140r);
        textPaint.setLetterSpacing(this.V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f142t;
            if (typeface != null) {
                this.f141s = e2.a.N(configuration, typeface);
            }
            Typeface typeface2 = this.f145w;
            if (typeface2 != null) {
                this.f144v = e2.a.N(configuration, typeface2);
            }
            Typeface typeface3 = this.f141s;
            if (typeface3 == null) {
                typeface3 = this.f142t;
            }
            this.f140r = typeface3;
            Typeface typeface4 = this.f144v;
            if (typeface4 == null) {
                typeface4 = this.f145w;
            }
            this.f143u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z3) {
        float fMeasureText;
        StaticLayout staticLayout;
        View view = this.f117a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z3) {
            return;
        }
        c(1.0f, z3);
        CharSequence charSequence = this.B;
        TextPaint textPaint = this.N;
        if (charSequence != null && (staticLayout = this.Y) != null) {
            this.f122c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f148z);
        }
        CharSequence charSequence2 = this.f122c0;
        if (charSequence2 != null) {
            this.Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f129g, this.C ? 1 : 0);
        int i4 = absoluteGravity & 112;
        Rect rect = this.f123d;
        if (i4 == 48) {
            this.f135m = rect.top;
        } else if (i4 != 80) {
            this.f135m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f135m = textPaint.ascent() + rect.bottom;
        }
        int i5 = absoluteGravity & 8388615;
        if (i5 == 1) {
            this.f137o = rect.centerX() - (this.Z / 2.0f);
        } else if (i5 != 5) {
            this.f137o = rect.left;
        } else {
            this.f137o = rect.right - this.Z;
        }
        c(0.0f, z3);
        StaticLayout staticLayout2 = this.Y;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.Y;
        if (staticLayout3 == null || this.f124d0 <= 1) {
            CharSequence charSequence3 = this.B;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.Y;
        if (staticLayout4 != null) {
            staticLayout4.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f127f, this.C ? 1 : 0);
        int i6 = absoluteGravity2 & 112;
        Rect rect2 = this.f121c;
        if (i6 == 48) {
            this.f134l = rect2.top;
        } else if (i6 != 80) {
            this.f134l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f134l = textPaint.descent() + (rect2.bottom - height);
        }
        int i7 = absoluteGravity2 & 8388615;
        if (i7 == 1) {
            this.f136n = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i7 != 5) {
            this.f136n = rect2.left;
        } else {
            this.f136n = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.E;
        if (bitmap != null) {
            bitmap.recycle();
            this.E = null;
        }
        l(this.f119b);
        float f4 = this.f119b;
        float f5 = f(rect2.left, rect.left, f4, this.P);
        RectF rectF = this.f125e;
        rectF.left = f5;
        rectF.top = f(this.f134l, this.f135m, f4, this.P);
        rectF.right = f(rect2.right, rect.right, f4, this.P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f4, this.P);
        this.f138p = f(this.f136n, this.f137o, f4, this.P);
        this.f139q = f(this.f134l, this.f135m, f4, this.P);
        l(f4);
        a1.b bVar = n1.a.f3544b;
        this.f118a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, bVar);
        WeakHashMap weakHashMap = w0.f3122a;
        f0.k(view);
        this.f120b0 = f(1.0f, 0.0f, f4, bVar);
        f0.k(view);
        ColorStateList colorStateList = this.f133k;
        ColorStateList colorStateList2 = this.f132j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f4, e(colorStateList2), e(this.f133k)));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f6 = this.V;
        float f7 = this.W;
        if (f6 != f7) {
            textPaint.setLetterSpacing(f(f7, f6, f4, bVar));
        } else {
            textPaint.setLetterSpacing(f6);
        }
        this.H = f(0.0f, this.R, f4, null);
        this.I = f(0.0f, this.S, f4, null);
        this.J = f(0.0f, this.T, f4, null);
        int iA = a(f4, e(null), e(this.U));
        this.K = iA;
        textPaint.setShadowLayer(this.H, this.I, this.J, iA);
        f0.k(view);
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f133k == colorStateList && this.f132j == colorStateList) {
            return;
        }
        this.f133k = colorStateList;
        this.f132j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        d2.a aVar = this.f147y;
        if (aVar != null) {
            aVar.f1282h = true;
        }
        if (this.f142t == typeface) {
            return false;
        }
        this.f142t = typeface;
        Typeface typefaceN = e2.a.N(this.f117a.getContext().getResources().getConfiguration(), typeface);
        this.f141s = typefaceN;
        if (typefaceN == null) {
            typefaceN = this.f142t;
        }
        this.f140r = typefaceN;
        return true;
    }

    public final void k(float f4) {
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f4 != this.f119b) {
            this.f119b = f4;
            Rect rect = this.f121c;
            float f5 = rect.left;
            Rect rect2 = this.f123d;
            float f6 = f(f5, rect2.left, f4, this.P);
            RectF rectF = this.f125e;
            rectF.left = f6;
            rectF.top = f(this.f134l, this.f135m, f4, this.P);
            rectF.right = f(rect.right, rect2.right, f4, this.P);
            rectF.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
            this.f138p = f(this.f136n, this.f137o, f4, this.P);
            this.f139q = f(this.f134l, this.f135m, f4, this.P);
            l(f4);
            a1.b bVar = n1.a.f3544b;
            this.f118a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, bVar);
            WeakHashMap weakHashMap = w0.f3122a;
            View view = this.f117a;
            f0.k(view);
            this.f120b0 = f(1.0f, 0.0f, f4, bVar);
            f0.k(view);
            ColorStateList colorStateList = this.f133k;
            ColorStateList colorStateList2 = this.f132j;
            TextPaint textPaint = this.N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f4, e(colorStateList2), e(this.f133k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f7 = this.V;
            float f8 = this.W;
            if (f7 != f8) {
                textPaint.setLetterSpacing(f(f8, f7, f4, bVar));
            } else {
                textPaint.setLetterSpacing(f7);
            }
            this.H = f(0.0f, this.R, f4, null);
            this.I = f(0.0f, this.S, f4, null);
            this.J = f(0.0f, this.T, f4, null);
            int iA = a(f4, e(null), e(this.U));
            this.K = iA;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA);
            f0.k(view);
        }
    }

    public final void l(float f4) {
        c(f4, false);
        WeakHashMap weakHashMap = w0.f3122a;
        f0.k(this.f117a);
    }

    public final void m(Typeface typeface) {
        boolean z3;
        boolean zJ = j(typeface);
        if (this.f145w != typeface) {
            this.f145w = typeface;
            Typeface typefaceN = e2.a.N(this.f117a.getContext().getResources().getConfiguration(), typeface);
            this.f144v = typefaceN;
            if (typefaceN == null) {
                typefaceN = this.f145w;
            }
            this.f143u = typefaceN;
            z3 = true;
        } else {
            z3 = false;
        }
        if (zJ || z3) {
            h(false);
        }
    }
}
