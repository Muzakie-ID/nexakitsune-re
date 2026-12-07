package x0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class k implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f4981a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f4983c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4982b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4984d = true;

    public k(EditText editText) {
        this.f4981a = editText;
    }

    public static void a(EditText editText, int i4) {
        int length;
        if (i4 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            v0.l lVarA = v0.l.a();
            if (editableText == null) {
                length = 0;
            } else {
                lVarA.getClass();
                length = editableText.length();
            }
            lVarA.f(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        EditText editText = this.f4981a;
        if (editText.isInEditMode() || !this.f4984d) {
            return;
        }
        if ((this.f4982b || v0.l.f4709j != null) && i5 <= i6 && (charSequence instanceof Spannable)) {
            int iB = v0.l.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    v0.l.a().f(i4, i6 + i4, (Spannable) charSequence);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            v0.l lVarA = v0.l.a();
            if (this.f4983c == null) {
                this.f4983c = new j(editText);
            }
            lVarA.g(this.f4983c);
        }
    }
}
