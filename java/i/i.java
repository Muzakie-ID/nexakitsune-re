package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import j.f0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f2204b;

    public i(Context context, c cVar) {
        this.f2203a = context;
        this.f2204b = cVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f2204b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f2204b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new f0(this.f2203a, this.f2204b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f2204b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f2204b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f2204b.f2184a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f2204b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f2204b.f2185b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f2204b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f2204b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f2204b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f2204b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f2204b.f2184a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f2204b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z3) {
        this.f2204b.p(z3);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i4) {
        this.f2204b.l(i4);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i4) {
        this.f2204b.n(i4);
    }
}
