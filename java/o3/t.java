package o3;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import k3.a0;
import k3.b0;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3959b = AtomicIntegerFieldUpdater.newUpdater(t.class, "_size");
    private volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0[] f3960a;

    public final void a(a0 a0Var) {
        a0Var.e((b0) this);
        a0[] a0VarArr = this.f3960a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3959b;
        if (a0VarArr == null) {
            a0VarArr = new a0[4];
            this.f3960a = a0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= a0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(a0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            g2.j.p(objArrCopyOf, "copyOf(this, newSize)");
            a0VarArr = (a0[]) objArrCopyOf;
            this.f3960a = a0VarArr;
        }
        int i4 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i4 + 1);
        a0VarArr[i4] = a0Var;
        a0Var.f3359d = i4;
        e(i4);
    }

    public final a0 b() {
        a0 a0Var;
        synchronized (this) {
            a0[] a0VarArr = this.f3960a;
            a0Var = a0VarArr != null ? a0VarArr[0] : null;
        }
        return a0Var;
    }

    public final void c(a0 a0Var) {
        synchronized (this) {
            if (a0Var.a() != null) {
                d(a0Var.f3359d);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final a0 d(int i4) {
        int i5;
        int i6;
        Object[] objArr;
        int i7;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f3960a;
        g2.j.n(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3959b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i4 < atomicIntegerFieldUpdater.get(this)) {
            f(i4, atomicIntegerFieldUpdater.get(this));
            int i8 = (i4 - 1) / 2;
            if (i4 > 0) {
                a0 a0Var = objArr2[i4];
                g2.j.n(a0Var);
                Object obj2 = objArr2[i8];
                g2.j.n(obj2);
                if (a0Var.compareTo(obj2) < 0) {
                    f(i4, i8);
                    e(i8);
                } else {
                    while (true) {
                        i5 = i4 * 2;
                        i6 = i5 + 1;
                        if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f3960a;
                        g2.j.n(objArr);
                        i7 = i5 + 2;
                        if (i7 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i7];
                            g2.j.n(comparable3);
                            obj = objArr[i6];
                            g2.j.n(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i7 = i6;
                            }
                        } else {
                            i7 = i6;
                        }
                        comparable = objArr[i4];
                        g2.j.n(comparable);
                        comparable2 = objArr[i7];
                        g2.j.n(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        f(i4, i7);
                        i4 = i7;
                    }
                }
            } else {
                while (true) {
                    i5 = i4 * 2;
                    i6 = i5 + 1;
                    if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f3960a;
                    g2.j.n(objArr);
                    i7 = i5 + 2;
                    if (i7 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i7];
                        g2.j.n(comparable3);
                        obj = objArr[i6];
                        g2.j.n(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i7 = i6;
                        }
                    } else {
                        i7 = i6;
                    }
                    comparable = objArr[i4];
                    g2.j.n(comparable);
                    comparable2 = objArr[i7];
                    g2.j.n(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    f(i4, i7);
                    i4 = i7;
                }
            }
        }
        a0 a0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        g2.j.n(a0Var2);
        a0Var2.e(null);
        a0Var2.f3359d = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return a0Var2;
    }

    public final void e(int i4) {
        while (i4 > 0) {
            a0[] a0VarArr = this.f3960a;
            g2.j.n(a0VarArr);
            int i5 = (i4 - 1) / 2;
            a0 a0Var = a0VarArr[i5];
            g2.j.n(a0Var);
            a0 a0Var2 = a0VarArr[i4];
            g2.j.n(a0Var2);
            if (a0Var.compareTo(a0Var2) <= 0) {
                return;
            }
            f(i4, i5);
            i4 = i5;
        }
    }

    public final void f(int i4, int i5) {
        a0[] a0VarArr = this.f3960a;
        g2.j.n(a0VarArr);
        a0 a0Var = a0VarArr[i5];
        g2.j.n(a0Var);
        a0 a0Var2 = a0VarArr[i4];
        g2.j.n(a0Var2);
        a0VarArr[i4] = a0Var;
        a0VarArr[i5] = a0Var2;
        a0Var.f3359d = i4;
        a0Var2.f3359d = i5;
    }
}
