package k3;

/* JADX INFO: loaded from: classes.dex */
public final class i extends d3.h implements c3.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f3388e = new i(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f3389f = new i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i4) {
        super(1);
        this.f3390d = i4;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        switch (this.f3390d) {
            case 0:
                v2.h hVar = (v2.h) obj;
                if (hVar instanceof k) {
                    return (k) hVar;
                }
                return null;
            default:
                v2.h hVar2 = (v2.h) obj;
                if (hVar2 instanceof e0) {
                    return (e0) hVar2;
                }
                return null;
        }
    }
}
