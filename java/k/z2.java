package k;

/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3011h;

    public final void a(int i4, int i5) {
        this.f3006c = i4;
        this.f3007d = i5;
        this.f3011h = true;
        if (this.f3010g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f3004a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f3005b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f3004a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f3005b = i5;
        }
    }
}
