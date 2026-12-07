package s2;

import g2.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f4406c;

    public b(Throwable th) {
        j.q(th, "exception");
        this.f4406c = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (j.d(this.f4406c, ((b) obj).f4406c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4406c.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f4406c + ')';
    }
}
