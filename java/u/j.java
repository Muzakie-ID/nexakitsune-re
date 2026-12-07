package u;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p {
    @Override // u.d
    public final void a(d dVar) {
        t.a aVar = (t.a) this.f4637b;
        int i4 = aVar.f4413s0;
        f fVar = this.f4643h;
        Iterator it = fVar.f4614l.iterator();
        int i5 = 0;
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = ((f) it.next()).f4609g;
            if (i6 == -1 || i7 < i6) {
                i6 = i7;
            }
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (i4 == 0 || i4 == 2) {
            fVar.d(i6 + aVar.f4415u0);
        } else {
            fVar.d(i5 + aVar.f4415u0);
        }
    }

    @Override // u.p
    public final void d() {
        t.d dVar = this.f4637b;
        if (dVar instanceof t.a) {
            f fVar = this.f4643h;
            fVar.f4604b = true;
            t.a aVar = (t.a) dVar;
            int i4 = aVar.f4413s0;
            boolean z3 = aVar.f4414t0;
            int i5 = 0;
            if (i4 == 0) {
                fVar.f4607e = 4;
                while (i5 < aVar.f4529r0) {
                    t.d dVar2 = aVar.f4528q0[i5];
                    if (z3 || dVar2.f4456g0 != 8) {
                        f fVar2 = dVar2.f4449d.f4643h;
                        fVar2.f4613k.add(fVar);
                        fVar.f4614l.add(fVar2);
                    }
                    i5++;
                }
                m(this.f4637b.f4449d.f4643h);
                m(this.f4637b.f4449d.f4644i);
                return;
            }
            if (i4 == 1) {
                fVar.f4607e = 5;
                while (i5 < aVar.f4529r0) {
                    t.d dVar3 = aVar.f4528q0[i5];
                    if (z3 || dVar3.f4456g0 != 8) {
                        f fVar3 = dVar3.f4449d.f4644i;
                        fVar3.f4613k.add(fVar);
                        fVar.f4614l.add(fVar3);
                    }
                    i5++;
                }
                m(this.f4637b.f4449d.f4643h);
                m(this.f4637b.f4449d.f4644i);
                return;
            }
            if (i4 == 2) {
                fVar.f4607e = 6;
                while (i5 < aVar.f4529r0) {
                    t.d dVar4 = aVar.f4528q0[i5];
                    if (z3 || dVar4.f4456g0 != 8) {
                        f fVar4 = dVar4.f4451e.f4643h;
                        fVar4.f4613k.add(fVar);
                        fVar.f4614l.add(fVar4);
                    }
                    i5++;
                }
                m(this.f4637b.f4451e.f4643h);
                m(this.f4637b.f4451e.f4644i);
                return;
            }
            if (i4 != 3) {
                return;
            }
            fVar.f4607e = 7;
            while (i5 < aVar.f4529r0) {
                t.d dVar5 = aVar.f4528q0[i5];
                if (z3 || dVar5.f4456g0 != 8) {
                    f fVar5 = dVar5.f4451e.f4644i;
                    fVar5.f4613k.add(fVar);
                    fVar.f4614l.add(fVar5);
                }
                i5++;
            }
            m(this.f4637b.f4451e.f4643h);
            m(this.f4637b.f4451e.f4644i);
        }
    }

    @Override // u.p
    public final void e() {
        t.d dVar = this.f4637b;
        if (dVar instanceof t.a) {
            int i4 = ((t.a) dVar).f4413s0;
            f fVar = this.f4643h;
            if (i4 == 0 || i4 == 1) {
                dVar.Y = fVar.f4609g;
            } else {
                dVar.Z = fVar.f4609g;
            }
        }
    }

    @Override // u.p
    public final void f() {
        this.f4638c = null;
        this.f4643h.c();
    }

    @Override // u.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f4643h;
        fVar2.f4613k.add(fVar);
        fVar.f4614l.add(fVar2);
    }
}
