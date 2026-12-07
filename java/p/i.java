package p;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3995c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j.d f3998f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3997e = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3996d = -1;

    public i(j.d dVar) {
        this.f3998f = dVar;
        this.f3995c = dVar.f() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f3997e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f3996d;
        j.d dVar = this.f3998f;
        Object objD = dVar.d(i4, 0);
        if (key != objD && (key == null || !key.equals(objD))) {
            return false;
        }
        Object value = entry.getValue();
        Object objD2 = dVar.d(this.f3996d, 1);
        return value == objD2 || (value != null && value.equals(objD2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f3997e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f3998f.d(this.f3996d, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f3997e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f3998f.d(this.f3996d, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3996d < this.f3995c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f3997e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f3996d;
        j.d dVar = this.f3998f;
        Object objD = dVar.d(i4, 0);
        Object objD2 = dVar.d(this.f3996d, 1);
        return (objD == null ? 0 : objD.hashCode()) ^ (objD2 != null ? objD2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f3996d++;
        this.f3997e = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3997e) {
            throw new IllegalStateException();
        }
        this.f3998f.j(this.f3996d);
        this.f3996d--;
        this.f3995c--;
        this.f3997e = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f3997e) {
            return this.f3998f.k(this.f3996d, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
