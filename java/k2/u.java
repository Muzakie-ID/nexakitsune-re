package k2;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class u extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f3341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.material.datepicker.n f3342g;

    public u(n nVar, int i4) {
        super(nVar);
        this.f3340e = R.drawable.design_password_eye;
        this.f3342g = new com.google.android.material.datepicker.n(3, this);
        if (i4 != 0) {
            this.f3340e = i4;
        }
    }

    @Override // k2.o
    public final void b() {
        q();
    }

    @Override // k2.o
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // k2.o
    public final int d() {
        return this.f3340e;
    }

    @Override // k2.o
    public final View.OnClickListener f() {
        return this.f3342g;
    }

    @Override // k2.o
    public final boolean k() {
        return true;
    }

    @Override // k2.o
    public final boolean l() {
        EditText editText = this.f3341f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // k2.o
    public final void m(EditText editText) {
        this.f3341f = editText;
        q();
    }

    @Override // k2.o
    public final void r() {
        EditText editText = this.f3341f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f3341f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // k2.o
    public final void s() {
        EditText editText = this.f3341f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
