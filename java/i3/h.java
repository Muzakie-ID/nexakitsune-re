package i3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2300c;

    public h(j3.c cVar) {
        this.f2300c = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2300c.iterator();
    }
}
