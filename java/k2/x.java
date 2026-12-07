package k2;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import k.i1;

/* JADX INFO: loaded from: classes.dex */
public final class x extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputLayout f3354d;

    public x(TextInputLayout textInputLayout) {
        this.f3354d = textInputLayout;
    }

    @Override // k0.c
    public final void d(View view, l0.q qVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f3354d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean z3 = !zIsEmpty;
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(hint);
        boolean z6 = !textInputLayout.f1028t0;
        boolean z7 = !TextUtils.isEmpty(error);
        if (!z7 && TextUtils.isEmpty(counterOverflowDescription)) {
            z4 = false;
        }
        String string = z5 ? hint.toString() : "";
        v vVar = textInputLayout.f991b;
        i1 i1Var = vVar.f3344b;
        if (i1Var.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(i1Var);
            accessibilityNodeInfo.setTraversalAfter(i1Var);
        } else {
            accessibilityNodeInfo.setTraversalAfter(vVar.f3346d);
        }
        if (z3) {
            qVar.k(text);
        } else if (!TextUtils.isEmpty(string)) {
            qVar.k(string);
            if (z6 && placeholderText != null) {
                qVar.k(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            qVar.k(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 26) {
                qVar.j(string);
            } else {
                if (z3) {
                    string = ((Object) text) + ", " + string;
                }
                qVar.k(string);
            }
            if (i4 >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                qVar.h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z4) {
            if (!z7) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        i1 i1Var2 = textInputLayout.f1007j.f3327y;
        if (i1Var2 != null) {
            accessibilityNodeInfo.setLabelFor(i1Var2);
        }
        textInputLayout.f993c.b().n(qVar);
    }

    @Override // k0.c
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.f3354d.f993c.b().o(accessibilityEvent);
    }
}
