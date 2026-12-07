package j;

import androidx.appcompat.view.menu.ActionMenuItemView;
import k.d2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ActionMenuItemView f2351j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f2351j = actionMenuItemView;
    }

    @Override // k.d2
    public final g0 b() {
        k.h hVar;
        c cVar = this.f2351j.f192m;
        if (cVar == null || (hVar = ((k.i) cVar).f2754a.f2803t) == null) {
            return null;
        }
        return hVar.a();
    }

    @Override // k.d2
    public final boolean c() {
        g0 g0VarB;
        ActionMenuItemView actionMenuItemView = this.f2351j;
        n nVar = actionMenuItemView.f190k;
        return nVar != null && nVar.d(actionMenuItemView.f187h) && (g0VarB = b()) != null && g0VarB.b();
    }
}
