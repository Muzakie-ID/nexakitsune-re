package v2;

import c3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f4765d;

    public b(i iVar, k3.i iVar2) {
        g2.j.q(iVar, "baseKey");
        this.f4764c = iVar2;
        this.f4765d = iVar instanceof b ? ((b) iVar).f4765d : iVar;
    }
}
