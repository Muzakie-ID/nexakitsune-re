package f1;

import android.view.View;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1883c;

    public x1(int i4) {
        this.f1881a = i4;
        if (i4 != 1) {
            this.f1882b = new p.k();
            this.f1883c = new p.e();
        }
    }

    public final void a(l1 l1Var) {
        w1 w1VarA = (w1) ((p.k) this.f1882b).getOrDefault(l1Var, null);
        if (w1VarA == null) {
            w1VarA = w1.a();
            ((p.k) this.f1882b).put(l1Var, w1VarA);
        }
        w1VarA.f1873a |= 1;
    }

    public final void b(l1 l1Var, p0 p0Var) {
        w1 w1VarA = (w1) ((p.k) this.f1882b).getOrDefault(l1Var, null);
        if (w1VarA == null) {
            w1VarA = w1.a();
            ((p.k) this.f1882b).put(l1Var, w1VarA);
        }
        w1VarA.f1875c = p0Var;
        w1VarA.f1873a |= 8;
    }

    public final void c(l1 l1Var, p0 p0Var) {
        w1 w1VarA = (w1) ((p.k) this.f1882b).getOrDefault(l1Var, null);
        if (w1VarA == null) {
            w1VarA = w1.a();
            ((p.k) this.f1882b).put(l1Var, w1VarA);
        }
        w1VarA.f1874b = p0Var;
        w1VarA.f1873a |= 4;
    }

    public final void d() {
        switch (this.f1881a) {
            case 0:
                ((p.k) this.f1882b).clear();
                ((p.e) this.f1883c).b();
                break;
            default:
                int[] iArr = (int[]) this.f1882b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.f1883c = null;
                break;
        }
    }

    public final void e(int i4) {
        Object obj = this.f1882b;
        if (((int[]) obj) == null) {
            int[] iArr = new int[Math.max(i4, 10) + 1];
            this.f1882b = iArr;
            Arrays.fill(iArr, -1);
        } else if (i4 >= ((int[]) obj).length) {
            int[] iArr2 = (int[]) obj;
            int length = ((int[]) obj).length;
            while (length <= i4) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f1882b = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            Object obj2 = this.f1882b;
            Arrays.fill((int[]) obj2, iArr2.length, ((int[]) obj2).length, -1);
        }
    }

    public final View f(int i4, int i5, int i6, int i7) {
        int iG;
        int i8;
        int iH;
        View viewU;
        s0 s0Var = (s0) ((v1) this.f1882b);
        int i9 = s0Var.f1805a;
        u0 u0Var = s0Var.f1806b;
        switch (i9) {
            case 0:
                iG = u0Var.G();
                break;
            default:
                iG = u0Var.I();
                break;
        }
        s0 s0Var2 = (s0) ((v1) this.f1882b);
        int i10 = s0Var2.f1805a;
        u0 u0Var2 = s0Var2.f1806b;
        switch (i10) {
            case 0:
                i8 = u0Var2.f1843n;
                iH = u0Var2.H();
                break;
            default:
                i8 = u0Var2.f1844o;
                iH = u0Var2.F();
                break;
        }
        int i11 = i8 - iH;
        int i12 = i5 > i4 ? 1 : -1;
        View view = null;
        while (i4 != i5) {
            s0 s0Var3 = (s0) ((v1) this.f1882b);
            int i13 = s0Var3.f1805a;
            u0 u0Var3 = s0Var3.f1806b;
            switch (i13) {
                case 0:
                    viewU = u0Var3.u(i4);
                    break;
                default:
                    viewU = u0Var3.u(i4);
                    break;
            }
            int iB = ((s0) ((v1) this.f1882b)).b(viewU);
            int iA = ((s0) ((v1) this.f1882b)).a(viewU);
            Object obj = this.f1883c;
            u1 u1Var = (u1) obj;
            u1Var.f1846b = iG;
            u1Var.f1847c = i11;
            u1Var.f1848d = iB;
            u1Var.f1849e = iA;
            if (i6 != 0) {
                ((u1) obj).f1845a = i6;
                if (((u1) obj).a()) {
                    return viewU;
                }
            }
            if (i7 != 0) {
                Object obj2 = this.f1883c;
                ((u1) obj2).f1845a = i7;
                if (((u1) obj2).a()) {
                    view = viewU;
                }
            }
            i4 += i12;
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    public final int g(int i4) {
        int i5;
        int[] iArr = (int[]) this.f1882b;
        if (iArr == null || i4 >= iArr.length) {
            return -1;
        }
        Object obj = this.f1883c;
        if (((List) obj) == null) {
            i5 = -1;
        } else {
            List list = (List) obj;
            r1 r1Var = null;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    r1 r1Var2 = (r1) ((List) this.f1883c).get(size);
                    if (r1Var2.f1795c == i4) {
                        r1Var = r1Var2;
                        break;
                    }
                }
            }
            if (r1Var != null) {
                ((List) this.f1883c).remove(r1Var);
            }
            int size2 = ((List) this.f1883c).size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i6 = -1;
                    break;
                }
                if (((r1) ((List) this.f1883c).get(i6)).f1795c >= i4) {
                    break;
                }
                i6++;
            }
            if (i6 != -1) {
                r1 r1Var3 = (r1) ((List) this.f1883c).get(i6);
                ((List) this.f1883c).remove(i6);
                i5 = r1Var3.f1795c;
            } else {
                i5 = -1;
            }
        }
        if (i5 == -1) {
            int[] iArr2 = (int[]) this.f1882b;
            Arrays.fill(iArr2, i4, iArr2.length, -1);
            return ((int[]) this.f1882b).length;
        }
        int iMin = Math.min(i5 + 1, ((int[]) this.f1882b).length);
        Arrays.fill((int[]) this.f1882b, i4, iMin, -1);
        return iMin;
    }

    public final boolean h(View view) {
        int iG;
        int i4;
        int iH;
        u1 u1Var = (u1) this.f1883c;
        s0 s0Var = (s0) ((v1) this.f1882b);
        int i5 = s0Var.f1805a;
        u0 u0Var = s0Var.f1806b;
        switch (i5) {
            case 0:
                iG = u0Var.G();
                break;
            default:
                iG = u0Var.I();
                break;
        }
        s0 s0Var2 = (s0) ((v1) this.f1882b);
        int i6 = s0Var2.f1805a;
        u0 u0Var2 = s0Var2.f1806b;
        switch (i6) {
            case 0:
                i4 = u0Var2.f1843n;
                iH = u0Var2.H();
                break;
            default:
                i4 = u0Var2.f1844o;
                iH = u0Var2.F();
                break;
        }
        int i7 = i4 - iH;
        int iB = ((s0) ((v1) this.f1882b)).b(view);
        int iA = ((s0) ((v1) this.f1882b)).a(view);
        u1Var.f1846b = iG;
        u1Var.f1847c = i7;
        u1Var.f1848d = iB;
        u1Var.f1849e = iA;
        Object obj = this.f1883c;
        ((u1) obj).f1845a = 24579;
        return ((u1) obj).a();
    }

    public final void i(int i4, int i5) {
        int[] iArr = (int[]) this.f1882b;
        if (iArr == null || i4 >= iArr.length) {
            return;
        }
        int i6 = i4 + i5;
        e(i6);
        int[] iArr2 = (int[]) this.f1882b;
        System.arraycopy(iArr2, i4, iArr2, i6, (iArr2.length - i4) - i5);
        Arrays.fill((int[]) this.f1882b, i4, i6, -1);
        List list = (List) this.f1883c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            r1 r1Var = (r1) ((List) this.f1883c).get(size);
            int i7 = r1Var.f1795c;
            if (i7 >= i4) {
                r1Var.f1795c = i7 + i5;
            }
        }
    }

    public final void j(int i4, int i5) {
        int[] iArr = (int[]) this.f1882b;
        if (iArr == null || i4 >= iArr.length) {
            return;
        }
        int i6 = i4 + i5;
        e(i6);
        int[] iArr2 = (int[]) this.f1882b;
        System.arraycopy(iArr2, i6, iArr2, i4, (iArr2.length - i4) - i5);
        int[] iArr3 = (int[]) this.f1882b;
        Arrays.fill(iArr3, iArr3.length - i5, iArr3.length, -1);
        List list = (List) this.f1883c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            r1 r1Var = (r1) ((List) this.f1883c).get(size);
            int i7 = r1Var.f1795c;
            if (i7 >= i4) {
                if (i7 < i6) {
                    ((List) this.f1883c).remove(size);
                } else {
                    r1Var.f1795c = i7 - i5;
                }
            }
        }
    }

    public final p0 k(l1 l1Var, int i4) {
        w1 w1Var;
        p0 p0Var;
        int iE = ((p.k) this.f1882b).e(l1Var);
        if (iE >= 0 && (w1Var = (w1) ((p.k) this.f1882b).j(iE)) != null) {
            int i5 = w1Var.f1873a;
            if ((i5 & i4) != 0) {
                int i6 = i5 & (~i4);
                w1Var.f1873a = i6;
                if (i4 == 4) {
                    p0Var = w1Var.f1874b;
                } else {
                    if (i4 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    p0Var = w1Var.f1875c;
                }
                if ((i6 & 12) == 0) {
                    ((p.k) this.f1882b).i(iE);
                    w1Var.f1873a = 0;
                    w1Var.f1874b = null;
                    w1Var.f1875c = null;
                    w1.f1872d.b(w1Var);
                }
                return p0Var;
            }
        }
        return null;
    }

    public final void l(l1 l1Var) {
        w1 w1Var = (w1) ((p.k) this.f1882b).getOrDefault(l1Var, null);
        if (w1Var == null) {
            return;
        }
        w1Var.f1873a &= -2;
    }

    public final void m(l1 l1Var) {
        for (int iG = ((p.e) this.f1883c).g() - 1; iG >= 0; iG--) {
            if (l1Var == ((p.e) this.f1883c).h(iG)) {
                p.e eVar = (p.e) this.f1883c;
                Object[] objArr = eVar.f3981e;
                Object obj = objArr[iG];
                Object obj2 = p.e.f3978g;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                eVar.f3979c = true;
                break;
            }
        }
        w1 w1Var = (w1) ((p.k) this.f1882b).remove(l1Var);
        if (w1Var != null) {
            w1Var.f1873a = 0;
            w1Var.f1874b = null;
            w1Var.f1875c = null;
            w1.f1872d.b(w1Var);
        }
    }

    public x1(s0 s0Var) {
        this.f1881a = 2;
        this.f1882b = s0Var;
        u1 u1Var = new u1();
        u1Var.f1845a = 0;
        this.f1883c = u1Var;
    }
}
