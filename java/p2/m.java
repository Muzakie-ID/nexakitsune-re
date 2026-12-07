package p2;

import com.nexa_kitsune.amTcc.AmActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j3.h f4095a = new j3.h("/u/([^/?#\\s]+)/p/([^/?#\\s]+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j3.h f4096b = new j3.h("/u/([^/?#\\s\"'<>&\\\\]+)/p/([^/?#\\s\"'<>&\\\\]+)");

    public static s2.a a(String str, j3.h hVar) {
        for (int i4 = 0; i4 < 3; i4++) {
            hVar.getClass();
            g2.j.q(str, "input");
            Matcher matcher = hVar.f2610c.matcher(str);
            g2.j.p(matcher, "matcher(...)");
            j3.e eVarC = g2.j.c(matcher, 0, str);
            if (eVarC != null) {
                return new s2.a(((j3.d) eVarC.a()).get(1), ((j3.d) eVarC.a()).get(2));
            }
            try {
                str = URLDecoder.decode(str, "UTF-8");
                g2.j.n(str);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String b(String str, String str2) throws JSONException, IOException {
        String strZ0;
        char c4;
        s2.a aVar;
        Object next;
        Iterator it = e2.a.K(Boolean.FALSE, Boolean.TRUE).iterator();
        String str3 = "";
        loop0: while (it.hasNext()) {
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uid", str);
            jSONObject2.put("pid", str2);
            jSONObject2.put("platform", "android");
            jSONObject2.put("appBuild", 1028425);
            jSONObject2.put("liteVersion", zBooleanValue);
            jSONObject2.put("acctTestMode", "normal");
            String string = jSONObject.put("data", jSONObject2).toString();
            g2.j.p(string, "toString(...)");
            URLConnection uRLConnectionOpenConnection = new URL("https://us-central1-alight-creative.cloudfunctions.net/requestProjectDownload").openConnection();
            g2.j.o(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
            try {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    Charset charset = j3.a.f2591a;
                    byte[] bytes = string.getBytes(charset);
                    g2.j.p(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    e2.a.k(outputStream, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    if (errorStream != null) {
                        Reader inputStreamReader = new InputStreamReader(errorStream, charset);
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
                        strZ0 = null;
                    }
                    if (strZ0 == null) {
                        strZ0 = "";
                    }
                    try {
                        JSONObject jSONObject3 = new JSONObject(strZ0);
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("result");
                        if (jSONObjectOptJSONObject == null || !g2.j.d(jSONObjectOptJSONObject.optString("result"), "success")) {
                            String[] strArr = new String[4];
                            strArr[0] = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("errorMessage") : null;
                            strArr[1] = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("error");
                            c4 = 2;
                            strArr[2] = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("message") : null;
                            strArr[3] = jSONObject3.optString("message");
                            ArrayList arrayList = new ArrayList();
                            for (int i4 = 0; i4 < 4; i4++) {
                                String str4 = strArr[i4];
                                if (str4 != null) {
                                    arrayList.add(str4);
                                }
                            }
                            Iterator it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!(!j3.m.K0((String) next)));
                            String str5 = (String) next;
                            if (str5 == null) {
                                str5 = "Proyek tidak dapat diunduh (HTTP " + responseCode + ")";
                            }
                            aVar = new s2.a(null, str5);
                            httpURLConnection.disconnect();
                        } else {
                            String strOptString = jSONObjectOptJSONObject.optString("downloadUri");
                            g2.j.n(strOptString);
                            aVar = j3.m.K0(strOptString) ^ true ? new s2.a(strOptString, "") : new s2.a(null, "Server tidak memberi alamat unduhan");
                            httpURLConnection.disconnect();
                            c4 = 2;
                        }
                    } catch (Exception unused) {
                        c4 = 2;
                        aVar = new s2.a(null, "Respons server tidak valid (HTTP " + responseCode + ")");
                    }
                    String str6 = (String) aVar.f4404c;
                    String str7 = (String) aVar.f4405d;
                    if (str6 != null) {
                        return str6;
                    }
                    if (!zBooleanValue) {
                        String lowerCase = str7.toLowerCase(Locale.ROOT);
                        g2.j.p(lowerCase, "toLowerCase(...)");
                        List listK = e2.a.K("size", "large", "big", "lite", "limit", "ukuran");
                        if (!listK.isEmpty()) {
                            Iterator it3 = listK.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (j3.m.D0(lowerCase, (String) it3.next(), false)) {
                                    }
                                }
                            }
                        }
                        str3 = str7;
                        break;
                    }
                    str3 = str7;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        e2.a.k(outputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        }
        if (j3.m.K0(str3)) {
            str3 = "Server menolak permintaan proyek";
        }
        throw new IOException(str3);
    }

    public static void d(String str, File file, l lVar) throws IOException {
        int i4;
        String str2;
        String strEncode = URLEncoder.encode(str, "UTF-8");
        g2.j.p(strEncode, "encode(...)");
        URLConnection uRLConnectionOpenConnection = new URL("https://firebasestorage.googleapis.com/v0/b/alight-creative.appspot.com/o/" + j3.m.S0(strEncode, "+", "%20") + "?alt=media").openConnection();
        g2.j.o(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                if (responseCode == 404) {
                    str2 = "Paket proyek tidak ditemukan di server";
                } else {
                    str2 = "Gagal mengunduh paket (HTTP " + responseCode + ")";
                }
                throw new IOException(str2);
            }
            long contentLengthLong = httpURLConnection.getContentLengthLong();
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[JarConfig.MAX_BUFFER_SIZE];
                    int i5 = -1;
                    long j4 = 0;
                    while (true) {
                        int i6 = inputStream.read(bArr);
                        if (i6 < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i6);
                        j4 += (long) i6;
                        if (contentLengthLong > 0 && (i4 = (int) ((((long) 100) * j4) / contentLengthLong)) != i5) {
                            lVar.c("Mengunduh paket... " + i4 + "%");
                            i5 = i4;
                        }
                        try {
                            throw th;
                        } catch (Throwable th) {
                            e2.a.k(inputStream, th);
                            throw th;
                        }
                    }
                    e2.a.k(fileOutputStream, null);
                    e2.a.k(inputStream, null);
                    if (file.length() == 0) {
                        throw new IOException("Paket proyek kosong");
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        e2.a.k(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    public final n0 c(AmActivity amActivity, String str, f fVar) throws IOException {
        s2.a aVar;
        try {
            fVar.c("Menghubungi server...");
        } catch (Exception unused) {
        }
        String string = j3.m.c1(str).toString();
        j3.h hVar = f4095a;
        s2.a aVarA = a(string, hVar);
        if (aVarA == null) {
            String string2 = j3.m.c1(str).toString();
            int i4 = 0;
            while (true) {
                if (i4 < 10) {
                    URLConnection uRLConnectionOpenConnection = new URL(j3.m.U0(string2, "http://") ? "https://".concat(j3.m.Q0("http://", string2)) : string2).openConnection();
                    g2.j.o(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(15000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
                    httpURLConnection.setRequestProperty("Accept", "text/html,application/xhtml+xml,*/*");
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        if (300 <= responseCode && responseCode < 400) {
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (headerField == null) {
                                httpURLConnection.disconnect();
                            } else {
                                string2 = new URL(new URL(string2), headerField).toString();
                                g2.j.p(string2, "toString(...)");
                                s2.a aVarA2 = a(string2, hVar);
                                if (aVarA2 != null) {
                                    httpURLConnection.disconnect();
                                    aVarA = aVarA2;
                                } else {
                                    httpURLConnection.disconnect();
                                    i4++;
                                }
                            }
                        } else if (200 > responseCode || responseCode >= 300) {
                            httpURLConnection.disconnect();
                        } else {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[300000];
                                int i5 = 0;
                                while (i5 < 300000) {
                                    int i6 = inputStream.read(bArr, i5, 300000 - i5);
                                    if (i6 <= 0) {
                                        break;
                                    }
                                    i5 += i6;
                                }
                                String str2 = new String(bArr, 0, i5, j3.a.f2591a);
                                e2.a.k(inputStream, null);
                                aVarA = a(str2, f4096b);
                                httpURLConnection.disconnect();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    e2.a.k(inputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        httpURLConnection.disconnect();
                        throw th3;
                    }
                }
                aVarA = null;
            }
        }
        if (aVarA == null) {
            throw new IOException("Link Alight Motion tidak dikenali");
        }
        String str3 = (String) aVarA.f4404c;
        String str4 = (String) aVarA.f4405d;
        try {
            aVar = new s2.a(b(str3, str4), null);
        } catch (IOException e4) {
            aVar = new s2.a("share/u/" + str3 + "/p/" + str4 + "/projectfiles.zip", e4);
        }
        String str5 = (String) aVar.f4404c;
        IOException iOException = (IOException) aVar.f4405d;
        try {
            fVar.c("Mengunduh paket...");
        } catch (Exception unused2) {
        }
        File file = new File(amActivity.getCacheDir(), "am_link_" + System.nanoTime() + ".zip");
        try {
            try {
                d(str5, file, new l(fVar));
                try {
                    fVar.c("Mengekstrak media...");
                } catch (Exception unused3) {
                }
                n0 n0VarH = q0.h(amActivity, str4, file);
                try {
                    file.delete();
                } catch (Exception unused4) {
                }
                return n0VarH;
            } catch (IOException e5) {
                if (iOException != null) {
                    throw iOException;
                }
                throw e5;
            }
        } catch (Throwable th4) {
            try {
                file.delete();
            } catch (Exception unused5) {
            }
            throw th4;
        }
    }
}
