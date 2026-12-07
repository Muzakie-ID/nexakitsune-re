package a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import k.a2;
import k0.f0;
import k0.w0;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32d;

    public /* synthetic */ k(int i4, Object obj) {
        this.f31c = i4;
        this.f32d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.m mVar;
        View viewD;
        int width;
        switch (this.f31c) {
            case 0:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e4) {
                    if (!TextUtils.equals(e4.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e4;
                    }
                    return;
                } catch (NullPointerException e5) {
                    if (!TextUtils.equals(e5.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e5;
                    }
                    return;
                }
            case 1:
                g.h hVar = (g.h) this.f32d;
                hVar.a(true);
                hVar.invalidateSelf();
                return;
            case 2:
                a2 a2Var = (a2) this.f32d;
                a2Var.f2632l = null;
                a2Var.drawableStateChanged();
                return;
            case 3:
                ActionMenuView actionMenuView = ((Toolbar) this.f32d).f319a;
                if (actionMenuView == null || (mVar = actionMenuView.f276t) == null) {
                    return;
                }
                mVar.l();
                return;
            case 4:
                o0.g gVar = (o0.g) this.f32d;
                if (gVar.f3598o) {
                    if (gVar.f3596m) {
                        gVar.f3596m = false;
                        o0.a aVar = gVar.f3584a;
                        aVar.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f3578e = jCurrentAnimationTimeMillis;
                        aVar.f3580g = -1L;
                        aVar.f3579f = jCurrentAnimationTimeMillis;
                        aVar.f3581h = 0.5f;
                    }
                    o0.a aVar2 = gVar.f3584a;
                    if ((aVar2.f3580g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar2.f3580g + ((long) aVar2.f3582i)) || !gVar.f()) {
                        gVar.f3598o = false;
                        return;
                    }
                    if (gVar.f3597n) {
                        gVar.f3597n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        gVar.f3586c.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar2.f3579f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar2.a(jCurrentAnimationTimeMillis2);
                    long j4 = jCurrentAnimationTimeMillis2 - aVar2.f3579f;
                    aVar2.f3579f = jCurrentAnimationTimeMillis2;
                    o0.h.b(gVar.f3600q, (int) (j4 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar2.f3577d));
                    View view = gVar.f3586c;
                    WeakHashMap weakHashMap = w0.f3122a;
                    f0.m(view, this);
                    return;
                }
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                ((s0.e) this.f32d).p(0);
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                u0.f fVar = (u0.f) this.f32d;
                int i4 = fVar.f4658g.f4388o;
                boolean z3 = fVar.f4657f == 3;
                DrawerLayout drawerLayout = fVar.f4660i;
                if (z3) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i4;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i4;
                }
                if (viewD != null) {
                    if (((!z3 || viewD.getLeft() >= width) && (z3 || viewD.getLeft() <= width)) || drawerLayout.g(viewD) != 0) {
                        return;
                    }
                    u0.d dVar = (u0.d) viewD.getLayoutParams();
                    fVar.f4658g.s(viewD, width, viewD.getTop());
                    dVar.f4650c = true;
                    drawerLayout.invalidate();
                    int i5 = fVar.f4657f == 3 ? 5 : 3;
                    DrawerLayout drawerLayout2 = fVar.f4660i;
                    View viewD2 = drawerLayout2.d(i5);
                    if (viewD2 != null) {
                        drawerLayout2.b(viewD2);
                    }
                    if (drawerLayout.f462r) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i6 = 0; i6 < childCount; i6++) {
                        drawerLayout.getChildAt(i6).dispatchTouchEvent(motionEventObtain2);
                    }
                    motionEventObtain2.recycle();
                    drawerLayout.f462r = true;
                    return;
                }
                return;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
            default:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f32d).f993c.f3277g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 8:
                q1.e eVar = (q1.e) this.f32d;
                eVar.f4233c = false;
                s0.e eVar2 = ((BottomSheetBehavior) eVar.f4235e).M;
                if (eVar2 != null && eVar2.g()) {
                    eVar.a(eVar.f4232b);
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) eVar.f4235e;
                if (bottomSheetBehavior.L == 2) {
                    bottomSheetBehavior.J(eVar.f4232b);
                    return;
                }
                return;
        }
    }
}
