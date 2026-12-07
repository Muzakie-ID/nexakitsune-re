package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s3 f2706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s3 f2707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s3 f2708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s3 f2709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s3 f2710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s3 f2711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s3 f2712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p1 f2713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2714j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2715k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f2716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2717m;

    public f1(TextView textView) {
        this.f2705a = textView;
        this.f2713i = new p1(textView);
    }

    public static s3 c(Context context, x xVar, int i4) {
        ColorStateList colorStateListI;
        synchronized (xVar) {
            colorStateListI = xVar.f2973a.i(context, i4);
        }
        if (colorStateListI == null) {
            return null;
        }
        s3 s3Var = new s3(0);
        s3Var.f2927b = true;
        s3Var.f2928c = colorStateListI;
        return s3Var;
    }

    public static void h(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i4 >= 30) {
            n0.b.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i4 >= 30) {
            n0.b.a(editorInfo, text);
            return;
        }
        int i5 = editorInfo.initialSelStart;
        int i6 = editorInfo.initialSelEnd;
        int i7 = i5 > i6 ? i6 : i5;
        if (i5 <= i6) {
            i5 = i6;
        }
        int length = text.length();
        if (i7 < 0 || i5 > length) {
            n0.c.a(editorInfo, null, 0, 0);
            return;
        }
        int i8 = editorInfo.inputType & 4095;
        if (i8 == 129 || i8 == 225 || i8 == 18) {
            n0.c.a(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            n0.c.a(editorInfo, text, i7, i5);
            return;
        }
        int i9 = i5 - i7;
        int i10 = i9 > 1024 ? 0 : i9;
        int i11 = 2048 - i10;
        int iMin = Math.min(text.length() - i5, i11 - Math.min(i7, (int) (((double) i11) * 0.8d)));
        int iMin2 = Math.min(i7, i11 - iMin);
        int i12 = i7 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i12))) {
            i12++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i5 + iMin) - 1))) {
            iMin--;
        }
        int i13 = iMin2 + i10;
        n0.c.a(editorInfo, i10 != i9 ? TextUtils.concat(text.subSequence(i12, i12 + iMin2), text.subSequence(i5, iMin + i5)) : text.subSequence(i12, i13 + iMin + i12), iMin2, i13);
    }

    public final void a(Drawable drawable, s3 s3Var) {
        if (drawable == null || s3Var == null) {
            return;
        }
        x.e(drawable, s3Var, this.f2705a.getDrawableState());
    }

    public final void b() {
        s3 s3Var = this.f2706b;
        TextView textView = this.f2705a;
        if (s3Var != null || this.f2707c != null || this.f2708d != null || this.f2709e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f2706b);
            a(compoundDrawables[1], this.f2707c);
            a(compoundDrawables[2], this.f2708d);
            a(compoundDrawables[3], this.f2709e);
        }
        if (this.f2710f == null && this.f2711g == null) {
            return;
        }
        Drawable[] drawableArrA = a1.a(textView);
        a(drawableArrA[0], this.f2710f);
        a(drawableArrA[2], this.f2711g);
    }

    public final ColorStateList d() {
        s3 s3Var = this.f2712h;
        if (s3Var != null) {
            return (ColorStateList) s3Var.f2928c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        s3 s3Var = this.f2712h;
        if (s3Var != null) {
            return (PorterDuff.Mode) s3Var.f2929d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(AttributeSet attributeSet, int i4) {
        boolean zI;
        boolean z3;
        String strS;
        String strS2;
        int i5;
        int resourceId;
        TextView textView = this.f2705a;
        Context context = textView.getContext();
        x xVarA = x.a();
        int[] iArr = e.a.f1329h;
        f.c cVarW = f.c.w(context, attributeSet, iArr, i4);
        k0.w0.k(textView, textView.getContext(), iArr, attributeSet, (TypedArray) cVarW.f1371c, i4);
        int iR = cVarW.r(0, -1);
        if (cVarW.u(3)) {
            this.f2706b = c(context, xVarA, cVarW.r(3, 0));
        }
        if (cVarW.u(1)) {
            this.f2707c = c(context, xVarA, cVarW.r(1, 0));
        }
        if (cVarW.u(4)) {
            this.f2708d = c(context, xVarA, cVarW.r(4, 0));
        }
        if (cVarW.u(2)) {
            this.f2709e = c(context, xVarA, cVarW.r(2, 0));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (cVarW.u(5)) {
            this.f2710f = c(context, xVarA, cVarW.r(5, 0));
        }
        if (cVarW.u(6)) {
            this.f2711g = c(context, xVarA, cVarW.r(6, 0));
        }
        cVarW.x();
        boolean z4 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = e.a.f1344w;
        if (iR != -1) {
            f.c cVar = new f.c(context, context.obtainStyledAttributes(iR, iArr2));
            if (z4 || !cVar.u(14)) {
                zI = false;
                z3 = false;
            } else {
                zI = cVar.i(14, false);
                z3 = true;
            }
            n(context, cVar);
            strS = cVar.u(15) ? cVar.s(15) : null;
            strS2 = (i6 < 26 || !cVar.u(13)) ? null : cVar.s(13);
            cVar.x();
        } else {
            zI = false;
            z3 = false;
            strS = null;
            strS2 = null;
        }
        f.c cVar2 = new f.c(context, context.obtainStyledAttributes(attributeSet, iArr2, i4, 0));
        if (!z4 && cVar2.u(14)) {
            zI = cVar2.i(14, false);
            z3 = true;
        }
        if (cVar2.u(15)) {
            strS = cVar2.s(15);
        }
        String str = strS;
        if (i6 >= 26 && cVar2.u(13)) {
            strS2 = cVar2.s(13);
        }
        String str2 = strS2;
        if (i6 >= 28 && cVar2.u(0) && cVar2.l(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, cVar2);
        cVar2.x();
        if (!z4 && z3) {
            textView.setAllCaps(zI);
        }
        Typeface typeface = this.f2716l;
        if (typeface != null) {
            if (this.f2715k == -1) {
                textView.setTypeface(typeface, this.f2714j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            d1.d(textView, str2);
        }
        if (str != null) {
            if (i6 >= 24) {
                c1.b(textView, c1.a(str));
            } else {
                a1.c(textView, b1.a(str.split(",")[0]));
            }
        }
        int[] iArr3 = e.a.f1330i;
        p1 p1Var = this.f2713i;
        Context context2 = p1Var.f2870j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i4, 0);
        TextView textView2 = p1Var.f2869i;
        k0.w0.k(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i4);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            p1Var.f2861a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i7 = 0; i7 < length; i7++) {
                    iArr4[i7] = typedArrayObtainTypedArray.getDimensionPixelSize(i7, -1);
                }
                p1Var.f2866f = p1.b(iArr4);
                p1Var.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!p1Var.j()) {
            p1Var.f2861a = 0;
        } else if (p1Var.f2861a == 1) {
            if (!p1Var.f2867g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i5 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i5 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i5, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                p1Var.k(dimension2, dimension3, dimension);
            }
            p1Var.h();
        }
        if (i4.f2767b && p1Var.f2861a != 0) {
            int[] iArr5 = p1Var.f2866f;
            if (iArr5.length > 0) {
                if (d1.a(textView) != -1.0f) {
                    d1.b(textView, Math.round(p1Var.f2864d), Math.round(p1Var.f2865e), Math.round(p1Var.f2863c), 0);
                } else {
                    d1.c(textView, iArr5, 0);
                }
            }
        }
        f.c cVar3 = new f.c(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int iR2 = cVar3.r(8, -1);
        Drawable drawableB = iR2 != -1 ? xVarA.b(context, iR2) : null;
        int iR3 = cVar3.r(13, -1);
        Drawable drawableB2 = iR3 != -1 ? xVarA.b(context, iR3) : null;
        int iR4 = cVar3.r(9, -1);
        Drawable drawableB3 = iR4 != -1 ? xVarA.b(context, iR4) : null;
        int iR5 = cVar3.r(6, -1);
        Drawable drawableB4 = iR5 != -1 ? xVarA.b(context, iR5) : null;
        int iR6 = cVar3.r(10, -1);
        Drawable drawableB5 = iR6 != -1 ? xVarA.b(context, iR6) : null;
        int iR7 = cVar3.r(7, -1);
        Drawable drawableB6 = iR7 != -1 ? xVarA.b(context, iR7) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] drawableArrA = a1.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA[3];
            }
            a1.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] drawableArrA2 = a1.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA2[3];
                }
                a1.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (cVar3.u(11)) {
            ColorStateList colorStateListJ = cVar3.j(11);
            if (Build.VERSION.SDK_INT >= 24) {
                o0.q.f(textView, colorStateListJ);
            } else if (textView instanceof o0.w) {
                ((o0.w) textView).setSupportCompoundDrawablesTintList(colorStateListJ);
            }
        }
        if (cVar3.u(12)) {
            PorterDuff.Mode modeB = u1.b(cVar3.p(12, -1), null);
            if (Build.VERSION.SDK_INT >= 24) {
                o0.q.g(textView, modeB);
            } else if (textView instanceof o0.w) {
                ((o0.w) textView).setSupportCompoundDrawablesTintMode(modeB);
            }
        }
        int iL = cVar3.l(15, -1);
        int iL2 = cVar3.l(18, -1);
        int iL3 = cVar3.l(19, -1);
        cVar3.x();
        if (iL != -1) {
            g2.j.F0(textView, iL);
        }
        if (iL2 != -1) {
            g2.j.G0(textView, iL2);
        }
        if (iL3 != -1) {
            d3.g.b(iL3);
            int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (iL3 != fontMetricsInt) {
                textView.setLineSpacing(iL3 - fontMetricsInt, 1.0f);
            }
        }
    }

    public final void g(Context context, int i4) {
        String strS;
        f.c cVar = new f.c(context, context.obtainStyledAttributes(i4, e.a.f1344w));
        boolean zU = cVar.u(14);
        TextView textView = this.f2705a;
        if (zU) {
            textView.setAllCaps(cVar.i(14, false));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (cVar.u(0) && cVar.l(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, cVar);
        if (i5 >= 26 && cVar.u(13) && (strS = cVar.s(13)) != null) {
            d1.d(textView, strS);
        }
        cVar.x();
        Typeface typeface = this.f2716l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f2714j);
        }
    }

    public final void i(int i4, int i5, int i6, int i7) {
        p1 p1Var = this.f2713i;
        if (p1Var.j()) {
            DisplayMetrics displayMetrics = p1Var.f2870j.getResources().getDisplayMetrics();
            p1Var.k(TypedValue.applyDimension(i7, i4, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (p1Var.h()) {
                p1Var.a();
            }
        }
    }

    public final void j(int[] iArr, int i4) {
        p1 p1Var = this.f2713i;
        if (p1Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i4 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = p1Var.f2870j.getResources().getDisplayMetrics();
                    for (int i5 = 0; i5 < length; i5++) {
                        iArrCopyOf[i5] = Math.round(TypedValue.applyDimension(i4, iArr[i5], displayMetrics));
                    }
                }
                p1Var.f2866f = p1.b(iArrCopyOf);
                if (!p1Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                p1Var.f2867g = false;
            }
            if (p1Var.h()) {
                p1Var.a();
            }
        }
    }

    public final void k(int i4) {
        p1 p1Var = this.f2713i;
        if (p1Var.j()) {
            if (i4 == 0) {
                p1Var.f2861a = 0;
                p1Var.f2864d = -1.0f;
                p1Var.f2865e = -1.0f;
                p1Var.f2863c = -1.0f;
                p1Var.f2866f = new int[0];
                p1Var.f2862b = false;
                return;
            }
            if (i4 != 1) {
                throw new IllegalArgumentException(androidx.lifecycle.x.f("Unknown auto-size text type: ", i4));
            }
            DisplayMetrics displayMetrics = p1Var.f2870j.getResources().getDisplayMetrics();
            p1Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (p1Var.h()) {
                p1Var.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f2712h == null) {
            this.f2712h = new s3(0);
        }
        s3 s3Var = this.f2712h;
        s3Var.f2928c = colorStateList;
        s3Var.f2927b = colorStateList != null;
        this.f2706b = s3Var;
        this.f2707c = s3Var;
        this.f2708d = s3Var;
        this.f2709e = s3Var;
        this.f2710f = s3Var;
        this.f2711g = s3Var;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f2712h == null) {
            this.f2712h = new s3(0);
        }
        s3 s3Var = this.f2712h;
        s3Var.f2929d = mode;
        s3Var.f2926a = mode != null;
        this.f2706b = s3Var;
        this.f2707c = s3Var;
        this.f2708d = s3Var;
        this.f2709e = s3Var;
        this.f2710f = s3Var;
        this.f2711g = s3Var;
    }

    public final void n(Context context, f.c cVar) {
        String strS;
        this.f2714j = cVar.p(2, this.f2714j);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int iP = cVar.p(11, -1);
            this.f2715k = iP;
            if (iP != -1) {
                this.f2714j &= 2;
            }
        }
        if (!cVar.u(10) && !cVar.u(12)) {
            if (cVar.u(1)) {
                this.f2717m = false;
                int iP2 = cVar.p(1, 1);
                if (iP2 == 1) {
                    this.f2716l = Typeface.SANS_SERIF;
                    return;
                } else if (iP2 == 2) {
                    this.f2716l = Typeface.SERIF;
                    return;
                } else {
                    if (iP2 != 3) {
                        return;
                    }
                    this.f2716l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f2716l = null;
        int i5 = cVar.u(12) ? 12 : 10;
        int i6 = this.f2715k;
        int i7 = this.f2714j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceO = cVar.o(i5, this.f2714j, new y0(this, i6, i7, new WeakReference(this.f2705a)));
                if (typefaceO != null) {
                    if (i4 < 28 || this.f2715k == -1) {
                        this.f2716l = typefaceO;
                    } else {
                        this.f2716l = e1.a(Typeface.create(typefaceO, 0), this.f2715k, (this.f2714j & 2) != 0);
                    }
                }
                this.f2717m = this.f2716l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2716l != null || (strS = cVar.s(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2715k == -1) {
            this.f2716l = Typeface.create(strS, this.f2714j);
        } else {
            this.f2716l = e1.a(Typeface.create(strS, 0), this.f2715k, (this.f2714j & 2) != 0);
        }
    }
}
