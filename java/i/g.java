package i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c implements j.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f2192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f2193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f2194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f2195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j.o f2197h;

    @Override // i.c
    public final void a() {
        if (this.f2196g) {
            return;
        }
        this.f2196g = true;
        this.f2194e.d(this);
    }

    @Override // i.c
    public final View b() {
        WeakReference weakReference = this.f2195f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i.c
    public final j.o c() {
        return this.f2197h;
    }

    @Override // i.c
    public final MenuInflater d() {
        return new l(this.f2193d.getContext());
    }

    @Override // i.c
    public final CharSequence e() {
        return this.f2193d.getSubtitle();
    }

    @Override // i.c
    public final CharSequence f() {
        return this.f2193d.getTitle();
    }

    @Override // j.m
    public final void g(j.o oVar) {
        i();
        k.m mVar = this.f2193d.f229d;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // j.m
    public final boolean h(j.o oVar, MenuItem menuItem) {
        return this.f2194e.a(this, menuItem);
    }

    @Override // i.c
    public final void i() {
        this.f2194e.b(this, this.f2197h);
    }

    @Override // i.c
    public final boolean j() {
        return this.f2193d.f244s;
    }

    @Override // i.c
    public final void k(View view) {
        this.f2193d.setCustomView(view);
        this.f2195f = view != null ? new WeakReference(view) : null;
    }

    @Override // i.c
    public final void l(int i4) {
        m(this.f2192c.getString(i4));
    }

    @Override // i.c
    public final void m(CharSequence charSequence) {
        this.f2193d.setSubtitle(charSequence);
    }

    @Override // i.c
    public final void n(int i4) {
        o(this.f2192c.getString(i4));
    }

    @Override // i.c
    public final void o(CharSequence charSequence) {
        this.f2193d.setTitle(charSequence);
    }

    @Override // i.c
    public final void p(boolean z3) {
        this.f2185b = z3;
        this.f2193d.setTitleOptional(z3);
    }
}
