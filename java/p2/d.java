package p2;

import android.net.Uri;
import com.nexa_kitsune.amTcc.AmActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f4042h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AmActivity amActivity, Uri uri, v2.e eVar) {
        super(eVar);
        this.f4041g = amActivity;
        this.f4042h = uri;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new d(this.f4041g, this.f4042h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((d) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        String strZ0;
        Uri uri = this.f4042h;
        AmActivity amActivity = this.f4041g;
        e2.a.m0(obj);
        try {
            InputStream inputStreamOpenInputStream = amActivity.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                Reader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, j3.a.f2591a);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, JarConfig.DEFAULT_BUFFER_SIZE);
                try {
                    strZ0 = g2.j.z0(bufferedReader);
                    e2.a.k(bufferedReader, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        e2.a.k(bufferedReader, th);
                        throw th2;
                    }
                }
            } else {
                strZ0 = "";
            }
            if (j3.m.K0(strZ0)) {
                return null;
            }
            m mVar = q0.f4124a;
            return q0.d(amActivity, strZ0, AmActivity.p(amActivity, uri), "XML");
        } catch (Exception unused) {
            return null;
        }
    }
}
