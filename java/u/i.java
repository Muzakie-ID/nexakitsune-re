package u;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p {
    @Override // u.d
    public final void a(d dVar) {
        f fVar = this.f4643h;
        if (fVar.f4605c && !fVar.f4612j) {
            fVar.d((int) ((((f) fVar.f4614l.get(0)).f4609g * ((t.h) this.f4637b).f4522q0) + 0.5f));
        }
    }

    @Override // u.p
    public final void d() {
        t.d dVar = this.f4637b;
        t.h hVar = (t.h) dVar;
        int i4 = hVar.f4523r0;
        int i5 = hVar.f4524s0;
        int i6 = hVar.f4526u0;
        f fVar = this.f4643h;
        if (i6 == 1) {
            if (i4 != -1) {
                fVar.f4614l.add(dVar.T.f4449d.f4643h);
                this.f4637b.T.f4449d.f4643h.f4613k.add(fVar);
                fVar.f4608f = i4;
            } else if (i5 != -1) {
                fVar.f4614l.add(dVar.T.f4449d.f4644i);
                this.f4637b.T.f4449d.f4644i.f4613k.add(fVar);
                fVar.f4608f = -i5;
            } else {
                fVar.f4604b = true;
                fVar.f4614l.add(dVar.T.f4449d.f4644i);
                this.f4637b.T.f4449d.f4644i.f4613k.add(fVar);
            }
            m(this.f4637b.f4449d.f4643h);
            m(this.f4637b.f4449d.f4644i);
            return;
        }
        if (i4 != -1) {
            fVar.f4614l.add(dVar.T.f4451e.f4643h);
            this.f4637b.T.f4451e.f4643h.f4613k.add(fVar);
            fVar.f4608f = i4;
        } else if (i5 != -1) {
            fVar.f4614l.add(dVar.T.f4451e.f4644i);
            this.f4637b.T.f4451e.f4644i.f4613k.add(fVar);
            fVar.f4608f = -i5;
        } else {
            fVar.f4604b = true;
            fVar.f4614l.add(dVar.T.f4451e.f4644i);
            this.f4637b.T.f4451e.f4644i.f4613k.add(fVar);
        }
        m(this.f4637b.f4451e.f4643h);
        m(this.f4637b.f4451e.f4644i);
    }

    @Override // u.p
    public final void e() {
        t.d dVar = this.f4637b;
        int i4 = ((t.h) dVar).f4526u0;
        f fVar = this.f4643h;
        if (i4 == 1) {
            dVar.Y = fVar.f4609g;
        } else {
            dVar.Z = fVar.f4609g;
        }
    }

    @Override // u.p
    public final void f() {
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
