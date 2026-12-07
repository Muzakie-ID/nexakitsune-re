package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f482b;

    public b(int i4, Method method) {
        this.f481a = i4;
        this.f482b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f481a == bVar.f481a && this.f482b.getName().equals(bVar.f482b.getName());
    }

    public final int hashCode() {
        return this.f482b.getName().hashCode() + (this.f481a * 31);
    }
}
