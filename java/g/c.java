package g;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObjectAnimator f1937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1938g;

    public c(AnimationDrawable animationDrawable, boolean z3, boolean z4) {
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        int i4 = z3 ? numberOfFrames - 1 : 0;
        int i5 = z3 ? 0 : numberOfFrames - 1;
        d dVar = new d();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        dVar.f1940b = numberOfFrames2;
        int[] iArr = dVar.f1939a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            dVar.f1939a = new int[numberOfFrames2];
        }
        int[] iArr2 = dVar.f1939a;
        int i6 = 0;
        for (int i7 = 0; i7 < numberOfFrames2; i7++) {
            int duration = animationDrawable.getDuration(z3 ? (numberOfFrames2 - i7) - 1 : i7);
            iArr2[i7] = duration;
            i6 += duration;
        }
        dVar.f1941c = i6;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i4, i5);
        h.a.a(objectAnimatorOfInt, true);
        objectAnimatorOfInt.setDuration(dVar.f1941c);
        objectAnimatorOfInt.setInterpolator(dVar);
        this.f1938g = z4;
        this.f1937f = objectAnimatorOfInt;
    }

    @Override // g2.j
    public final void C0() {
        this.f1937f.reverse();
    }

    @Override // g2.j
    public final void H0() {
        this.f1937f.start();
    }

    @Override // g2.j
    public final void I0() {
        this.f1937f.cancel();
    }

    @Override // g2.j
    public final boolean j() {
        return this.f1938g;
    }
}
