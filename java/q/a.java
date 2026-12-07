package q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4203c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f4204a;

    static {
        if (g.f4215d) {
            f4203c = null;
            f4202b = null;
        } else {
            f4203c = new a(null, false);
            f4202b = new a(null, true);
        }
    }

    public a(Throwable th, boolean z3) {
        this.f4204a = th;
    }
}
