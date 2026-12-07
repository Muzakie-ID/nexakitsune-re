package b3;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import t2.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f668f;

    public g(i iVar) {
        this.f668f = iVar;
        this.f665c = o.f4573d;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f667e = arrayDeque;
        if (iVar.f670a.isDirectory()) {
            arrayDeque.push(a(iVar.f670a));
        } else {
            if (!iVar.f670a.isFile()) {
                this.f665c = o.f4574e;
                return;
            }
            File file = iVar.f670a;
            g2.j.q(file, "rootFile");
            arrayDeque.push(new e(file));
        }
    }

    public final c a(File file) {
        int iOrdinal = this.f668f.f671b.ordinal();
        if (iOrdinal == 0) {
            return new f(this, file);
        }
        if (iOrdinal == 1) {
            return new d(this, file);
        }
        throw new s2.f();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final boolean hasNext() {
        File file;
        o oVar = this.f665c;
        o oVar2 = o.f4575f;
        if (oVar == oVar2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int iOrdinal = oVar.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.f665c = oVar2;
            while (true) {
                ArrayDeque arrayDeque = this.f667e;
                h hVar = (h) arrayDeque.peek();
                if (hVar == null) {
                    file = null;
                    break;
                }
                File fileA = hVar.a();
                if (fileA == null) {
                    arrayDeque.pop();
                } else {
                    if (g2.j.d(fileA, hVar.f669a) || !fileA.isDirectory() || arrayDeque.size() >= this.f668f.f672c) {
                        file = fileA;
                        break;
                    }
                    arrayDeque.push(a(fileA));
                }
            }
            if (file != null) {
                this.f666d = file;
                this.f665c = o.f4572c;
            } else {
                this.f665c = o.f4574e;
            }
            if (this.f665c == o.f4572c) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f665c = o.f4573d;
        return this.f666d;
    }

    public final void d() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        d();
        throw null;
    }
}
