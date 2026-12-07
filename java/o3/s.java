package o3;

import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
public final class s extends d3.h implements c3.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f3955e = new s(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f3956f = new s(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f3957g = new s(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i4) {
        super(2);
        this.f3958d = i4;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        switch (this.f3958d) {
            case 0:
                return obj;
            case 1:
                x.q(obj);
                return null;
            default:
                return (u) obj;
        }
    }
}
