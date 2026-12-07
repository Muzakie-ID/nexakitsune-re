package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements l0.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2667a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2669c;

    public d0(ImageView imageView) {
        this.f2668b = imageView;
    }

    public final void a() {
        s3 s3Var;
        ImageView imageView = (ImageView) this.f2668b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            u1.a(drawable);
        }
        if (drawable == null || (s3Var = (s3) this.f2669c) == null) {
            return;
        }
        x.e(drawable, s3Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i4) {
        int iR;
        View view = this.f2668b;
        ImageView imageView = (ImageView) view;
        Context context = imageView.getContext();
        int[] iArr = e.a.f1327f;
        f.c cVarW = f.c.w(context, attributeSet, iArr, i4);
        k0.w0.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) cVarW.f1371c, i4);
        try {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null && (iR = cVarW.r(1, -1)) != -1 && (drawable = d3.g.j(((ImageView) view).getContext(), iR)) != null) {
                ((ImageView) view).setImageDrawable(drawable);
            }
            if (drawable != null) {
                u1.a(drawable);
            }
            if (cVarW.u(2)) {
                o0.f.c((ImageView) view, cVarW.j(2));
            }
            if (cVarW.u(3)) {
                o0.f.d((ImageView) view, u1.b(cVarW.p(3, -1), null));
            }
        } finally {
            cVarW.x();
        }
    }

    @Override // l0.d0
    public final boolean c(View view) {
        throw null;
    }

    public final void d(int i4) {
        View view = this.f2668b;
        if (i4 != 0) {
            ImageView imageView = (ImageView) view;
            Drawable drawableJ = d3.g.j(imageView.getContext(), i4);
            if (drawableJ != null) {
                u1.a(drawableJ);
            }
            imageView.setImageDrawable(drawableJ);
        } else {
            ((ImageView) view).setImageDrawable(null);
        }
        a();
    }

    public final void e(ColorStateList colorStateList) {
        if (((s3) this.f2669c) == null) {
            this.f2669c = new s3(0);
        }
        s3 s3Var = (s3) this.f2669c;
        s3Var.f2928c = colorStateList;
        s3Var.f2927b = true;
        a();
    }

    public final void f(PorterDuff.Mode mode) {
        if (((s3) this.f2669c) == null) {
            this.f2669c = new s3(0);
        }
        s3 s3Var = (s3) this.f2669c;
        s3Var.f2929d = mode;
        s3Var.f2926a = true;
        a();
    }
}
