package k3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d3.h implements c3.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f3384e = new h(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f3385f = new h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4) {
        super(2);
        this.f3386d = i4;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        switch (this.f3386d) {
            case 0:
                return ((v2.j) obj).g((v2.h) obj2);
            default:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
        }
    }
}
