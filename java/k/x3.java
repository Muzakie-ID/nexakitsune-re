package k;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x3 implements j.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j.o f2984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j.q f2985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2986c;

    public x3(Toolbar toolbar) {
        this.f2986c = toolbar;
    }

    @Override // j.c0
    public final void a(j.o oVar, boolean z3) {
    }

    @Override // j.c0
    public final boolean d(j.q qVar) {
        Toolbar toolbar = this.f2986c;
        toolbar.c();
        ViewParent parent = toolbar.f326h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f326h);
            }
            toolbar.addView(toolbar.f326h);
        }
        View actionView = qVar.getActionView();
        toolbar.f327i = actionView;
        this.f2985b = qVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f327i);
            }
            y3 y3VarH = Toolbar.h();
            y3VarH.f1357a = (toolbar.f332n & 112) | 8388611;
            y3VarH.f2993b = 2;
            toolbar.f327i.setLayoutParams(y3VarH);
            toolbar.addView(toolbar.f327i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((y3) childAt.getLayoutParams()).f2993b != 2 && childAt != toolbar.f319a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        qVar.C = true;
        qVar.f2469n.p(false);
        KeyEvent.Callback callback = toolbar.f327i;
        if (callback instanceof i.d) {
            ((i.d) callback).b();
        }
        toolbar.v();
        return true;
    }

    @Override // j.c0
    public final void e() {
        if (this.f2985b != null) {
            j.o oVar = this.f2984a;
            if (oVar != null) {
                int size = oVar.f2434f.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (this.f2984a.getItem(i4) == this.f2985b) {
                        return;
                    }
                }
            }
            i(this.f2985b);
        }
    }

    @Override // j.c0
    public final void g(Context context, j.o oVar) {
        j.q qVar;
        j.o oVar2 = this.f2984a;
        if (oVar2 != null && (qVar = this.f2985b) != null) {
            oVar2.d(qVar);
        }
        this.f2984a = oVar;
    }

    @Override // j.c0
    public final boolean h() {
        return false;
    }

    @Override // j.c0
    public final boolean i(j.q qVar) {
        Toolbar toolbar = this.f2986c;
        KeyEvent.Callback callback = toolbar.f327i;
        if (callback instanceof i.d) {
            ((i.d) callback).e();
        }
        toolbar.removeView(toolbar.f327i);
        toolbar.removeView(toolbar.f326h);
        toolbar.f327i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f2985b = null;
        toolbar.requestLayout();
        qVar.C = false;
        qVar.f2469n.p(false);
        toolbar.v();
        return true;
    }

    @Override // j.c0
    public final boolean k(j.i0 i0Var) {
        return false;
    }
}
