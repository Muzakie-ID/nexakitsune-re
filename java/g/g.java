package g;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Drawable.ConstantState {
    public boolean A;
    public ColorFilter B;
    public boolean C;
    public ColorStateList D;
    public PorterDuff.Mode E;
    public boolean F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources f1950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f1954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable[] f1955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f1959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1965q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1966r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1967s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1968t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1969u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1970v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1971w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1972x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1973y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1974z;

    public g(g gVar, h hVar, Resources resources) {
        this.f1957i = false;
        this.f1960l = false;
        this.f1971w = true;
        this.f1973y = 0;
        this.f1974z = 0;
        this.f1949a = hVar;
        this.f1950b = resources != null ? resources : gVar != null ? gVar.f1950b : null;
        int i4 = gVar != null ? gVar.f1951c : 0;
        int i5 = h.f1975m;
        i4 = resources != null ? resources.getDisplayMetrics().densityDpi : i4;
        i4 = i4 == 0 ? 160 : i4;
        this.f1951c = i4;
        if (gVar == null) {
            this.f1955g = new Drawable[10];
            this.f1956h = 0;
            return;
        }
        this.f1952d = gVar.f1952d;
        this.f1953e = gVar.f1953e;
        this.f1969u = true;
        this.f1970v = true;
        this.f1957i = gVar.f1957i;
        this.f1960l = gVar.f1960l;
        this.f1971w = gVar.f1971w;
        this.f1972x = gVar.f1972x;
        this.f1973y = gVar.f1973y;
        this.f1974z = gVar.f1974z;
        this.A = gVar.A;
        this.B = gVar.B;
        this.C = gVar.C;
        this.D = gVar.D;
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
        if (gVar.f1951c == i4) {
            if (gVar.f1958j) {
                this.f1959k = gVar.f1959k != null ? new Rect(gVar.f1959k) : null;
                this.f1958j = true;
            }
            if (gVar.f1961m) {
                this.f1962n = gVar.f1962n;
                this.f1963o = gVar.f1963o;
                this.f1964p = gVar.f1964p;
                this.f1965q = gVar.f1965q;
                this.f1961m = true;
            }
        }
        if (gVar.f1966r) {
            this.f1967s = gVar.f1967s;
            this.f1966r = true;
        }
        if (gVar.f1968t) {
            this.f1968t = true;
        }
        Drawable[] drawableArr = gVar.f1955g;
        this.f1955g = new Drawable[drawableArr.length];
        this.f1956h = gVar.f1956h;
        SparseArray sparseArray = gVar.f1954f;
        if (sparseArray != null) {
            this.f1954f = sparseArray.clone();
        } else {
            this.f1954f = new SparseArray(this.f1956h);
        }
        int i6 = this.f1956h;
        for (int i7 = 0; i7 < i6; i7++) {
            Drawable drawable = drawableArr[i7];
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    this.f1954f.put(i7, constantState);
                } else {
                    this.f1955g[i7] = drawableArr[i7];
                }
            }
        }
    }

    public final int a(Drawable drawable) {
        int i4 = this.f1956h;
        if (i4 >= this.f1955g.length) {
            int i5 = i4 + 10;
            j jVar = (j) this;
            Drawable[] drawableArr = new Drawable[i5];
            Drawable[] drawableArr2 = jVar.f1955g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i4);
            }
            jVar.f1955g = drawableArr;
            int[][] iArr = new int[i5][];
            System.arraycopy(jVar.H, 0, iArr, 0, i4);
            jVar.H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f1949a);
        this.f1955g[i4] = drawable;
        this.f1956h++;
        this.f1953e = drawable.getChangingConfigurations() | this.f1953e;
        this.f1966r = false;
        this.f1968t = false;
        this.f1959k = null;
        this.f1958j = false;
        this.f1961m = false;
        this.f1969u = false;
        return i4;
    }

    public final void b() {
        this.f1961m = true;
        c();
        int i4 = this.f1956h;
        Drawable[] drawableArr = this.f1955g;
        this.f1963o = -1;
        this.f1962n = -1;
        this.f1965q = 0;
        this.f1964p = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f1962n) {
                this.f1962n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f1963o) {
                this.f1963o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f1964p) {
                this.f1964p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f1965q) {
                this.f1965q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f1954f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = this.f1954f.keyAt(i4);
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1954f.valueAt(i4);
                Drawable[] drawableArr = this.f1955g;
                Drawable drawableNewDrawable = constantState.newDrawable(this.f1950b);
                e0.c.b(drawableNewDrawable, this.f1972x);
                Drawable drawableMutate = drawableNewDrawable.mutate();
                drawableMutate.setCallback(this.f1949a);
                drawableArr[iKeyAt] = drawableMutate;
            }
            this.f1954f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i4 = this.f1956h;
        Drawable[] drawableArr = this.f1955g;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1954f.get(i5);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (e0.b.b(drawable)) {
                return true;
            }
        }
        return false;
    }

    public final Drawable d(int i4) {
        int iIndexOfKey;
        Drawable drawable = this.f1955g[i4];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f1954f;
        if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i4)) < 0) {
            return null;
        }
        Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f1954f.valueAt(iIndexOfKey)).newDrawable(this.f1950b);
        e0.c.b(drawableNewDrawable, this.f1972x);
        Drawable drawableMutate = drawableNewDrawable.mutate();
        drawableMutate.setCallback(this.f1949a);
        this.f1955g[i4] = drawableMutate;
        this.f1954f.removeAt(iIndexOfKey);
        if (this.f1954f.size() == 0) {
            this.f1954f = null;
        }
        return drawableMutate;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f1952d | this.f1953e;
    }
}
