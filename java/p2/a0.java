package p2;

import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4030e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(AmProjectActivity amProjectActivity, int i4) {
        super(1);
        this.f4029d = i4;
        this.f4030e = amProjectActivity;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        int i4 = this.f4029d;
        s2.g gVar = s2.g.f4412a;
        switch (i4) {
            case 0:
                this.f4030e.G = ((Boolean) obj).booleanValue();
                break;
            default:
                this.f4030e.f1203b0 = false;
                break;
        }
        return gVar;
    }
}
