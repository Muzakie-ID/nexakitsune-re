package a;

/* JADX INFO: loaded from: classes.dex */
public final class v extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f70e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(d0 d0Var, int i4) {
        super(0);
        this.f69d = i4;
        this.f70e = d0Var;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() {
        s2.g gVar = s2.g.f4412a;
        switch (this.f69d) {
            case 0:
                d();
                break;
            case 1:
                d();
                break;
            default:
                d();
                break;
        }
        return gVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v5 java.lang.Object, still in use, count: 2, list:
          (r3v5 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v2 java.lang.Object), (r3v5 java.lang.Object) binds: [B:14:0x002d, B:21:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v5 java.lang.Object) from 0x0026: CHECK_CAST (a.t) (r3v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final void d() {
        /*
            r5 = this;
            int r0 = r5.f69d
            a.d0 r1 = r5.f70e
            switch(r0) {
                case 0: goto L33;
                case 1: goto Lb;
                default: goto L7;
            }
        L7:
            r1.b()
            return
        Lb:
            a.t r0 = r1.f16c
            r2 = 0
            if (r0 != 0) goto L30
            t2.g r0 = r1.f15b
            r0.getClass()
            int r3 = r0.f4567e
            java.util.ListIterator r0 = r0.listIterator(r3)
        L1b:
            boolean r3 = r0.hasPrevious()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r0.previous()
            r4 = r3
            a.t r4 = (a.t) r4
            boolean r4 = r4.f64a
            if (r4 == 0) goto L1b
            goto L2e
        L2d:
            r3 = r2
        L2e:
            a.t r3 = (a.t) r3
        L30:
            r1.f16c = r2
            return
        L33:
            r1.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.v.d():void");
    }
}
