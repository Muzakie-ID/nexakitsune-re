package k2;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f3293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f3294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f3296d;

    public o(n nVar) {
        this.f3293a = nVar.f3271a;
        this.f3294b = nVar;
        this.f3295c = nVar.getContext();
        this.f3296d = nVar.f3277g;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public l0.d h() {
        return null;
    }

    public boolean i(int i4) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof k;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(l0.q qVar) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z3) {
    }

    public final void q() {
        this.f3294b.f(false);
    }

    public abstract void r();

    public void s() {
    }
}
