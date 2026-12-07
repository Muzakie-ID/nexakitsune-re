package v0;

import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2.e f4735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.h f4736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f4737c;

    public s(i.h hVar, g2.e eVar, e eVar2) {
        this.f4735a = eVar;
        this.f4736b = hVar;
        this.f4737c = eVar2;
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z3) {
        z[] zVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (zVarArr = (z[]) editable.getSpans(selectionStart, selectionEnd, z.class)) != null && zVarArr.length > 0) {
            for (z zVar : zVarArr) {
                int spanStart = editable.getSpanStart(zVar);
                int spanEnd = editable.getSpanEnd(zVar);
                if ((z3 && spanStart == selectionStart) || ((!z3 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(CharSequence charSequence, int i4, int i5, q qVar) {
        if (qVar.f4728c == 0) {
            i iVar = this.f4737c;
            w0.a aVarC = qVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                aVarC.f4949b.getShort(iA + aVarC.f4948a);
            }
            e eVar = (e) iVar;
            eVar.getClass();
            ThreadLocal threadLocal = e.f4700b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i4 < i5) {
                sb.append(charSequence.charAt(i4));
                i4++;
            }
            TextPaint textPaint = eVar.f4701a;
            String string = sb.toString();
            int i6 = d0.e.f1217a;
            qVar.f4728c = d0.d.a(textPaint, string) ? 2 : 1;
        }
        return qVar.f4728c == 2;
    }
}
