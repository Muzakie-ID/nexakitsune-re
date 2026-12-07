package s2;

import g2.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4405d;

    public a(Object obj, Object obj2) {
        this.f4404c = obj;
        this.f4405d = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.d(this.f4404c, aVar.f4404c) && j.d(this.f4405d, aVar.f4405d);
    }

    public final int hashCode() {
        Object obj = this.f4404c;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f4405d;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f4404c + ", " + this.f4405d + ')';
    }
}
