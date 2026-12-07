package k;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2655a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2657c;

    public c(ActionBarContextView actionBarContextView, i.c cVar) {
        this.f2657c = actionBarContextView;
        this.f2656b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f2655a;
        Object obj = this.f2656b;
        switch (i4) {
            case 0:
                ((i.c) obj).a();
                break;
            default:
                b4 b4Var = (b4) this.f2657c;
                Window.Callback callback = b4Var.f2650k;
                if (callback != null && b4Var.f2651l) {
                    callback.onMenuItemSelected(0, (j.a) obj);
                    break;
                }
                break;
        }
    }

    public c(b4 b4Var) {
        this.f2657c = b4Var;
        this.f2656b = new j.a(b4Var.f2640a.getContext(), b4Var.f2647h);
    }
}
