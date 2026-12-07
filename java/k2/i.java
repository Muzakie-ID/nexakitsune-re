package k2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.nexa_kitsune.TimeLineActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3252b;

    public /* synthetic */ i(int i4, Object obj) {
        this.f3251a = i4;
        this.f3252b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i4 = this.f3251a;
        Object obj = this.f3252b;
        switch (i4) {
            case 0:
                k kVar = (k) obj;
                kVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - kVar.f3264o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        kVar.f3262m = false;
                    }
                    kVar.u();
                    kVar.f3262m = true;
                    kVar.f3264o = System.currentTimeMillis();
                }
                return false;
            default:
                TimeLineActivity timeLineActivity = (TimeLineActivity) obj;
                int i5 = TimeLineActivity.L;
                g2.j.q(timeLineActivity, "this$0");
                ScaleGestureDetector scaleGestureDetector = timeLineActivity.E;
                if (scaleGestureDetector == null) {
                    g2.j.K0("scaleGestureDetector");
                    throw null;
                }
                scaleGestureDetector.onTouchEvent(motionEvent);
                GestureDetector gestureDetector = timeLineActivity.F;
                if (gestureDetector != null) {
                    gestureDetector.onTouchEvent(motionEvent);
                    return true;
                }
                g2.j.K0("gestureDetector");
                throw null;
        }
    }
}
