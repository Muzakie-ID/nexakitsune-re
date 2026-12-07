package o2;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes.dex */
public final class d2 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f3681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e2 f3682b;

    public d2(f2 f2Var, e2 e2Var) {
        this.f3681a = f2Var;
        this.f3682b = e2Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Float fA0 = j3.k.A0(String.valueOf(editable));
        if (fA0 != null) {
            f2 f2Var = this.f3681a;
            if (fA0.floatValue() == f2Var.f3708c) {
                return;
            }
            f2Var.f3708c = fA0.floatValue();
            this.f3682b.f3695f.e(f2Var, fA0);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }
}
