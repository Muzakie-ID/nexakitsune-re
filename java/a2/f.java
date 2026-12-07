package a2;

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.cardview.widget.CardView;
import java.lang.reflect.Field;
import k.a0;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f158b;

    public f(int[] iArr, ValueAnimator valueAnimator) {
    }

    public static Path a(float f4, float f5, float f6, float f7) {
        Path path = new Path();
        path.moveTo(f4, f5);
        path.lineTo(f6, f7);
        return path;
    }

    public void b(float f4, a0 a0Var) {
        o.a aVar = (o.a) ((Drawable) a0Var.f2619b);
        boolean useCompatPadding = ((CardView) a0Var.f2620c).getUseCompatPadding();
        boolean preventCornerOverlap = ((CardView) a0Var.f2620c).getPreventCornerOverlap();
        if (f4 != aVar.f3566e || aVar.f3567f != useCompatPadding || aVar.f3568g != preventCornerOverlap) {
            aVar.f3566e = f4;
            aVar.f3567f = useCompatPadding;
            aVar.f3568g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!((CardView) a0Var.f2620c).getUseCompatPadding()) {
            a0Var.v(0, 0, 0, 0);
            return;
        }
        o.a aVar2 = (o.a) ((Drawable) a0Var.f2619b);
        float f5 = aVar2.f3566e;
        float f6 = aVar2.f3562a;
        int iCeil = (int) Math.ceil(o.b.a(f5, f6, ((CardView) a0Var.f2620c).getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(o.b.b(f5, f6, ((CardView) a0Var.f2620c).getPreventCornerOverlap()));
        a0Var.v(iCeil, iCeil2, iCeil, iCeil2);
    }

    public void c(View view, int i4) {
        if (!f158b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f157a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f158b = true;
        }
        Field field = f157a;
        if (field != null) {
            try {
                f157a.setInt(view, i4 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
