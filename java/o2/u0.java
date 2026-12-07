package o2;

import com.nexa_kitsune.EditorEfekPopup;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends d3.h implements c3.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorEfekPopup f3875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(EditorEfekPopup editorEfekPopup) {
        super(2);
        this.f3875d = editorEfekPopup;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        f2 f2Var = (f2) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        g2.j.q(f2Var, "param");
        EditorEfekPopup editorEfekPopup = this.f3875d;
        editorEfekPopup.nativeUpdateParameter(f2Var.f3706a, fFloatValue, editorEfekPopup.f1125p0);
        editorEfekPopup.X();
        return s2.g.f4412a;
    }
}
