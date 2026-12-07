package t2;

import java.util.AbstractList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends AbstractList implements List {
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        g gVar = (g) this;
        int i5 = gVar.f4567e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
        }
        if (i4 == e2.a.A(gVar)) {
            if (gVar.isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            int iE = gVar.e(e2.a.A(gVar) + gVar.f4565c);
            Object[] objArr = gVar.f4566d;
            Object obj = objArr[iE];
            objArr[iE] = null;
            gVar.f4567e--;
            return obj;
        }
        if (i4 == 0) {
            return gVar.f();
        }
        int iE2 = gVar.e(gVar.f4565c + i4);
        Object[] objArr2 = gVar.f4566d;
        Object obj2 = objArr2[iE2];
        if (i4 < (gVar.f4567e >> 1)) {
            int i6 = gVar.f4565c;
            if (iE2 >= i6) {
                b3.k.v0(objArr2, objArr2, i6 + 1, i6, iE2);
            } else {
                b3.k.v0(objArr2, objArr2, 1, 0, iE2);
                Object[] objArr3 = gVar.f4566d;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i7 = gVar.f4565c;
                b3.k.v0(objArr3, objArr3, i7 + 1, i7, objArr3.length - 1);
            }
            Object[] objArr4 = gVar.f4566d;
            int i8 = gVar.f4565c;
            objArr4[i8] = null;
            gVar.f4565c = gVar.d(i8);
        } else {
            int iE3 = gVar.e(e2.a.A(gVar) + gVar.f4565c);
            if (iE2 <= iE3) {
                Object[] objArr5 = gVar.f4566d;
                b3.k.v0(objArr5, objArr5, iE2, iE2 + 1, iE3 + 1);
            } else {
                Object[] objArr6 = gVar.f4566d;
                b3.k.v0(objArr6, objArr6, iE2, iE2 + 1, objArr6.length);
                Object[] objArr7 = gVar.f4566d;
                objArr7[objArr7.length - 1] = objArr7[0];
                b3.k.v0(objArr7, objArr7, 0, 1, iE3 + 1);
            }
            gVar.f4566d[iE3] = null;
        }
        gVar.f4567e--;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((g) this).f4567e;
    }
}
