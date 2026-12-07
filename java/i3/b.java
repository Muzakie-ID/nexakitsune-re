package i3;

import c3.l;
import g2.j;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2291d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f2292e;

    public b(c cVar) {
        this.f2292e = cVar;
    }

    public final void a() {
        Object objC;
        int i4 = this.f2291d;
        c cVar = this.f2292e;
        if (i4 == -2) {
            objC = ((c3.a) cVar.f2295c).a();
        } else {
            l lVar = cVar.f2294b;
            Object obj = this.f2290c;
            j.n(obj);
            objC = lVar.c(obj);
        }
        this.f2290c = objC;
        this.f2291d = objC == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2291d < 0) {
            a();
        }
        return this.f2291d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2291d < 0) {
            a();
        }
        if (this.f2291d == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f2290c;
        j.o(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f2291d = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
