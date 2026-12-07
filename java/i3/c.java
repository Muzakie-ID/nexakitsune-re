package i3;

import c3.l;
import java.util.Iterator;
import o2.w0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f2294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2295c;

    public c(j3.c cVar, w0 w0Var) {
        this.f2293a = 1;
        this.f2295c = cVar;
        this.f2294b = w0Var;
    }

    @Override // i3.d
    public final Iterator iterator() {
        switch (this.f2293a) {
            case 0:
                return new b(this);
            default:
                return new i(this);
        }
    }

    public c(j3.f fVar) {
        j3.g gVar = j3.g.f2609k;
        this.f2293a = 0;
        this.f2295c = fVar;
        this.f2294b = gVar;
    }
}
