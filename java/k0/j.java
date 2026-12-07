package k0;

import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f3071a;

    public j(DisplayCutout displayCutout) {
        this.f3071a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return j0.b.a(this.f3071a, ((j) obj).f3071a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f3071a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f3071a + "}";
    }
}
