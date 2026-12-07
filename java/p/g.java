package p;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3991f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j.d f3992g;

    public g(j.d dVar, int i4) {
        this.f3992g = dVar;
        this.f3988c = i4;
        this.f3989d = dVar.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3990e < this.f3989d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objD = this.f3992g.d(this.f3990e, this.f3988c);
        this.f3990e++;
        this.f3991f = true;
        return objD;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3991f) {
            throw new IllegalStateException();
        }
        int i4 = this.f3990e - 1;
        this.f3990e = i4;
        this.f3989d--;
        this.f3991f = false;
        this.f3992g.j(i4);
    }
}
