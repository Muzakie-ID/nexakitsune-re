package i3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f2301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f2302d;

    public i(c cVar) {
        this.f2302d = cVar;
        this.f2301c = ((d) cVar.f2295c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2301c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f2302d.f2294b.c(this.f2301c.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
