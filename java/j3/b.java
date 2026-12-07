package j3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2592c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g3.c f2595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f2597h;

    public b(c cVar) {
        this.f2597h = cVar;
        int iM = e2.a.m(cVar.f2599b, 0, cVar.f2598a.length());
        this.f2593d = iM;
        this.f2594e = iM;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void a() {
        s2.a aVar;
        int i4 = this.f2594e;
        if (i4 < 0) {
            this.f2592c = 0;
            this.f2595f = null;
            return;
        }
        c cVar = this.f2597h;
        int i5 = cVar.f2600c;
        if (i5 > 0) {
            int i6 = this.f2596g + 1;
            this.f2596g = i6;
            if (i6 >= i5) {
                this.f2595f = new g3.c(this.f2593d, m.G0(cVar.f2598a), 1);
                this.f2594e = -1;
            } else if (i4 > cVar.f2598a.length() && (aVar = (s2.a) cVar.f2601d.e(cVar.f2598a, Integer.valueOf(this.f2594e))) != null) {
                int iIntValue = ((Number) aVar.f4404c).intValue();
                int iIntValue2 = ((Number) aVar.f4405d).intValue();
                this.f2595f = e2.a.n0(this.f2593d, iIntValue);
                int i7 = iIntValue + iIntValue2;
                this.f2593d = i7;
                this.f2594e = i7 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f2595f = new g3.c(this.f2593d, m.G0(cVar.f2598a), 1);
                this.f2594e = -1;
            }
        } else if (i4 > cVar.f2598a.length()) {
            this.f2595f = new g3.c(this.f2593d, m.G0(cVar.f2598a), 1);
            this.f2594e = -1;
        } else {
            int iIntValue3 = ((Number) aVar.f4404c).intValue();
            int iIntValue4 = ((Number) aVar.f4405d).intValue();
            this.f2595f = e2.a.n0(this.f2593d, iIntValue3);
            int i8 = iIntValue3 + iIntValue4;
            this.f2593d = i8;
            this.f2594e = i8 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f2592c = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2592c == -1) {
            a();
        }
        return this.f2592c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2592c == -1) {
            a();
        }
        if (this.f2592c == 0) {
            throw new NoSuchElementException();
        }
        g3.c cVar = this.f2595f;
        g2.j.o(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f2595f = null;
        this.f2592c = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
