package n1;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import p.k;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3548a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f3549b = new k();

    public static c a(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        if (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static c b(Context context, int i4) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i4);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return c(arrayList);
        } catch (Exception e4) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i4), e4);
            return null;
        }
    }

    public static c c(ArrayList arrayList) {
        c cVar = new c();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Animator animator = (Animator) arrayList.get(i4);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            cVar.f3549b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = a.f3544b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = a.f3545c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = a.f3546d;
            }
            d dVar = new d();
            dVar.f3553d = 0;
            dVar.f3554e = 1;
            dVar.f3550a = startDelay;
            dVar.f3551b = duration;
            dVar.f3552c = interpolator;
            dVar.f3553d = objectAnimator.getRepeatCount();
            dVar.f3554e = objectAnimator.getRepeatMode();
            cVar.f3548a.put(propertyName, dVar);
        }
        return cVar;
    }

    public final d d(String str) {
        k kVar = this.f3548a;
        if (kVar.getOrDefault(str, null) != null) {
            return (d) kVar.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f3548a.equals(((c) obj).f3548a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3548a.hashCode();
    }

    public final String toString() {
        return ShellUtils.COMMAND_LINE_END + c.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f3548a + "}\n";
    }
}
