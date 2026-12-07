package b3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, File file) {
        super(file);
        g2.j.q(file, "rootDir");
        this.f664e = gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        if (r0.length == 0) goto L22;
     */
    @Override // b3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File a() {
        /*
            r5 = this;
            boolean r0 = r5.f661b
            java.io.File r1 = r5.f669a
            b3.g r2 = r5.f664e
            if (r0 != 0) goto L11
            b3.i r0 = r2.f668f
            r0.getClass()
            r0 = 1
            r5.f661b = r0
            return r1
        L11:
            java.io.File[] r0 = r5.f662c
            r3 = 0
            if (r0 == 0) goto L25
            int r4 = r5.f663d
            g2.j.n(r0)
            int r0 = r0.length
            if (r4 >= r0) goto L1f
            goto L25
        L1f:
            b3.i r0 = r2.f668f
            r0.getClass()
            return r3
        L25:
            java.io.File[] r0 = r5.f662c
            if (r0 != 0) goto L46
            java.io.File[] r0 = r1.listFiles()
            r5.f662c = r0
            if (r0 != 0) goto L36
            b3.i r0 = r2.f668f
            r0.getClass()
        L36:
            java.io.File[] r0 = r5.f662c
            if (r0 == 0) goto L40
            g2.j.n(r0)
            int r0 = r0.length
            if (r0 != 0) goto L46
        L40:
            b3.i r0 = r2.f668f
            r0.getClass()
            return r3
        L46:
            java.io.File[] r0 = r5.f662c
            g2.j.n(r0)
            int r1 = r5.f663d
            int r2 = r1 + 1
            r5.f663d = r2
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.f.a():java.io.File");
    }
}
