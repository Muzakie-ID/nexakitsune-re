package j3;

import c3.p;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d3.h implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i4, Object obj, boolean z3) {
        super(2);
        this.f2612d = i4;
        this.f2614f = obj;
        this.f2613e = z3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[LOOP:0: B:28:0x0074->B:39:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00da A[LOOP:2: B:42:0x00ad->B:53:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd A[SYNTHETIC] */
    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        Object next;
        String str;
        s2.a aVar;
        String str2;
        Object next2;
        String str3;
        String str4;
        switch (this.f2612d) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                g2.j.q(charSequence, "$this$$receiver");
                List list = (List) this.f2614f;
                boolean z3 = this.f2613e;
                if (z3 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    boolean z4 = charSequence instanceof String;
                    int i4 = new g3.c(iIntValue, charSequence.length(), 1).f2132d;
                    if (z4) {
                        if (iIntValue > i4) {
                            aVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        aVar = new s2.a(Integer.valueOf(iIntValue), str3);
                                    } else if (iIntValue != i4) {
                                        iIntValue++;
                                    } else {
                                        aVar = null;
                                    }
                                } while (!m.O0(0, iIntValue, str4.length(), str4, (String) charSequence, z3));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    aVar = new s2.a(Integer.valueOf(iIntValue), str3);
                                } else if (iIntValue != i4) {
                                    iIntValue++;
                                } else {
                                    aVar = null;
                                }
                            }
                        }
                    } else if (iIntValue > i4) {
                        aVar = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    aVar = new s2.a(Integer.valueOf(iIntValue), str);
                                } else if (iIntValue != i4) {
                                    iIntValue++;
                                } else {
                                    aVar = null;
                                }
                            } while (!m.P0(str2, charSequence, iIntValue, str2.length(), z3));
                            str = (String) next;
                            if (str != null) {
                                aVar = new s2.a(Integer.valueOf(iIntValue), str);
                            } else if (iIntValue != i4) {
                                iIntValue++;
                            } else {
                                aVar = null;
                            }
                        }
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iJ0 = m.J0(charSequence, str5, iIntValue, false, 4);
                    if (iJ0 < 0) {
                        aVar = null;
                    } else {
                        aVar = new s2.a(Integer.valueOf(iJ0), str5);
                    }
                }
                if (aVar == null) {
                    return null;
                }
                return new s2.a(aVar.f4404c, Integer.valueOf(((String) aVar.f4405d).length()));
            default:
                return ((v2.j) obj).g((v2.h) obj2);
        }
    }
}
