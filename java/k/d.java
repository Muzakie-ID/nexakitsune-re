package k;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2666b;

    public /* synthetic */ d(int i4, Object obj) {
        this.f2665a = i4;
        this.f2666b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f2665a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2666b;
                actionBarOverlayLayout.f268w = null;
                actionBarOverlayLayout.f256k = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f2665a;
        Object obj = this.f2666b;
        switch (i4) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f268w = null;
                actionBarOverlayLayout.f256k = false;
                return;
            case 1:
                ((j1.r) obj).m();
                animator.removeListener(this);
                return;
            case 2:
                k1.e eVar = (k1.e) obj;
                ArrayList arrayList = new ArrayList(eVar.f3163e);
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ColorStateList colorStateList = ((t1.a) arrayList.get(i5)).f4534b.f4548o;
                    if (colorStateList != null) {
                        e0.b.h(eVar, colorStateList);
                    }
                }
                return;
            case 3:
                ((HideBottomViewOnScrollBehavior) obj).f768h = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.J(5);
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((View) bottomSheetBehavior.U.get()).requestLayout();
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                androidx.lifecycle.x.q(obj);
                throw null;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                i.h hVar = (i.h) obj;
                if (((ValueAnimator) hVar.f2200b) == animator) {
                    hVar.f2200b = null;
                    return;
                }
                return;
            case 8:
                b2.g gVar = (b2.g) obj;
                gVar.f636b.setTranslationY(0.0f);
                gVar.b(0.0f);
                return;
            case 9:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.f975p;
                if (weakReference2 == null || weakReference2.get() == null) {
                    return;
                }
                ((View) sideSheetBehavior.f975p.get()).requestLayout();
                return;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                k2.k kVar = (k2.k) obj;
                kVar.q();
                kVar.f3267r.start();
                return;
            case 11:
                ((ExpandableTransformationBehavior) obj).f1079b = null;
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i4 = this.f2665a;
        Object obj = this.f2666b;
        switch (i4) {
            case 2:
                k1.e eVar = (k1.e) obj;
                ArrayList arrayList = new ArrayList(eVar.f3163e);
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    t1.c cVar = ((t1.a) arrayList.get(i5)).f4534b;
                    ColorStateList colorStateList = cVar.f4548o;
                    if (colorStateList != null) {
                        e0.b.g(eVar, colorStateList.getColorForState(cVar.f4552s, colorStateList.getDefaultColor()));
                    }
                }
                return;
            case 3:
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
            default:
                super.onAnimationStart(animator);
                return;
            case 4:
                androidx.lifecycle.x.q(obj);
                throw null;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                androidx.lifecycle.x.q(obj);
                throw null;
        }
    }
}
