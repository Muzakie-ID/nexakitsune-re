package x0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class d extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g2.e f4969b;

    public d(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        g2.e eVar = new g2.e(17);
        super(inputConnection, false);
        this.f4968a = editText;
        this.f4969b = eVar;
        if (v0.l.f4709j != null) {
            v0.l lVarA = v0.l.a();
            if (lVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            lVarA.f4714e.B(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i5) {
        Editable editableText = this.f4968a.getEditableText();
        this.f4969b.getClass();
        return g2.e.e(this, editableText, i4, i5, false) || super.deleteSurroundingText(i4, i5);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i5) {
        Editable editableText = this.f4968a.getEditableText();
        this.f4969b.getClass();
        return g2.e.e(this, editableText, i4, i5, true) || super.deleteSurroundingTextInCodePoints(i4, i5);
    }
}
