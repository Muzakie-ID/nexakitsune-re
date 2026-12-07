package t2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f4564f = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f4566d = f4564f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4567e;

    public final void a(Object obj) {
        c(this.f4567e + 1);
        this.f4566d[e(this.f4565c + this.f4567e)] = obj;
        this.f4567e++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g2.j.q(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        c(collection.size() + this.f4567e);
        b(e(this.f4565c + this.f4567e), collection);
        return true;
    }

    public final void b(int i4, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f4566d.length;
        while (i4 < length && it.hasNext()) {
            this.f4566d[i4] = it.next();
            i4++;
        }
        int i5 = this.f4565c;
        for (int i6 = 0; i6 < i5 && it.hasNext(); i6++) {
            this.f4566d[i6] = it.next();
        }
        this.f4567e = collection.size() + this.f4567e;
    }

    public final void c(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f4566d;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == f4564f) {
            if (i4 < 10) {
                i4 = 10;
            }
            this.f4566d = new Object[i4];
            return;
        }
        int length = objArr.length;
        int i5 = length + (length >> 1);
        if (i5 - i4 < 0) {
            i5 = i4;
        }
        if (i5 - 2147483639 > 0) {
            i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i5];
        b3.k.v0(objArr, objArr2, 0, this.f4565c, objArr.length);
        Object[] objArr3 = this.f4566d;
        int length2 = objArr3.length;
        int i6 = this.f4565c;
        b3.k.v0(objArr3, objArr2, length2 - i6, 0, i6);
        this.f4565c = 0;
        this.f4566d = objArr2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iE = e(this.f4565c + this.f4567e);
        int i4 = this.f4565c;
        if (i4 < iE) {
            Object[] objArr = this.f4566d;
            g2.j.q(objArr, "<this>");
            Arrays.fill(objArr, i4, iE, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f4566d;
            Arrays.fill(objArr2, this.f4565c, objArr2.length, (Object) null);
            Object[] objArr3 = this.f4566d;
            g2.j.q(objArr3, "<this>");
            Arrays.fill(objArr3, 0, iE, (Object) null);
        }
        this.f4565c = 0;
        this.f4567e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i4) {
        Object[] objArr = this.f4566d;
        g2.j.q(objArr, "<this>");
        if (i4 == objArr.length - 1) {
            return 0;
        }
        return i4 + 1;
    }

    public final int e(int i4) {
        Object[] objArr = this.f4566d;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    public final Object f() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f4566d;
        int i4 = this.f4565c;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f4565c = d(i4);
        this.f4567e--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int i5 = this.f4567e;
        if (i4 >= 0 && i4 < i5) {
            return this.f4566d[e(this.f4565c + i4)];
        }
        throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i4;
        int iE = e(this.f4565c + this.f4567e);
        int length = this.f4565c;
        if (length < iE) {
            while (length < iE) {
                if (g2.j.d(obj, this.f4566d[length])) {
                    i4 = this.f4565c;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iE) {
            return -1;
        }
        int length2 = this.f4566d.length;
        while (length < length2) {
            if (g2.j.d(obj, this.f4566d[length])) {
                i4 = this.f4565c;
            } else {
                length++;
            }
        }
        for (int i5 = 0; i5 < iE; i5++) {
            if (g2.j.d(obj, this.f4566d[i5])) {
                length = i5 + this.f4566d.length;
                i4 = this.f4565c;
            }
        }
        return -1;
        return length - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f4567e == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i4;
        int iE = e(this.f4565c + this.f4567e);
        int i5 = this.f4565c;
        if (i5 < iE) {
            length = iE - 1;
            if (i5 <= length) {
                while (!g2.j.d(obj, this.f4566d[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i4 = this.f4565c;
                return length - i4;
            }
            return -1;
        }
        if (i5 > iE) {
            for (int i6 = iE - 1; -1 < i6; i6--) {
                if (g2.j.d(obj, this.f4566d[i6])) {
                    length = i6 + this.f4566d.length;
                    i4 = this.f4565c;
                    return length - i4;
                }
            }
            Object[] objArr = this.f4566d;
            g2.j.q(objArr, "<this>");
            length = objArr.length - 1;
            int i7 = this.f4565c;
            if (i7 <= length) {
                while (!g2.j.d(obj, this.f4566d[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i4 = this.f4565c;
                return length - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iE;
        g2.j.q(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f4566d.length != 0) {
            int iE2 = e(this.f4565c + this.f4567e);
            int i4 = this.f4565c;
            if (i4 < iE2) {
                iE = i4;
                while (i4 < iE2) {
                    Object obj = this.f4566d[i4];
                    if (!collection.contains(obj)) {
                        this.f4566d[iE] = obj;
                        iE++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                Object[] objArr = this.f4566d;
                g2.j.q(objArr, "<this>");
                Arrays.fill(objArr, iE, iE2, (Object) null);
            } else {
                int length = this.f4566d.length;
                boolean z4 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr2 = this.f4566d;
                    Object obj2 = objArr2[i4];
                    objArr2[i4] = null;
                    if (!collection.contains(obj2)) {
                        this.f4566d[i5] = obj2;
                        i5++;
                    } else {
                        z4 = true;
                    }
                    i4++;
                }
                iE = e(i5);
                for (int i6 = 0; i6 < iE2; i6++) {
                    Object[] objArr3 = this.f4566d;
                    Object obj3 = objArr3[i6];
                    objArr3[i6] = null;
                    if (!collection.contains(obj3)) {
                        this.f4566d[iE] = obj3;
                        iE = d(iE);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iE - this.f4565c;
                if (length2 < 0) {
                    length2 += this.f4566d.length;
                }
                this.f4567e = length2;
            }
        }
        return z3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iE;
        g2.j.q(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f4566d.length != 0) {
            int iE2 = e(this.f4565c + this.f4567e);
            int i4 = this.f4565c;
            if (i4 < iE2) {
                iE = i4;
                while (i4 < iE2) {
                    Object obj = this.f4566d[i4];
                    if (collection.contains(obj)) {
                        this.f4566d[iE] = obj;
                        iE++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                Object[] objArr = this.f4566d;
                g2.j.q(objArr, "<this>");
                Arrays.fill(objArr, iE, iE2, (Object) null);
            } else {
                int length = this.f4566d.length;
                boolean z4 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr2 = this.f4566d;
                    Object obj2 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f4566d[i5] = obj2;
                        i5++;
                    } else {
                        z4 = true;
                    }
                    i4++;
                }
                iE = e(i5);
                for (int i6 = 0; i6 < iE2; i6++) {
                    Object[] objArr3 = this.f4566d;
                    Object obj3 = objArr3[i6];
                    objArr3[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f4566d[iE] = obj3;
                        iE = d(iE);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int length2 = iE - this.f4565c;
                if (length2 < 0) {
                    length2 += this.f4566d.length;
                }
                this.f4567e = length2;
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        int i5 = this.f4567e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
        }
        int iE = e(this.f4565c + i4);
        Object[] objArr = this.f4566d;
        Object obj2 = objArr[iE];
        objArr[iE] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        g2.j.q(objArr, "array");
        int length = objArr.length;
        int i4 = this.f4567e;
        if (length < i4) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i4);
            g2.j.o(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iE = e(this.f4565c + this.f4567e);
        int i5 = this.f4565c;
        if (i5 < iE) {
            b3.k.v0(this.f4566d, objArr, 0, i5, iE);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f4566d;
            b3.k.v0(objArr2, objArr, 0, this.f4565c, objArr2.length);
            Object[] objArr3 = this.f4566d;
            b3.k.v0(objArr3, objArr, objArr3.length - this.f4565c, 0, iE);
        }
        int i6 = this.f4567e;
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int length;
        int i5 = this.f4567e;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
        }
        if (i4 == i5) {
            a(obj);
            return;
        }
        if (i4 == 0) {
            c(i5 + 1);
            int length2 = this.f4565c;
            if (length2 == 0) {
                Object[] objArr = this.f4566d;
                g2.j.q(objArr, "<this>");
                length2 = objArr.length;
            }
            int i6 = length2 - 1;
            this.f4565c = i6;
            this.f4566d[i6] = obj;
            this.f4567e++;
            return;
        }
        c(i5 + 1);
        int iE = e(this.f4565c + i4);
        int i7 = this.f4567e;
        if (i4 < ((i7 + 1) >> 1)) {
            if (iE == 0) {
                Object[] objArr2 = this.f4566d;
                g2.j.q(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = iE - 1;
            }
            int length3 = this.f4565c;
            if (length3 == 0) {
                Object[] objArr3 = this.f4566d;
                g2.j.q(objArr3, "<this>");
                length3 = objArr3.length;
            }
            int i8 = length3 - 1;
            int i9 = this.f4565c;
            if (length >= i9) {
                Object[] objArr4 = this.f4566d;
                objArr4[i8] = objArr4[i9];
                b3.k.v0(objArr4, objArr4, i9, i9 + 1, length + 1);
            } else {
                Object[] objArr5 = this.f4566d;
                b3.k.v0(objArr5, objArr5, i9 - 1, i9, objArr5.length);
                Object[] objArr6 = this.f4566d;
                objArr6[objArr6.length - 1] = objArr6[0];
                b3.k.v0(objArr6, objArr6, 0, 1, length + 1);
            }
            this.f4566d[length] = obj;
            this.f4565c = i8;
        } else {
            int iE2 = e(this.f4565c + i7);
            if (iE < iE2) {
                Object[] objArr7 = this.f4566d;
                b3.k.v0(objArr7, objArr7, iE + 1, iE, iE2);
            } else {
                Object[] objArr8 = this.f4566d;
                b3.k.v0(objArr8, objArr8, 1, 0, iE2);
                Object[] objArr9 = this.f4566d;
                objArr9[0] = objArr9[objArr9.length - 1];
                b3.k.v0(objArr9, objArr9, iE + 1, iE, objArr9.length - 1);
            }
            this.f4566d[iE] = obj;
        }
        this.f4567e++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        g2.j.q(collection, "elements");
        int i5 = this.f4567e;
        if (i4 >= 0 && i4 <= i5) {
            if (collection.isEmpty()) {
                return false;
            }
            int i6 = this.f4567e;
            if (i4 == i6) {
                return addAll(collection);
            }
            c(collection.size() + i6);
            int iE = e(this.f4565c + this.f4567e);
            int iE2 = e(this.f4565c + i4);
            int size = collection.size();
            if (i4 < ((this.f4567e + 1) >> 1)) {
                int i7 = this.f4565c;
                int length = i7 - size;
                if (iE2 < i7) {
                    Object[] objArr = this.f4566d;
                    b3.k.v0(objArr, objArr, length, i7, objArr.length);
                    if (size >= iE2) {
                        Object[] objArr2 = this.f4566d;
                        b3.k.v0(objArr2, objArr2, objArr2.length - size, 0, iE2);
                    } else {
                        Object[] objArr3 = this.f4566d;
                        b3.k.v0(objArr3, objArr3, objArr3.length - size, 0, size);
                        Object[] objArr4 = this.f4566d;
                        b3.k.v0(objArr4, objArr4, 0, size, iE2);
                    }
                } else if (length >= 0) {
                    Object[] objArr5 = this.f4566d;
                    b3.k.v0(objArr5, objArr5, length, i7, iE2);
                } else {
                    Object[] objArr6 = this.f4566d;
                    length += objArr6.length;
                    int i8 = iE2 - i7;
                    int length2 = objArr6.length - length;
                    if (length2 >= i8) {
                        b3.k.v0(objArr6, objArr6, length, i7, iE2);
                    } else {
                        b3.k.v0(objArr6, objArr6, length, i7, i7 + length2);
                        Object[] objArr7 = this.f4566d;
                        b3.k.v0(objArr7, objArr7, 0, this.f4565c + length2, iE2);
                    }
                }
                this.f4565c = length;
                int length3 = iE2 - size;
                if (length3 < 0) {
                    length3 += this.f4566d.length;
                }
                b(length3, collection);
            } else {
                int i9 = iE2 + size;
                if (iE2 < iE) {
                    int i10 = size + iE;
                    Object[] objArr8 = this.f4566d;
                    if (i10 <= objArr8.length) {
                        b3.k.v0(objArr8, objArr8, i9, iE2, iE);
                    } else if (i9 >= objArr8.length) {
                        b3.k.v0(objArr8, objArr8, i9 - objArr8.length, iE2, iE);
                    } else {
                        int length4 = iE - (i10 - objArr8.length);
                        b3.k.v0(objArr8, objArr8, 0, length4, iE);
                        Object[] objArr9 = this.f4566d;
                        b3.k.v0(objArr9, objArr9, i9, iE2, length4);
                    }
                } else {
                    Object[] objArr10 = this.f4566d;
                    b3.k.v0(objArr10, objArr10, size, 0, iE);
                    Object[] objArr11 = this.f4566d;
                    if (i9 >= objArr11.length) {
                        b3.k.v0(objArr11, objArr11, i9 - objArr11.length, iE2, objArr11.length);
                    } else {
                        b3.k.v0(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                        Object[] objArr12 = this.f4566d;
                        b3.k.v0(objArr12, objArr12, i9, iE2, objArr12.length - size);
                    }
                }
                b(iE2, collection);
            }
            return true;
        }
        throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f4567e]);
    }
}
