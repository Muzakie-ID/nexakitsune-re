package j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k.n0;
import k.o0;
import k.t0;
import k.t2;
import k.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2356b;

    public /* synthetic */ e(int i4, Object obj) {
        this.f2355a = i4;
        this.f2356b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i4 = this.f2355a;
        Object obj = this.f2356b;
        switch (i4) {
            case 0:
                i iVar = (i) obj;
                if (iVar.b()) {
                    ArrayList arrayList = iVar.f2395i;
                    if (arrayList.size() > 0 && !((h) arrayList.get(0)).f2365a.f2840y) {
                        View view = iVar.f2402p;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((h) it.next()).f2365a.c();
                            }
                        } else {
                            iVar.dismiss();
                        }
                        break;
                    }
                }
                break;
            case 1:
                h0 h0Var = (h0) obj;
                if (h0Var.b()) {
                    t2 t2Var = h0Var.f2375i;
                    if (!t2Var.f2840y) {
                        View view2 = h0Var.f2380n;
                        if (view2 != null && view2.isShown()) {
                            t2Var.c();
                        } else {
                            h0Var.dismiss();
                        }
                    }
                }
                break;
            case 2:
                w0 w0Var = (w0) obj;
                if (!w0Var.getInternalPopup().b()) {
                    w0Var.f2964f.m(o0.b(w0Var), o0.a(w0Var));
                }
                ViewTreeObserver viewTreeObserver = w0Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    n0.a(viewTreeObserver, this);
                }
                break;
            default:
                t0 t0Var = (t0) obj;
                w0 w0Var2 = t0Var.H;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                if (k0.i0.b(w0Var2) && w0Var2.getGlobalVisibleRect(t0Var.F)) {
                    t0Var.s();
                    t0Var.c();
                } else {
                    t0Var.dismiss();
                }
                break;
        }
    }
}
