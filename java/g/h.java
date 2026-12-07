package g;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import k3.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1975m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f1976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f1977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f1978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f1979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a.k f1984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f1987l;

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void a(boolean z3) {
        boolean z4;
        Drawable drawable;
        long j4;
        boolean z5 = true;
        this.f1981f = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f1978c;
        if (drawable2 != null) {
            long j5 = this.f1985j;
            if (j5 != 0) {
                if (j5 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f1980e);
                    this.f1985j = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j5 - jUptimeMillis) * 255)) / this.f1976a.f1973y)) * this.f1980e) / 255);
                    z4 = true;
                }
            }
            drawable = this.f1979d;
            if (drawable != null) {
                j4 = this.f1986k;
                if (j4 == 0) {
                    if (j4 <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f1979d = null;
                        this.f1986k = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j4 - jUptimeMillis) * 255)) / this.f1976a.f1974z) * this.f1980e) / 255);
                    }
                }
                if (z3 || !z5) {
                }
                scheduleSelf(this.f1984i, jUptimeMillis + 16);
                return;
            }
            this.f1986k = 0L;
            z5 = z4;
            if (z3) {
            }
        }
        this.f1985j = 0L;
        z4 = false;
        drawable = this.f1979d;
        if (drawable != null) {
            j4 = this.f1986k;
            if (j4 == 0) {
                if (j4 <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f1979d = null;
                    this.f1986k = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j4 - jUptimeMillis) * 255)) / this.f1976a.f1974z) * this.f1980e) / 255);
                }
            }
            if (z3) {
            }
        }
        this.f1986k = 0L;
        z5 = z4;
        if (z3) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        g gVar = this.f1976a;
        if (theme == null) {
            gVar.getClass();
            return;
        }
        gVar.c();
        int i4 = gVar.f1956h;
        Drawable[] drawableArr = gVar.f1955g;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable != null && e0.b.b(drawable)) {
                e0.b.a(drawableArr[i5], theme);
                gVar.f1953e |= drawableArr[i5].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            gVar.f1950b = resources;
            int i6 = resources.getDisplayMetrics().densityDpi;
            if (i6 == 0) {
                i6 = 160;
            }
            int i7 = gVar.f1951c;
            gVar.f1951c = i6;
            if (i7 != i6) {
                gVar.f1961m = false;
                gVar.f1958j = false;
            }
        }
    }

    public final void b(Drawable drawable) {
        if (this.f1987l == null) {
            this.f1987l = new f();
        }
        f fVar = this.f1987l;
        fVar.f1948b = drawable.getCallback();
        drawable.setCallback(fVar);
        try {
            if (this.f1976a.f1973y <= 0 && this.f1981f) {
                drawable.setAlpha(this.f1980e);
            }
            g gVar = this.f1976a;
            if (gVar.C) {
                drawable.setColorFilter(gVar.B);
            } else {
                if (gVar.F) {
                    e0.b.h(drawable, gVar.D);
                }
                g gVar2 = this.f1976a;
                if (gVar2.G) {
                    e0.b.i(drawable, gVar2.E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f1976a.f1971w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            e0.c.b(drawable, e0.c.a(this));
            e0.a.e(drawable, this.f1976a.A);
            Rect rect = this.f1977b;
            if (rect != null) {
                e0.b.f(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            f fVar2 = this.f1987l;
            Drawable.Callback callback = (Drawable.Callback) fVar2.f1948b;
            fVar2.f1948b = null;
            drawable.setCallback(callback);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public final boolean c(int i4) {
        if (i4 == this.f1982g) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f1976a.f1974z > 0) {
            Drawable drawable = this.f1979d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f1978c;
            if (drawable2 != null) {
                this.f1979d = drawable2;
                this.f1986k = ((long) this.f1976a.f1974z) + jUptimeMillis;
            } else {
                this.f1979d = null;
                this.f1986k = 0L;
            }
        } else {
            Drawable drawable3 = this.f1978c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i4 >= 0) {
            g gVar = this.f1976a;
            if (i4 < gVar.f1956h) {
                Drawable drawableD = gVar.d(i4);
                this.f1978c = drawableD;
                this.f1982g = i4;
                if (drawableD != null) {
                    int i5 = this.f1976a.f1973y;
                    if (i5 > 0) {
                        this.f1985j = jUptimeMillis + ((long) i5);
                    }
                    b(drawableD);
                }
            } else {
                this.f1978c = null;
                this.f1982g = -1;
            }
        } else {
            this.f1978c = null;
            this.f1982g = -1;
        }
        int i6 = 1;
        if (this.f1985j != 0 || this.f1986k != 0) {
            a.k kVar = this.f1984i;
            if (kVar == null) {
                this.f1984i = new a.k(i6, this);
            } else {
                unscheduleSelf(kVar);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f1976a.canApplyTheme();
    }

    public abstract void d(b bVar);

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f1979d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f1980e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f1976a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        g gVar = this.f1976a;
        if (!gVar.f1969u) {
            gVar.c();
            gVar.f1969u = true;
            int i4 = gVar.f1956h;
            Drawable[] drawableArr = gVar.f1955g;
            for (int i5 = 0; i5 < i4; i5++) {
                if (drawableArr[i5].getConstantState() == null) {
                    gVar.f1970v = false;
                    return null;
                }
            }
            gVar.f1970v = true;
        } else if (!gVar.f1970v) {
            return null;
        }
        this.f1976a.f1952d = getChangingConfigurations();
        return this.f1976a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f1978c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f1977b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        g gVar = this.f1976a;
        if (gVar.f1960l) {
            if (!gVar.f1961m) {
                gVar.b();
            }
            return gVar.f1963o;
        }
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        g gVar = this.f1976a;
        if (gVar.f1960l) {
            if (!gVar.f1961m) {
                gVar.b();
            }
            return gVar.f1962n;
        }
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        g gVar = this.f1976a;
        if (gVar.f1960l) {
            if (!gVar.f1961m) {
                gVar.b();
            }
            return gVar.f1965q;
        }
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        g gVar = this.f1976a;
        if (gVar.f1960l) {
            if (!gVar.f1961m) {
                gVar.b();
            }
            return gVar.f1964p;
        }
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f1978c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        g gVar = this.f1976a;
        if (gVar.f1966r) {
            return gVar.f1967s;
        }
        gVar.c();
        int i4 = gVar.f1956h;
        Drawable[] drawableArr = gVar.f1955g;
        int opacity = i4 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i5 = 1; i5 < i4; i5++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i5].getOpacity());
        }
        gVar.f1967s = opacity;
        gVar.f1966r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        g gVar = this.f1976a;
        boolean padding = false;
        Rect rect2 = null;
        if (!gVar.f1957i) {
            Rect rect3 = gVar.f1959k;
            if (rect3 != null || gVar.f1958j) {
                rect2 = rect3;
            } else {
                gVar.c();
                Rect rect4 = new Rect();
                int i4 = gVar.f1956h;
                Drawable[] drawableArr = gVar.f1955g;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (drawableArr[i5].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i6 = rect4.left;
                        if (i6 > rect2.left) {
                            rect2.left = i6;
                        }
                        int i7 = rect4.top;
                        if (i7 > rect2.top) {
                            rect2.top = i7;
                        }
                        int i8 = rect4.right;
                        if (i8 > rect2.right) {
                            rect2.right = i8;
                        }
                        int i9 = rect4.bottom;
                        if (i9 > rect2.bottom) {
                            rect2.bottom = i9;
                        }
                    }
                }
                gVar.f1958j = true;
                gVar.f1959k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                padding = true;
            }
        } else {
            Drawable drawable = this.f1978c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f1976a.A && e0.c.a(this) == 1) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        g gVar = this.f1976a;
        if (gVar != null) {
            gVar.f1966r = false;
            gVar.f1968t = false;
        }
        if (drawable != this.f1978c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f1976a.A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z3;
        Drawable drawable = this.f1979d;
        boolean z4 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f1979d = null;
            z3 = true;
        } else {
            z3 = false;
        }
        Drawable drawable2 = this.f1978c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f1981f) {
                this.f1978c.setAlpha(this.f1980e);
            }
        }
        if (this.f1986k != 0) {
            this.f1986k = 0L;
        } else {
            z4 = z3;
        }
        if (this.f1985j != 0) {
            this.f1985j = 0L;
        } else if (!z4) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f1983h && super.mutate() == this) {
            e eVar = (e) this;
            b bVar = new b(eVar.f1942p, eVar, null);
            bVar.I = bVar.I.clone();
            bVar.J = bVar.J.clone();
            d(bVar);
            this.f1983h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1979d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f1978c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i4) {
        g gVar = this.f1976a;
        int i5 = this.f1982g;
        int i6 = gVar.f1956h;
        Drawable[] drawableArr = gVar.f1955g;
        boolean z3 = false;
        for (int i7 = 0; i7 < i6; i7++) {
            Drawable drawable = drawableArr[i7];
            if (drawable != null) {
                boolean zB = e0.c.b(drawable, i4);
                if (i7 == i5) {
                    z3 = zB;
                }
            }
        }
        gVar.f1972x = i4;
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i4) {
        Drawable drawable = this.f1979d;
        if (drawable != null) {
            return drawable.setLevel(i4);
        }
        Drawable drawable2 = this.f1978c;
        if (drawable2 != null) {
            return drawable2.setLevel(i4);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        if (drawable != this.f1978c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        if (this.f1981f && this.f1980e == i4) {
            return;
        }
        this.f1981f = true;
        this.f1980e = i4;
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            if (this.f1985j == 0) {
                drawable.setAlpha(i4);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        g gVar = this.f1976a;
        if (gVar.A != z3) {
            gVar.A = z3;
            Drawable drawable = this.f1978c;
            if (drawable != null) {
                e0.a.e(drawable, z3);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        g gVar = this.f1976a;
        gVar.C = true;
        if (gVar.B != colorFilter) {
            gVar.B = colorFilter;
            Drawable drawable = this.f1978c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z3) {
        g gVar = this.f1976a;
        if (gVar.f1971w != z3) {
            gVar.f1971w = z3;
            Drawable drawable = this.f1978c;
            if (drawable != null) {
                drawable.setDither(z3);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f4, float f5) {
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            e0.b.e(drawable, f4, f5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i4, int i5, int i6, int i7) {
        Rect rect = this.f1977b;
        if (rect == null) {
            this.f1977b = new Rect(i4, i5, i6, i7);
        } else {
            rect.set(i4, i5, i6, i7);
        }
        Drawable drawable = this.f1978c;
        if (drawable != null) {
            e0.b.f(drawable, i4, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i4) {
        setTintList(ColorStateList.valueOf(i4));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        g gVar = this.f1976a;
        gVar.F = true;
        if (gVar.D != colorStateList) {
            gVar.D = colorStateList;
            p.p(this.f1978c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        g gVar = this.f1976a;
        gVar.G = true;
        if (gVar.E != mode) {
            gVar.E = mode;
            p.q(this.f1978c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        Drawable drawable = this.f1979d;
        if (drawable != null) {
            drawable.setVisible(z3, z4);
        }
        Drawable drawable2 = this.f1978c;
        if (drawable2 != null) {
            drawable2.setVisible(z3, z4);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f1978c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
