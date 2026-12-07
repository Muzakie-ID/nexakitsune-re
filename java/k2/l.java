package k2;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f3268a;

    public l(n nVar) {
        this.f3268a = nVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f3268a.b().a();
    }

    @Override // a2.k, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        this.f3268a.b().b();
    }
}
