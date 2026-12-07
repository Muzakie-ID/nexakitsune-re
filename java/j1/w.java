package j1;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public class w extends r {
    public int B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList f2581z = new ArrayList();
    public boolean A = true;
    public boolean C = false;
    public int D = 0;

    @Override // j1.r
    public final void A(g2.j jVar) {
        this.f2573u = jVar;
        this.D |= 8;
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).A(jVar);
        }
    }

    @Override // j1.r
    public final void B(TimeInterpolator timeInterpolator) {
        this.D |= 1;
        ArrayList arrayList = this.f2581z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((r) this.f2581z.get(i4)).B(timeInterpolator);
            }
        }
        this.f2558f = timeInterpolator;
    }

    @Override // j1.r
    public final void C(a2.f fVar) {
        super.C(fVar);
        this.D |= 4;
        if (this.f2581z != null) {
            for (int i4 = 0; i4 < this.f2581z.size(); i4++) {
                ((r) this.f2581z.get(i4)).C(fVar);
            }
        }
    }

    @Override // j1.r
    public final void D() {
        this.D |= 2;
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).D();
        }
    }

    @Override // j1.r
    public final void E(long j4) {
        this.f2556d = j4;
    }

    @Override // j1.r
    public final String G(String str) {
        String strG = super.G(str);
        for (int i4 = 0; i4 < this.f2581z.size(); i4++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append(((r) this.f2581z.get(i4)).G(str + "  "));
            strG = sb.toString();
        }
        return strG;
    }

    public final void H(r rVar) {
        this.f2581z.add(rVar);
        rVar.f2563k = this;
        long j4 = this.f2557e;
        if (j4 >= 0) {
            rVar.z(j4);
        }
        if ((this.D & 1) != 0) {
            rVar.B(this.f2558f);
        }
        if ((this.D & 2) != 0) {
            rVar.D();
        }
        if ((this.D & 4) != 0) {
            rVar.C(this.f2574v);
        }
        if ((this.D & 8) != 0) {
            rVar.A(this.f2573u);
        }
    }

    @Override // j1.r
    public final void a(q qVar) {
        super.a(qVar);
    }

    @Override // j1.r
    public final void b(View view) {
        for (int i4 = 0; i4 < this.f2581z.size(); i4++) {
            ((r) this.f2581z.get(i4)).b(view);
        }
        this.f2560h.add(view);
    }

    @Override // j1.r
    public final void d(y yVar) {
        if (s(yVar.f2586b)) {
            for (r rVar : this.f2581z) {
                if (rVar.s(yVar.f2586b)) {
                    rVar.d(yVar);
                    yVar.f2587c.add(rVar);
                }
            }
        }
    }

    @Override // j1.r
    public final void f(y yVar) {
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).f(yVar);
        }
    }

    @Override // j1.r
    public final void g(y yVar) {
        if (s(yVar.f2586b)) {
            for (r rVar : this.f2581z) {
                if (rVar.s(yVar.f2586b)) {
                    rVar.g(yVar);
                    yVar.f2587c.add(rVar);
                }
            }
        }
    }

    @Override // j1.r
    /* JADX INFO: renamed from: j */
    public final r clone() {
        w wVar = (w) super.clone();
        wVar.f2581z = new ArrayList();
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            r rVarClone = ((r) this.f2581z.get(i4)).clone();
            wVar.f2581z.add(rVarClone);
            rVarClone.f2563k = wVar;
        }
        return wVar;
    }

    @Override // j1.r
    public final void l(ViewGroup viewGroup, i.h hVar, i.h hVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j4 = this.f2556d;
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            r rVar = (r) this.f2581z.get(i4);
            if (j4 > 0 && (this.A || i4 == 0)) {
                long j5 = rVar.f2556d;
                if (j5 > 0) {
                    rVar.E(j5 + j4);
                } else {
                    rVar.E(j4);
                }
            }
            rVar.l(viewGroup, hVar, hVar2, arrayList, arrayList2);
        }
    }

    @Override // j1.r
    public final void u(View view) {
        super.u(view);
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).u(view);
        }
    }

    @Override // j1.r
    public final void v(q qVar) {
        super.v(qVar);
    }

    @Override // j1.r
    public final void w(View view) {
        for (int i4 = 0; i4 < this.f2581z.size(); i4++) {
            ((r) this.f2581z.get(i4)).w(view);
        }
        this.f2560h.remove(view);
    }

    @Override // j1.r
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.f2581z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).x(viewGroup);
        }
    }

    @Override // j1.r
    public final void y() {
        if (this.f2581z.isEmpty()) {
            F();
            m();
            return;
        }
        v vVar = new v();
        vVar.f2580a = this;
        Iterator it = this.f2581z.iterator();
        while (it.hasNext()) {
            ((r) it.next()).a(vVar);
        }
        this.B = this.f2581z.size();
        if (this.A) {
            Iterator it2 = this.f2581z.iterator();
            while (it2.hasNext()) {
                ((r) it2.next()).y();
            }
            return;
        }
        for (int i4 = 1; i4 < this.f2581z.size(); i4++) {
            ((r) this.f2581z.get(i4 - 1)).a(new h(this, 2, (r) this.f2581z.get(i4)));
        }
        r rVar = (r) this.f2581z.get(0);
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // j1.r
    public final void z(long j4) {
        ArrayList arrayList;
        this.f2557e = j4;
        if (j4 < 0 || (arrayList = this.f2581z) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r) this.f2581z.get(i4)).z(j4);
        }
    }
}
