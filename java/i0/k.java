package i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2271a;

    public k(i iVar) {
        this.f2271a = iVar;
    }

    public abstract boolean a();

    public final boolean b(CharSequence charSequence, int i4) {
        if (charSequence == null || i4 < 0 || charSequence.length() - i4 < 0) {
            throw new IllegalArgumentException();
        }
        j jVar = (j) this.f2271a;
        if (jVar == null) {
            return a();
        }
        int iA = jVar.a(charSequence, i4);
        if (iA == 0) {
            return true;
        }
        if (iA != 1) {
            return a();
        }
        return false;
    }
}
