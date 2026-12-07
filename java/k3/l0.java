package k3;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends CancellationException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient k0 f3398c;

    public l0(String str, Throwable th, k0 k0Var) {
        super(str);
        this.f3398c = k0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l0) {
                l0 l0Var = (l0) obj;
                if (!g2.j.d(l0Var.getMessage(), getMessage()) || !g2.j.d(l0Var.f3398c, this.f3398c) || !g2.j.d(l0Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        g2.j.n(message);
        int iHashCode = (this.f3398c.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f3398c;
    }
}
