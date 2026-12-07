package o0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public final class u implements k0.u {
    public final k0.h a(View view, k0.h hVar) {
        CharSequence charSequenceCoerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + hVar);
        }
        if (hVar.f3062a.p() == 2) {
            return hVar;
        }
        k0.g gVar = hVar.f3062a;
        ClipData clipDataB = gVar.b();
        int i4 = gVar.i();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z3 = false;
        for (int i5 = 0; i5 < clipDataB.getItemCount(); i5++) {
            ClipData.Item itemAt = clipDataB.getItemAt(i5);
            if ((i4 & 1) != 0) {
                charSequenceCoerceToStyledText = itemAt.coerceToText(context);
                if (charSequenceCoerceToStyledText instanceof Spanned) {
                    charSequenceCoerceToStyledText = charSequenceCoerceToStyledText.toString();
                }
            } else {
                charSequenceCoerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (charSequenceCoerceToStyledText != null) {
                if (z3) {
                    editable.insert(Selection.getSelectionEnd(editable), ShellUtils.COMMAND_LINE_END);
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceCoerceToStyledText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, iMax2);
                    editable.replace(iMax, iMax2, charSequenceCoerceToStyledText);
                    z3 = true;
                }
            }
        }
        return null;
    }
}
