package w;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f4854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f4855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f4856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f4857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f4858f;

    public i() {
        l lVar = new l();
        lVar.f4911a = 0;
        lVar.f4912b = 0;
        lVar.f4913c = 1.0f;
        lVar.f4914d = Float.NaN;
        this.f4854b = lVar;
        k kVar = new k();
        kVar.f4902a = -1;
        kVar.f4903b = 0;
        kVar.f4904c = -1;
        kVar.f4905d = Float.NaN;
        kVar.f4906e = Float.NaN;
        kVar.f4907f = Float.NaN;
        kVar.f4908g = -1;
        kVar.f4909h = null;
        kVar.f4910i = -1;
        this.f4855c = kVar;
        j jVar = new j();
        jVar.f4860a = false;
        jVar.f4866d = -1;
        jVar.f4868e = -1;
        jVar.f4870f = -1.0f;
        jVar.f4872g = true;
        jVar.f4874h = -1;
        jVar.f4876i = -1;
        jVar.f4878j = -1;
        jVar.f4880k = -1;
        jVar.f4882l = -1;
        jVar.f4884m = -1;
        jVar.f4886n = -1;
        jVar.f4888o = -1;
        jVar.f4890p = -1;
        jVar.f4891q = -1;
        jVar.f4892r = -1;
        jVar.f4893s = -1;
        jVar.f4894t = -1;
        jVar.f4895u = -1;
        jVar.f4896v = -1;
        jVar.f4897w = 0.5f;
        jVar.f4898x = 0.5f;
        jVar.f4899y = null;
        jVar.f4900z = -1;
        jVar.A = 0;
        jVar.B = 0.0f;
        jVar.C = -1;
        jVar.D = -1;
        jVar.E = -1;
        jVar.F = 0;
        jVar.G = 0;
        jVar.H = 0;
        jVar.I = 0;
        jVar.J = 0;
        jVar.K = 0;
        jVar.L = 0;
        jVar.M = Integer.MIN_VALUE;
        jVar.N = Integer.MIN_VALUE;
        jVar.O = Integer.MIN_VALUE;
        jVar.P = Integer.MIN_VALUE;
        jVar.Q = Integer.MIN_VALUE;
        jVar.R = Integer.MIN_VALUE;
        jVar.S = Integer.MIN_VALUE;
        jVar.T = -1.0f;
        jVar.U = -1.0f;
        jVar.V = 0;
        jVar.W = 0;
        jVar.X = 0;
        jVar.Y = 0;
        jVar.Z = 0;
        jVar.f4861a0 = 0;
        jVar.f4863b0 = 0;
        jVar.f4865c0 = 0;
        jVar.f4867d0 = 1.0f;
        jVar.f4869e0 = 1.0f;
        jVar.f4871f0 = -1;
        jVar.f4873g0 = 0;
        jVar.f4875h0 = -1;
        jVar.f4883l0 = false;
        jVar.f4885m0 = false;
        jVar.f4887n0 = true;
        jVar.f4889o0 = 0;
        this.f4856d = jVar;
        m mVar = new m();
        mVar.f4916a = 0.0f;
        mVar.f4917b = 0.0f;
        mVar.f4918c = 0.0f;
        mVar.f4919d = 1.0f;
        mVar.f4920e = 1.0f;
        mVar.f4921f = Float.NaN;
        mVar.f4922g = Float.NaN;
        mVar.f4923h = -1;
        mVar.f4924i = 0.0f;
        mVar.f4925j = 0.0f;
        mVar.f4926k = 0.0f;
        mVar.f4927l = false;
        mVar.f4928m = 0.0f;
        this.f4857e = mVar;
        this.f4858f = new HashMap();
    }

    public final void a(e eVar) {
        j jVar = this.f4856d;
        eVar.f4800e = jVar.f4874h;
        eVar.f4802f = jVar.f4876i;
        eVar.f4804g = jVar.f4878j;
        eVar.f4806h = jVar.f4880k;
        eVar.f4808i = jVar.f4882l;
        eVar.f4810j = jVar.f4884m;
        eVar.f4812k = jVar.f4886n;
        eVar.f4814l = jVar.f4888o;
        eVar.f4816m = jVar.f4890p;
        eVar.f4818n = jVar.f4891q;
        eVar.f4820o = jVar.f4892r;
        eVar.f4826s = jVar.f4893s;
        eVar.f4827t = jVar.f4894t;
        eVar.f4828u = jVar.f4895u;
        eVar.f4829v = jVar.f4896v;
        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = jVar.F;
        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = jVar.G;
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = jVar.H;
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = jVar.I;
        eVar.A = jVar.R;
        eVar.B = jVar.Q;
        eVar.f4831x = jVar.N;
        eVar.f4833z = jVar.P;
        eVar.E = jVar.f4897w;
        eVar.F = jVar.f4898x;
        eVar.f4822p = jVar.f4900z;
        eVar.f4824q = jVar.A;
        eVar.f4825r = jVar.B;
        eVar.G = jVar.f4899y;
        eVar.T = jVar.C;
        eVar.U = jVar.D;
        eVar.I = jVar.T;
        eVar.H = jVar.U;
        eVar.K = jVar.W;
        eVar.J = jVar.V;
        eVar.W = jVar.f4883l0;
        eVar.X = jVar.f4885m0;
        eVar.L = jVar.X;
        eVar.M = jVar.Y;
        eVar.P = jVar.Z;
        eVar.Q = jVar.f4861a0;
        eVar.N = jVar.f4863b0;
        eVar.O = jVar.f4865c0;
        eVar.R = jVar.f4867d0;
        eVar.S = jVar.f4869e0;
        eVar.V = jVar.E;
        eVar.f4796c = jVar.f4870f;
        eVar.f4792a = jVar.f4866d;
        eVar.f4794b = jVar.f4868e;
        ((ViewGroup.MarginLayoutParams) eVar).width = jVar.f4862b;
        ((ViewGroup.MarginLayoutParams) eVar).height = jVar.f4864c;
        String str = jVar.f4881k0;
        if (str != null) {
            eVar.Y = str;
        }
        eVar.Z = jVar.f4889o0;
        eVar.setMarginStart(jVar.K);
        eVar.setMarginEnd(jVar.J);
        eVar.a();
    }

    public final Object clone() {
        i iVar = new i();
        j jVar = iVar.f4856d;
        jVar.getClass();
        j jVar2 = this.f4856d;
        jVar.f4860a = jVar2.f4860a;
        jVar.f4862b = jVar2.f4862b;
        jVar.f4864c = jVar2.f4864c;
        jVar.f4866d = jVar2.f4866d;
        jVar.f4868e = jVar2.f4868e;
        jVar.f4870f = jVar2.f4870f;
        jVar.f4872g = jVar2.f4872g;
        jVar.f4874h = jVar2.f4874h;
        jVar.f4876i = jVar2.f4876i;
        jVar.f4878j = jVar2.f4878j;
        jVar.f4880k = jVar2.f4880k;
        jVar.f4882l = jVar2.f4882l;
        jVar.f4884m = jVar2.f4884m;
        jVar.f4886n = jVar2.f4886n;
        jVar.f4888o = jVar2.f4888o;
        jVar.f4890p = jVar2.f4890p;
        jVar.f4891q = jVar2.f4891q;
        jVar.f4892r = jVar2.f4892r;
        jVar.f4893s = jVar2.f4893s;
        jVar.f4894t = jVar2.f4894t;
        jVar.f4895u = jVar2.f4895u;
        jVar.f4896v = jVar2.f4896v;
        jVar.f4897w = jVar2.f4897w;
        jVar.f4898x = jVar2.f4898x;
        jVar.f4899y = jVar2.f4899y;
        jVar.f4900z = jVar2.f4900z;
        jVar.A = jVar2.A;
        jVar.B = jVar2.B;
        jVar.C = jVar2.C;
        jVar.D = jVar2.D;
        jVar.E = jVar2.E;
        jVar.F = jVar2.F;
        jVar.G = jVar2.G;
        jVar.H = jVar2.H;
        jVar.I = jVar2.I;
        jVar.J = jVar2.J;
        jVar.K = jVar2.K;
        jVar.L = jVar2.L;
        jVar.M = jVar2.M;
        jVar.N = jVar2.N;
        jVar.O = jVar2.O;
        jVar.P = jVar2.P;
        jVar.Q = jVar2.Q;
        jVar.R = jVar2.R;
        jVar.S = jVar2.S;
        jVar.T = jVar2.T;
        jVar.U = jVar2.U;
        jVar.V = jVar2.V;
        jVar.W = jVar2.W;
        jVar.X = jVar2.X;
        jVar.Y = jVar2.Y;
        jVar.Z = jVar2.Z;
        jVar.f4861a0 = jVar2.f4861a0;
        jVar.f4863b0 = jVar2.f4863b0;
        jVar.f4865c0 = jVar2.f4865c0;
        jVar.f4867d0 = jVar2.f4867d0;
        jVar.f4869e0 = jVar2.f4869e0;
        jVar.f4871f0 = jVar2.f4871f0;
        jVar.f4873g0 = jVar2.f4873g0;
        jVar.f4875h0 = jVar2.f4875h0;
        jVar.f4881k0 = jVar2.f4881k0;
        int[] iArr = jVar2.f4877i0;
        if (iArr == null || jVar2.f4879j0 != null) {
            jVar.f4877i0 = null;
        } else {
            jVar.f4877i0 = Arrays.copyOf(iArr, iArr.length);
        }
        jVar.f4879j0 = jVar2.f4879j0;
        jVar.f4883l0 = jVar2.f4883l0;
        jVar.f4885m0 = jVar2.f4885m0;
        jVar.f4887n0 = jVar2.f4887n0;
        jVar.f4889o0 = jVar2.f4889o0;
        k kVar = iVar.f4855c;
        kVar.getClass();
        k kVar2 = this.f4855c;
        kVar2.getClass();
        kVar.f4902a = kVar2.f4902a;
        kVar.f4904c = kVar2.f4904c;
        kVar.f4906e = kVar2.f4906e;
        kVar.f4905d = kVar2.f4905d;
        l lVar = iVar.f4854b;
        lVar.getClass();
        l lVar2 = this.f4854b;
        lVar2.getClass();
        lVar.f4911a = lVar2.f4911a;
        lVar.f4913c = lVar2.f4913c;
        lVar.f4914d = lVar2.f4914d;
        lVar.f4912b = lVar2.f4912b;
        m mVar = iVar.f4857e;
        mVar.getClass();
        m mVar2 = this.f4857e;
        mVar2.getClass();
        mVar.f4916a = mVar2.f4916a;
        mVar.f4917b = mVar2.f4917b;
        mVar.f4918c = mVar2.f4918c;
        mVar.f4919d = mVar2.f4919d;
        mVar.f4920e = mVar2.f4920e;
        mVar.f4921f = mVar2.f4921f;
        mVar.f4922g = mVar2.f4922g;
        mVar.f4923h = mVar2.f4923h;
        mVar.f4924i = mVar2.f4924i;
        mVar.f4925j = mVar2.f4925j;
        mVar.f4926k = mVar2.f4926k;
        mVar.f4927l = mVar2.f4927l;
        mVar.f4928m = mVar2.f4928m;
        iVar.f4853a = this.f4853a;
        return iVar;
    }
}
