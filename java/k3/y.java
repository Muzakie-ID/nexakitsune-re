package k3;

/* JADX INFO: loaded from: classes.dex */
public final class y implements h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3442c;

    public y(boolean z3) {
        this.f3442c = z3;
    }

    @Override // k3.h0
    public final boolean a() {
        return this.f3442c;
    }

    @Override // k3.h0
    public final u0 getList() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f3442c ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
