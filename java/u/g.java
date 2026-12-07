package u;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4615m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof k) {
            this.f4607e = 2;
        } else {
            this.f4607e = 3;
        }
    }

    @Override // u.f
    public final void d(int i4) {
        if (this.f4612j) {
            return;
        }
        this.f4612j = true;
        this.f4609g = i4;
        for (d dVar : this.f4613k) {
            dVar.a(dVar);
        }
    }
}
