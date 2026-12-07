package k0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends x2.h implements c3.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewGroup f3031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f3032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f3036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3037k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ViewGroup viewGroup, v2.e eVar) {
        super(eVar);
        this.f3037k = viewGroup;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        c1 c1Var = new c1(this.f3037k, eVar);
        c1Var.f3036j = obj;
        return c1Var;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((c1) a((i3.e) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0099 -> B:24:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // x2.a
    public final java.lang.Object h(java.lang.Object r14) {
        /*
            r13 = this;
            w2.a r0 = w2.a.f4952c
            int r1 = r13.f3035i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            int r1 = r13.f3034h
            int r4 = r13.f3033g
            android.view.ViewGroup r5 = r13.f3031e
            java.lang.Object r6 = r13.f3036j
            i3.e r6 = (i3.e) r6
            e2.a.m0(r14)
            r14 = r13
            r8 = r0
            goto L91
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            int r1 = r13.f3034h
            int r4 = r13.f3033g
            android.view.View r5 = r13.f3032f
            android.view.ViewGroup r6 = r13.f3031e
            java.lang.Object r7 = r13.f3036j
            i3.e r7 = (i3.e) r7
            e2.a.m0(r14)
            r14 = r13
            r8 = r0
            goto L6b
        L37:
            e2.a.m0(r14)
            java.lang.Object r14 = r13.f3036j
            i3.e r14 = (i3.e) r14
            android.view.ViewGroup r1 = r13.f3037k
            int r4 = r1.getChildCount()
            r5 = 0
            r6 = r13
            r7 = r0
        L47:
            if (r5 >= r4) goto La3
            android.view.View r8 = r1.getChildAt(r5)
            r6.f3036j = r14
            r6.f3031e = r1
            r6.f3032f = r8
            r6.f3033g = r5
            r6.f3034h = r4
            r6.f3035i = r3
            r14.f2297d = r8
            r9 = 3
            r14.f2296c = r9
            r14.f2299f = r6
            if (r0 != r7) goto L63
            return r7
        L63:
            r11 = r7
            r7 = r14
            r14 = r6
            r6 = r1
            r1 = r4
            r4 = r5
            r5 = r8
            r8 = r11
        L6b:
            boolean r9 = r5 instanceof android.view.ViewGroup
            if (r9 == 0) goto L99
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            k0.c1 r9 = new k0.c1
            r10 = 0
            r9.<init>(r5, r10)
            k0.b1 r5 = new k0.b1
            r5.<init>(r2, r9)
            r14.f3036j = r7
            r14.f3031e = r6
            r14.f3032f = r10
            r14.f3033g = r4
            r14.f3034h = r1
            r14.f3035i = r2
            java.lang.Object r5 = r7.b(r5, r14)
            if (r5 != r8) goto L8f
            return r8
        L8f:
            r5 = r6
            r6 = r7
        L91:
            r7 = r8
            r11 = r6
            r6 = r14
            r14 = r11
            r12 = r5
            r5 = r1
            r1 = r12
            goto L9e
        L99:
            r5 = r1
            r1 = r6
            r6 = r14
            r14 = r7
            r7 = r8
        L9e:
            int r4 = r4 + r3
            r11 = r5
            r5 = r4
            r4 = r11
            goto L47
        La3:
            s2.g r14 = s2.g.f4412a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.c1.h(java.lang.Object):java.lang.Object");
    }
}
