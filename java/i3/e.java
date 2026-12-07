package i3;

import g2.j;
import java.util.Iterator;
import java.util.NoSuchElementException;
import k0.b1;
import v2.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, v2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f2298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v2.e f2299f;

    public final RuntimeException a() {
        int i4 = this.f2296c;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f2296c);
    }

    public final Object b(b1 b1Var, v2.e eVar) {
        Object obj;
        Iterator it = b1Var.iterator();
        boolean zHasNext = it.hasNext();
        s2.g gVar = s2.g.f4412a;
        w2.a aVar = w2.a.f4952c;
        if (zHasNext) {
            this.f2298e = it;
            this.f2296c = 2;
            this.f2299f = eVar;
            j.q(eVar, "frame");
            obj = aVar;
        } else {
            obj = gVar;
        }
        return obj == aVar ? obj : gVar;
    }

    @Override // v2.e
    public final v2.j d() {
        return k.f4773c;
    }

    @Override // v2.e
    public final void f(Object obj) {
        e2.a.m0(obj);
        this.f2296c = 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i4 = this.f2296c;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2 || i4 == 3) {
                        return true;
                    }
                    if (i4 == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.f2298e;
                j.n(it);
                if (it.hasNext()) {
                    this.f2296c = 2;
                    return true;
                }
                this.f2298e = null;
            }
            this.f2296c = 5;
            v2.e eVar = this.f2299f;
            j.n(eVar);
            this.f2299f = null;
            eVar.f(s2.g.f4412a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f2296c;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.f2296c = 1;
            Iterator it = this.f2298e;
            j.n(it);
            return it.next();
        }
        if (i4 != 3) {
            throw a();
        }
        this.f2296c = 0;
        Object obj = this.f2297d;
        this.f2297d = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
