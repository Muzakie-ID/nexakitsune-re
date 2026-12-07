package j;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c0, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f2417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f2418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f2419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f2420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f2421f;

    public k(Context context) {
        this.f2416a = context;
        this.f2417b = LayoutInflater.from(context);
    }

    @Override // j.c0
    public final void a(o oVar, boolean z3) {
        b0 b0Var = this.f2420e;
        if (b0Var != null) {
            b0Var.a(oVar, z3);
        }
    }

    @Override // j.c0
    public final boolean d(q qVar) {
        return false;
    }

    @Override // j.c0
    public final void e() {
        j jVar = this.f2421f;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    @Override // j.c0
    public final void g(Context context, o oVar) {
        if (this.f2416a != null) {
            this.f2416a = context;
            if (this.f2417b == null) {
                this.f2417b = LayoutInflater.from(context);
            }
        }
        this.f2418c = oVar;
        j jVar = this.f2421f;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    @Override // j.c0
    public final boolean h() {
        return false;
    }

    @Override // j.c0
    public final boolean i(q qVar) {
        return false;
    }

    @Override // j.c0
    public final void j(b0 b0Var) {
        this.f2420e = b0Var;
    }

    @Override // j.c0
    public final boolean k(i0 i0Var) {
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        p pVar = new p();
        pVar.f2453a = i0Var;
        Context context = i0Var.f2429a;
        f.i iVar = new f.i(context);
        f.e eVar = (f.e) iVar.f1469b;
        k kVar = new k(eVar.f1379a);
        pVar.f2455c = kVar;
        kVar.f2420e = pVar;
        i0Var.b(kVar, context);
        k kVar2 = pVar.f2455c;
        if (kVar2.f2421f == null) {
            kVar2.f2421f = new j(kVar2);
        }
        eVar.f1389k = kVar2.f2421f;
        eVar.f1390l = pVar;
        View view = i0Var.f2443o;
        if (view != null) {
            eVar.f1383e = view;
        } else {
            eVar.f1381c = i0Var.f2442n;
            iVar.b(i0Var.f2441m);
        }
        eVar.f1387i = pVar;
        f.j jVarA = iVar.a();
        pVar.f2454b = jVarA;
        jVarA.setOnDismissListener(pVar);
        WindowManager.LayoutParams attributes = pVar.f2454b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        pVar.f2454b.show();
        b0 b0Var = this.f2420e;
        if (b0Var == null) {
            return true;
        }
        b0Var.f(i0Var);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        this.f2418c.q(this.f2421f.getItem(i4), this, 0);
    }
}
