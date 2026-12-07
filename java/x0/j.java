package x0;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4980a;

    public j(EditText editText) {
        this.f4980a = new WeakReference(editText);
    }

    @Override // v0.j
    public final void a() {
        k.a((EditText) this.f4980a.get(), 1);
    }
}
