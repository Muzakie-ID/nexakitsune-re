package t2;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import k0.d1;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d1 implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f4558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i4) {
        super(1, dVar);
        this.f4558f = dVar;
        int iA = dVar.a();
        if (i4 >= 0 && i4 <= iA) {
            this.f3044d = i4;
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + iA);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3044d > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3044d;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3044d - 1;
        this.f3044d = i4;
        return this.f4558f.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3044d - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
