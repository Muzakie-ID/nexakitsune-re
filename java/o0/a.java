package o0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3582i;

    public final float a(long j4) {
        long j5 = this.f3578e;
        if (j4 < j5) {
            return 0.0f;
        }
        long j6 = this.f3580g;
        if (j6 < 0 || j4 < j6) {
            return g.b((j4 - j5) / this.f3574a, 0.0f, 1.0f) * 0.5f;
        }
        float f4 = this.f3581h;
        return (g.b((j4 - j6) / this.f3582i, 0.0f, 1.0f) * f4) + (1.0f - f4);
    }
}
