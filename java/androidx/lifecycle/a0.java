package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.a f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f479c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f480d;

    public a0(b0 b0Var, d.a aVar) {
        this.f480d = b0Var;
        this.f477a = aVar;
    }

    public final void a(boolean z3) {
        if (z3 == this.f478b) {
            return;
        }
        this.f478b = z3;
        int i4 = z3 ? 1 : -1;
        b0 b0Var = this.f480d;
        int i5 = b0Var.f486c;
        b0Var.f486c = i4 + i5;
        if (!b0Var.f487d) {
            b0Var.f487d = true;
            while (true) {
                try {
                    int i6 = b0Var.f486c;
                    if (i5 == i6) {
                        break;
                    } else {
                        i5 = i6;
                    }
                } catch (Throwable th) {
                    b0Var.f487d = false;
                    throw th;
                }
            }
            b0Var.f487d = false;
        }
        if (this.f478b) {
            b0Var.c(this);
        }
    }
}
