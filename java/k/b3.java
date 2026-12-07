package k;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b3 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2639b;

    public /* synthetic */ b3(ViewGroup viewGroup, int i4) {
        this.f2638a = i4;
        this.f2639b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f2638a) {
            case 0:
                break;
            default:
                TextInputLayout textInputLayout = (TextInputLayout) this.f2639b;
                textInputLayout.u(!textInputLayout.f1040z0, false);
                if (textInputLayout.f1009k) {
                    textInputLayout.n(editable);
                }
                if (textInputLayout.f1025s) {
                    textInputLayout.v(editable);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        switch (this.f2638a) {
            case 0:
                SearchView searchView = (SearchView) this.f2639b;
                Editable text = searchView.f304p.getText();
                searchView.V = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.x(!zIsEmpty);
                int i7 = 8;
                if (searchView.U && !searchView.N && zIsEmpty) {
                    searchView.f309u.setVisibility(8);
                    i7 = 0;
                }
                searchView.f311w.setVisibility(i7);
                searchView.t();
                searchView.w();
                charSequence.toString();
                searchView.getClass();
                break;
        }
    }
}
