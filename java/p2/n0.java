package p2;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f4106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f4107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4108g;

    public n0(String str, String str2, List list, String str3, Map map, File file, ArrayList arrayList) {
        g2.j.q(str, "xml");
        g2.j.q(list, "mediaFiles");
        g2.j.q(map, "namaAsli");
        this.f4102a = str;
        this.f4103b = str2;
        this.f4104c = list;
        this.f4105d = str3;
        this.f4106e = map;
        this.f4107f = file;
        this.f4108g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return g2.j.d(this.f4102a, n0Var.f4102a) && g2.j.d(this.f4103b, n0Var.f4103b) && g2.j.d(this.f4104c, n0Var.f4104c) && g2.j.d(this.f4105d, n0Var.f4105d) && g2.j.d(this.f4106e, n0Var.f4106e) && g2.j.d(this.f4107f, n0Var.f4107f) && g2.j.d(this.f4108g, n0Var.f4108g);
    }

    public final int hashCode() {
        int iHashCode = this.f4102a.hashCode() * 31;
        String str = this.f4103b;
        int iHashCode2 = (this.f4106e.hashCode() + ((this.f4105d.hashCode() + ((this.f4104c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        File file = this.f4107f;
        return this.f4108g.hashCode() + ((iHashCode2 + (file != null ? file.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LinkPaket(xml=" + this.f4102a + ", nama=" + this.f4103b + ", mediaFiles=" + this.f4104c + ", manifest=" + this.f4105d + ", namaAsli=" + this.f4106e + ", stagingDir=" + this.f4107f + ", scenes=" + this.f4108g + ")";
    }
}
