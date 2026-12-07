package p;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Collection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.d f3999c;

    public j(j.d dVar) {
        this.f3999c = dVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f3999c.c();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3999c.h(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f3999c.f() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.f3999c, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        j.d dVar = this.f3999c;
        int iH = dVar.h(obj);
        if (iH < 0) {
            return false;
        }
        dVar.j(iH);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        j.d dVar = this.f3999c;
        int iF = dVar.f();
        int i4 = 0;
        boolean z3 = false;
        while (i4 < iF) {
            if (collection.contains(dVar.d(i4, 1))) {
                dVar.j(i4);
                i4--;
                iF--;
                z3 = true;
            }
            i4++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        j.d dVar = this.f3999c;
        int iF = dVar.f();
        int i4 = 0;
        boolean z3 = false;
        while (i4 < iF) {
            if (!collection.contains(dVar.d(i4, 1))) {
                dVar.j(i4);
                i4--;
                iF--;
                z3 = true;
            }
            i4++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f3999c.f();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f3999c.o(1, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        j.d dVar = this.f3999c;
        int iF = dVar.f();
        Object[] objArr = new Object[iF];
        for (int i4 = 0; i4 < iF; i4++) {
            objArr[i4] = dVar.d(i4, 1);
        }
        return objArr;
    }
}
