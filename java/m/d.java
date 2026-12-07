package m;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f3497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3498d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f3499e;

    public d(g gVar) {
        this.f3499e = gVar;
    }

    @Override // m.f
    public final void a(c cVar) {
        c cVar2 = this.f3497c;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f3496f;
            this.f3497c = cVar3;
            this.f3498d = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3498d) {
            return this.f3499e.f3502c != null;
        }
        c cVar = this.f3497c;
        return (cVar == null || cVar.f3495e == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3498d) {
            this.f3498d = false;
            this.f3497c = this.f3499e.f3502c;
        } else {
            c cVar = this.f3497c;
            this.f3497c = cVar != null ? cVar.f3495e : null;
        }
        return this.f3497c;
    }
}
