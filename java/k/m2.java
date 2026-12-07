package k;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class m2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2814b;

    public /* synthetic */ m2(int i4, Object obj) {
        this.f2813a = i4;
        this.f2814b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        n2 n2Var;
        g0 g0Var;
        switch (this.f2813a) {
            case 0:
                int action = motionEvent.getAction();
                int x3 = (int) motionEvent.getX();
                int y3 = (int) motionEvent.getY();
                Object obj = this.f2814b;
                if (action == 0 && (g0Var = (n2Var = (n2) obj).f2841z) != null && g0Var.isShowing() && x3 >= 0 && x3 < n2Var.f2841z.getWidth() && y3 >= 0 && y3 < n2Var.f2841z.getHeight()) {
                    n2Var.f2837v.postDelayed(n2Var.f2833r, 250L);
                    return false;
                }
                if (action != 1) {
                    return false;
                }
                n2 n2Var2 = (n2) obj;
                n2Var2.f2837v.removeCallbacks(n2Var2.f2833r);
                return false;
            default:
                return true;
        }
    }
}
