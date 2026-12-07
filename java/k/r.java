package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2913g;

    public r(View view) {
        this.f2907a = 0;
        this.f2908b = -1;
        this.f2909c = view;
        this.f2910d = x.a();
    }

    public static r b(Context context, int i4) {
        d3.g.a("Cannot create a CalendarItemStyle with a styleResId of 0", i4 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i4, m1.a.f3519n);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListJ = g2.j.J(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListJ2 = g2.j.J(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListJ3 = g2.j.J(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        g2.l lVarA = g2.l.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new g2.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new r(colorStateListJ, colorStateListJ2, colorStateListJ3, dimensionPixelSize, lVarA, rect);
    }

    public final void a() {
        View view = (View) this.f2909c;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((s3) this.f2911e) != null) {
                if (((s3) this.f2913g) == null) {
                    this.f2913g = new s3(0);
                }
                s3 s3Var = (s3) this.f2913g;
                s3Var.f2928c = null;
                s3Var.f2927b = false;
                s3Var.f2929d = null;
                s3Var.f2926a = false;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                ColorStateList colorStateListG = k0.l0.g(view);
                if (colorStateListG != null) {
                    s3Var.f2927b = true;
                    s3Var.f2928c = colorStateListG;
                }
                PorterDuff.Mode modeH = k0.l0.h(view);
                if (modeH != null) {
                    s3Var.f2926a = true;
                    s3Var.f2929d = modeH;
                }
                if (s3Var.f2927b || s3Var.f2926a) {
                    x.e(background, s3Var, view.getDrawableState());
                    return;
                }
            }
            s3 s3Var2 = (s3) this.f2912f;
            if (s3Var2 != null) {
                x.e(background, s3Var2, view.getDrawableState());
                return;
            }
            s3 s3Var3 = (s3) this.f2911e;
            if (s3Var3 != null) {
                x.e(background, s3Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList c() {
        Object obj = this.f2912f;
        if (((s3) obj) != null) {
            return (ColorStateList) ((s3) obj).f2928c;
        }
        return null;
    }

    public final PorterDuff.Mode d() {
        Object obj = this.f2912f;
        if (((s3) obj) != null) {
            return (PorterDuff.Mode) ((s3) obj).f2929d;
        }
        return null;
    }

    public final void e(AttributeSet attributeSet, int i4) {
        ColorStateList colorStateListI;
        Object obj = this.f2909c;
        View view = (View) obj;
        Context context = view.getContext();
        int[] iArr = e.a.f1347z;
        f.c cVarW = f.c.w(context, attributeSet, iArr, i4);
        k0.w0.k(view, view.getContext(), iArr, attributeSet, (TypedArray) cVarW.f1371c, i4);
        try {
            if (cVarW.u(0)) {
                this.f2908b = cVarW.r(0, -1);
                x xVar = (x) this.f2910d;
                Context context2 = ((View) obj).getContext();
                int i5 = this.f2908b;
                synchronized (xVar) {
                    colorStateListI = xVar.f2973a.i(context2, i5);
                }
                if (colorStateListI != null) {
                    h(colorStateListI);
                }
            }
            if (cVarW.u(1)) {
                k0.l0.q((View) obj, cVarW.j(1));
            }
            if (cVarW.u(2)) {
                k0.l0.r((View) obj, u1.b(cVarW.p(2, -1), null));
            }
            cVarW.x();
        } catch (Throwable th) {
            cVarW.x();
            throw th;
        }
    }

    public final void f() {
        this.f2908b = -1;
        h(null);
        a();
    }

    public final void g(int i4) {
        ColorStateList colorStateListI;
        this.f2908b = i4;
        x xVar = (x) this.f2910d;
        if (xVar != null) {
            Context context = ((View) this.f2909c).getContext();
            synchronized (xVar) {
                colorStateListI = xVar.f2973a.i(context, i4);
            }
        } else {
            colorStateListI = null;
        }
        h(colorStateListI);
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((s3) this.f2911e) == null) {
                this.f2911e = new s3(0);
            }
            Object obj = this.f2911e;
            ((s3) obj).f2928c = colorStateList;
            ((s3) obj).f2927b = true;
        } else {
            this.f2911e = null;
        }
        a();
    }

    public final void i(ColorStateList colorStateList) {
        if (((s3) this.f2912f) == null) {
            this.f2912f = new s3(0);
        }
        s3 s3Var = (s3) this.f2912f;
        s3Var.f2928c = colorStateList;
        s3Var.f2927b = true;
        a();
    }

    public final void j(PorterDuff.Mode mode) {
        if (((s3) this.f2912f) == null) {
            this.f2912f = new s3(0);
        }
        s3 s3Var = (s3) this.f2912f;
        s3Var.f2929d = mode;
        s3Var.f2926a = true;
        a();
    }

    public final String toString() {
        switch (this.f2907a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f2909c) + ", mProviderPackage: " + ((String) this.f2910d) + ", mQuery: " + ((String) this.f2911e) + ", mCertificates:");
                for (int i4 = 0; i4 < ((List) this.f2912f).size(); i4++) {
                    sb.append(" [");
                    List list = (List) ((List) this.f2912f).get(i4);
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list.get(i5), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}");
                sb.append("mCertificatesArray: " + this.f2908b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public r(String str, String str2, String str3, List list) {
        this.f2907a = 1;
        str.getClass();
        this.f2909c = str;
        str2.getClass();
        this.f2910d = str2;
        this.f2911e = str3;
        list.getClass();
        this.f2912f = list;
        this.f2908b = 0;
        this.f2913g = str + "-" + str2 + "-" + str3;
    }

    public r(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i4, g2.l lVar, Rect rect) {
        this.f2907a = 2;
        d3.g.b(rect.left);
        d3.g.b(rect.top);
        d3.g.b(rect.right);
        d3.g.b(rect.bottom);
        this.f2909c = rect;
        this.f2910d = colorStateList2;
        this.f2911e = colorStateList;
        this.f2912f = colorStateList3;
        this.f2908b = i4;
        this.f2913g = lVar;
    }
}
