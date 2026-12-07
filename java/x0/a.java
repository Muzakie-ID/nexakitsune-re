package x0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f4962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f4963d;

    public a(EditText editText) {
        super(16);
        this.f4962c = editText;
        k kVar = new k(editText);
        this.f4963d = kVar;
        editText.addTextChangedListener(kVar);
        if (c.f4966b == null) {
            synchronized (c.f4965a) {
                try {
                    if (c.f4966b == null) {
                        c cVar = new c();
                        try {
                            c.f4967c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, c.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        c.f4966b = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(c.f4966b);
    }

    @Override // g2.e
    public final void o(boolean z3) {
        k kVar = this.f4963d;
        if (kVar.f4984d != z3) {
            if (kVar.f4983c != null) {
                v0.l lVarA = v0.l.a();
                j jVar = kVar.f4983c;
                lVarA.getClass();
                d3.g.c(jVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = lVarA.f4710a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    lVarA.f4711b.remove(jVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            kVar.f4984d = z3;
            if (z3) {
                k.a(kVar.f4981a, v0.l.a().b());
            }
        }
    }

    public final KeyListener r(KeyListener keyListener) {
        if (keyListener instanceof g) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new g(keyListener);
    }

    public final InputConnection s(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof d ? inputConnection : new d(this.f4962c, inputConnection, editorInfo);
    }
}
