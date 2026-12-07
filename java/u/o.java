package u;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f4630f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f4631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f4634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4635e;

    public final void a(ArrayList arrayList) {
        int size = this.f4631a.size();
        if (this.f4635e != -1 && size > 0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                o oVar = (o) arrayList.get(i4);
                if (this.f4635e == oVar.f4632b) {
                    c(this.f4633c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(r.d dVar, int i4) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f4631a;
        if (arrayList.size() == 0) {
            return 0;
        }
        t.e eVar = (t.e) ((t.d) arrayList.get(0)).T;
        dVar.t();
        eVar.c(dVar, false);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ((t.d) arrayList.get(i5)).c(dVar, false);
        }
        if (i4 == 0 && eVar.f4493z0 > 0) {
            k3.p.a(eVar, dVar, arrayList, 0);
        }
        if (i4 == 1 && eVar.A0 > 0) {
            k3.p.a(eVar, dVar, arrayList, 1);
        }
        try {
            dVar.p();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        this.f4634d = new ArrayList();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            this.f4634d.add(new n(this, (t.d) arrayList.get(i6), dVar, i4));
        }
        if (i4 == 0) {
            iN = r.d.n(eVar.I);
            iN2 = r.d.n(eVar.K);
            dVar.t();
        } else {
            iN = r.d.n(eVar.J);
            iN2 = r.d.n(eVar.L);
            dVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i4, o oVar) {
        for (t.d dVar : this.f4631a) {
            ArrayList arrayList = oVar.f4631a;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            int i5 = oVar.f4632b;
            if (i4 == 0) {
                dVar.f4470n0 = i5;
            } else {
                dVar.f4472o0 = i5;
            }
        }
        this.f4635e = oVar.f4632b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i4 = this.f4633c;
        if (i4 == 0) {
            str = "Horizontal";
        } else if (i4 == 1) {
            str = "Vertical";
        } else {
            str = i4 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.f4632b);
        sb.append("] <");
        String string = sb.toString();
        Iterator it = this.f4631a.iterator();
        while (it.hasNext()) {
            string = string + " " + ((t.d) it.next()).f4458h0;
        }
        return x.g(string, " >");
    }
}
