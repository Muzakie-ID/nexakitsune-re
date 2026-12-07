package g2;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2129g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2130h = new ArrayList();

    public v() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f4) {
        float f5 = this.f2127e;
        if (f5 == f4) {
            return;
        }
        float f6 = ((f4 - f5) + 360.0f) % 360.0f;
        if (f6 > 180.0f) {
            return;
        }
        float f7 = this.f2125c;
        float f8 = this.f2126d;
        r rVar = new r(f7, f8, f7, f8);
        rVar.f2116f = this.f2127e;
        rVar.f2117g = f6;
        this.f2130h.add(new p(rVar));
        this.f2127e = f4;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f2129g;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((t) arrayList.get(i4)).a(matrix, path);
        }
    }

    public final void c(float f4, float f5) {
        s sVar = new s();
        sVar.f2118b = f4;
        sVar.f2119c = f5;
        this.f2129g.add(sVar);
        q qVar = new q(sVar, this.f2125c, this.f2126d);
        float fB = qVar.b() + 270.0f;
        float fB2 = qVar.b() + 270.0f;
        a(fB);
        this.f2130h.add(qVar);
        this.f2127e = fB2;
        this.f2125c = f4;
        this.f2126d = f5;
    }

    public final void d(float f4, float f5, float f6) {
        this.f2123a = 0.0f;
        this.f2124b = f4;
        this.f2125c = 0.0f;
        this.f2126d = f4;
        this.f2127e = f5;
        this.f2128f = (f5 + f6) % 360.0f;
        this.f2129g.clear();
        this.f2130h.clear();
    }
}
