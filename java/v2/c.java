package v2;

import c3.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d3.h implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f4766e = new c(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f4767f = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4) {
        super(2);
        this.f4768d = i4;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        d dVar;
        switch (this.f4768d) {
            case 0:
                String str = (String) obj;
                h hVar = (h) obj2;
                g2.j.q(str, "acc");
                g2.j.q(hVar, "element");
                if (str.length() == 0) {
                    return hVar.toString();
                }
                return str + ", " + hVar;
            default:
                j jVar = (j) obj;
                h hVar2 = (h) obj2;
                g2.j.q(jVar, "acc");
                g2.j.q(hVar2, "element");
                j jVarI = jVar.i(hVar2.getKey());
                k kVar = k.f4773c;
                if (jVarI == kVar) {
                    return hVar2;
                }
                f fVar = f.f4771c;
                g gVar = (g) jVarI.h(fVar);
                if (gVar == null) {
                    dVar = new d(hVar2, jVarI);
                } else {
                    j jVarI2 = jVarI.i(fVar);
                    if (jVarI2 == kVar) {
                        return new d(gVar, hVar2);
                    }
                    dVar = new d(gVar, new d(hVar2, jVarI2));
                }
                return dVar;
        }
    }
}
