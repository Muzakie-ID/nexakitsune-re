package k2;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f3269a;

    public m(n nVar) {
        this.f3269a = nVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        n nVar = this.f3269a;
        if (nVar.f3289s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = nVar.f3289s;
        l lVar = nVar.f3292v;
        if (editText != null) {
            editText.removeTextChangedListener(lVar);
            if (nVar.f3289s.getOnFocusChangeListener() == nVar.b().e()) {
                nVar.f3289s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        nVar.f3289s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(lVar);
        }
        nVar.b().m(nVar.f3289s);
        nVar.j(nVar.b());
    }
}
