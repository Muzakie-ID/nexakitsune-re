package o2;

import android.view.KeyEvent;
import android.view.ScaleGestureDetector;
import com.nexa_kitsune.MiniTimelineView;
import com.nexa_kitsune.TimeLineActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f3782b;

    public /* synthetic */ n1(KeyEvent.Callback callback, int i4) {
        this.f3781a = i4;
        this.f3782b = callback;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int i4 = this.f3781a;
        KeyEvent.Callback callback = this.f3782b;
        switch (i4) {
            case 0:
                g2.j.q(scaleGestureDetector, "detector");
                MiniTimelineView miniTimelineView = (MiniTimelineView) callback;
                miniTimelineView.f1159k = e2.a.l(scaleGestureDetector.getScaleFactor() * miniTimelineView.f1159k, 0.3f, 4.0f);
                miniTimelineView.invalidate();
                miniTimelineView.a();
                return true;
            default:
                g2.j.q(scaleGestureDetector, "detector");
                TimeLineActivity timeLineActivity = (TimeLineActivity) callback;
                float f4 = timeLineActivity.C;
                float fL = e2.a.l(f4 / scaleGestureDetector.getScaleFactor(), 500.0f, 30000.0f);
                timeLineActivity.C = fL;
                float f5 = (timeLineActivity.G * f4) / fL;
                timeLineActivity.G = f5;
                p2 p2Var = timeLineActivity.A;
                if (p2Var == null) {
                    g2.j.K0("timelineRenderer");
                    throw null;
                }
                p2Var.scrollTo((int) f5, (int) timeLineActivity.H);
                timeLineActivity.q();
                return true;
        }
    }
}
