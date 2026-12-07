package v0;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import f.r0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile s f4703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i.h f4704d;

    public final CharSequence A(CharSequence charSequence, int i4, int i5, boolean z3) {
        d0 d0Var;
        int iCharCount;
        z[] zVarArr;
        s sVar = this.f4703c;
        sVar.getClass();
        boolean z4 = charSequence instanceof y;
        if (z4) {
            ((y) charSequence).a();
        }
        if (!z4) {
            try {
                d0Var = charSequence instanceof Spannable ? new d0((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i4 + (-1), i5 + 1, z.class) > i5) ? null : new d0(charSequence);
            } finally {
                if (z4) {
                    ((y) charSequence).b();
                }
            }
        }
        if (d0Var != null && (zVarArr = (z[]) d0Var.f4699d.getSpans(i4, i5, z.class)) != null && zVarArr.length > 0) {
            for (z zVar : zVarArr) {
                int spanStart = d0Var.f4699d.getSpanStart(zVar);
                int spanEnd = d0Var.f4699d.getSpanEnd(zVar);
                if (spanStart != i5) {
                    d0Var.removeSpan(zVar);
                }
                i4 = Math.min(spanStart, i4);
                i5 = Math.max(spanEnd, i5);
            }
        }
        if (i4 != i5 && i4 < charSequence.length()) {
            r rVar = new r((w) sVar.f4736b.f2201c);
            int iCodePointAt = Character.codePointAt(charSequence, i4);
            int i6 = 0;
            d0 d0Var2 = d0Var;
            loop1: while (true) {
                iCharCount = i4;
                while (true) {
                    if (i4 >= i5 || i6 >= Integer.MAX_VALUE) {
                        break loop1;
                    }
                    int iA = rVar.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i5) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i4 = iCharCount;
                    } else if (iA == 2) {
                        i4 += Character.charCount(iCodePointAt);
                        if (i4 < i5) {
                            iCodePointAt = Character.codePointAt(charSequence, i4);
                        }
                    } else if (iA != 3) {
                    }
                }
                if (z3 || !sVar.b(charSequence, iCharCount, i4, rVar.f4732d.f4751b)) {
                    if (d0Var2 == null) {
                        d0Var2 = new d0((Spannable) new SpannableString(charSequence));
                    }
                    q qVar = rVar.f4732d.f4751b;
                    sVar.f4735a.getClass();
                    d0Var2.setSpan(new z(qVar), iCharCount, i4, 33);
                    i6++;
                }
            }
            if (rVar.f4729a == 2 && rVar.f4731c.f4751b != null && ((rVar.f4734f > 1 || rVar.c()) && i6 < Integer.MAX_VALUE && (z3 || !sVar.b(charSequence, iCharCount, i4, rVar.f4731c.f4751b)))) {
                if (d0Var2 == null) {
                    d0Var2 = new d0(charSequence);
                }
                q qVar2 = rVar.f4731c.f4751b;
                sVar.f4735a.getClass();
                d0Var2.setSpan(new z(qVar2), iCharCount, i4, 33);
            }
            if (d0Var2 != null) {
                return d0Var2.f4699d;
            }
            if (!z4) {
                return charSequence;
            }
        } else if (!z4) {
            return charSequence;
        }
        return charSequence;
    }

    public final void B(EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        w0.b bVar = (w0.b) this.f4704d.f2199a;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? bVar.f4949b.getInt(iA + bVar.f4948a) : 0);
        Bundle bundle2 = editorInfo.extras;
        ((l) this.f1508b).getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }

    public final void z() {
        try {
            ((l) this.f1508b).f4715f.a(new f(this));
        } catch (Throwable th) {
            ((l) this.f1508b).d(th);
        }
    }
}
