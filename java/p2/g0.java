package p2;

import android.database.Cursor;
import android.net.Uri;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f4063h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AmProjectActivity amProjectActivity, Uri uri, v2.e eVar) {
        super(eVar);
        this.f4062g = amProjectActivity;
        this.f4063h = uri;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new g0(this.f4062g, this.f4063h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((g0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        Object objS;
        String strY0;
        e2.a.m0(obj);
        m mVar = q0.f4124a;
        AmProjectActivity amProjectActivity = this.f4062g;
        String str = amProjectActivity.f1204w;
        if (str == null) {
            g2.j.K0("projectId");
            throw null;
        }
        Uri uri = this.f4063h;
        g2.j.q(uri, "uri");
        try {
            try {
                Cursor cursorQuery = amProjectActivity.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        strY0 = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                        try {
                            e2.a.k(cursorQuery, null);
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            e2.a.k(cursorQuery, th);
                            throw th2;
                        }
                    }
                } else {
                    strY0 = null;
                }
            } catch (Throwable th3) {
                objS = e2.a.s(th3);
            }
        } catch (Exception unused2) {
        }
        if (strY0 == null) {
            String lastPathSegment = uri.getLastPathSegment();
            strY0 = lastPathSegment != null ? j3.m.Y0(lastPathSegment) : null;
        }
        if (strY0 == null) {
            strY0 = "";
        }
        if (j3.m.K0(strY0)) {
            strY0 = "sound";
        }
        String strG = q0.g(strY0);
        if (!q0.f4125b.contains(strG)) {
            strG = "mp3";
        }
        File fileL = q0.l(amProjectActivity, str);
        fileL.mkdirs();
        File file = new File(fileL, "sound_manual_" + System.currentTimeMillis() + "." + strG);
        try {
            InputStream inputStreamOpenInputStream = amProjectActivity.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new IOException("File sound tidak dapat dibuka");
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    g2.j.y(inputStreamOpenInputStream, fileOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
                    e2.a.k(fileOutputStream, null);
                    e2.a.k(inputStreamOpenInputStream, null);
                    long jF = q0.f(file);
                    if (jF <= 0) {
                        throw new IOException("File tidak berisi audio yang valid");
                    }
                    q0.j(amProjectActivity, str);
                    String absolutePath = file.getAbsolutePath();
                    g2.j.p(absolutePath, "getAbsolutePath(...)");
                    objS = new l0(strY0, absolutePath, 0L, jF, jF);
                    File file2 = new File(q0.e(amProjectActivity, str), "audio_manual.json");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", strY0);
                    jSONObject.put("path", absolutePath);
                    jSONObject.put("startMs", 0L);
                    jSONObject.put("endMs", jF);
                    jSONObject.put("durMs", jF);
                    String string = jSONObject.toString();
                    g2.j.p(string, "toString(...)");
                    e2.a.p0(file2, string);
                    return new s2.c(objS);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        e2.a.k(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    e2.a.k(inputStreamOpenInputStream, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            try {
                file.delete();
            } catch (Exception unused3) {
            }
            throw th8;
        }
    }
}
