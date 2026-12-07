package k;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements v0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f.j f2893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f2894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f2895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f2896d;

    public q0(w0 w0Var) {
        this.f2896d = w0Var;
    }

    @Override // k.v0
    public final int a() {
        return 0;
    }

    @Override // k.v0
    public final boolean b() {
        f.j jVar = this.f2893a;
        if (jVar != null) {
            return jVar.isShowing();
        }
        return false;
    }

    @Override // k.v0
    public final void dismiss() {
        f.j jVar = this.f2893a;
        if (jVar != null) {
            jVar.dismiss();
            this.f2893a = null;
        }
    }

    @Override // k.v0
    public final Drawable e() {
        return null;
    }

    @Override // k.v0
    public final void g(CharSequence charSequence) {
        this.f2895c = charSequence;
    }

    @Override // k.v0
    public final void h(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // k.v0
    public final void i(int i4) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // k.v0
    public final void j(int i4) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // k.v0
    public final void l(int i4) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // k.v0
    public final void m(int i4, int i5) {
        if (this.f2894b == null) {
            return;
        }
        w0 w0Var = this.f2896d;
        f.i iVar = new f.i(w0Var.getPopupContext());
        CharSequence charSequence = this.f2895c;
        if (charSequence != null) {
            iVar.b(charSequence);
        }
        ListAdapter listAdapter = this.f2894b;
        int selectedItemPosition = w0Var.getSelectedItemPosition();
        f.e eVar = (f.e) iVar.f1469b;
        eVar.f1389k = listAdapter;
        eVar.f1390l = this;
        eVar.f1393o = selectedItemPosition;
        eVar.f1392n = true;
        f.j jVarA = iVar.a();
        this.f2893a = jVarA;
        AlertController$RecycleListView alertController$RecycleListView = jVarA.f1472f.f1446f;
        o0.d(alertController$RecycleListView, i4);
        o0.c(alertController$RecycleListView, i5);
        this.f2893a.show();
    }

    @Override // k.v0
    public final int n() {
        return 0;
    }

    @Override // k.v0
    public final CharSequence o() {
        return this.f2895c;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        w0 w0Var = this.f2896d;
        w0Var.setSelection(i4);
        if (w0Var.getOnItemClickListener() != null) {
            w0Var.performItemClick(null, i4, this.f2894b.getItemId(i4));
        }
        dismiss();
    }

    @Override // k.v0
    public final void p(ListAdapter listAdapter) {
        this.f2894b = listAdapter;
    }
}
