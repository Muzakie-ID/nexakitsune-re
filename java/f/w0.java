package f;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends i.c implements j.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j.o f1526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i.b f1527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f1528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f1529g;

    public w0(x0 x0Var, Context context, v vVar) {
        this.f1529g = x0Var;
        this.f1525c = context;
        this.f1527e = vVar;
        j.o oVar = new j.o(context);
        oVar.f2440l = 1;
        this.f1526d = oVar;
        oVar.f2433e = this;
    }

    @Override // i.c
    public final void a() {
        x0 x0Var = this.f1529g;
        if (x0Var.f1538n != this) {
            return;
        }
        if (x0Var.f1545u) {
            x0Var.f1539o = this;
            x0Var.f1540p = this.f1527e;
        } else {
            this.f1527e.d(this);
        }
        this.f1527e = null;
        x0Var.P0(false);
        ActionBarContextView actionBarContextView = x0Var.f1535k;
        if (actionBarContextView.f236k == null) {
            actionBarContextView.e();
        }
        x0Var.f1532h.setHideOnContentScrollEnabled(x0Var.f1550z);
        x0Var.f1538n = null;
    }

    @Override // i.c
    public final View b() {
        WeakReference weakReference = this.f1528f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i.c
    public final j.o c() {
        return this.f1526d;
    }

    @Override // i.c
    public final MenuInflater d() {
        return new i.l(this.f1525c);
    }

    @Override // i.c
    public final CharSequence e() {
        return this.f1529g.f1535k.getSubtitle();
    }

    @Override // i.c
    public final CharSequence f() {
        return this.f1529g.f1535k.getTitle();
    }

    @Override // j.m
    public final void g(j.o oVar) {
        if (this.f1527e == null) {
            return;
        }
        i();
        k.m mVar = this.f1529g.f1535k.f229d;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // j.m
    public final boolean h(j.o oVar, MenuItem menuItem) {
        i.b bVar = this.f1527e;
        if (bVar != null) {
            return bVar.a(this, menuItem);
        }
        return false;
    }

    @Override // i.c
    public final void i() {
        if (this.f1529g.f1538n != this) {
            return;
        }
        j.o oVar = this.f1526d;
        oVar.w();
        try {
            this.f1527e.b(this, oVar);
        } finally {
            oVar.v();
        }
    }

    @Override // i.c
    public final boolean j() {
        return this.f1529g.f1535k.f244s;
    }

    @Override // i.c
    public final void k(View view) {
        this.f1529g.f1535k.setCustomView(view);
        this.f1528f = new WeakReference(view);
    }

    @Override // i.c
    public final void l(int i4) {
        m(this.f1529g.f1530f.getResources().getString(i4));
    }

    @Override // i.c
    public final void m(CharSequence charSequence) {
        this.f1529g.f1535k.setSubtitle(charSequence);
    }

    @Override // i.c
    public final void n(int i4) {
        o(this.f1529g.f1530f.getResources().getString(i4));
    }

    @Override // i.c
    public final void o(CharSequence charSequence) {
        this.f1529g.f1535k.setTitle(charSequence);
    }

    @Override // i.c
    public final void p(boolean z3) {
        this.f2185b = z3;
        this.f1529g.f1535k.setTitleOptional(z3);
    }
}
