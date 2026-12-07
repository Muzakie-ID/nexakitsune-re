package z0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class l extends r implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler T;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f5160c0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Dialog f5162e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f5163f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f5164g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f5165h0;
    public final w U = new w(2, this);
    public final i V = new i(this);
    public final j W = new j(this);
    public int X = 0;
    public int Y = 0;
    public boolean Z = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f5158a0 = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f5159b0 = -1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d.a f5161d0 = new d.a(this);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f5166i0 = false;

    @Override // z0.r
    public final void B(Bundle bundle) {
        Bundle bundle2;
        this.C = true;
        if (this.f5162e0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f5162e0.onRestoreInstanceState(bundle2);
    }

    @Override // z0.r
    public final void C(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.C(layoutInflater, viewGroup, bundle);
        if (this.E != null || this.f5162e0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f5162e0.onRestoreInstanceState(bundle2);
    }

    public final void J(boolean z3, boolean z4) {
        if (this.f5164g0) {
            return;
        }
        this.f5164g0 = true;
        this.f5165h0 = false;
        Dialog dialog = this.f5162e0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f5162e0.dismiss();
            if (!z4) {
                if (Looper.myLooper() == this.T.getLooper()) {
                    onDismiss(this.f5162e0);
                } else {
                    this.T.post(this.U);
                }
            }
        }
        this.f5163f0 = true;
        if (this.f5159b0 >= 0) {
            j0 j0VarK = k();
            int i4 = this.f5159b0;
            if (i4 < 0) {
                throw new IllegalArgumentException(androidx.lifecycle.x.f("Bad id: ", i4));
            }
            j0VarK.v(new i0(j0VarK, i4), false);
            this.f5159b0 = -1;
            return;
        }
        a aVar = new a(k());
        j0 j0Var = this.f5243r;
        if (j0Var != null && j0Var != aVar.f5047p) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new q0(3, this));
        if (z3) {
            aVar.d(true);
        } else {
            aVar.d(false);
        }
    }

    public Dialog K() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(F(), this.Y);
    }

    public void L(Dialog dialog, int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // z0.r
    public final g2.j b() {
        return new k(this, new m(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f5163f0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        J(true, true);
    }

    @Override // z0.r
    public final void r(Context context) {
        Object obj;
        super.r(context);
        androidx.lifecycle.b0 b0Var = this.O;
        b0Var.getClass();
        androidx.lifecycle.b0.a("observeForever");
        d.a aVar = this.f5161d0;
        androidx.lifecycle.z zVar = new androidx.lifecycle.z(b0Var, aVar);
        m.g gVar = b0Var.f485b;
        m.c cVarA = gVar.a(aVar);
        if (cVarA != null) {
            obj = cVarA.f3494d;
        } else {
            m.c cVar = new m.c(aVar, zVar);
            gVar.f3505f++;
            m.c cVar2 = gVar.f3503d;
            if (cVar2 == null) {
                gVar.f3502c = cVar;
                gVar.f3503d = cVar;
            } else {
                cVar2.f3495e = cVar;
                cVar.f3496f = cVar2;
                gVar.f3503d = cVar;
            }
            obj = null;
        }
        if (((androidx.lifecycle.a0) obj) == null) {
            zVar.a(true);
        }
        if (this.f5165h0) {
            return;
        }
        this.f5164g0 = false;
    }

    @Override // z0.r
    public void s(Bundle bundle) {
        super.s(bundle);
        this.T = new Handler();
        this.f5158a0 = this.f5248w == 0;
        if (bundle != null) {
            this.X = bundle.getInt("android:style", 0);
            this.Y = bundle.getInt("android:theme", 0);
            this.Z = bundle.getBoolean("android:cancelable", true);
            this.f5158a0 = bundle.getBoolean("android:showsDialog", this.f5158a0);
            this.f5159b0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // z0.r
    public void u() {
        this.C = true;
        Dialog dialog = this.f5162e0;
        if (dialog != null) {
            this.f5163f0 = true;
            dialog.setOnDismissListener(null);
            this.f5162e0.dismiss();
            if (!this.f5164g0) {
                onDismiss(this.f5162e0);
            }
            this.f5162e0 = null;
            this.f5166i0 = false;
        }
    }

    @Override // z0.r
    public final void v() {
        this.C = true;
        if (!this.f5165h0 && !this.f5164g0) {
            this.f5164g0 = true;
        }
        androidx.lifecycle.b0 b0Var = this.O;
        b0Var.getClass();
        androidx.lifecycle.b0.a("removeObserver");
        androidx.lifecycle.a0 a0Var = (androidx.lifecycle.a0) b0Var.f485b.b(this.f5161d0);
        if (a0Var == null) {
            return;
        }
        a0Var.a(false);
    }

    @Override // z0.r
    public final LayoutInflater w(Bundle bundle) {
        LayoutInflater layoutInflaterW = super.w(bundle);
        boolean z3 = this.f5158a0;
        if (!z3 || this.f5160c0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.f5158a0) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return layoutInflaterW;
        }
        if (z3 && !this.f5166i0) {
            try {
                this.f5160c0 = true;
                Dialog dialogK = K();
                this.f5162e0 = dialogK;
                if (this.f5158a0) {
                    L(dialogK, this.X);
                    Context contextI = i();
                    if (contextI instanceof Activity) {
                        this.f5162e0.setOwnerActivity((Activity) contextI);
                    }
                    this.f5162e0.setCancelable(this.Z);
                    this.f5162e0.setOnCancelListener(this.V);
                    this.f5162e0.setOnDismissListener(this.W);
                    this.f5166i0 = true;
                } else {
                    this.f5162e0 = null;
                }
                this.f5160c0 = false;
            } catch (Throwable th) {
                this.f5160c0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f5162e0;
        return dialog != null ? layoutInflaterW.cloneInContext(dialog.getContext()) : layoutInflaterW;
    }

    @Override // z0.r
    public void x(Bundle bundle) {
        Dialog dialog = this.f5162e0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i4 = this.X;
        if (i4 != 0) {
            bundle.putInt("android:style", i4);
        }
        int i5 = this.Y;
        if (i5 != 0) {
            bundle.putInt("android:theme", i5);
        }
        boolean z3 = this.Z;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z4 = this.f5158a0;
        if (!z4) {
            bundle.putBoolean("android:showsDialog", z4);
        }
        int i6 = this.f5159b0;
        if (i6 != -1) {
            bundle.putInt("android:backStackId", i6);
        }
    }

    @Override // z0.r
    public void y() {
        this.C = true;
        Dialog dialog = this.f5162e0;
        if (dialog != null) {
            this.f5163f0 = false;
            dialog.show();
            View decorView = this.f5162e0.getWindow().getDecorView();
            g2.j.q(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // z0.r
    public void z() {
        this.C = true;
        Dialog dialog = this.f5162e0;
        if (dialog != null) {
            dialog.hide();
        }
    }
}
