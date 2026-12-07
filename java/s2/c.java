package s2;

import g2.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4407c;

    public static final Throwable a(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f4406c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return j.d(this.f4407c, ((c) obj).f4407c);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f4407c;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f4407c;
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
