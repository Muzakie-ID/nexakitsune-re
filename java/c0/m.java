package c0;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f734b;

    public m(Resources resources, Resources.Theme theme) {
        this.f733a = resources;
        this.f734b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f733a.equals(mVar.f733a) && j0.b.a(this.f734b, mVar.f734b);
    }

    public final int hashCode() {
        return j0.b.b(this.f733a, this.f734b);
    }
}
