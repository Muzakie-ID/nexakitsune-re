package f1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f1566d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r.e f1563a = new r.e(30, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1564b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1565c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1568f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.a f1567e = new d.a(this);

    public b(k0 k0Var) {
        this.f1566d = k0Var;
    }

    public final boolean a(int i4) {
        ArrayList arrayList = this.f1565c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            a aVar = (a) arrayList.get(i5);
            int i6 = aVar.f1551a;
            if (i6 == 8) {
                if (f(aVar.f1554d, i5 + 1) == i4) {
                    return true;
                }
            } else if (i6 == 1) {
                int i7 = aVar.f1552b;
                int i8 = aVar.f1554d + i7;
                while (i7 < i8) {
                    if (f(i7, i5 + 1) == i4) {
                        return true;
                    }
                    i7++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.f1565c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f1566d.a((a) arrayList.get(i4));
        }
        l(arrayList);
        this.f1568f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f1564b;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            a aVar = (a) arrayList.get(i4);
            int i5 = aVar.f1551a;
            k0 k0Var = this.f1566d;
            if (i5 == 1) {
                k0Var.a(aVar);
                k0Var.d(aVar.f1552b, aVar.f1554d);
            } else if (i5 == 2) {
                k0Var.a(aVar);
                int i6 = aVar.f1552b;
                int i7 = aVar.f1554d;
                RecyclerView recyclerView = k0Var.f1697a;
                recyclerView.S(i6, i7, true);
                recyclerView.f587k0 = true;
                recyclerView.f581h0.f1655c += i7;
            } else if (i5 == 4) {
                k0Var.a(aVar);
                k0Var.c(aVar.f1552b, aVar.f1554d, aVar.f1553c);
            } else if (i5 == 8) {
                k0Var.a(aVar);
                k0Var.e(aVar.f1552b, aVar.f1554d);
            }
        }
        l(arrayList);
        this.f1568f = 0;
    }

    public final void d(a aVar) {
        int i4;
        int i5 = aVar.f1551a;
        if (i5 == 1 || i5 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(aVar.f1552b, i5);
        int i6 = aVar.f1552b;
        int i7 = aVar.f1551a;
        if (i7 == 2) {
            i4 = 0;
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i4 = 1;
        }
        int i8 = 1;
        for (int i9 = 1; i9 < aVar.f1554d; i9++) {
            int iM2 = m((i4 * i9) + aVar.f1552b, aVar.f1551a);
            int i10 = aVar.f1551a;
            if (i10 == 2 ? iM2 != iM : !(i10 == 4 && iM2 == iM + 1)) {
                a aVarH = h(aVar.f1553c, i10, iM, i8);
                e(aVarH, i6);
                k(aVarH);
                if (aVar.f1551a == 4) {
                    i6 += i8;
                }
                i8 = 1;
                iM = iM2;
            } else {
                i8++;
            }
        }
        Object obj = aVar.f1553c;
        k(aVar);
        if (i8 > 0) {
            a aVarH2 = h(obj, aVar.f1551a, iM, i8);
            e(aVarH2, i6);
            k(aVarH2);
        }
    }

    public final void e(a aVar, int i4) {
        k0 k0Var = this.f1566d;
        k0Var.a(aVar);
        int i5 = aVar.f1551a;
        if (i5 != 2) {
            if (i5 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            k0Var.c(i4, aVar.f1554d, aVar.f1553c);
        } else {
            int i6 = aVar.f1554d;
            RecyclerView recyclerView = k0Var.f1697a;
            recyclerView.S(i4, i6, true);
            recyclerView.f587k0 = true;
            recyclerView.f581h0.f1655c += i6;
        }
    }

    public final int f(int i4, int i5) {
        ArrayList arrayList = this.f1565c;
        int size = arrayList.size();
        while (i5 < size) {
            a aVar = (a) arrayList.get(i5);
            int i6 = aVar.f1551a;
            if (i6 == 8) {
                int i7 = aVar.f1552b;
                if (i7 == i4) {
                    i4 = aVar.f1554d;
                } else {
                    if (i7 < i4) {
                        i4--;
                    }
                    if (aVar.f1554d <= i4) {
                        i4++;
                    }
                }
            } else {
                int i8 = aVar.f1552b;
                if (i8 > i4) {
                    continue;
                } else if (i6 == 2) {
                    int i9 = aVar.f1554d;
                    if (i4 < i8 + i9) {
                        return -1;
                    }
                    i4 -= i9;
                } else if (i6 == 1) {
                    i4 += aVar.f1554d;
                }
            }
            i5++;
        }
        return i4;
    }

    public final boolean g() {
        return this.f1564b.size() > 0;
    }

    public final a h(Object obj, int i4, int i5, int i6) {
        a aVar = (a) this.f1563a.a();
        if (aVar != null) {
            aVar.f1551a = i4;
            aVar.f1552b = i5;
            aVar.f1554d = i6;
            aVar.f1553c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f1551a = i4;
        aVar2.f1552b = i5;
        aVar2.f1554d = i6;
        aVar2.f1553c = obj;
        return aVar2;
    }

    public final void i(a aVar) {
        this.f1565c.add(aVar);
        int i4 = aVar.f1551a;
        k0 k0Var = this.f1566d;
        if (i4 == 1) {
            k0Var.d(aVar.f1552b, aVar.f1554d);
            return;
        }
        if (i4 == 2) {
            int i5 = aVar.f1552b;
            int i6 = aVar.f1554d;
            RecyclerView recyclerView = k0Var.f1697a;
            recyclerView.S(i5, i6, false);
            recyclerView.f587k0 = true;
            return;
        }
        if (i4 == 4) {
            k0Var.c(aVar.f1552b, aVar.f1554d, aVar.f1553c);
        } else if (i4 == 8) {
            k0Var.e(aVar.f1552b, aVar.f1554d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    public final void j() {
        byte b4;
        boolean z3;
        byte b5;
        a aVarH;
        int i4;
        int i5;
        int i6;
        boolean z4;
        boolean z5;
        ArrayList arrayList = this.f1564b;
        d.a aVar = this.f1567e;
        aVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z6 = false;
            while (true) {
                b4 = -1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((a) arrayList.get(size)).f1551a != 8) {
                    z6 = true;
                } else if (z6) {
                    break;
                }
                size--;
            }
            a aVarH2 = null;
            if (size == -1) {
                break;
            }
            int i7 = size + 1;
            a aVar2 = (a) arrayList.get(size);
            a aVar3 = (a) arrayList.get(i7);
            int i8 = aVar3.f1551a;
            if (i8 != 1) {
                Object obj = aVar.f1209a;
                if (i8 == 2) {
                    int i9 = aVar2.f1552b;
                    int i10 = aVar2.f1554d;
                    if (i9 < i10) {
                        z5 = aVar3.f1552b == i9 && aVar3.f1554d == i10 - i9;
                        z4 = false;
                    } else if (aVar3.f1552b == i10 + 1 && aVar3.f1554d == i9 - i10) {
                        z5 = true;
                        z4 = true;
                    } else {
                        z4 = true;
                        z5 = false;
                    }
                    int i11 = aVar3.f1552b;
                    if (i10 < i11) {
                        aVar3.f1552b = i11 - 1;
                    } else {
                        int i12 = aVar3.f1554d;
                        if (i10 < i11 + i12) {
                            aVar3.f1554d = i12 - 1;
                            aVar2.f1551a = 2;
                            aVar2.f1554d = 1;
                            if (aVar3.f1554d == 0) {
                                arrayList.remove(i7);
                                ((b) obj).k(aVar3);
                            }
                        }
                    }
                    int i13 = aVar2.f1552b;
                    int i14 = aVar3.f1552b;
                    if (i13 <= i14) {
                        aVar3.f1552b = i14 + 1;
                    } else {
                        int i15 = i14 + aVar3.f1554d;
                        if (i13 < i15) {
                            aVarH2 = ((b) obj).h(null, 2, i13 + 1, i15 - i13);
                            aVar3.f1554d = aVar2.f1552b - aVar3.f1552b;
                        }
                    }
                    if (z5) {
                        arrayList.set(size, aVar3);
                        arrayList.remove(i7);
                        ((b) obj).k(aVar2);
                    } else {
                        if (z4) {
                            if (aVarH2 != null) {
                                int i16 = aVar2.f1552b;
                                if (i16 > aVarH2.f1552b) {
                                    aVar2.f1552b = i16 - aVarH2.f1554d;
                                }
                                int i17 = aVar2.f1554d;
                                if (i17 > aVarH2.f1552b) {
                                    aVar2.f1554d = i17 - aVarH2.f1554d;
                                }
                            }
                            int i18 = aVar2.f1552b;
                            if (i18 > aVar3.f1552b) {
                                aVar2.f1552b = i18 - aVar3.f1554d;
                            }
                            int i19 = aVar2.f1554d;
                            if (i19 > aVar3.f1552b) {
                                aVar2.f1554d = i19 - aVar3.f1554d;
                            }
                        } else {
                            if (aVarH2 != null) {
                                int i20 = aVar2.f1552b;
                                if (i20 >= aVarH2.f1552b) {
                                    aVar2.f1552b = i20 - aVarH2.f1554d;
                                }
                                int i21 = aVar2.f1554d;
                                if (i21 >= aVarH2.f1552b) {
                                    aVar2.f1554d = i21 - aVarH2.f1554d;
                                }
                            }
                            int i22 = aVar2.f1552b;
                            if (i22 >= aVar3.f1552b) {
                                aVar2.f1552b = i22 - aVar3.f1554d;
                            }
                            int i23 = aVar2.f1554d;
                            if (i23 >= aVar3.f1552b) {
                                aVar2.f1554d = i23 - aVar3.f1554d;
                            }
                        }
                        arrayList.set(size, aVar3);
                        if (aVar2.f1552b != aVar2.f1554d) {
                            arrayList.set(i7, aVar2);
                        } else {
                            arrayList.remove(i7);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                } else if (i8 == 4) {
                    int i24 = aVar2.f1554d;
                    int i25 = aVar3.f1552b;
                    if (i24 < i25) {
                        aVar3.f1552b = i25 - 1;
                    } else {
                        int i26 = aVar3.f1554d;
                        if (i24 < i25 + i26) {
                            aVar3.f1554d = i26 - 1;
                            aVarH = ((b) obj).h(aVar3.f1553c, 4, aVar2.f1552b, 1);
                        }
                        i4 = aVar2.f1552b;
                        i5 = aVar3.f1552b;
                        if (i4 <= i5) {
                            aVar3.f1552b = i5 + 1;
                        } else {
                            i6 = i5 + aVar3.f1554d;
                            if (i4 < i6) {
                                int i27 = i6 - i4;
                                aVarH2 = ((b) obj).h(aVar3.f1553c, 4, i4 + 1, i27);
                                aVar3.f1554d -= i27;
                            }
                        }
                        arrayList.set(i7, aVar2);
                        if (aVar3.f1554d > 0) {
                            arrayList.set(size, aVar3);
                        } else {
                            arrayList.remove(size);
                            ((b) obj).k(aVar3);
                        }
                        if (aVarH != null) {
                            arrayList.add(size, aVarH);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                    aVarH = null;
                    i4 = aVar2.f1552b;
                    i5 = aVar3.f1552b;
                    if (i4 <= i5) {
                        aVar3.f1552b = i5 + 1;
                    } else {
                        i6 = i5 + aVar3.f1554d;
                        if (i4 < i6) {
                            int i28 = i6 - i4;
                            aVarH2 = ((b) obj).h(aVar3.f1553c, 4, i4 + 1, i28);
                            aVar3.f1554d -= i28;
                        }
                    }
                    arrayList.set(i7, aVar2);
                    if (aVar3.f1554d > 0) {
                        arrayList.set(size, aVar3);
                    } else {
                        arrayList.remove(size);
                        ((b) obj).k(aVar3);
                    }
                    if (aVarH != null) {
                        arrayList.add(size, aVarH);
                    }
                    if (aVarH2 != null) {
                        arrayList.add(size, aVarH2);
                    }
                }
            } else {
                int i29 = aVar2.f1554d;
                int i30 = aVar3.f1552b;
                int i31 = i29 < i30 ? -1 : 0;
                int i32 = aVar2.f1552b;
                if (i32 < i30) {
                    i31++;
                }
                if (i30 <= i32) {
                    aVar2.f1552b = i32 + aVar3.f1554d;
                }
                int i33 = aVar3.f1552b;
                if (i33 <= i29) {
                    aVar2.f1554d = i29 + aVar3.f1554d;
                }
                aVar3.f1552b = i33 + i31;
                arrayList.set(size, aVar3);
                arrayList.set(i7, aVar2);
            }
        }
        int size2 = arrayList.size();
        int i34 = 0;
        while (i34 < size2) {
            a aVarH3 = (a) arrayList.get(i34);
            int i35 = aVarH3.f1551a;
            if (i35 != 1) {
                k0 k0Var = this.f1566d;
                if (i35 == 2) {
                    int i36 = aVarH3.f1552b;
                    int i37 = aVarH3.f1554d + i36;
                    int i38 = i36;
                    int i39 = 0;
                    byte b6 = -1;
                    while (i38 < i37) {
                        if (k0Var.b(i38) != null || a(i38)) {
                            if (b6 == 0) {
                                d(h(null, 2, i36, i39));
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            b5 = 1;
                        } else {
                            if (b6 == 1) {
                                i(h(null, 2, i36, i39));
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            b5 = 0;
                        }
                        if (z3) {
                            i38 -= i39;
                            i37 -= i39;
                            i39 = 1;
                        } else {
                            i39++;
                        }
                        i38++;
                        b6 = b5;
                    }
                    if (i39 != aVarH3.f1554d) {
                        k(aVarH3);
                        aVarH3 = h(null, 2, i36, i39);
                    }
                    if (b6 == 0) {
                        d(aVarH3);
                    } else {
                        i(aVarH3);
                    }
                } else if (i35 == 4) {
                    int i40 = aVarH3.f1552b;
                    int i41 = aVarH3.f1554d + i40;
                    int i42 = i40;
                    int i43 = 0;
                    while (i40 < i41) {
                        if (k0Var.b(i40) != null || a(i40)) {
                            if (b4 == 0) {
                                d(h(aVarH3.f1553c, 4, i42, i43));
                                i42 = i40;
                                i43 = 0;
                            }
                            b4 = 1;
                        } else {
                            if (b4 == 1) {
                                i(h(aVarH3.f1553c, 4, i42, i43));
                                i42 = i40;
                                i43 = 0;
                            }
                            b4 = 0;
                        }
                        i43++;
                        i40++;
                    }
                    if (i43 != aVarH3.f1554d) {
                        Object obj2 = aVarH3.f1553c;
                        k(aVarH3);
                        aVarH3 = h(obj2, 4, i42, i43);
                    }
                    if (b4 == 0) {
                        d(aVarH3);
                    } else {
                        i(aVarH3);
                    }
                } else if (i35 == 8) {
                    i(aVarH3);
                }
            } else {
                i(aVarH3);
            }
            i34++;
            b4 = -1;
        }
        arrayList.clear();
    }

    public final void k(a aVar) {
        aVar.f1553c = null;
        this.f1563a.b(aVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            k((a) arrayList.get(i4));
        }
        arrayList.clear();
    }

    public final int m(int i4, int i5) {
        int i6;
        int i7;
        ArrayList arrayList = this.f1565c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            int i8 = aVar.f1551a;
            if (i8 == 8) {
                int i9 = aVar.f1552b;
                int i10 = aVar.f1554d;
                if (i9 < i10) {
                    i7 = i9;
                    i6 = i10;
                } else {
                    i6 = i9;
                    i7 = i10;
                }
                if (i4 < i7 || i4 > i6) {
                    if (i4 < i9) {
                        if (i5 == 1) {
                            aVar.f1552b = i9 + 1;
                            aVar.f1554d = i10 + 1;
                        } else if (i5 == 2) {
                            aVar.f1552b = i9 - 1;
                            aVar.f1554d = i10 - 1;
                        }
                    }
                } else if (i7 == i9) {
                    if (i5 == 1) {
                        aVar.f1554d = i10 + 1;
                    } else if (i5 == 2) {
                        aVar.f1554d = i10 - 1;
                    }
                    i4++;
                } else {
                    if (i5 == 1) {
                        aVar.f1552b = i9 + 1;
                    } else if (i5 == 2) {
                        aVar.f1552b = i9 - 1;
                    }
                    i4--;
                }
            } else {
                int i11 = aVar.f1552b;
                if (i11 <= i4) {
                    if (i8 == 1) {
                        i4 -= aVar.f1554d;
                    } else if (i8 == 2) {
                        i4 += aVar.f1554d;
                    }
                } else if (i5 == 1) {
                    aVar.f1552b = i11 + 1;
                } else if (i5 == 2) {
                    aVar.f1552b = i11 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) arrayList.get(size2);
            if (aVar2.f1551a == 8) {
                int i12 = aVar2.f1554d;
                if (i12 == aVar2.f1552b || i12 < 0) {
                    arrayList.remove(size2);
                    k(aVar2);
                }
            } else if (aVar2.f1554d <= 0) {
                arrayList.remove(size2);
                k(aVar2);
            }
        }
        return i4;
    }
}
