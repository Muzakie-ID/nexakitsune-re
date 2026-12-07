package x0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import v0.s;

/* JADX INFO: loaded from: classes.dex */
public final class g implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g2.e f4975b;

    public g(KeyListener keyListener) {
        g2.e eVar = new g2.e(18);
        this.f4974a = keyListener;
        this.f4975b = eVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i4) {
        this.f4974a.clearMetaKeyState(view, editable, i4);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f4974a.getInputType();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i4, KeyEvent keyEvent) {
        boolean zA;
        this.f4975b.getClass();
        Object obj = v0.l.f4708i;
        if (i4 != 67) {
            if (i4 == 112) {
                zA = s.a(editable, keyEvent, true);
            }
            if (this.f4974a.onKeyDown(view, editable, i4, keyEvent)) {
                return true;
            }
            return false;
        }
        zA = s.a(editable, keyEvent, false);
        if (zA) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        }
        if (this.f4974a.onKeyDown(view, editable, i4, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f4974a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i4, KeyEvent keyEvent) {
        return this.f4974a.onKeyUp(view, editable, i4, keyEvent);
    }
}
