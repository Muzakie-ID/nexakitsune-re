package o2;

import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f3724c;

    public h2(String str, String str2, EditText editText) {
        g2.j.q(str, "updateType");
        g2.j.q(str2, "updateKey");
        this.f3722a = str;
        this.f3723b = str2;
        this.f3724c = editText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return g2.j.d(this.f3722a, h2Var.f3722a) && g2.j.d(this.f3723b, h2Var.f3723b) && g2.j.d(this.f3724c, h2Var.f3724c);
    }

    public final int hashCode() {
        return this.f3724c.hashCode() + ((this.f3723b.hashCode() + (this.f3722a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DynamicInput(updateType=" + this.f3722a + ", updateKey=" + this.f3723b + ", editText=" + this.f3724c + ")";
    }
}
