package f1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1554d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i4 = this.f1551a;
        if (i4 != aVar.f1551a) {
            return false;
        }
        if (i4 == 8 && Math.abs(this.f1554d - this.f1552b) == 1 && this.f1554d == aVar.f1552b && this.f1552b == aVar.f1554d) {
            return true;
        }
        if (this.f1554d != aVar.f1554d || this.f1552b != aVar.f1552b) {
            return false;
        }
        Object obj2 = this.f1553c;
        if (obj2 != null) {
            if (!obj2.equals(aVar.f1553c)) {
                return false;
            }
        } else if (aVar.f1553c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1551a * 31) + this.f1552b) * 31) + this.f1554d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i4 = this.f1551a;
        if (i4 == 1) {
            str = "add";
        } else if (i4 == 2) {
            str = "rm";
        } else if (i4 != 4) {
            str = i4 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f1552b);
        sb.append("c:");
        sb.append(this.f1554d);
        sb.append(",p:");
        sb.append(this.f1553c);
        sb.append("]");
        return sb.toString();
    }
}
