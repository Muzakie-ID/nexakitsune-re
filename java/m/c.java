package m;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3496f;

    public c(Object obj, Object obj2) {
        this.f3493c = obj;
        this.f3494d = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f3493c.equals(cVar.f3493c) && this.f3494d.equals(cVar.f3494d);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3493c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f3494d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f3493c.hashCode() ^ this.f3494d.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f3493c + "=" + this.f3494d;
    }
}
