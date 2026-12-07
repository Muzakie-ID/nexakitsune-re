package p2;

import android.widget.TextView;
import com.nexa_kitsune.amTcc.AmActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f4061i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AmActivity amActivity, String str, TextView textView, v2.e eVar) {
        super(eVar);
        this.f4059g = amActivity;
        this.f4060h = str;
        this.f4061i = textView;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new g(this.f4059g, this.f4060h, this.f4061i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((g) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v34, types: [s2.b] */
    /* JADX WARN: Type inference failed for: r0v37, types: [s2.b] */
    /* JADX WARN: Type inference failed for: r0v5, types: [s2.b] */
    @Override // x2.a
    public final Object h(Object obj) {
        Object objS;
        String str;
        File file;
        Iterator it;
        CharSequence charSequenceSubSequence;
        e2.a.m0(obj);
        m mVar = q0.f4124a;
        AmActivity amActivity = this.f4059g;
        String str2 = this.f4060h;
        f fVar = new f(amActivity, this.f4061i);
        g2.j.q(amActivity, "ctx");
        g2.j.q(str2, "url");
        String string = j3.m.c1(str2).toString();
        if (j3.m.U0(string, "http://") || j3.m.U0(string, "https://")) {
            m mVar2 = q0.f4124a;
            if (mVar2 == null) {
                objS = e2.a.s(new IllegalStateException("Impor dari link belum tersedia"));
            } else {
                try {
                    n0 n0VarC = mVar2.c(amActivity, string, fVar);
                    ArrayList<o0> arrayList = new ArrayList();
                    try {
                        List listJ = n0VarC.f4108g;
                        boolean z3 = true;
                        int i4 = 0;
                        if (listJ.isEmpty()) {
                            String str3 = n0VarC.f4102a;
                            String str4 = n0VarC.f4103b;
                            if (str4 == null) {
                                String strZ0 = j3.m.Z0(string, "?");
                                char[] cArr = {'/'};
                                int length = strZ0.length() - 1;
                                if (length < 0) {
                                    charSequenceSubSequence = "";
                                    break;
                                }
                                while (true) {
                                    int i5 = length - 1;
                                    if (!b3.k.u0(cArr, strZ0.charAt(length))) {
                                        charSequenceSubSequence = strZ0.subSequence(0, length + 1);
                                        break;
                                    }
                                    if (i5 < 0) {
                                        charSequenceSubSequence = "";
                                        break;
                                    }
                                    length = i5;
                                }
                                String strY0 = j3.m.Y0(charSequenceSubSequence.toString());
                                if (j3.m.K0(strY0)) {
                                    strY0 = "Proyek Link";
                                }
                                str4 = strY0;
                            }
                            listJ = e2.a.J(new p0(str3, str4));
                        }
                        if (listJ.size() <= 1) {
                            z3 = false;
                        }
                        Iterator it2 = listJ.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i6 = i4 + 1;
                            if (i4 < 0) {
                                e2.a.l0();
                                throw null;
                            }
                            p0 p0Var = (p0) next;
                            if (z3) {
                                try {
                                    fVar.c("Membuat proyek " + i6 + "/" + listJ.size() + "...");
                                } catch (Exception unused) {
                                }
                            }
                            o0 o0VarD = q0.d(amActivity, p0Var.f4120a, p0Var.f4121b, "LINK");
                            arrayList.add(o0VarD);
                            File fileL = q0.l(amActivity, o0VarD.f4111a);
                            fileL.mkdirs();
                            ArrayList arrayList2 = new ArrayList();
                            HashMap map = new HashMap();
                            Iterator it3 = n0VarC.f4104c.iterator();
                            while (it3.hasNext()) {
                                Iterator it4 = it2;
                                File file2 = (File) it3.next();
                                try {
                                    it = it3;
                                    try {
                                        File file3 = new File(fileL, file2.getName());
                                        b3.k.w0(file2, file3);
                                        arrayList2.add(file3);
                                        String name = file3.getName();
                                        g2.j.p(name, "getName(...)");
                                        file = fileL;
                                        try {
                                            String name2 = (String) n0VarC.f4106e.get(file2.getName());
                                            if (name2 == null) {
                                                name2 = file2.getName();
                                            }
                                            g2.j.n(name2);
                                            map.put(name, name2);
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception unused3) {
                                        file = fileL;
                                    }
                                } catch (Exception unused4) {
                                    file = fileL;
                                    it = it3;
                                }
                                it2 = it4;
                                it3 = it;
                                fileL = file;
                            }
                            Iterator it5 = it2;
                            if (z3) {
                                try {
                                    str = "Memetakan media (" + i6 + "/" + listJ.size() + ")...";
                                } catch (Exception unused5) {
                                }
                            } else {
                                str = "Memetakan media...";
                            }
                            fVar.c(str);
                            try {
                                q0.t(amActivity, o0VarD.f4111a, p0Var.f4120a, arrayList2);
                            } catch (Throwable unused6) {
                            }
                            try {
                                q0.v(amActivity, o0VarD.f4111a, p0Var.f4120a, arrayList2, map);
                            } catch (Throwable unused7) {
                            }
                            it2 = it5;
                            i4 = i6;
                        }
                        objS = new ArrayList(b3.k.t0(arrayList, 10));
                        for (o0 o0Var : arrayList) {
                            o0 o0VarI = q0.i(amActivity, o0Var.f4111a);
                            if (o0VarI != null) {
                                o0Var = o0VarI;
                            }
                            objS.add(o0Var);
                        }
                        try {
                            File file4 = n0VarC.f4107f;
                            if (file4 != null) {
                                b3.k.x0(file4);
                            }
                        } catch (Exception unused8) {
                        }
                    } catch (Throwable th) {
                        try {
                            Iterator it6 = arrayList.iterator();
                            while (it6.hasNext()) {
                                try {
                                    String str5 = ((o0) it6.next()).f4111a;
                                    g2.j.q(str5, "id");
                                    b3.k.x0(q0.e(amActivity, str5));
                                } catch (Exception unused9) {
                                }
                            }
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                File file5 = n0VarC.f4107f;
                                if (file5 != null) {
                                    b3.k.x0(file5);
                                }
                            } catch (Exception unused10) {
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objS = e2.a.s(th3);
                }
            }
        } else {
            objS = e2.a.s(new IllegalArgumentException("Link tidak valid"));
        }
        return new s2.c(objS);
    }
}
