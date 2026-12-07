package f1;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1665m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1666n;

    public final void a(int i4) {
        if ((this.f1656d & i4) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i4) + " but it is " + Integer.toBinaryString(this.f1656d));
    }

    public final int b() {
        return this.f1659g ? this.f1654b - this.f1655c : this.f1657e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f1653a + ", mData=null, mItemCount=" + this.f1657e + ", mIsMeasuring=" + this.f1661i + ", mPreviousLayoutItemCount=" + this.f1654b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1655c + ", mStructureChanged=" + this.f1658f + ", mInPreLayout=" + this.f1659g + ", mRunSimpleAnimations=" + this.f1662j + ", mRunPredictiveAnimations=" + this.f1663k + '}';
    }
}
