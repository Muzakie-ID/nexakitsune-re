package g3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2137f;

    public b(int i4, int i5, int i6) {
        this.f2134c = i6;
        this.f2135d = i5;
        boolean z3 = true;
        if (i6 <= 0 ? i4 < i5 : i4 > i5) {
            z3 = false;
        }
        this.f2136e = z3;
        this.f2137f = z3 ? i4 : i5;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(b());
    }

    public final int b() {
        int i4 = this.f2137f;
        if (i4 != this.f2135d) {
            this.f2137f = this.f2134c + i4;
        } else {
            if (!this.f2136e) {
                throw new NoSuchElementException();
            }
            this.f2136e = false;
        }
        return i4;
    }

    public final void c() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2136e;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        c();
        throw null;
    }
}
