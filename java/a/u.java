package a;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class u extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f68e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(d0 d0Var, int i4) {
        super(1);
        this.f67d = i4;
        this.f68e = d0Var;
    }

    @Override // c3.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        s2.g gVar = s2.g.f4412a;
        switch (this.f67d) {
            case 0:
                d((b) obj);
                break;
            default:
                d((b) obj);
                break;
        }
        return gVar;
    }

    public final void d(b bVar) {
        int i4 = this.f67d;
        Object obj = null;
        d0 d0Var = this.f68e;
        switch (i4) {
            case 0:
                g2.j.q(bVar, "backEvent");
                t2.g gVar = d0Var.f15b;
                gVar.getClass();
                ListIterator listIterator = gVar.listIterator(gVar.f4567e);
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (((t) objPrevious).f64a) {
                        obj = objPrevious;
                        d0Var.f16c = (t) obj;
                        break;
                    }
                }
                d0Var.f16c = (t) obj;
                break;
            default:
                g2.j.q(bVar, "backEvent");
                if (d0Var.f16c == null) {
                    t2.g gVar2 = d0Var.f15b;
                    gVar2.getClass();
                    ListIterator listIterator2 = gVar2.listIterator(gVar2.f4567e);
                    while (listIterator2.hasPrevious()) {
                        Object objPrevious2 = listIterator2.previous();
                        if (((t) objPrevious2).f64a) {
                            obj = objPrevious2;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
