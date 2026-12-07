package u;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f4618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4619b;

    public static long a(f fVar, long j4) {
        p pVar = fVar.f4606d;
        if (pVar instanceof j) {
            return j4;
        }
        ArrayList arrayList = fVar.f4613k;
        int size = arrayList.size();
        long jMin = j4;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = (d) arrayList.get(i4);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f4606d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f4608f) + j4));
                }
            }
        }
        if (fVar != pVar.f4644i) {
            return jMin;
        }
        long j5 = pVar.j();
        f fVar3 = pVar.f4643h;
        long j6 = j4 - j5;
        return Math.min(Math.min(jMin, a(fVar3, j6)), j6 - ((long) fVar3.f4608f));
    }

    public static long b(f fVar, long j4) {
        p pVar = fVar.f4606d;
        if (pVar instanceof j) {
            return j4;
        }
        ArrayList arrayList = fVar.f4613k;
        int size = arrayList.size();
        long jMax = j4;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = (d) arrayList.get(i4);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f4606d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f4608f) + j4));
                }
            }
        }
        if (fVar != pVar.f4643h) {
            return jMax;
        }
        long j5 = pVar.j();
        f fVar3 = pVar.f4644i;
        long j6 = j4 + j5;
        return Math.max(Math.max(jMax, b(fVar3, j6)), j6 - ((long) fVar3.f4608f));
    }
}
