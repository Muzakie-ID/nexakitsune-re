package o2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.TimeLineActivity;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimeLineActivity f3773a;

    public m2(TimeLineActivity timeLineActivity) {
        this.f3773a = timeLineActivity;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        g2.j.q(motionEvent, "e");
        float x3 = motionEvent.getX();
        TimeLineActivity timeLineActivity = this.f3773a;
        float f4 = x3 + timeLineActivity.G;
        float y3 = motionEvent.getY() + timeLineActivity.H;
        p2 p2Var = timeLineActivity.A;
        if (p2Var == null) {
            g2.j.K0("timelineRenderer");
            throw null;
        }
        d1 d1VarA = p2Var.a(f4, y3);
        if (d1VarA == null || !d1VarA.f3674a) {
            return;
        }
        timeLineActivity.getClass();
        AlertDialog.Builder builder = new AlertDialog.Builder(timeLineActivity);
        StringBuilder sb = new StringBuilder("Preset Generator: ");
        String str = d1VarA.f3678e;
        sb.append(str);
        builder.setTitle(sb.toString()).setItems(new String[]{"Ekstrak Bundle Efek (Dari Wadah Ini)", "Generate Kloning (Waktu Mentah)", "Generate Kloning (Skala Durasi Wadah)", "Generate Kloning (Magnet Beat Wadah)"}, new x(timeLineActivity, d1VarA.f3679f, str, 1)).show();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f4, float f5) {
        g2.j.q(motionEvent2, "e2");
        TimeLineActivity timeLineActivity = this.f3773a;
        ScaleGestureDetector scaleGestureDetector = timeLineActivity.E;
        if (scaleGestureDetector == null) {
            g2.j.K0("scaleGestureDetector");
            throw null;
        }
        if (scaleGestureDetector.isInProgress()) {
            return false;
        }
        float f6 = timeLineActivity.G + f4;
        timeLineActivity.G = f6;
        float f7 = timeLineActivity.H + f5;
        timeLineActivity.H = f7;
        if (f6 < -20.0f) {
            timeLineActivity.G = -20.0f;
        }
        float f8 = timeLineActivity.G;
        float f9 = timeLineActivity.J;
        if (f8 > f9) {
            timeLineActivity.G = f9;
        }
        if (f7 < -20.0f) {
            timeLineActivity.H = -20.0f;
        }
        float f10 = timeLineActivity.H;
        float f11 = timeLineActivity.K;
        if (f10 > f11) {
            timeLineActivity.H = f11;
        }
        p2 p2Var = timeLineActivity.A;
        if (p2Var != null) {
            p2Var.scrollTo((int) timeLineActivity.G, (int) timeLineActivity.H);
            return true;
        }
        g2.j.K0("timelineRenderer");
        throw null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        g2.j.q(motionEvent, "e");
        float x3 = motionEvent.getX();
        TimeLineActivity timeLineActivity = this.f3773a;
        float f4 = x3 + timeLineActivity.G;
        float y3 = motionEvent.getY() + timeLineActivity.H;
        p2 p2Var = timeLineActivity.A;
        if (p2Var == null) {
            g2.j.K0("timelineRenderer");
            throw null;
        }
        d1 d1VarA = p2Var.a(f4, y3);
        if (d1VarA != null) {
            float f5 = timeLineActivity.G + (timeLineActivity.getResources().getDisplayMetrics().widthPixels / 2.0f);
            float f6 = d1VarA.f3675b;
            float f7 = timeLineActivity.C;
            long j4 = (long) ((f5 - f6) * f7);
            if (j4 < 0) {
                j4 = 0;
            }
            int i4 = EditorEfekPopup.P0;
            float[] fArr = timeLineActivity.I;
            String str = d1VarA.f3678e;
            g2.j.q(str, "nama");
            String str2 = d1VarA.f3679f;
            g2.j.q(str2, "idKlip");
            float[] fArr2 = d1VarA.f3680g;
            g2.j.q(fArr2, "keyframes");
            g2.j.q(fArr, "beats");
            EditorEfekPopup editorEfekPopup = new EditorEfekPopup();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_NAMA", str);
            bundle.putString("ARG_ID", str2);
            bundle.putFloat("ARG_POSX", f6);
            bundle.putFloat("ARG_LEBAR", d1VarA.f3676c);
            bundle.putFloatArray("ARG_KF", fArr2);
            bundle.putFloatArray("ARG_BEATS", fArr);
            bundle.putLong("ARG_PLAYHEAD", j4);
            bundle.putFloat("ARG_SKALA", f7);
            editorEfekPopup.I(bundle);
            z0.j0 j0Var = ((z0.u) timeLineActivity.f5269q.f1209a).f5265i;
            editorEfekPopup.f5164g0 = false;
            editorEfekPopup.f5165h0 = true;
            j0Var.getClass();
            z0.a aVar = new z0.a(j0Var);
            aVar.e(0, editorEfekPopup, "EditorEfek", 1);
            aVar.d(false);
        }
        return true;
    }
}
