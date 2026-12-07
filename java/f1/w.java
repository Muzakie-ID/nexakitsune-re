package f1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1870a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f1871b;

    public w(y yVar) {
        this.f1871b = yVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        y yVar;
        View viewK;
        l1 l1VarL;
        if (!this.f1870a || (viewK = (yVar = this.f1871b).k(motionEvent)) == null || (l1VarL = yVar.f1901r.L(viewK)) == null) {
            return;
        }
        x xVar = yVar.f1896m;
        RecyclerView recyclerView = yVar.f1901r;
        int i4 = xVar.f1879b;
        int i5 = xVar.f1880c;
        int i6 = (i5 << 16) | (i4 << 8) | i4 | i5;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        if ((x.b(i6, k0.g0.d(recyclerView)) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i7 = yVar.f1895l;
            if (pointerId == i7) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i7);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float y3 = motionEvent.getY(iFindPointerIndex);
                yVar.f1887d = x3;
                yVar.f1888e = y3;
                yVar.f1892i = 0.0f;
                yVar.f1891h = 0.0f;
                if (((o2.y0) yVar.f1896m).f3909f.f1136w) {
                    yVar.p(l1VarL, 2);
                }
            }
        }
    }
}
