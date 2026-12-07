package n1;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3550a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f3552c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3553d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3554e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3551b = 150;

    public d(long j4) {
        this.f3550a = j4;
    }

    public final void a(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.f3550a);
        objectAnimator.setDuration(this.f3551b);
        objectAnimator.setInterpolator(b());
        objectAnimator.setRepeatCount(this.f3553d);
        objectAnimator.setRepeatMode(this.f3554e);
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f3552c;
        return timeInterpolator != null ? timeInterpolator : a.f3544b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f3550a == dVar.f3550a && this.f3551b == dVar.f3551b && this.f3553d == dVar.f3553d && this.f3554e == dVar.f3554e) {
            return b().getClass().equals(dVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f3550a;
        long j5 = this.f3551b;
        return ((((b().getClass().hashCode() + (((((int) (j4 ^ (j4 >>> 32))) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31)) * 31) + this.f3553d) * 31) + this.f3554e;
    }

    public final String toString() {
        return ShellUtils.COMMAND_LINE_END + d.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f3550a + " duration: " + this.f3551b + " interpolator: " + b().getClass() + " repeatCount: " + this.f3553d + " repeatMode: " + this.f3554e + "}\n";
    }
}
