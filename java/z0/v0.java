package z0;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f5280g;

    public v0(x0 x0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f5280g = x0Var;
        this.f5274a = obj;
        this.f5275b = arrayList;
        this.f5276c = obj2;
        this.f5277d = arrayList2;
        this.f5278e = obj3;
        this.f5279f = arrayList3;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        x0 x0Var = this.f5280g;
        Object obj = this.f5274a;
        if (obj != null) {
            x0Var.v(obj, this.f5275b, null);
        }
        Object obj2 = this.f5276c;
        if (obj2 != null) {
            x0Var.v(obj2, this.f5277d, null);
        }
        Object obj3 = this.f5278e;
        if (obj3 != null) {
            x0Var.v(obj3, this.f5279f, null);
        }
    }
}
