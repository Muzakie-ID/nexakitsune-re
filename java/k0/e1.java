package k0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends x2.h implements c3.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f3051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(View view, v2.e eVar) {
        super(eVar);
        this.f3051g = view;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        e1 e1Var = new e1(this.f3051g, eVar);
        e1Var.f3050f = obj;
        return e1Var;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((e1) a((i3.e) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3049e;
        View view = this.f3051g;
        if (i4 == 0) {
            e2.a.m0(obj);
            i3.e eVar = (i3.e) this.f3050f;
            this.f3050f = eVar;
            this.f3049e = 1;
            eVar.f2297d = view;
            eVar.f2296c = 3;
            eVar.f2299f = this;
            return aVar;
        }
        if (i4 == 1) {
            i3.e eVar2 = (i3.e) this.f3050f;
            e2.a.m0(obj);
            if (view instanceof ViewGroup) {
                b1 b1Var = new b1(2, new c1((ViewGroup) view, null));
                this.f3050f = null;
                this.f3049e = 2;
                if (eVar2.b(b1Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return s2.g.f4412a;
    }
}
