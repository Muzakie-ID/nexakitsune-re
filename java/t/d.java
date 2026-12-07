package t;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.utils.ShellUtils;
import u.m;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final c I;
    public final c J;
    public final c K;
    public final c L;
    public final c M;
    public final c N;
    public final c O;
    public final c P;
    public final c[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public d T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4444a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.c f4445b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4446b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u.c f4447c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4448c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f4450d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f4452e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Object f4454f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f4456g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f4458h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f4460i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4461j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4462j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4463k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final float[] f4464k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4465l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final d[] f4466l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4467m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final d[] f4468m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4469n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4470n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4471o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4472o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4473p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int[] f4474p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f4478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4481w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4482x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4483y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4484z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4443a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u.k f4449d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f4451e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f4453f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4455g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4457h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4459i = -1;

    public d() {
        new HashMap();
        this.f4463k = false;
        this.f4465l = false;
        this.f4467m = false;
        this.f4469n = false;
        this.f4471o = -1;
        this.f4473p = -1;
        this.f4475q = 0;
        this.f4476r = 0;
        this.f4477s = 0;
        this.f4478t = new int[2];
        this.f4479u = 0;
        this.f4480v = 0;
        this.f4481w = 1.0f;
        this.f4482x = 0;
        this.f4483y = 0;
        this.f4484z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        c cVar = new c(this, 2);
        this.I = cVar;
        c cVar2 = new c(this, 3);
        this.J = cVar2;
        c cVar3 = new c(this, 4);
        this.K = cVar3;
        c cVar4 = new c(this, 5);
        this.L = cVar4;
        c cVar5 = new c(this, 6);
        this.M = cVar5;
        c cVar6 = new c(this, 8);
        this.N = cVar6;
        c cVar7 = new c(this, 9);
        this.O = cVar7;
        c cVar8 = new c(this, 7);
        this.P = cVar8;
        this.Q = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.f4474p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.f4444a0 = 0;
        this.f4450d0 = 0.5f;
        this.f4452e0 = 0.5f;
        this.f4456g0 = 0;
        this.f4458h0 = null;
        this.f4460i0 = 0;
        this.f4462j0 = 0;
        this.f4464k0 = new float[]{-1.0f, -1.0f};
        this.f4466l0 = new d[]{null, null};
        this.f4468m0 = new d[]{null, null};
        this.f4470n0 = -1;
        this.f4472o0 = -1;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public static void H(int i4, int i5, String str, StringBuilder sb) {
        if (i4 == i5) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i4);
        sb.append(",\n");
    }

    public static void I(StringBuilder sb, String str, float f4, float f5) {
        if (f4 == f5) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f4);
        sb.append(",\n");
    }

    public static void p(StringBuilder sb, String str, int i4, int i5, int i6, int i7, int i8, float f4) {
        sb.append(str);
        sb.append(" :  {\n");
        H(i4, 0, "      size", sb);
        H(i5, 0, "      min", sb);
        H(i6, Integer.MAX_VALUE, "      max", sb);
        H(i7, 0, "      matchMin", sb);
        H(i8, 0, "      matchDef", sb);
        I(sb, "      matchPercent", f4, 1.0f);
        sb.append("    },\n");
    }

    public static void q(StringBuilder sb, String str, c cVar) {
        if (cVar.f4439f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(cVar.f4439f);
        sb.append("'");
        if (cVar.f4441h != Integer.MIN_VALUE || cVar.f4440g != 0) {
            sb.append(",");
            sb.append(cVar.f4440g);
            if (cVar.f4441h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(cVar.f4441h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        return this.f4455g && this.f4456g0 != 8;
    }

    public boolean B() {
        return this.f4463k || (this.I.f4436c && this.K.f4436c);
    }

    public boolean C() {
        return this.f4465l || (this.J.f4436c && this.L.f4436c);
    }

    public void D() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = 0.0f;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.f4444a0 = 0;
        this.f4446b0 = 0;
        this.f4448c0 = 0;
        this.f4450d0 = 0.5f;
        this.f4452e0 = 0.5f;
        int[] iArr = this.f4474p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f4454f0 = null;
        this.f4456g0 = 0;
        this.f4460i0 = 0;
        this.f4462j0 = 0;
        float[] fArr = this.f4464k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f4471o = -1;
        this.f4473p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f4476r = 0;
        this.f4477s = 0;
        this.f4481w = 1.0f;
        this.f4484z = 1.0f;
        this.f4480v = Integer.MAX_VALUE;
        this.f4483y = Integer.MAX_VALUE;
        this.f4479u = 0;
        this.f4482x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f4453f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f4455g = true;
        int[] iArr3 = this.f4478t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.f4457h = -1;
        this.f4459i = -1;
    }

    public final void E() {
        d dVar = this.T;
        if (dVar != null && (dVar instanceof e)) {
            ((e) dVar).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((c) arrayList.get(i4)).j();
        }
    }

    public final void F() {
        this.f4463k = false;
        this.f4465l = false;
        this.f4467m = false;
        this.f4469n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            c cVar = (c) arrayList.get(i4);
            cVar.f4436c = false;
            cVar.f4435b = 0;
        }
    }

    public void G(i.h hVar) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void J(int i4) {
        this.f4444a0 = i4;
        this.E = i4 > 0;
    }

    public final void K(int i4, int i5) {
        if (this.f4463k) {
            return;
        }
        this.I.l(i4);
        this.K.l(i5);
        this.Y = i4;
        this.U = i5 - i4;
        this.f4463k = true;
    }

    public final void L(int i4, int i5) {
        if (this.f4465l) {
            return;
        }
        this.J.l(i4);
        this.L.l(i5);
        this.Z = i4;
        this.V = i5 - i4;
        if (this.E) {
            this.M.l(i4 + this.f4444a0);
        }
        this.f4465l = true;
    }

    public final void M(int i4) {
        this.V = i4;
        int i5 = this.f4448c0;
        if (i4 < i5) {
            this.V = i5;
        }
    }

    public final void N(int i4) {
        this.f4474p0[0] = i4;
    }

    public final void O(int i4) {
        this.f4474p0[1] = i4;
    }

    public final void P(int i4) {
        this.U = i4;
        int i5 = this.f4446b0;
        if (i4 < i5) {
            this.U = i5;
        }
    }

    public void Q(boolean z3, boolean z4) {
        int i4;
        int i5;
        u.k kVar = this.f4449d;
        boolean z5 = z3 & kVar.f4642g;
        m mVar = this.f4451e;
        boolean z6 = z4 & mVar.f4642g;
        int i6 = kVar.f4643h.f4609g;
        int i7 = mVar.f4643h.f4609g;
        int i8 = kVar.f4644i.f4609g;
        int i9 = mVar.f4644i.f4609g;
        int i10 = i9 - i7;
        if (i8 - i6 < 0 || i10 < 0 || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE) {
            i8 = 0;
            i9 = 0;
            i6 = 0;
            i7 = 0;
        }
        int i11 = i8 - i6;
        int i12 = i9 - i7;
        if (z5) {
            this.Y = i6;
        }
        if (z6) {
            this.Z = i7;
        }
        if (this.f4456g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.f4474p0;
        if (z5) {
            if (iArr[0] == 1 && i11 < (i5 = this.U)) {
                i11 = i5;
            }
            this.U = i11;
            int i13 = this.f4446b0;
            if (i11 < i13) {
                this.U = i13;
            }
        }
        if (z6) {
            if (iArr[1] == 1 && i12 < (i4 = this.V)) {
                i12 = i4;
            }
            this.V = i12;
            int i14 = this.f4448c0;
            if (i12 < i14) {
                this.V = i14;
            }
        }
    }

    public void R(r.d dVar, boolean z3) {
        int i4;
        int i5;
        m mVar;
        u.k kVar;
        c cVar = this.I;
        dVar.getClass();
        int iN = r.d.n(cVar);
        int iN2 = r.d.n(this.J);
        int iN3 = r.d.n(this.K);
        int iN4 = r.d.n(this.L);
        if (z3 && (kVar = this.f4449d) != null) {
            u.f fVar = kVar.f4643h;
            if (fVar.f4612j) {
                u.f fVar2 = kVar.f4644i;
                if (fVar2.f4612j) {
                    iN = fVar.f4609g;
                    iN3 = fVar2.f4609g;
                }
            }
        }
        if (z3 && (mVar = this.f4451e) != null) {
            u.f fVar3 = mVar.f4643h;
            if (fVar3.f4612j) {
                u.f fVar4 = mVar.f4644i;
                if (fVar4.f4612j) {
                    iN2 = fVar3.f4609g;
                    iN4 = fVar4.f4609g;
                }
            }
        }
        int i6 = iN4 - iN2;
        if (iN3 - iN < 0 || i6 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i7 = iN3 - iN;
        int i8 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.f4456g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.f4474p0;
        int i9 = iArr[0];
        if (i9 == 1 && i7 < (i5 = this.U)) {
            i7 = i5;
        }
        if (iArr[1] == 1 && i8 < (i4 = this.V)) {
            i8 = i4;
        }
        this.U = i7;
        this.V = i8;
        int i10 = this.f4448c0;
        if (i8 < i10) {
            this.V = i10;
        }
        int i11 = this.f4446b0;
        if (i7 < i11) {
            this.U = i11;
        }
        int i12 = this.f4480v;
        if (i12 > 0 && i9 == 3) {
            this.U = Math.min(this.U, i12);
        }
        int i13 = this.f4483y;
        if (i13 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i13);
        }
        int i14 = this.U;
        if (i7 != i14) {
            this.f4457h = i14;
        }
        int i15 = this.V;
        if (i8 != i15) {
            this.f4459i = i15;
        }
    }

    public final void b(e eVar, r.d dVar, HashSet hashSet, int i4, boolean z3) {
        if (z3) {
            if (!hashSet.contains(this)) {
                return;
            }
            k.a(eVar, dVar, this);
            hashSet.remove(this);
            c(dVar, eVar.X(64));
        }
        if (i4 == 0) {
            HashSet hashSet2 = this.I.f4434a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).f4437d.b(eVar, dVar, hashSet, i4, true);
                }
            }
            HashSet hashSet3 = this.K.f4434a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).f4437d.b(eVar, dVar, hashSet, i4, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.f4434a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((c) it3.next()).f4437d.b(eVar, dVar, hashSet, i4, true);
            }
        }
        HashSet hashSet5 = this.L.f4434a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((c) it4.next()).f4437d.b(eVar, dVar, hashSet, i4, true);
            }
        }
        HashSet hashSet6 = this.M.f4434a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((c) it5.next()).f4437d.b(eVar, dVar, hashSet, i4, true);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20081. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void c(r.d r63, boolean r64) {
        /*
            Method dump skipped, instruction units count: 2008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t.d.c(r.d, boolean):void");
    }

    public boolean d() {
        return this.f4456g0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x0207  */
    /* JADX WARN: Code duplicated, block: B:130:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:224:0x03af  */
    /* JADX WARN: Code duplicated, block: B:230:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:244:0x0422  */
    /* JADX WARN: Code duplicated, block: B:253:0x0444  */
    /* JADX WARN: Code duplicated, block: B:263:0x045c  */
    /* JADX WARN: Code duplicated, block: B:266:0x0462  */
    /* JADX WARN: Code duplicated, block: B:267:0x0464 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x046a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0473  */
    /* JADX WARN: Code duplicated, block: B:277:0x0477  */
    /* JADX WARN: Code duplicated, block: B:280:0x047d  */
    /* JADX WARN: Code duplicated, block: B:282:0x0481  */
    /* JADX WARN: Code duplicated, block: B:284:0x0485  */
    /* JADX WARN: Code duplicated, block: B:285:0x0487  */
    /* JADX WARN: Code duplicated, block: B:288:0x048f  */
    /* JADX WARN: Code duplicated, block: B:290:0x0495 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x049d  */
    /* JADX WARN: Code duplicated, block: B:295:0x049f  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:300:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:301:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:303:0x04be  */
    /* JADX WARN: Code duplicated, block: B:305:0x04c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:312:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:317:0x04e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:325:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:356:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void e(r.d dVar, boolean z3, boolean z4, boolean z5, boolean z6, r.i iVar, r.i iVar2, int i4, boolean z7, c cVar, c cVar2, int i5, int i6, int i7, int i8, float f4, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i9, int i10, int i11, int i12, float f5, boolean z13) {
        int iMin;
        int i13;
        int i14;
        r.i iVarK;
        r.i iVarK2;
        char c4;
        char c5;
        c cVar3;
        r.i iVar3;
        boolean z14;
        boolean z15;
        boolean z16;
        int i15;
        int i16;
        boolean z17;
        boolean z18;
        boolean z19;
        r.i iVar4;
        boolean z20;
        boolean z21;
        r.i iVar5;
        d dVar2;
        int iMax;
        int i17;
        int iE;
        int i18;
        int iMin2;
        int i19;
        HashSet hashSet;
        int i20;
        boolean z22;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z23;
        boolean z24;
        int i25;
        int i26 = i11;
        int i27 = i12;
        r.i iVarK3 = dVar.k(cVar);
        r.i iVarK4 = dVar.k(cVar2);
        r.i iVarK5 = dVar.k(cVar.f4439f);
        r.i iVarK6 = dVar.k(cVar2.f4439f);
        boolean zH = cVar.h();
        boolean zH2 = cVar2.h();
        boolean zH3 = this.P.h();
        int i28 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i28++;
        }
        int i29 = i28;
        int i30 = z8 ? 3 : i9;
        if (i4 == 0) {
            throw null;
        }
        int i31 = i4 - 1;
        boolean z25 = (i31 == 0 || i31 == 1 || i31 != 2 || i30 == 4) ? false : true;
        int i32 = this.f4457h;
        boolean z26 = z25;
        if (i32 != -1 && z3) {
            this.f4457h = -1;
            i6 = i32;
            z26 = false;
        }
        int i33 = this.f4459i;
        if (i33 == -1 || z3) {
            i33 = i6;
        } else {
            this.f4459i = -1;
            z26 = false;
        }
        int i34 = i33;
        if (this.f4456g0 == 8) {
            iMin = 0;
            z26 = false;
        } else {
            iMin = i34;
        }
        if (z13) {
            if (!zH && !zH2 && !zH3) {
                dVar.d(iVarK3, i5);
            } else if (zH && !zH2) {
                i13 = 8;
                dVar.e(iVarK3, iVarK5, cVar.e(), 8);
            }
            i13 = 8;
        } else {
            i13 = 8;
        }
        if (z26) {
            if (i29 == 2 || z8 || !(i30 == 1 || i30 == 0)) {
                if (i26 == -2) {
                    i26 = iMin;
                }
                if (i27 == -2) {
                    i27 = iMin;
                }
                if (iMin > 0 && i30 != 1) {
                    iMin = 0;
                }
                if (i26 > 0) {
                    dVar.f(iVarK4, iVarK3, i26, 8);
                    iMin = Math.max(iMin, i26);
                }
                if (i27 > 0) {
                    if (!z4 || i30 != 1) {
                        dVar.g(iVarK4, iVarK3, i27, 8);
                    }
                    iMin = Math.min(iMin, i27);
                }
                if (i30 == 1) {
                    if (z4) {
                        dVar.e(iVarK4, iVarK3, iMin, 8);
                    } else if (z10) {
                        dVar.e(iVarK4, iVarK3, iMin, 5);
                        dVar.g(iVarK4, iVarK3, iMin, 8);
                    } else {
                        dVar.e(iVarK4, iVarK3, iMin, 5);
                        dVar.g(iVarK4, iVarK3, iMin, 8);
                    }
                } else if (i30 == 2) {
                    int i35 = cVar.f4438e;
                    if (i35 == 3 || i35 == 5) {
                        iVarK = dVar.k(this.T.j(3));
                        iVarK2 = dVar.k(this.T.j(5));
                    } else {
                        iVarK = dVar.k(this.T.j(2));
                        iVarK2 = dVar.k(this.T.j(4));
                    }
                    r.c cVarL = dVar.l();
                    cVarL.f4274d.d(iVarK4, -1.0f);
                    cVarL.f4274d.d(iVarK3, 1.0f);
                    cVarL.f4274d.d(iVarK2, f5);
                    cVarL.f4274d.d(iVarK, -f5);
                    dVar.c(cVarL);
                    if (z4) {
                        z26 = false;
                    }
                    i14 = i26;
                } else {
                    i29 = i29 == true ? 1 : 0;
                    i14 = i26;
                    z6 = true;
                }
            } else {
                int iMax2 = Math.max(i26, iMin);
                if (i27 > 0) {
                    iMax2 = Math.min(i27, iMax2);
                }
                dVar.e(iVarK4, iVarK3, iMax2, 8);
                z6 = z6;
                i29 = i29 == true ? 1 : 0;
                i14 = i26;
                z26 = false;
            }
            if (z13) {
                c4 = 1;
                c5 = 2;
            } else {
                if (z10) {
                    if (!zH || zH2 || zH3) {
                        if (zH || zH2) {
                            if (zH && zH2) {
                                iVar3 = iVarK6;
                                dVar.e(iVarK4, iVar3, -cVar2.e(), 8);
                                if (z4) {
                                    dVar.f(iVarK3, iVar, 0, 5);
                                    cVar2 = cVar2;
                                    i17 = 5;
                                    iVar5 = iVar3;
                                    iVarK4 = iVarK4;
                                    z6 = z6;
                                }
                                z21 = z4;
                                i25 = i17;
                            } else {
                                iVar3 = iVarK6;
                                if (!zH && zH2) {
                                    d dVar3 = cVar.f4439f.f4437d;
                                    cVar2 = cVar2;
                                    d dVar4 = cVar2.f4439f.f4437d;
                                    d dVar5 = this.T;
                                    int i36 = 6;
                                    if (z26) {
                                        if (i30 == 0) {
                                            if (i27 != 0 || i14 != 0) {
                                                i23 = 5;
                                                i24 = 5;
                                                z23 = true;
                                                z24 = false;
                                                z15 = true;
                                            } else if (iVarK5.f4307h && iVar3.f4307h) {
                                                dVar.e(iVarK3, iVarK5, cVar.e(), 8);
                                                dVar.e(iVarK4, iVar3, -cVar2.e(), 8);
                                                return;
                                            } else {
                                                i23 = 8;
                                                i24 = 8;
                                                z23 = false;
                                                z24 = true;
                                                z15 = false;
                                            }
                                            if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                                i15 = i23;
                                                i30 = i30;
                                                z16 = z23;
                                                z17 = z24;
                                                z14 = true;
                                                i16 = 4;
                                                iVar2 = iVar2;
                                                i36 = 6;
                                            } else {
                                                i15 = i23;
                                                z16 = z23;
                                                z17 = z24;
                                                z14 = true;
                                                i36 = 6;
                                                i16 = i24;
                                                i30 = i30;
                                                iVar2 = iVar2;
                                            }
                                        } else {
                                            if (i30 == 2) {
                                                if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                                    i15 = 5;
                                                } else {
                                                    i30 = i30;
                                                    i36 = 6;
                                                    i15 = 5;
                                                    z14 = true;
                                                    i16 = 5;
                                                }
                                                z15 = true;
                                                z16 = true;
                                                z17 = false;
                                                iVar2 = iVar2;
                                            } else if (i30 == 1) {
                                                i15 = 8;
                                            } else if (i30 == 3) {
                                                i30 = i30;
                                                if (this.A == -1) {
                                                    if (z11) {
                                                        iVar2 = iVar2;
                                                        i15 = 8;
                                                        z14 = true;
                                                        i36 = z4 ? 5 : 4;
                                                    } else {
                                                        iVar2 = iVar2;
                                                        i15 = 8;
                                                        z14 = true;
                                                        i36 = 8;
                                                    }
                                                    i16 = 5;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                } else if (z8) {
                                                    if (i10 != 2) {
                                                        z14 = true;
                                                        if (i10 != 1) {
                                                            i15 = 8;
                                                            i22 = 5;
                                                        }
                                                        i16 = i22;
                                                        z15 = z14;
                                                        z16 = z15;
                                                        z17 = z16;
                                                        i36 = 6;
                                                        iVar2 = iVar2;
                                                    } else {
                                                        z14 = true;
                                                    }
                                                    i15 = 5;
                                                    i22 = 4;
                                                    i16 = i22;
                                                    z15 = z14;
                                                    z16 = z15;
                                                    z17 = z16;
                                                    i36 = 6;
                                                    iVar2 = iVar2;
                                                } else {
                                                    z14 = true;
                                                    if (i27 > 0) {
                                                        iVar2 = iVar2;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i36 = 6;
                                                        i15 = 5;
                                                        i16 = 5;
                                                    } else {
                                                        if (i27 != 0 || i14 != 0) {
                                                            z15 = true;
                                                            z16 = true;
                                                            z17 = true;
                                                            i15 = 5;
                                                        } else if (z11) {
                                                            i15 = (dVar3 == dVar5 || dVar4 == dVar5) ? 5 : 4;
                                                            z15 = true;
                                                            z16 = true;
                                                            z17 = true;
                                                        } else {
                                                            iVar2 = iVar2;
                                                            z15 = true;
                                                            z16 = true;
                                                            z17 = true;
                                                            i36 = 6;
                                                            i15 = 5;
                                                            i16 = 8;
                                                        }
                                                        i16 = 4;
                                                    }
                                                }
                                            } else {
                                                z14 = true;
                                                i15 = 5;
                                                i16 = 4;
                                                z15 = false;
                                                z16 = false;
                                            }
                                            z14 = true;
                                            i16 = 4;
                                            z15 = true;
                                            z16 = true;
                                            z17 = false;
                                            iVar2 = iVar2;
                                        }
                                        if (z15 || iVarK5 != iVar3 || dVar3 == dVar5) {
                                            z18 = z15;
                                            z19 = z14;
                                        } else {
                                            z19 = false;
                                            z18 = false;
                                        }
                                        if (z16) {
                                            if (z26 && !z9 && !z11 && iVarK5 == iVar && iVar3 == iVar2) {
                                                z21 = false;
                                                i21 = 8;
                                                i20 = 8;
                                                z22 = false;
                                            } else {
                                                i20 = i36;
                                                z22 = z19;
                                                z21 = z4;
                                                i21 = i15;
                                            }
                                            z20 = true;
                                            iVar4 = iVarK4;
                                            dVar.b(iVarK3, iVarK5, cVar.e(), f4, iVar3, iVarK4, cVar2.e(), i20);
                                            i15 = i21;
                                            z19 = z22;
                                        } else {
                                            iVar4 = iVarK4;
                                            z20 = z14;
                                            z21 = z4;
                                        }
                                        if (this.f4456g0 != 8 && ((hashSet = cVar2.f4434a) == null || hashSet.size() <= 0)) {
                                            return;
                                        }
                                        iVar5 = iVar3;
                                        if (z18) {
                                            if (z21 && iVarK5 != iVar5 && !z26 && ((dVar3 instanceof a) || (dVar4 instanceof a))) {
                                                i15 = 6;
                                            }
                                            dVar.f(iVarK3, iVarK5, cVar.e(), i15);
                                            iVarK4 = iVar4;
                                            dVar.g(iVarK4, iVar5, -cVar2.e(), i15);
                                        } else {
                                            iVarK4 = iVar4;
                                        }
                                        if (z21 || !z12 || (dVar3 instanceof a) || (dVar4 instanceof a)) {
                                            dVar2 = dVar5;
                                        } else {
                                            dVar2 = dVar5;
                                            if (dVar4 != dVar2) {
                                                i15 = 6;
                                                iMax = 6;
                                                z19 = z20;
                                            }
                                            if (z19) {
                                                if (z17 && (!z11 || z5)) {
                                                    if (dVar3 != dVar2 && dVar4 != dVar2) {
                                                        i36 = iMax;
                                                    }
                                                    if ((dVar3 instanceof h) || (dVar4 instanceof h)) {
                                                        i36 = 5;
                                                    }
                                                    if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                                        i36 = 5;
                                                    }
                                                    if (z11) {
                                                        i19 = 5;
                                                    } else {
                                                        i19 = i36;
                                                    }
                                                    iMax = Math.max(i19, iMax);
                                                }
                                                if (z21) {
                                                    iMin2 = Math.min(i15, iMax);
                                                    if (z8 || z11 || !(dVar3 == dVar2 || dVar4 == dVar2)) {
                                                        i18 = iMin2;
                                                    } else {
                                                        i18 = 4;
                                                    }
                                                } else {
                                                    i18 = iMax;
                                                }
                                                dVar.e(iVarK3, iVarK5, cVar.e(), i18);
                                                dVar.e(iVarK4, iVar5, -cVar2.e(), i18);
                                            }
                                            if (z21) {
                                                if (iVar == iVarK5) {
                                                    iE = cVar.e();
                                                } else {
                                                    iE = 0;
                                                }
                                                if (iVarK5 != iVar) {
                                                    dVar.f(iVarK3, iVar, iE, 5);
                                                }
                                            }
                                            if (z21 || !z26 || i7 != 0 || i14 != 0) {
                                                i17 = 5;
                                            } else if (z26 && i30 == 3) {
                                                dVar.f(iVarK4, iVarK3, 0, 8);
                                                i17 = 5;
                                            } else {
                                                i17 = 5;
                                                dVar.f(iVarK4, iVarK3, 0, 5);
                                            }
                                        }
                                        iMax = i16;
                                        if (z19) {
                                            if (z17) {
                                                if (dVar3 != dVar2) {
                                                    i36 = iMax;
                                                }
                                                if (dVar3 instanceof h) {
                                                    i36 = 5;
                                                } else {
                                                    i36 = 5;
                                                }
                                                if (dVar3 instanceof a) {
                                                    i36 = 5;
                                                } else {
                                                    i36 = 5;
                                                }
                                                if (z11) {
                                                    i19 = 5;
                                                } else {
                                                    i19 = i36;
                                                }
                                                iMax = Math.max(i19, iMax);
                                            }
                                            if (z21) {
                                                iMin2 = Math.min(i15, iMax);
                                                if (z8) {
                                                    i18 = iMin2;
                                                } else {
                                                    i18 = iMin2;
                                                }
                                            } else {
                                                i18 = iMax;
                                            }
                                            dVar.e(iVarK3, iVarK5, cVar.e(), i18);
                                            dVar.e(iVarK4, iVar5, -cVar2.e(), i18);
                                        }
                                        if (z21) {
                                            if (iVar == iVarK5) {
                                                iE = cVar.e();
                                            } else {
                                                iE = 0;
                                            }
                                            if (iVarK5 != iVar) {
                                                dVar.f(iVarK3, iVar, iE, 5);
                                            }
                                        }
                                        if (z21) {
                                            i17 = 5;
                                        } else {
                                            i17 = 5;
                                        }
                                    } else {
                                        z14 = true;
                                        if (iVarK5.f4307h && iVar3.f4307h) {
                                            dVar.b(iVarK3, iVarK5, cVar.e(), f4, iVar3, iVarK4, cVar2.e(), 8);
                                            if (z4 && z6) {
                                                int iE2 = cVar2.f4439f != null ? cVar2.e() : 0;
                                                if (iVar3 != iVar2) {
                                                    dVar.f(iVar2, iVarK4, iE2, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        z15 = true;
                                        z16 = true;
                                        i15 = 5;
                                        i16 = 4;
                                    }
                                    z17 = false;
                                    if (z15) {
                                        z18 = z15;
                                        z19 = z14;
                                    } else {
                                        z18 = z15;
                                        z19 = z14;
                                    }
                                    if (z16) {
                                        if (z26) {
                                            i20 = i36;
                                            z22 = z19;
                                            z21 = z4;
                                            i21 = i15;
                                        } else {
                                            i20 = i36;
                                            z22 = z19;
                                            z21 = z4;
                                            i21 = i15;
                                        }
                                        z20 = true;
                                        iVar4 = iVarK4;
                                        dVar.b(iVarK3, iVarK5, cVar.e(), f4, iVar3, iVarK4, cVar2.e(), i20);
                                        i15 = i21;
                                        z19 = z22;
                                    } else {
                                        iVar4 = iVarK4;
                                        z20 = z14;
                                        z21 = z4;
                                    }
                                    if (this.f4456g0 != 8) {
                                    }
                                    iVar5 = iVar3;
                                    if (z18) {
                                        if (z21) {
                                            i15 = 6;
                                        }
                                        dVar.f(iVarK3, iVarK5, cVar.e(), i15);
                                        iVarK4 = iVar4;
                                        dVar.g(iVarK4, iVar5, -cVar2.e(), i15);
                                    } else {
                                        iVarK4 = iVar4;
                                    }
                                    if (z21) {
                                        dVar2 = dVar5;
                                        iMax = i16;
                                    } else {
                                        dVar2 = dVar5;
                                        iMax = i16;
                                    }
                                    if (z19) {
                                        if (z17) {
                                            if (dVar3 != dVar2) {
                                                i36 = iMax;
                                            }
                                            if (dVar3 instanceof h) {
                                                i36 = 5;
                                            } else {
                                                i36 = 5;
                                            }
                                            if (dVar3 instanceof a) {
                                                i36 = 5;
                                            } else {
                                                i36 = 5;
                                            }
                                            if (z11) {
                                                i19 = 5;
                                            } else {
                                                i19 = i36;
                                            }
                                            iMax = Math.max(i19, iMax);
                                        }
                                        if (z21) {
                                            iMin2 = Math.min(i15, iMax);
                                            if (z8) {
                                                i18 = iMin2;
                                            } else {
                                                i18 = iMin2;
                                            }
                                        } else {
                                            i18 = iMax;
                                        }
                                        dVar.e(iVarK3, iVarK5, cVar.e(), i18);
                                        dVar.e(iVarK4, iVar5, -cVar2.e(), i18);
                                    }
                                    if (z21) {
                                        if (iVar == iVarK5) {
                                            iE = cVar.e();
                                        } else {
                                            iE = 0;
                                        }
                                        if (iVarK5 != iVar) {
                                            dVar.f(iVarK3, iVar, iE, 5);
                                        }
                                    }
                                    if (z21) {
                                        i17 = 5;
                                    } else {
                                        i17 = 5;
                                    }
                                }
                                i25 = i17;
                            }
                            iVar5 = iVar3;
                        } else {
                            z21 = z4;
                            cVar2 = cVar2;
                            iVarK4 = iVarK4;
                            z6 = z6;
                            i25 = (z4 && (cVar.f4439f.f4437d instanceof a)) ? 8 : 5;
                            iVar5 = iVarK6;
                        }
                        if (z21 || !z6) {
                            return;
                        }
                        int iE3 = cVar2.f4439f != null ? cVar2.e() : 0;
                        if (iVar5 != iVar2) {
                            dVar.f(iVar2, iVarK4, iE3, i25);
                            return;
                        }
                        return;
                    }
                    iVar5 = iVarK6;
                    i17 = 5;
                    z21 = z4;
                    i25 = i17;
                    if (z21) {
                        return;
                    } else {
                        return;
                    }
                }
                c5 = 2;
                c4 = 1;
            }
            if (i29 >= c5 && z4 && z6) {
                dVar.f(iVarK3, iVar, 0, 8);
                c cVar4 = this.M;
                char c6 = (z3 || cVar4.f4439f == null) ? c4 : (char) 0;
                if (!z3 && (cVar3 = cVar4.f4439f) != null) {
                    d dVar6 = cVar3.f4437d;
                    if (dVar6.W == 0.0f) {
                        return;
                    }
                    int[] iArr = dVar6.f4474p0;
                    if (iArr[0] != 3 || iArr[c4] != 3) {
                        return;
                    }
                } else if (c6 == 0) {
                    return;
                }
                dVar.f(iVar2, iVarK4, 0, 8);
                return;
            }
            return;
        }
        if (z7) {
            dVar.e(iVarK4, iVarK3, 0, 3);
            if (i7 > 0) {
                dVar.f(iVarK4, iVarK3, i7, i13);
            }
            if (i8 < Integer.MAX_VALUE) {
                dVar.g(iVarK4, iVarK3, i8, i13);
            }
        } else {
            dVar.e(iVarK4, iVarK3, iMin, i13);
        }
        i14 = i26;
        if (z13) {
            c4 = 1;
            c5 = 2;
        } else {
            if (z10) {
                if (zH) {
                    if (zH) {
                    }
                    if (zH) {
                        iVar3 = iVarK6;
                        if (!zH) {
                        }
                        iVar5 = iVar3;
                        i17 = 5;
                        z21 = z4;
                    } else {
                        iVar3 = iVarK6;
                        if (!zH) {
                        }
                        iVar5 = iVar3;
                        i17 = 5;
                        z21 = z4;
                    }
                    i25 = i17;
                } else {
                    if (zH) {
                    }
                    if (zH) {
                        iVar3 = iVarK6;
                        if (!zH) {
                        }
                        iVar5 = iVar3;
                        i17 = 5;
                        z21 = z4;
                    } else {
                        iVar3 = iVarK6;
                        if (!zH) {
                        }
                        iVar5 = iVar3;
                        i17 = 5;
                        z21 = z4;
                    }
                    i25 = i17;
                }
                if (z21) {
                    return;
                } else {
                    return;
                }
            }
            c5 = 2;
            c4 = 1;
        }
        if (i29 >= c5) {
        }
    }

    public final void f(int i4, d dVar, int i5, int i6) {
        boolean z3;
        if (i4 == 7) {
            if (i5 != 7) {
                if (i5 == 2 || i5 == 4) {
                    f(2, dVar, i5, 0);
                    f(4, dVar, i5, 0);
                    j(7).a(dVar.j(i5), 0);
                    return;
                } else {
                    if (i5 == 3 || i5 == 5) {
                        f(3, dVar, i5, 0);
                        f(5, dVar, i5, 0);
                        j(7).a(dVar.j(i5), 0);
                        return;
                    }
                    return;
                }
            }
            c cVarJ = j(2);
            c cVarJ2 = j(4);
            c cVarJ3 = j(3);
            c cVarJ4 = j(5);
            boolean z4 = true;
            if ((cVarJ == null || !cVarJ.h()) && (cVarJ2 == null || !cVarJ2.h())) {
                f(2, dVar, 2, 0);
                f(4, dVar, 4, 0);
                z3 = true;
            } else {
                z3 = false;
            }
            if ((cVarJ3 == null || !cVarJ3.h()) && (cVarJ4 == null || !cVarJ4.h())) {
                f(3, dVar, 3, 0);
                f(5, dVar, 5, 0);
            } else {
                z4 = false;
            }
            if (z3 && z4) {
                j(7).a(dVar.j(7), 0);
                return;
            } else if (z3) {
                j(8).a(dVar.j(8), 0);
                return;
            } else {
                if (z4) {
                    j(9).a(dVar.j(9), 0);
                    return;
                }
                return;
            }
        }
        if (i4 == 8 && (i5 == 2 || i5 == 4)) {
            c cVarJ5 = j(2);
            c cVarJ6 = dVar.j(i5);
            c cVarJ7 = j(4);
            cVarJ5.a(cVarJ6, 0);
            cVarJ7.a(cVarJ6, 0);
            j(8).a(cVarJ6, 0);
            return;
        }
        if (i4 == 9 && (i5 == 3 || i5 == 5)) {
            c cVarJ8 = dVar.j(i5);
            j(3).a(cVarJ8, 0);
            j(5).a(cVarJ8, 0);
            j(9).a(cVarJ8, 0);
            return;
        }
        if (i4 == 8 && i5 == 8) {
            j(2).a(dVar.j(2), 0);
            j(4).a(dVar.j(4), 0);
            j(8).a(dVar.j(i5), 0);
            return;
        }
        if (i4 == 9 && i5 == 9) {
            j(3).a(dVar.j(3), 0);
            j(5).a(dVar.j(5), 0);
            j(9).a(dVar.j(i5), 0);
            return;
        }
        c cVarJ9 = j(i4);
        c cVarJ10 = dVar.j(i5);
        if (cVarJ9.i(cVarJ10)) {
            if (i4 == 6) {
                c cVarJ11 = j(3);
                c cVarJ12 = j(5);
                if (cVarJ11 != null) {
                    cVarJ11.j();
                }
                if (cVarJ12 != null) {
                    cVarJ12.j();
                }
            } else if (i4 == 3 || i4 == 5) {
                c cVarJ13 = j(6);
                if (cVarJ13 != null) {
                    cVarJ13.j();
                }
                c cVarJ14 = j(7);
                if (cVarJ14.f4439f != cVarJ10) {
                    cVarJ14.j();
                }
                c cVarF = j(i4).f();
                c cVarJ15 = j(9);
                if (cVarJ15.h()) {
                    cVarF.j();
                    cVarJ15.j();
                }
            } else if (i4 == 2 || i4 == 4) {
                c cVarJ16 = j(7);
                if (cVarJ16.f4439f != cVarJ10) {
                    cVarJ16.j();
                }
                c cVarF2 = j(i4).f();
                c cVarJ17 = j(8);
                if (cVarJ17.h()) {
                    cVarF2.j();
                    cVarJ17.j();
                }
            }
            cVarJ9.a(cVarJ10, i6);
        }
    }

    public final void g(c cVar, c cVar2, int i4) {
        if (cVar.f4437d == this) {
            f(cVar.f4438e, cVar2.f4437d, cVar2.f4438e, i4);
        }
    }

    public final void h(r.d dVar) {
        dVar.k(this.I);
        dVar.k(this.J);
        dVar.k(this.K);
        dVar.k(this.L);
        if (this.f4444a0 > 0) {
            dVar.k(this.M);
        }
    }

    public final void i() {
        if (this.f4449d == null) {
            u.k kVar = new u.k(this);
            kVar.f4643h.f4607e = 4;
            kVar.f4644i.f4607e = 5;
            kVar.f4641f = 0;
            this.f4449d = kVar;
        }
        if (this.f4451e == null) {
            m mVar = new m(this);
            u.f fVar = new u.f(mVar);
            mVar.f4620k = fVar;
            mVar.f4621l = null;
            mVar.f4643h.f4607e = 6;
            mVar.f4644i.f4607e = 7;
            fVar.f4607e = 8;
            mVar.f4641f = 1;
            this.f4451e = mVar;
        }
    }

    public c j(int i4) {
        if (i4 == 0) {
            throw null;
        }
        switch (i4 - 1) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return this.M;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return this.P;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return this.N;
            case 8:
                return this.O;
            default:
                throw new AssertionError(x.r(i4));
        }
    }

    public final int k(int i4) {
        int[] iArr = this.f4474p0;
        if (i4 == 0) {
            return iArr[0];
        }
        if (i4 == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int l() {
        if (this.f4456g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final d m(int i4) {
        c cVar;
        c cVar2;
        if (i4 != 0) {
            if (i4 == 1 && (cVar2 = (cVar = this.L).f4439f) != null && cVar2.f4439f == cVar) {
                return cVar2.f4437d;
            }
            return null;
        }
        c cVar3 = this.K;
        c cVar4 = cVar3.f4439f;
        if (cVar4 == null || cVar4.f4439f != cVar3) {
            return null;
        }
        return cVar4.f4437d;
    }

    public final d n(int i4) {
        c cVar;
        c cVar2;
        if (i4 != 0) {
            if (i4 == 1 && (cVar2 = (cVar = this.J).f4439f) != null && cVar2.f4439f == cVar) {
                return cVar2.f4437d;
            }
            return null;
        }
        c cVar3 = this.I;
        c cVar4 = cVar3.f4439f;
        if (cVar4 == null || cVar4.f4439f != cVar3) {
            return null;
        }
        return cVar4.f4437d;
    }

    public void o(StringBuilder sb) {
        sb.append("  " + this.f4461j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append(ShellUtils.COMMAND_LINE_END);
        sb.append("    actualHeight:" + this.V);
        sb.append(ShellUtils.COMMAND_LINE_END);
        sb.append("    actualLeft:" + this.Y);
        sb.append(ShellUtils.COMMAND_LINE_END);
        sb.append("    actualTop:" + this.Z);
        sb.append(ShellUtils.COMMAND_LINE_END);
        q(sb, "left", this.I);
        q(sb, "top", this.J);
        q(sb, "right", this.K);
        q(sb, "bottom", this.L);
        q(sb, "baseline", this.M);
        q(sb, "centerX", this.N);
        q(sb, "centerY", this.O);
        int i4 = this.U;
        int i5 = this.f4446b0;
        int[] iArr = this.C;
        int i6 = iArr[0];
        int i7 = this.f4479u;
        int i8 = this.f4476r;
        float f4 = this.f4481w;
        float[] fArr = this.f4464k0;
        float f5 = fArr[0];
        p(sb, "    width", i4, i5, i6, i7, i8, f4);
        int i9 = this.V;
        int i10 = this.f4448c0;
        int i11 = iArr[1];
        int i12 = this.f4482x;
        int i13 = this.f4477s;
        float f6 = this.f4484z;
        float f7 = fArr[1];
        p(sb, "    height", i9, i10, i11, i12, i13, f6);
        float f8 = this.W;
        int i14 = this.X;
        if (f8 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f8);
            sb.append(",");
            sb.append(i14);
            sb.append("");
            sb.append("],\n");
        }
        I(sb, "    horizontalBias", this.f4450d0, 0.5f);
        I(sb, "    verticalBias", this.f4452e0, 0.5f);
        H(this.f4460i0, 0, "    horizontalChainStyle", sb);
        H(this.f4462j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int r() {
        if (this.f4456g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int s() {
        d dVar = this.T;
        return (dVar == null || !(dVar instanceof e)) ? this.Y : ((e) dVar).f4491x0 + this.Y;
    }

    public final int t() {
        d dVar = this.T;
        return (dVar == null || !(dVar instanceof e)) ? this.Z : ((e) dVar).f4492y0 + this.Z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.f4458h0 != null ? x.h(new StringBuilder("id: "), this.f4458h0, " ") : "");
        sb.append("(");
        sb.append(this.Y);
        sb.append(", ");
        sb.append(this.Z);
        sb.append(") - (");
        sb.append(this.U);
        sb.append(" x ");
        sb.append(this.V);
        sb.append(")");
        return sb.toString();
    }

    public final boolean u(int i4) {
        if (i4 == 0) {
            return (this.I.f4439f != null ? 1 : 0) + (this.K.f4439f != null ? 1 : 0) < 2;
        }
        return ((this.J.f4439f != null ? 1 : 0) + (this.L.f4439f != null ? 1 : 0)) + (this.M.f4439f != null ? 1 : 0) < 2;
    }

    public final boolean v(int i4, int i5) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        if (i4 == 0) {
            c cVar5 = this.I;
            c cVar6 = cVar5.f4439f;
            if (cVar6 != null && cVar6.f4436c && (cVar4 = (cVar3 = this.K).f4439f) != null && cVar4.f4436c) {
                return (cVar4.d() - cVar3.e()) - (cVar5.e() + cVar5.f4439f.d()) >= i5;
            }
        } else {
            c cVar7 = this.J;
            c cVar8 = cVar7.f4439f;
            if (cVar8 != null && cVar8.f4436c && (cVar2 = (cVar = this.L).f4439f) != null && cVar2.f4436c) {
                return (cVar2.d() - cVar.e()) - (cVar7.e() + cVar7.f4439f.d()) >= i5;
            }
        }
        return false;
    }

    public final void w(int i4, d dVar, int i5, int i6, int i7) {
        j(i4).b(dVar.j(i5), i6, i7, true);
    }

    public final boolean x(int i4) {
        c cVar;
        c cVar2;
        int i5 = i4 * 2;
        c[] cVarArr = this.Q;
        c cVar3 = cVarArr[i5];
        c cVar4 = cVar3.f4439f;
        return (cVar4 == null || cVar4.f4439f == cVar3 || (cVar2 = (cVar = cVarArr[i5 + 1]).f4439f) == null || cVar2.f4439f != cVar) ? false : true;
    }

    public final boolean y() {
        c cVar = this.I;
        c cVar2 = cVar.f4439f;
        if (cVar2 != null && cVar2.f4439f == cVar) {
            return true;
        }
        c cVar3 = this.K;
        c cVar4 = cVar3.f4439f;
        return cVar4 != null && cVar4.f4439f == cVar3;
    }

    public final boolean z() {
        c cVar = this.J;
        c cVar2 = cVar.f4439f;
        if (cVar2 != null && cVar2.f4439f == cVar) {
            return true;
        }
        c cVar3 = this.L;
        c cVar4 = cVar3.f4439f;
        return cVar4 != null && cVar4.f4439f == cVar3;
    }
}
