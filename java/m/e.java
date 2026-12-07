package m;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends f implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f3500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3501d;

    @Override // m.f
    public final void a(c cVar) {
        c cVar2;
        c cVar3;
        c cVar4 = null;
        if (this.f3500c == cVar && cVar == this.f3501d) {
            this.f3501d = null;
            this.f3500c = null;
        }
        c cVar5 = this.f3500c;
        if (cVar5 == cVar) {
            switch (((b) this).f3492e) {
                case 0:
                    cVar3 = cVar5.f3496f;
                    break;
                default:
                    cVar3 = cVar5.f3495e;
                    break;
            }
            this.f3500c = cVar3;
        }
        c cVar6 = this.f3501d;
        if (cVar6 == cVar) {
            c cVar7 = this.f3500c;
            if (cVar6 != cVar7 && cVar7 != null) {
                switch (((b) this).f3492e) {
                    case 0:
                        cVar2 = cVar6.f3495e;
                        break;
                    default:
                        cVar2 = cVar6.f3496f;
                        break;
                }
                cVar4 = cVar2;
            }
            this.f3501d = cVar4;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3501d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        c cVar2 = this.f3501d;
        c cVar3 = this.f3500c;
        if (cVar2 != cVar3 && cVar3 != null) {
            switch (((b) this).f3492e) {
                case 0:
                    cVar = cVar2.f3495e;
                    break;
                default:
                    cVar = cVar2.f3496f;
                    break;
            }
        } else {
            cVar = null;
        }
        this.f3501d = cVar;
        return cVar2;
    }
}
