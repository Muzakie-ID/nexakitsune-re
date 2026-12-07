package g0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f2001a;

    public j(Object obj) {
        this.f2001a = android.net.a.j(obj);
    }

    @Override // g0.i
    public final String a() {
        return this.f2001a.toLanguageTags();
    }

    @Override // g0.i
    public final Object b() {
        return this.f2001a;
    }

    public final boolean equals(Object obj) {
        return this.f2001a.equals(((i) obj).b());
    }

    @Override // g0.i
    public final Locale get(int i4) {
        return this.f2001a.get(i4);
    }

    public final int hashCode() {
        return this.f2001a.hashCode();
    }

    @Override // g0.i
    public final boolean isEmpty() {
        return this.f2001a.isEmpty();
    }

    @Override // g0.i
    public final int size() {
        return this.f2001a.size();
    }

    public final String toString() {
        return this.f2001a.toString();
    }
}
