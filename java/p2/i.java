package p2;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
public final class i extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f4073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Dialog dialog, int i4) {
        super(0);
        this.f4072d = i4;
        this.f4073e = dialog;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() {
        s2.g gVar = s2.g.f4412a;
        switch (this.f4072d) {
            case 0:
                d();
                break;
            case 1:
                d();
                break;
            case 2:
                d();
                break;
            case 3:
                d();
                break;
            default:
                d();
                break;
        }
        return gVar;
    }

    public final void d() {
        int i4 = this.f4072d;
        Dialog dialog = this.f4073e;
        switch (i4) {
            case 0:
                dialog.dismiss();
                break;
            case 1:
                dialog.dismiss();
                break;
            case 2:
                dialog.dismiss();
                break;
            case 3:
                dialog.dismiss();
                break;
            default:
                dialog.dismiss();
                break;
        }
    }
}
