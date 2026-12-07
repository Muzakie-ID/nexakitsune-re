package d2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import c0.q;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f1289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f1295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f1297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f1298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1301m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f1302n;

    public d(Context context, int i4) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i4, m1.a.f3531z);
        this.f1299k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f1298j = j.J(context, typedArrayObtainStyledAttributes, 3);
        j.J(context, typedArrayObtainStyledAttributes, 4);
        j.J(context, typedArrayObtainStyledAttributes, 5);
        this.f1291c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f1292d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i5 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f1300l = typedArrayObtainStyledAttributes.getResourceId(i5, 0);
        this.f1290b = typedArrayObtainStyledAttributes.getString(i5);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f1289a = j.J(context, typedArrayObtainStyledAttributes, 6);
        this.f1293e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f1294f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f1295g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i4, m1.a.f3523r);
        this.f1296h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f1297i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f1302n;
        int i4 = this.f1291c;
        if (typeface == null && (str = this.f1290b) != null) {
            this.f1302n = Typeface.create(str, i4);
        }
        if (this.f1302n == null) {
            int i5 = this.f1292d;
            if (i5 == 1) {
                this.f1302n = Typeface.SANS_SERIF;
            } else if (i5 == 2) {
                this.f1302n = Typeface.SERIF;
            } else if (i5 != 3) {
                this.f1302n = Typeface.DEFAULT;
            } else {
                this.f1302n = Typeface.MONOSPACE;
            }
            this.f1302n = Typeface.create(this.f1302n, i4);
        }
    }

    public final Typeface b(Context context) {
        if (this.f1301m) {
            return this.f1302n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceB = q.b(context, this.f1300l);
                this.f1302n = typefaceB;
                if (typefaceB != null) {
                    this.f1302n = Typeface.create(typefaceB, this.f1291c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e4) {
                Log.d("TextAppearance", "Error loading font " + this.f1290b, e4);
            }
        }
        a();
        this.f1301m = true;
        return this.f1302n;
    }

    public final void c(Context context, j jVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i4 = this.f1300l;
        if (i4 == 0) {
            this.f1301m = true;
        }
        if (this.f1301m) {
            jVar.m0(this.f1302n, true);
            return;
        }
        try {
            b bVar = new b(this, jVar);
            ThreadLocal threadLocal = q.f741a;
            if (context.isRestricted()) {
                bVar.g(-4);
            } else {
                q.c(context, i4, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f1301m = true;
            jVar.k0(1);
        } catch (Exception e4) {
            Log.d("TextAppearance", "Error loading font " + this.f1290b, e4);
            this.f1301m = true;
            jVar.k0(-3);
        }
    }

    public final boolean d(Context context) {
        int i4 = this.f1300l;
        Typeface typefaceC = null;
        if (i4 != 0) {
            ThreadLocal threadLocal = q.f741a;
            if (!context.isRestricted()) {
                typefaceC = q.c(context, i4, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceC != null;
    }

    public final void e(Context context, TextPaint textPaint, j jVar) {
        f(context, textPaint, jVar);
        ColorStateList colorStateList = this.f1298j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f1289a;
        textPaint.setShadowLayer(this.f1295g, this.f1293e, this.f1294f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, j jVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f1302n);
        c(context, new c(this, context, textPaint, jVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceN = e2.a.N(context.getResources().getConfiguration(), typeface);
        if (typefaceN != null) {
            typeface = typefaceN;
        }
        textPaint.setTypeface(typeface);
        int i4 = (~typeface.getStyle()) & this.f1291c;
        textPaint.setFakeBoldText((i4 & 1) != 0);
        textPaint.setTextSkewX((i4 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f1299k);
        if (this.f1296h) {
            textPaint.setLetterSpacing(this.f1297i);
        }
    }
}
