package u;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f4606d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4609g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f4603a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4604b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4605c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4607e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4610h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f4611i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4612j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4613k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4614l = new ArrayList();

    public f(p pVar) {
        this.f4606d = pVar;
    }

    @Override // u.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.f4614l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f4612j) {
                return;
            }
        }
        this.f4605c = true;
        p pVar = this.f4603a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f4604b) {
            this.f4606d.a(this);
            return;
        }
        f fVar = null;
        int i4 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i4++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i4 == 1 && fVar.f4612j) {
            g gVar = this.f4611i;
            if (gVar != null) {
                if (!gVar.f4612j) {
                    return;
                } else {
                    this.f4608f = this.f4610h * gVar.f4609g;
                }
            }
            d(fVar.f4609g + this.f4608f);
        }
        p pVar2 = this.f4603a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(d dVar) {
        this.f4613k.add(dVar);
        if (this.f4612j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f4614l.clear();
        this.f4613k.clear();
        this.f4612j = false;
        this.f4609g = 0;
        this.f4605c = false;
        this.f4604b = false;
    }

    public void d(int i4) {
        if (this.f4612j) {
            return;
        }
        this.f4612j = true;
        this.f4609g = i4;
        for (d dVar : this.f4613k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4606d.f4637b.f4458h0);
        sb.append(":");
        sb.append(x.s(this.f4607e));
        sb.append("(");
        sb.append(this.f4612j ? Integer.valueOf(this.f4609g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f4614l.size());
        sb.append(":d=");
        sb.append(this.f4613k.size());
        sb.append(">");
        return sb.toString();
    }
}
