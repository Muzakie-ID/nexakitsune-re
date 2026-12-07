package o2;

import android.content.Intent;
import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import com.nexa_kitsune.HomeActivity;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(int i4, Object obj) {
        super(1);
        this.f3890d = i4;
        this.f3891e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    @Override // c3.l
    public final Object c(Object obj) {
        int iIndexOf;
        Object objS;
        int i4 = this.f3890d;
        String strS0 = null;
        Object obj2 = this.f3891e;
        switch (i4) {
            case 0:
                q2 q2Var = (q2) obj;
                g2.j.q(q2Var, "tool");
                HomeActivity homeActivity = (HomeActivity) obj2;
                if (!homeActivity.f1136w) {
                    String str = q2Var.f3830a;
                    if (g2.j.d(str, "Box")) {
                        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) BoxActivity.class));
                    } else {
                        String strCariAlamatTukangBakso = homeActivity.cariAlamatTukangBakso(str);
                        if (g2.j.d(strCariAlamatTukangBakso, "WARUNG_TUTUP")) {
                            Toast.makeText(homeActivity, "Fitur " + q2Var.f3831b + " belum tersedia", 0).show();
                        } else {
                            try {
                                ((HomeActivity) obj2).startActivity(new Intent((HomeActivity) obj2, Class.forName(strCariAlamatTukangBakso)));
                            } catch (Exception unused) {
                                Toast.makeText(homeActivity, "Akses dibatasi", 0).show();
                            }
                        }
                    }
                    break;
                }
                return s2.g.f4412a;
            case 1:
                j3.e eVar = (j3.e) obj;
                g2.j.q(eVar, "m");
                p2.m mVar = p2.q0.f4124a;
                String strK = p2.q0.k((String) ((j3.d) eVar.a()).get(2));
                HashMap map = (HashMap) obj2;
                Iterator it = p2.q0.A(strK).iterator();
                while (it.hasNext()) {
                    String str2 = (String) map.get(p2.q0.n((String) it.next()));
                    if (str2 != null) {
                        strS0 = str2;
                        if (strS0 == null) {
                            p2.m mVar2 = p2.q0.f4124a;
                            iIndexOf = strK.indexOf(58, 0);
                            if (iIndexOf != -1) {
                                strK = strK.substring(iIndexOf + 1, strK.length());
                                g2.j.p(strK, "substring(...)");
                            }
                            strS0 = j3.m.S0(j3.m.S0(j3.m.S0(j3.m.S0("am:".concat(strK), "&", "&amp;"), "\"", "&quot;"), "<", "&lt;"), ">", "&gt;");
                        }
                        return ((j3.d) eVar.a()).get(1) + strS0 + ((j3.d) eVar.a()).get(3);
                    }
                }
                if (strS0 == null) {
                    p2.m mVar3 = p2.q0.f4124a;
                    iIndexOf = strK.indexOf(58, 0);
                    if (iIndexOf != -1) {
                        strK = strK.substring(iIndexOf + 1, strK.length());
                        g2.j.p(strK, "substring(...)");
                    }
                    strS0 = j3.m.S0(j3.m.S0(j3.m.S0(j3.m.S0("am:".concat(strK), "&", "&amp;"), "\"", "&quot;"), "<", "&lt;"), ">", "&gt;");
                }
                return ((j3.d) eVar.a()).get(1) + strS0 + ((j3.d) eVar.a()).get(3);
            case 2:
                return obj == ((t2.a) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 3:
            default:
                Throwable th = (Throwable) obj;
                try {
                    Throwable th2 = (Throwable) ((c3.l) obj2).c(th);
                    boolean zD = g2.j.d(th.getMessage(), th2.getMessage());
                    objS = th2;
                    if (!zD) {
                        boolean zD2 = g2.j.d(th2.getMessage(), th.toString());
                        objS = th2;
                        if (!zD2) {
                            objS = null;
                        }
                    }
                } catch (Throwable th3) {
                    objS = e2.a.s(th3);
                }
                return (Throwable) (objS instanceof s2.b ? null : objS);
            case 4:
                g3.c cVar = (g3.c) obj;
                g2.j.q(cVar, "it");
                return j3.m.V0((CharSequence) obj2, cVar);
        }
    }
}
