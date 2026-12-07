package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f2971b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static x f2972c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x2 f2973a;

    public static synchronized x a() {
        try {
            if (f2972c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2972c;
    }

    public static synchronized PorterDuffColorFilter c(int i4, PorterDuff.Mode mode) {
        return x2.h(i4, mode);
    }

    public static synchronized void d() {
        if (f2972c == null) {
            x xVar = new x();
            f2972c = xVar;
            xVar.f2973a = x2.d();
            f2972c.f2973a.l(new w());
        }
    }

    public static void e(Drawable drawable, s3 s3Var, int[] iArr) {
        PorterDuff.Mode mode = x2.f2974h;
        int[] state = drawable.getState();
        int[] iArr2 = u1.f2939a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z3 = s3Var.f2927b;
        if (z3 || s3Var.f2926a) {
            PorterDuffColorFilter porterDuffColorFilterH = null;
            ColorStateList colorStateList = z3 ? (ColorStateList) s3Var.f2928c : null;
            PorterDuff.Mode mode2 = s3Var.f2926a ? (PorterDuff.Mode) s3Var.f2929d : x2.f2974h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterH = x2.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterH);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public final synchronized Drawable b(Context context, int i4) {
        return this.f2973a.f(context, i4);
    }
}
