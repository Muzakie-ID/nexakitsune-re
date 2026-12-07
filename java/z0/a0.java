package z0;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5050a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f5051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5052c;

    public a0(b0 b0Var, o0 o0Var) {
        this.f5052c = b0Var;
        this.f5051b = o0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i4 = this.f5050a;
        Object obj = this.f5052c;
        switch (i4) {
            case 0:
                o0 o0Var = this.f5051b;
                r rVar = o0Var.f5192c;
                o0Var.k();
                e1.f((ViewGroup) rVar.E.getParent(), ((b0) obj).f5070a.C()).e();
                break;
            default:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = k0.w0.f3122a;
                k0.j0.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    public a0(o0 o0Var, View view) {
        this.f5051b = o0Var;
        this.f5052c = view;
    }
}
