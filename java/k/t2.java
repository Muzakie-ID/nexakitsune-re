package k;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends n2 implements o2 {
    public static final Method E;
    public o2 D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                E = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // k.o2
    public final void d(j.o oVar, MenuItem menuItem) {
        o2 o2Var = this.D;
        if (o2Var != null) {
            o2Var.d(oVar, menuItem);
        }
    }

    @Override // k.o2
    public final void k(j.o oVar, j.q qVar) {
        o2 o2Var = this.D;
        if (o2Var != null) {
            o2Var.k(oVar, qVar);
        }
    }

    @Override // k.n2
    public final a2 q(Context context, boolean z3) {
        s2 s2Var = new s2(context, z3);
        s2Var.setHoverListener(this);
        return s2Var;
    }
}
