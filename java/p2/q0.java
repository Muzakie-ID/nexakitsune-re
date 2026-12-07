package p2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import com.nexa_kitsune.amTcc.AmActivity;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import com.nexa_kitsune.amTcc.NativeInjectorEngine;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import o2.w0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile m f4124a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4125b = e2.a.g0("mp3", "m4a", "aac", "wav", "ogg", "oga", "opus", "flac", "amr", "wma");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f4126c = e2.a.g0("jpg", "jpeg", "png", "gif", "webp", "heic");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f4127d = e2.a.g0("mp4", "mov", "mpg", "mpeg", "3gp", "3gpp");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f4128e = e2.a.g0("m4a", "aac", "wav", "mp3", "ogg", "oga", "opus", "flac");

    public static ArrayList A(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String string = j3.m.c1(str).toString();
        linkedHashSet.add(string);
        String strQ0 = j3.m.Q0("am:", j3.m.Q0("am-docs:", j3.m.Q0("amproj:", string)));
        linkedHashSet.add(strQ0);
        try {
            linkedHashSet.add(URLDecoder.decode(strQ0, "UTF-8"));
        } catch (Exception unused) {
        }
        Iterator it = t2.j.E0(linkedHashSet).iterator();
        while (it.hasNext()) {
            String strR0 = j3.m.R0((String) it.next());
            linkedHashSet.add(j3.m.X0(strR0, '/', strR0));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (!j3.m.K0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String a(String str, String str2) {
        String strQuote = Pattern.quote(str2);
        g2.j.p(strQuote, "quote(...)");
        String str3 = "(?:^|[\\s<])" + strQuote + "\\s*=\\s*\"([^\"]*)\"";
        g2.j.q(str3, "pattern");
        Pattern patternCompile = Pattern.compile(str3);
        g2.j.p(patternCompile, "compile(...)");
        g2.j.q(str, "input");
        Matcher matcher = patternCompile.matcher(str);
        g2.j.p(matcher, "matcher(...)");
        j3.e eVarC = g2.j.c(matcher, 0, str);
        if (eVarC == null) {
            return null;
        }
        return k((String) ((j3.d) eVarC.a()).get(1));
    }

    public static List b(Context context, String str) {
        g2.j.q(context, "ctx");
        l0 l0VarC = c(context, str);
        if (l0VarC != null) {
            return e2.a.J(l0VarC);
        }
        File file = new File(e(context, str), "audio.json");
        boolean zExists = file.exists();
        List list = t2.l.f4569c;
        if (zExists) {
            try {
                JSONArray jSONArray = new JSONArray(e2.a.Y(file));
                g3.c cVarN0 = e2.a.n0(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                Iterator it = cVarN0.iterator();
                while (((g3.b) it).f2136e) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((g3.b) it).b());
                    l0 l0Var = null;
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("path");
                        g2.j.n(strOptString);
                        if (strOptString.length() != 0) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("name");
                            if (j3.m.K0(strOptString2)) {
                                strOptString2 = j3.m.Y0(strOptString);
                            }
                            l0Var = new l0(strOptString2, strOptString, jSONObjectOptJSONObject.optLong("startMs", 0L), jSONObjectOptJSONObject.optLong("endMs", 0L), jSONObjectOptJSONObject.optLong("durMs", 0L));
                        }
                    }
                    if (l0Var != null) {
                        arrayList.add(l0Var);
                    }
                }
                list = arrayList;
            } catch (Exception unused) {
            }
        }
        return list;
    }

    public static l0 c(Context context, String str) {
        g2.j.q(context, "ctx");
        File file = new File(e(context, str), "audio_manual.json");
        if (!file.exists()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(e2.a.Y(file));
            String strOptString = jSONObject.optString("path");
            g2.j.n(strOptString);
            if (strOptString.length() != 0 && new File(strOptString).exists()) {
                String strOptString2 = jSONObject.optString("name");
                if (j3.m.K0(strOptString2)) {
                    strOptString2 = j3.m.Y0(strOptString);
                }
                return new l0(strOptString2, strOptString, jSONObject.optLong("startMs", 0L), jSONObject.optLong("endMs", 0L), jSONObject.optLong("durMs", 0L));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static o0 d(AmActivity amActivity, String str, String str2, String str3) throws IllegalAccessException, JSONException, IOException, InvocationTargetException {
        int length;
        g2.j.q(str, "xml");
        g2.j.q(str2, "nama");
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (e(amActivity, String.valueOf(jCurrentTimeMillis)).exists()) {
            jCurrentTimeMillis++;
        }
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        e(amActivity, strValueOf).mkdirs();
        l(amActivity, strValueOf).mkdirs();
        e2.a.p0(new File(e(amActivity, strValueOf), "project.xml"), str);
        String string = j3.m.c1(str2).toString();
        if (j3.m.K0(string)) {
            string = "Proyek Baru";
        }
        String str4 = string;
        long j4 = Long.parseLong(strValueOf);
        try {
            length = NativeInjectorEngine.f1208a.bacaDaftarFotoXml(str).length;
        } catch (Throwable unused) {
            length = 0;
        }
        o0 o0Var = new o0(strValueOf, str4, str3, j4, length, "");
        x(amActivity, o0Var);
        return o0Var;
    }

    public static File e(Context context, String str) {
        g2.j.q(context, "ctx");
        g2.j.q(str, "id");
        return new File(u(context), str);
    }

    public static long f(File file) {
        Long lC0;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        long jLongValue = 0;
        try {
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null && (lC0 = j3.k.C0(strExtractMetadata)) != null) {
                jLongValue = lC0.longValue();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused2) {
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Exception unused3) {
        }
        return jLongValue;
    }

    public static String g(String str) {
        String lowerCase = j3.m.X0(str, '.', "").toLowerCase(Locale.ROOT);
        g2.j.p(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static n0 h(AmActivity amActivity, String str, File file) throws IOException {
        String strGroup;
        g2.j.q(str, "pid");
        File file2 = new File(amActivity.getCacheDir(), "am_stage_" + System.nanoTime());
        file2.mkdirs();
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            int i4 = 1;
            HashSet hashSet = new HashSet(g2.j.f0(1));
            hashSet.add(new String[]{"thumb.jpg"}[0]);
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                String strE1 = "";
                while (nextEntry != null) {
                    if (!nextEntry.isDirectory()) {
                        String name = nextEntry.getName();
                        g2.j.p(name, "getName(...)");
                        String strR0 = j3.m.R0(name);
                        String strX0 = j3.m.X0(strR0, '/', strR0);
                        String strG = g(strX0);
                        if (j3.m.F0(strX0, "manifest.txt")) {
                            String str2 = new String(g2.j.y0(zipInputStream), j3.a.f2591a);
                            char[] cArr = new char[i4];
                            cArr[0] = 65279;
                            strE1 = j3.m.e1(str2, cArr);
                        } else if (g2.j.d(strG, "xml")) {
                            String str3 = new String(g2.j.y0(zipInputStream), j3.a.f2591a);
                            char[] cArr2 = new char[i4];
                            cArr2[0] = 65279;
                            arrayList.add(j3.m.e1(str3, cArr2));
                        } else if (f4126c.contains(strG) || f4127d.contains(strG) || f4128e.contains(strG)) {
                            String strM = m(strX0, hashSet);
                            File file3 = new File(file2, strM);
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            try {
                                g2.j.y(zipInputStream, fileOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
                                e2.a.k(fileOutputStream, null);
                                arrayList2.add(file3);
                                map.put(strM, strX0);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    e2.a.k(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    }
                    nextEntry = zipInputStream.getNextEntry();
                    i4 = 1;
                }
                e2.a.k(zipInputStream, null);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    if (j3.m.D0((String) obj, "<scene", false)) {
                        arrayList3.add(obj);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                }
                if (arrayList.isEmpty()) {
                    throw new IOException("File proyek tidak ditemukan di dalam paket");
                }
                f.c cVarO = o(arrayList, strE1, arrayList2, map, file2);
                boolean z3 = ((List) cVarO.f1370b).size() > 1;
                List list = (List) cVarO.f1370b;
                ArrayList arrayList4 = new ArrayList(b3.k.t0(list, 10));
                int i5 = 0;
                for (Object obj2 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        e2.a.l0();
                        throw null;
                    }
                    String str4 = (String) obj2;
                    Pattern patternCompile = Pattern.compile("<scene\\b[^>]*>");
                    g2.j.p(patternCompile, "compile(...)");
                    g2.j.q(str4, "input");
                    Matcher matcher = patternCompile.matcher(str4);
                    g2.j.p(matcher, "matcher(...)");
                    j3.e eVarC = g2.j.c(matcher, 0, str4);
                    if (eVarC != null) {
                        strGroup = eVarC.f2603a.group();
                        g2.j.p(strGroup, "group(...)");
                    } else {
                        strGroup = null;
                    }
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    String strA = a(strGroup, "title");
                    String string = strA != null ? j3.m.c1(strA).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    if (j3.m.K0(string)) {
                        string = z3 ? str + " (" + i6 + ")" : str;
                    }
                    arrayList4.add(new p0(str4, string));
                    i5 = i6;
                }
                if (arrayList4.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                String str5 = ((p0) arrayList4.get(0)).f4120a;
                if (arrayList4.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                return new n0(str5, ((p0) arrayList4.get(0)).f4121b, (List) cVarO.f1371c, strE1, (Map) cVarO.f1372d, file2, arrayList4);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    e2.a.k(zipInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                b3.k.x0(file2);
            } catch (Exception unused) {
            }
            throw th5;
        }
    }

    public static o0 i(Context context, String str) {
        g2.j.q(context, "ctx");
        g2.j.q(str, "id");
        File file = new File(e(context, str), "meta.json");
        if (!file.exists()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(e2.a.Y(file));
            String strOptString = jSONObject.optString("id", str);
            String str2 = j3.m.K0(strOptString) ? str : strOptString;
            String strOptString2 = jSONObject.optString("name", "Proyek");
            String str3 = j3.m.K0(strOptString2) ? "Proyek" : strOptString2;
            String strOptString3 = jSONObject.optString("sourceType", "XML");
            g2.j.p(strOptString3, "optString(...)");
            long jOptLong = jSONObject.optLong("createdAt", 0L);
            int iOptInt = jSONObject.optInt("slotCount", 0);
            String strOptString4 = jSONObject.optString("thumbPath", "");
            g2.j.p(strOptString4, "optString(...)");
            return new o0(str2, str3, strOptString3, jOptLong, iOptInt, strOptString4);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void j(AmProjectActivity amProjectActivity, String str) {
        try {
            l0 l0VarC = c(amProjectActivity, str);
            if (l0VarC != null) {
                new File(l0VarC.f4091b).delete();
            }
        } catch (Exception unused) {
        }
        try {
            new File(e(amProjectActivity, str), "audio_manual.json").delete();
        } catch (Exception unused2) {
        }
    }

    public static String k(String str) {
        return j3.m.S0(j3.m.S0(j3.m.S0(j3.m.S0(j3.m.S0(str, "&quot;", "\""), "&apos;", "'"), "&lt;", "<"), "&gt;", ">"), "&amp;", "&");
    }

    public static File l(f.m mVar, String str) {
        g2.j.q(mVar, "ctx");
        g2.j.q(str, "id");
        return new File(e(mVar, str), "media");
    }

    public static String m(String str, HashSet hashSet) {
        String strG = g(str);
        String strA1 = j3.m.a1(str, str);
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9_-]+");
        g2.j.p(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strA1).replaceAll("_");
        g2.j.p(strReplaceAll, "replaceAll(...)");
        int i4 = 1;
        String strD1 = j3.m.d1(strReplaceAll, '_');
        if (j3.m.K0(strD1)) {
            strD1 = "media";
        }
        String strF1 = j3.n.f1(60, strD1);
        String str2 = strF1 + "." + strG;
        while (true) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            g2.j.p(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                return str2;
            }
            str2 = strF1 + "_" + i4 + "." + strG;
            i4++;
        }
    }

    public static String n(String str) {
        String lowerCase = j3.m.c1(str).toString().toLowerCase(Locale.ROOT);
        g2.j.p(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02b6  */
    public static f.c o(ArrayList arrayList, String str, ArrayList arrayList2, HashMap map, File file) throws NoSuchAlgorithmException {
        Pattern pattern;
        Pattern pattern2;
        String string;
        String strQ;
        String str2;
        String str3;
        String str4;
        Object next;
        HashMap map2;
        String str5;
        Object next2;
        Object next3;
        String str6;
        Object obj;
        ArrayList<m0> arrayList3 = new ArrayList();
        g2.j.q(str, "<this>");
        Iterator it = new i3.c(j3.m.N0(str, new String[]{"\r\n", ShellUtils.COMMAND_LINE_END, "\r"}, false, 0), new w0(4, str)).iterator();
        while (it.hasNext()) {
            String string2 = j3.m.c1((String) it.next()).toString();
            if (j3.m.D0(string2, ":", false)) {
                String string3 = j3.m.c1(j3.m.Z0(string2, ":")).toString();
                String strW0 = j3.m.W0(string2, ":");
                String string4 = j3.m.c1(j3.m.Z0(strW0, ":")).toString();
                boolean z3 = j3.m.D0(strW0, ":", false) && string4.length() > 0 && !j3.m.D0(string4, ".", false) && string4.length() >= 16;
                if (z3) {
                    strW0 = j3.m.W0(strW0, ":");
                }
                String string5 = j3.m.c1(strW0).toString();
                if (!z3) {
                    string4 = string3;
                }
                arrayList3.add(new m0(string3, string4, string5));
            }
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            File file2 = (File) it2.next();
            String strP = p(file2, map);
            map3.put(n(strP), file2);
            String upperCase = j3.m.a1(strP, strP).toUpperCase(Locale.ROOT);
            g2.j.p(upperCase, "toUpperCase(...)");
            map4.put(upperCase, file2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        j3.h hVar = new j3.h("<media\\b[^>]*>");
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Iterator it4 = j3.h.a(hVar, (String) it3.next()).iterator();
            while (it4.hasNext()) {
                String strGroup = ((j3.e) it4.next()).f2603a.group();
                g2.j.p(strGroup, "group(...)");
                linkedHashSet.add(strGroup);
            }
        }
        Iterator it5 = linkedHashSet.iterator();
        while (it5.hasNext()) {
            String str7 = (String) it5.next();
            String strA = a(str7, "uri");
            String str8 = strA == null ? "" : strA;
            String strA2 = a(str7, "sig");
            if (strA2 == null) {
                strA2 = "";
            }
            String strA3 = a(str7, "filename");
            if (strA3 == null) {
                strA3 = "";
            }
            String strA4 = a(str7, "title");
            String str9 = strA4 == null ? "" : strA4;
            String str10 = "";
            String strQ0 = j3.m.Q0("am-docs:", j3.m.Q0("amproj:", str8));
            List<String> listK = e2.a.K(strA3, str9, strQ0, str8);
            Iterator it6 = arrayList3.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    str3 = str8;
                    str4 = strQ0;
                    next = null;
                    break;
                }
                next = it6.next();
                str3 = str8;
                m0 m0Var = (m0) next;
                if (!j3.m.K0(strA2)) {
                    str4 = strQ0;
                    if (j3.m.F0(m0Var.f4097a, strA2) || j3.m.F0(m0Var.f4098b, strA2)) {
                        break;
                    }
                } else {
                    str4 = strQ0;
                }
                str8 = str3;
                strQ0 = str4;
            }
            m0 m0Var2 = (m0) next;
            if (m0Var2 == null) {
                Iterator it7 = arrayList3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        map2 = map7;
                        obj = null;
                        break;
                    }
                    Object next4 = it7.next();
                    Iterator it8 = it7;
                    m0 m0Var3 = (m0) next4;
                    if (!listK.isEmpty()) {
                        for (String str11 : listK) {
                            if (!j3.m.K0(str11)) {
                                ArrayList arrayListA = A(str11);
                                if (arrayListA.isEmpty()) {
                                    continue;
                                } else {
                                    Iterator it9 = arrayListA.iterator();
                                    while (it9.hasNext()) {
                                        Object obj2 = next4;
                                        map2 = map7;
                                        if (g2.j.d(n((String) it9.next()), n(m0Var3.f4099c))) {
                                            obj = obj2;
                                            break;
                                        }
                                        map7 = map2;
                                        next4 = obj2;
                                    }
                                }
                            }
                            map7 = map7;
                            next4 = next4;
                        }
                    }
                    it7 = it8;
                    map7 = map7;
                }
                m0Var2 = (m0) obj;
            } else {
                map2 = map7;
            }
            m0 m0Var4 = m0Var2;
            String str12 = m0Var4 != null ? m0Var4.f4099c : null;
            Collection collectionJ = str12 != null ? e2.a.J(str12) : t2.l.f4569c;
            HashMap map8 = map6;
            ArrayList arrayList4 = new ArrayList(collectionJ.size() + listK.size());
            arrayList4.addAll(listK);
            arrayList4.addAll(collectionJ);
            String[] strArr = new String[3];
            String str13 = m0Var4 != null ? m0Var4.f4097a : null;
            if (str13 == null) {
                str13 = str10;
            }
            strArr[0] = str13;
            String str14 = m0Var4 != null ? m0Var4.f4098b : null;
            if (str14 == null) {
                str14 = str10;
            }
            strArr[1] = str14;
            strArr[2] = strA2;
            File fileR = r(map3, map4, arrayList4, e2.a.K(strArr));
            if (m0Var4 == null || (str6 = m0Var4.f4098b) == null) {
                str5 = strA2;
            } else {
                if (!(!j3.m.K0(str6))) {
                    str6 = null;
                }
                if (str6 == null) {
                    str5 = strA2;
                } else {
                    str5 = str6;
                }
            }
            ArrayList arrayList5 = new ArrayList(b3.k.t0(listK, 10));
            Iterator it10 = listK.iterator();
            while (it10.hasNext()) {
                arrayList5.add(g((String) it10.next()));
            }
            Iterator it11 = arrayList5.iterator();
            do {
                if (!it11.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it11.next();
            } while (((String) next2).length() <= 0);
            String str15 = (String) next2;
            Iterator it12 = it5;
            String str16 = str4;
            HashMap map9 = map2;
            HashMap map10 = map5;
            String strQ2 = q(linkedHashMap, map5, map, fileR, str5, str15 != null ? str15 : "");
            if (strQ2 != null) {
                Iterator it13 = e2.a.K(strA3, str9, str16).iterator();
                do {
                    if (!it13.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    next3 = it13.next();
                } while (!(!j3.m.K0((String) next3)));
                map8.put(strQ2, next3);
                String[] strArr2 = new String[5];
                strArr2[0] = str3;
                strArr2[1] = str16;
                strArr2[2] = strA3;
                strArr2[3] = str9;
                strArr2[4] = m0Var4 != null ? m0Var4.f4099c : null;
                s(map9, strQ2, strArr2);
            }
            it5 = it12;
            map7 = map9;
            map6 = map8;
            map5 = map10;
        }
        String str17 = "";
        HashMap map11 = map7;
        HashMap map12 = map5;
        HashMap map13 = map6;
        for (m0 m0Var5 : arrayList3) {
            File fileR2 = r(map3, map4, e2.a.J(m0Var5.f4099c), e2.a.K(m0Var5.f4097a, m0Var5.f4098b));
            if (fileR2 == null) {
                str2 = str17;
            } else {
                str2 = str17;
                String strQ3 = q(linkedHashMap, map12, map, fileR2, m0Var5.f4098b, "");
                if (strQ3 != null) {
                    String str18 = m0Var5.f4099c;
                    j$.util.Map.EL.putIfAbsent(map13, strQ3, j3.m.K0(str18) ? p(fileR2, map) : str18);
                    s(map11, strQ3, str18);
                }
            }
            str17 = str2;
        }
        String str19 = str17;
        Iterator it14 = arrayList2.iterator();
        while (it14.hasNext()) {
            File file3 = (File) it14.next();
            if (!linkedHashMap.containsKey(file3) && (strQ = q(linkedHashMap, map12, map, file3, "", "")) != null) {
                j$.util.Map.EL.putIfAbsent(map13, strQ, p(file3, map));
                s(map11, strQ, p(file3, map));
            }
        }
        ArrayList<s2.a> arrayList6 = new ArrayList();
        int i4 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            File file4 = (File) entry.getKey();
            String str20 = (String) entry.getValue();
            String lowerCase = str20.toLowerCase(Locale.ROOT);
            g2.j.p(lowerCase, "toLowerCase(...)");
            HashMap map14 = map12;
            if (g2.j.d(map14.get(lowerCase), file4)) {
                int i5 = i4 + 1;
                File file5 = new File(file, androidx.lifecycle.x.f(".tmp_", i4));
                if (!file4.renameTo(file5)) {
                    b3.k.w0(file4, file5);
                    file4.delete();
                }
                arrayList6.add(new s2.a(file5, str20));
                i4 = i5;
            } else {
                try {
                    file4.delete();
                } catch (Exception unused) {
                }
            }
            map12 = map14;
            map11 = map11;
        }
        HashMap map15 = map11;
        ArrayList arrayList7 = new ArrayList();
        for (s2.a aVar : arrayList6) {
            File file6 = (File) aVar.f4404c;
            File file7 = new File(file, (String) aVar.f4405d);
            if (!file6.renameTo(file7)) {
                b3.k.w0(file6, file7);
                file6.delete();
            }
            arrayList7.add(file7);
        }
        Pattern patternCompile = Pattern.compile("[ \\t]*<media\\b[^>]*?/>[ \\t]*\\r?\\n?");
        g2.j.p(patternCompile, "compile(...)");
        Pattern patternCompile2 = Pattern.compile("[ \\t]*<media\\b[^>]*>[\\s\\S]*?</media>[ \\t]*\\r?\\n?");
        g2.j.p(patternCompile2, "compile(...)");
        Pattern patternCompile3 = Pattern.compile("(\\s[A-Za-z_][\\w:.-]*=\")((?:amproj|am-docs):[^\"]*)(\")");
        g2.j.p(patternCompile3, "compile(...)");
        ArrayList arrayList8 = new ArrayList(b3.k.t0(arrayList, 10));
        Iterator it15 = arrayList.iterator();
        while (it15.hasNext()) {
            String str21 = (String) it15.next();
            g2.j.q(str21, "input");
            String strReplaceAll = patternCompile.matcher(str21).replaceAll(str19);
            g2.j.p(strReplaceAll, "replaceAll(...)");
            String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(str19);
            g2.j.p(strReplaceAll2, "replaceAll(...)");
            w0 w0Var = new w0(1, map15);
            Matcher matcher = patternCompile3.matcher(strReplaceAll2);
            g2.j.p(matcher, "matcher(...)");
            j3.e eVarC = g2.j.c(matcher, 0, strReplaceAll2);
            if (eVarC == null) {
                string = strReplaceAll2.toString();
                pattern = patternCompile;
                pattern2 = patternCompile2;
            } else {
                int length = strReplaceAll2.length();
                StringBuilder sb = new StringBuilder(length);
                int iIntValue = 0;
                while (true) {
                    Matcher matcher2 = eVarC.f2603a;
                    pattern = patternCompile;
                    pattern2 = patternCompile2;
                    sb.append((CharSequence) strReplaceAll2, iIntValue, Integer.valueOf(e2.a.n0(matcher2.start(), matcher2.end()).f2131c).intValue());
                    sb.append((CharSequence) w0Var.c(eVarC));
                    iIntValue = Integer.valueOf(e2.a.n0(matcher2.start(), matcher2.end()).f2132d).intValue() + 1;
                    eVarC = eVarC.b();
                    if (iIntValue >= length || eVarC == null) {
                        break;
                    }
                    patternCompile = pattern;
                    patternCompile2 = pattern2;
                }
                if (iIntValue < length) {
                    sb.append((CharSequence) strReplaceAll2, iIntValue, length);
                }
                string = sb.toString();
                g2.j.p(string, "toString(...)");
            }
            arrayList8.add(string);
            patternCompile = pattern;
            patternCompile2 = pattern2;
        }
        return new f.c(arrayList8, arrayList7, map13);
    }

    public static final String p(File file, HashMap map) {
        String str = (String) map.get(file.getName());
        if (str != null) {
            return str;
        }
        String name = file.getName();
        g2.j.p(name, "getName(...)");
        return name;
    }

    public static final String q(LinkedHashMap linkedHashMap, HashMap map, HashMap map2, File file, String str, String str2) throws NoSuchAlgorithmException {
        String str3;
        if (file != null && (str3 = (String) linkedHashMap.get(file)) != null) {
            return str3;
        }
        String lowerCase = (file != null ? g(p(file, map2)) : str2).toLowerCase(Locale.ROOT);
        g2.j.p(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[^a-z0-9]");
        g2.j.p(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("");
        g2.j.p(strReplaceAll, "replaceAll(...)");
        if (strReplaceAll.length() == 0) {
            return null;
        }
        String string = j3.m.c1(str).toString();
        if (string.length() == 0 && file != null) {
            String strP = p(file, map2);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] bytes = strP.getBytes(j3.a.f2591a);
            g2.j.p(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            g2.j.p(bArrDigest, "digest(...)");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int length = bArrDigest.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                byte b4 = bArrDigest[i4];
                i5++;
                if (i5 > 1) {
                    sb.append((CharSequence) "");
                }
                byte[] bArr = bArrDigest;
                String str4 = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b4)}, 1));
                g2.j.p(str4, "format(...)");
                sb.append((CharSequence) str4);
                i4++;
                bArrDigest = bArr;
            }
            sb.append((CharSequence) "");
            string = sb.toString();
            g2.j.p(string, "toString(...)");
        }
        Pattern patternCompile2 = Pattern.compile("[^A-Za-z0-9_-]");
        g2.j.p(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
        g2.j.p(strReplaceAll2, "replaceAll(...)");
        if (strReplaceAll2.length() == 0) {
            return null;
        }
        String str5 = strReplaceAll2 + "." + strReplaceAll;
        if (file != null) {
            linkedHashMap.put(file, str5);
            Locale locale = Locale.ROOT;
            String lowerCase2 = str5.toLowerCase(locale);
            g2.j.p(lowerCase2, "toLowerCase(...)");
            if (!map.containsKey(lowerCase2)) {
                String lowerCase3 = str5.toLowerCase(locale);
                g2.j.p(lowerCase3, "toLowerCase(...)");
                map.put(lowerCase3, file);
            }
        }
        return str5;
    }

    public static final File r(HashMap map, HashMap map2, List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!j3.m.K0(str)) {
                Iterator it2 = A(str).iterator();
                while (it2.hasNext()) {
                    File file = (File) map.get(n((String) it2.next()));
                    if (file != null) {
                        return file;
                    }
                }
            }
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (!j3.m.K0(str2)) {
                String upperCase = j3.m.c1(str2).toString().toUpperCase(Locale.ROOT);
                g2.j.p(upperCase, "toUpperCase(...)");
                File file2 = (File) map2.get(upperCase);
                if (file2 != null) {
                    return file2;
                }
            }
        }
        return null;
    }

    public static final void s(HashMap map, String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2 != null && !j3.m.K0(str2)) {
                Iterator it = A(str2).iterator();
                while (it.hasNext()) {
                    map.put(n((String) it.next()), str);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[PHI: r10
  0x0076: PHI (r10v6 java.io.File) = (r10v5 java.io.File), (r10v8 java.io.File) binds: [B:23:0x0062, B:27:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[PHI: r18
  0x008d: PHI (r18v3 java.lang.String[]) = (r18v0 java.lang.String[]), (r18v4 java.lang.String[]) binds: [B:39:0x00e1, B:33:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb A[Catch: all -> 0x0106, Exception -> 0x0109, TryCatch #4 {all -> 0x0106, blocks: (B:41:0x00ec, B:43:0x00fb, B:45:0x0101, B:49:0x0110, B:51:0x0118, B:53:0x011e, B:54:0x0122, B:56:0x012a, B:58:0x0130, B:62:0x0141, B:64:0x0147, B:66:0x014f), top: B:133:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0118 A[Catch: all -> 0x0106, Exception -> 0x0109, TryCatch #4 {all -> 0x0106, blocks: (B:41:0x00ec, B:43:0x00fb, B:45:0x0101, B:49:0x0110, B:51:0x0118, B:53:0x011e, B:54:0x0122, B:56:0x012a, B:58:0x0130, B:62:0x0141, B:64:0x0147, B:66:0x014f), top: B:133:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:56:0x012a A[Catch: all -> 0x0106, Exception -> 0x0109, TryCatch #4 {all -> 0x0106, blocks: (B:41:0x00ec, B:43:0x00fb, B:45:0x0101, B:49:0x0110, B:51:0x0118, B:53:0x011e, B:54:0x0122, B:56:0x012a, B:58:0x0130, B:62:0x0141, B:64:0x0147, B:66:0x014f), top: B:133:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:60:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f A[Catch: all -> 0x0106, Exception -> 0x0158, TRY_LEAVE, TryCatch #4 {all -> 0x0106, blocks: (B:41:0x00ec, B:43:0x00fb, B:45:0x0101, B:49:0x0110, B:51:0x0118, B:53:0x011e, B:54:0x0122, B:56:0x012a, B:58:0x0130, B:62:0x0141, B:64:0x0147, B:66:0x014f), top: B:133:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0196  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x009a, please report this as an issue */
    public static void t(AmActivity amActivity, String str, String str2, ArrayList arrayList) {
        String[] strArrBacaDaftarFotoXml;
        int i4;
        Set set;
        Bitmap bitmap;
        Bitmap bitmapDecodeFile;
        String strG;
        Set set2;
        String[] strArr;
        MediaMetadataRetriever mediaMetadataRetriever;
        int iIntValue;
        int iIntValue2;
        int i5;
        long j4;
        long j5;
        String str3;
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        long jLongValue;
        String strExtractMetadata4;
        Long lC0;
        Integer numB0;
        Integer numB1;
        int i6 = 0;
        try {
            strArrBacaDaftarFotoXml = NativeInjectorEngine.f1208a.bacaDaftarFotoXml(str2);
        } catch (Throwable unused) {
            strArrBacaDaftarFotoXml = new String[0];
        }
        if (strArrBacaDaftarFotoXml.length == 0 || arrayList.isEmpty()) {
            return;
        }
        k.a0 a0Var = new k.a0(arrayList);
        int length = strArrBacaDaftarFotoXml.length;
        ArrayList arrayList2 = new ArrayList(length);
        for (int i7 = 0; i7 < length; i7++) {
            arrayList2.add("");
        }
        int length2 = strArrBacaDaftarFotoXml.length;
        File file = null;
        while (true) {
            i4 = 1;
            set = f4127d;
            if (i6 >= length2) {
                break;
            }
            List listT0 = j3.m.T0(strArrBacaDaftarFotoXml[i6], new String[]{"|"});
            String str4 = (String) t2.j.z0(listT0, 3);
            if (str4 == null) {
                str4 = "";
            }
            boolean zU0 = j3.m.U0(str4, "TXT_");
            File fileA = a0Var.a((String) t2.j.z0(listT0, 1));
            if (fileA != null) {
                String name = fileA.getName();
                g2.j.p(name, "getName(...)");
                strG = g(name);
                set2 = f4126c;
                if (zU0 || set.contains(strG)) {
                    if (set2.contains(strG)) {
                        String absolutePath = fileA.getAbsolutePath();
                        g2.j.p(absolutePath, "getAbsolutePath(...)");
                        s2.a aVarU = g2.j.U(amActivity, absolutePath);
                        int iIntValue3 = ((Number) aVarU.f4404c).intValue();
                        int iIntValue4 = ((Number) aVarU.f4405d).intValue();
                        strArr = strArrBacaDaftarFotoXml;
                        str3 = fileA.getAbsolutePath() + "|" + iIntValue3 + "|" + iIntValue4;
                        a0Var = a0Var;
                        i5 = length2;
                    } else {
                        strArr = strArrBacaDaftarFotoXml;
                        if (set.contains(strG)) {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            iIntValue = 720;
                            iIntValue2 = 1280;
                            try {
                                try {
                                    mediaMetadataRetriever.setDataSource(fileA.getAbsolutePath());
                                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                    if (strExtractMetadata != null && (numB1 = j3.k.B0(strExtractMetadata)) != null) {
                                        iIntValue = numB1.intValue();
                                    }
                                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                    if (strExtractMetadata2 != null && (numB0 = j3.k.B0(strExtractMetadata2)) != null) {
                                        iIntValue2 = numB0.intValue();
                                    }
                                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                                    if (strExtractMetadata3 != null || (lC0 = j3.k.C0(strExtractMetadata3)) == null) {
                                        jLongValue = 0;
                                    } else {
                                        jLongValue = lC0.longValue() * 1000;
                                    }
                                    try {
                                        strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                                        i5 = length2;
                                        try {
                                            if (g2.j.d(strExtractMetadata4, "90") || g2.j.d(strExtractMetadata4, "270")) {
                                                int i8 = iIntValue2;
                                                iIntValue2 = iIntValue;
                                                iIntValue = i8;
                                            }
                                            try {
                                                mediaMetadataRetriever.release();
                                            } catch (Exception unused2) {
                                            }
                                            j5 = jLongValue;
                                        } catch (Exception unused3) {
                                            j4 = jLongValue;
                                            try {
                                                mediaMetadataRetriever.release();
                                            } catch (Exception unused4) {
                                            }
                                            j5 = j4;
                                        }
                                    } catch (Exception unused5) {
                                        i5 = length2;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Exception unused6) {
                                    }
                                    throw th;
                                }
                            } catch (Exception unused7) {
                                a0Var = a0Var;
                                i5 = length2;
                                j4 = 0;
                            }
                            str3 = fileA.getAbsolutePath() + "|" + iIntValue + "|" + iIntValue2 + "|" + j5;
                        }
                    }
                    if (str3 != null) {
                        arrayList2.set(i6, str3);
                        if (file == null && set2.contains(strG)) {
                            file = fileA;
                        }
                        if (file == null) {
                            file = fileA;
                        }
                    }
                } else {
                    strArr = strArrBacaDaftarFotoXml;
                }
                a0Var = a0Var;
                i5 = length2;
                str3 = null;
                if (str3 != null) {
                    arrayList2.set(i6, str3);
                    if (file == null) {
                        file = fileA;
                    }
                    if (file == null) {
                        file = fileA;
                    }
                }
            } else {
                fileA = !zU0 ? a0Var.a(str4) : null;
                if (fileA == null) {
                    strArr = strArrBacaDaftarFotoXml;
                    a0Var = a0Var;
                    i5 = length2;
                } else {
                    String name2 = fileA.getName();
                    g2.j.p(name2, "getName(...)");
                    strG = g(name2);
                    set2 = f4126c;
                    if (zU0) {
                        if (set2.contains(strG)) {
                            String absolutePath2 = fileA.getAbsolutePath();
                            g2.j.p(absolutePath2, "getAbsolutePath(...)");
                            s2.a aVarU2 = g2.j.U(amActivity, absolutePath2);
                            int iIntValue5 = ((Number) aVarU2.f4404c).intValue();
                            int iIntValue6 = ((Number) aVarU2.f4405d).intValue();
                            strArr = strArrBacaDaftarFotoXml;
                            str3 = fileA.getAbsolutePath() + "|" + iIntValue5 + "|" + iIntValue6;
                            a0Var = a0Var;
                            i5 = length2;
                        } else {
                            strArr = strArrBacaDaftarFotoXml;
                            if (set.contains(strG)) {
                                mediaMetadataRetriever = new MediaMetadataRetriever();
                                iIntValue = 720;
                                iIntValue2 = 1280;
                                mediaMetadataRetriever.setDataSource(fileA.getAbsolutePath());
                                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                if (strExtractMetadata != null) {
                                    iIntValue = numB1.intValue();
                                }
                                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                if (strExtractMetadata2 != null) {
                                    iIntValue2 = numB0.intValue();
                                }
                                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                                if (strExtractMetadata3 != null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = 0;
                                }
                                strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                                i5 = length2;
                                if (g2.j.d(strExtractMetadata4, "90")) {
                                    int i9 = iIntValue2;
                                    iIntValue2 = iIntValue;
                                    iIntValue = i9;
                                } else {
                                    int i10 = iIntValue2;
                                    iIntValue2 = iIntValue;
                                    iIntValue = i10;
                                }
                                mediaMetadataRetriever.release();
                                j5 = jLongValue;
                                str3 = fileA.getAbsolutePath() + "|" + iIntValue + "|" + iIntValue2 + "|" + j5;
                            } else {
                                a0Var = a0Var;
                                i5 = length2;
                                str3 = null;
                            }
                        }
                    } else if (set2.contains(strG)) {
                        String absolutePath3 = fileA.getAbsolutePath();
                        g2.j.p(absolutePath3, "getAbsolutePath(...)");
                        s2.a aVarU3 = g2.j.U(amActivity, absolutePath3);
                        int iIntValue7 = ((Number) aVarU3.f4404c).intValue();
                        int iIntValue8 = ((Number) aVarU3.f4405d).intValue();
                        strArr = strArrBacaDaftarFotoXml;
                        str3 = fileA.getAbsolutePath() + "|" + iIntValue7 + "|" + iIntValue8;
                        a0Var = a0Var;
                        i5 = length2;
                    } else {
                        strArr = strArrBacaDaftarFotoXml;
                        if (set.contains(strG)) {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            iIntValue = 720;
                            iIntValue2 = 1280;
                            mediaMetadataRetriever.setDataSource(fileA.getAbsolutePath());
                            strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                            if (strExtractMetadata != null) {
                                iIntValue = numB1.intValue();
                            }
                            strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                            if (strExtractMetadata2 != null) {
                                iIntValue2 = numB0.intValue();
                            }
                            strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                            if (strExtractMetadata3 != null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = 0;
                            }
                            strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                            i5 = length2;
                            if (g2.j.d(strExtractMetadata4, "90")) {
                                int i11 = iIntValue2;
                                iIntValue2 = iIntValue;
                                iIntValue = i11;
                            } else {
                                int i12 = iIntValue2;
                                iIntValue2 = iIntValue;
                                iIntValue = i12;
                            }
                            mediaMetadataRetriever.release();
                            j5 = jLongValue;
                            str3 = fileA.getAbsolutePath() + "|" + iIntValue + "|" + iIntValue2 + "|" + j5;
                        } else {
                            a0Var = a0Var;
                            i5 = length2;
                            str3 = null;
                        }
                    }
                    if (str3 != null) {
                        arrayList2.set(i6, str3);
                        if (file == null) {
                            file = fileA;
                        }
                        if (file == null) {
                            file = fileA;
                        }
                    }
                }
            }
            i6++;
            strArrBacaDaftarFotoXml = strArr;
            a0Var = a0Var;
            length2 = i5;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() > 0) {
                    y(amActivity, str, arrayList2);
                    break;
                }
            }
        }
        if (file != null) {
            try {
                String name3 = file.getName();
                g2.j.p(name3, "getName(...)");
                if (set.contains(g(name3))) {
                    MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever2.setDataSource(file.getAbsolutePath());
                        bitmapDecodeFile = mediaMetadataRetriever2.getFrameAtTime(0L);
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Exception unused8) {
                        }
                    } catch (Throwable th2) {
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Exception unused9) {
                        }
                        throw th2;
                    }
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                    while (true) {
                        int i13 = i4 * 2;
                        if (options.outWidth / i13 < 256 || options.outHeight / i13 < 256) {
                            break;
                        } else {
                            i4 = i13;
                        }
                    }
                    String absolutePath4 = file.getAbsolutePath();
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i4;
                    bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath4, options2);
                }
                bitmap = bitmapDecodeFile;
            } catch (Exception unused10) {
                bitmap = null;
            }
            if (bitmap != null) {
                z(amActivity, str, bitmap);
            }
        }
    }

    public static File u(Context context) {
        g2.j.q(context, "ctx");
        File file = new File(context.getFilesDir(), "am_projects");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e5 A[PHI: r20 r21 r22 r23 r25 r26
  0x01e5: PHI (r20v3 k.a0) = (r3v2 k.a0), (r20v4 k.a0) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r21v7 java.util.Iterator) = (r21v1 java.util.Iterator), (r21v8 java.util.Iterator) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r22v6 java.util.ArrayList) = (r22v2 java.util.ArrayList), (r22v7 java.util.ArrayList) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r23v5 java.util.ArrayList) = (r23v1 java.util.ArrayList), (r23v6 java.util.ArrayList) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r25v5 java.lang.String) = (r25v1 java.lang.String), (r25v6 java.lang.String) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r26v6 java.util.HashSet) = (r26v1 java.util.HashSet), (r26v7 java.util.HashSet) binds: [B:55:0x01e3, B:81:0x0253] A[DONT_GENERATE, DONT_INLINE]] */
    public static void v(AmActivity amActivity, String str, String str2, ArrayList arrayList, HashMap map) {
        String str3;
        HashSet hashSet;
        ArrayList arrayList2;
        String str4;
        ArrayList arrayList3;
        Iterator it;
        String str5;
        File file;
        ArrayList arrayList4;
        String str6;
        long j4;
        Long lC0;
        Long lC1;
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            str3 = "getName(...)";
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String name = ((File) next).getName();
            g2.j.p(name, "getName(...)");
            if (f4128e.contains(g(name))) {
                arrayList5.add(next);
            }
        }
        k.a0 a0Var = new k.a0(arrayList);
        ArrayList arrayList6 = new ArrayList(b3.k.t0(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String name2 = ((File) it3.next()).getName();
            g2.j.p(name2, "getName(...)");
            String lowerCase = name2.toLowerCase(Locale.ROOT);
            g2.j.p(lowerCase, "toLowerCase(...)");
            arrayList6.add(lowerCase);
        }
        HashSet hashSet2 = new HashSet(g2.j.f0(b3.k.t0(arrayList6, 12)));
        t2.j.C0(arrayList6, hashSet2);
        HashMap map2 = new HashMap();
        ArrayList arrayList7 = new ArrayList();
        HashSet hashSet3 = new HashSet();
        HashMap map3 = new HashMap();
        Iterator it4 = j3.h.a(new j3.h("<audio\\b[^>]*>"), str2).iterator();
        while (it4.hasNext()) {
            String strGroup = ((j3.e) it4.next()).f2603a.group();
            g2.j.p(strGroup, "group(...)");
            File fileA = a0Var.a(a(strGroup, "src"));
            if (fileA == null) {
                hashSet = hashSet2;
                arrayList2 = arrayList5;
                a0Var = a0Var;
                str6 = str3;
                arrayList4 = arrayList7;
                it = it4;
            } else {
                String name3 = fileA.getName();
                g2.j.p(name3, str3);
                String strG = g(name3);
                if (f4125b.contains(strG)) {
                    hashSet = hashSet2;
                    arrayList2 = arrayList5;
                    a0Var = a0Var;
                    str4 = str3;
                    file = fileA;
                    arrayList3 = arrayList7;
                    it = it4;
                    str5 = "getAbsolutePath(...)";
                } else if (f4127d.contains(strG)) {
                    String absolutePath = fileA.getAbsolutePath();
                    g2.j.p(absolutePath, "getAbsolutePath(...)");
                    Object obj = map2.get(absolutePath);
                    if (obj == null) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        File file2 = null;
                        try {
                            try {
                                mediaMetadataRetriever.setDataSource(fileA.getAbsolutePath());
                                it = it4;
                                try {
                                    boolean z3 = !g2.j.d(mediaMetadataRetriever.extractMetadata(16), "no");
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Exception unused) {
                                    }
                                    if (z3) {
                                        File fileL = l(amActivity, str);
                                        fileL.mkdirs();
                                        String name4 = fileA.getName();
                                        g2.j.p(name4, str3);
                                        String name5 = fileA.getName();
                                        g2.j.p(name5, str3);
                                        String strA1 = j3.m.a1(name4, name5);
                                        arrayList2 = arrayList5;
                                        arrayList3 = arrayList7;
                                        File file3 = new File(fileL, strA1.concat(".mp3"));
                                        str5 = "getAbsolutePath(...)";
                                        int i4 = 1;
                                        while (true) {
                                            String name6 = file3.getName();
                                            g2.j.p(name6, str3);
                                            str4 = str3;
                                            String lowerCase2 = name6.toLowerCase(Locale.ROOT);
                                            g2.j.p(lowerCase2, "toLowerCase(...)");
                                            if (!hashSet2.contains(lowerCase2)) {
                                                break;
                                            }
                                            file3 = new File(fileL, strA1 + "_sound" + i4 + ".mp3");
                                            i4++;
                                            str3 = str4;
                                            hashSet2 = hashSet2;
                                        }
                                        hashSet = hashSet2;
                                        try {
                                            try {
                                                b3.k.w0(fileA, file3);
                                                if (f(file3) <= 0) {
                                                    file3.delete();
                                                } else {
                                                    file2 = file3;
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        } catch (Exception unused3) {
                                            file3.delete();
                                        }
                                    } else {
                                        hashSet = hashSet2;
                                        arrayList2 = arrayList5;
                                        str4 = str3;
                                        arrayList3 = arrayList7;
                                        str5 = "getAbsolutePath(...)";
                                    }
                                } catch (Exception unused4) {
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Exception unused5) {
                                    }
                                }
                            } catch (Exception unused6) {
                                it = it4;
                            }
                            obj = file2;
                            map2.put(absolutePath, obj);
                        } catch (Throwable th) {
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Exception unused7) {
                            }
                            throw th;
                        }
                    } else {
                        hashSet = hashSet2;
                        arrayList2 = arrayList5;
                        str4 = str3;
                        arrayList3 = arrayList7;
                        it = it4;
                        str5 = "getAbsolutePath(...)";
                    }
                    file = (File) obj;
                    if (file == null) {
                        arrayList4 = arrayList3;
                        str6 = str4;
                    }
                } else {
                    hashSet = hashSet2;
                    arrayList2 = arrayList5;
                    a0Var = a0Var;
                    str6 = str3;
                    arrayList4 = arrayList7;
                    it = it4;
                }
                String strA = a(strGroup, "startTime");
                long jLongValue = (strA == null || (lC1 = j3.k.C0(strA)) == null) ? 0L : lC1.longValue();
                long jW = w(map3, file);
                String strA2 = a(strGroup, "endTime");
                long jLongValue2 = (strA2 == null || (lC0 = j3.k.C0(strA2)) == null) ? jW > 0 ? jLongValue + jW : jLongValue : lC0.longValue();
                if (jW > 0) {
                    j4 = jW;
                } else {
                    long j5 = jLongValue2 - jLongValue;
                    j4 = j5 >= 0 ? j5 : 0L;
                }
                if (hashSet3.add(file.getAbsolutePath() + "|" + jLongValue + "|" + jLongValue2)) {
                    String name7 = (String) map.get(fileA.getName());
                    if (name7 == null) {
                        name7 = fileA.getName();
                        str6 = str4;
                        g2.j.p(name7, str6);
                    } else {
                        str6 = str4;
                    }
                    String str7 = name7;
                    String absolutePath2 = file.getAbsolutePath();
                    g2.j.p(absolutePath2, str5);
                    l0 l0Var = new l0(str7, absolutePath2, jLongValue, jLongValue2, j4);
                    arrayList4 = arrayList3;
                    arrayList4.add(l0Var);
                } else {
                    arrayList4 = arrayList3;
                    str6 = str4;
                }
            }
            arrayList7 = arrayList4;
            str3 = str6;
            a0Var = a0Var;
            it4 = it;
            arrayList5 = arrayList2;
            hashSet2 = hashSet;
        }
        ArrayList arrayList8 = arrayList5;
        String str8 = str3;
        ArrayList<l0> arrayList9 = arrayList7;
        ArrayList arrayList10 = new ArrayList(b3.k.t0(arrayList9, 10));
        Iterator it5 = arrayList9.iterator();
        while (it5.hasNext()) {
            arrayList10.add(((l0) it5.next()).f4091b);
        }
        HashSet hashSet4 = new HashSet(g2.j.f0(b3.k.t0(arrayList10, 12)));
        t2.j.C0(arrayList10, hashSet4);
        ArrayList<File> arrayList11 = new ArrayList();
        for (Object obj2 : arrayList8) {
            if (!hashSet4.contains(((File) obj2).getAbsolutePath())) {
                arrayList11.add(obj2);
            }
        }
        for (File file4 : arrayList11) {
            long jW2 = w(map3, file4);
            String name8 = (String) map.get(file4.getName());
            if (name8 == null) {
                name8 = file4.getName();
                g2.j.p(name8, str8);
            }
            String absolutePath3 = file4.getAbsolutePath();
            g2.j.p(absolutePath3, "getAbsolutePath(...)");
            arrayList9.add(new l0(name8, absolutePath3, 0L, jW2, jW2));
        }
        if (!arrayList9.isEmpty()) {
            g2.j.q(str, "id");
            try {
                JSONArray jSONArray = new JSONArray();
                for (l0 l0Var2 : arrayList9) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", l0Var2.f4090a);
                    jSONObject.put("path", l0Var2.f4091b);
                    jSONObject.put("startMs", l0Var2.f4092c);
                    jSONObject.put("endMs", l0Var2.f4093d);
                    jSONObject.put("durMs", l0Var2.f4094e);
                    jSONArray.put(jSONObject);
                }
                File file5 = new File(e(amActivity, str), "audio.json");
                String string = jSONArray.toString();
                g2.j.p(string, "toString(...)");
                e2.a.p0(file5, string);
            } catch (Exception unused8) {
            }
        }
    }

    public static final long w(HashMap map, File file) {
        String absolutePath = file.getAbsolutePath();
        g2.j.p(absolutePath, "getAbsolutePath(...)");
        Object objValueOf = map.get(absolutePath);
        if (objValueOf == null) {
            objValueOf = Long.valueOf(f(file));
            map.put(absolutePath, objValueOf);
        }
        return ((Number) objValueOf).longValue();
    }

    public static void x(Context context, o0 o0Var) throws JSONException, IllegalAccessException, IOException, InvocationTargetException {
        JSONObject jSONObject = new JSONObject();
        String str = o0Var.f4111a;
        jSONObject.put("id", str);
        jSONObject.put("name", o0Var.f4112b);
        jSONObject.put("sourceType", o0Var.f4113c);
        jSONObject.put("createdAt", o0Var.f4114d);
        jSONObject.put("slotCount", o0Var.f4115e);
        jSONObject.put("thumbPath", o0Var.f4116f);
        File file = new File(e(context, str), "meta.json");
        String string = jSONObject.toString();
        g2.j.p(string, "toString(...)");
        e2.a.p0(file, string);
    }

    public static void y(f.m mVar, String str, List list) {
        g2.j.q(str, "id");
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            File file = new File(e(mVar, str), "slots.json");
            String string = jSONArray.toString();
            g2.j.p(string, "toString(...)");
            e2.a.p0(file, string);
        } catch (Exception unused) {
        }
    }

    public static void z(f.m mVar, String str, Bitmap bitmap) {
        g2.j.q(mVar, "ctx");
        g2.j.q(str, "id");
        g2.j.q(bitmap, "bmp");
        o0 o0VarI = i(mVar, str);
        if (o0VarI == null) {
            return;
        }
        try {
            float fMin = Math.min(1.0f, 256 / Math.max(bitmap.getWidth(), bitmap.getHeight()));
            if (fMin < 1.0f) {
                int width = (int) (bitmap.getWidth() * fMin);
                if (width < 1) {
                    width = 1;
                }
                int height = (int) (bitmap.getHeight() * fMin);
                if (height < 1) {
                    height = 1;
                }
                bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            }
            g2.j.n(bitmap);
            File fileL = l(mVar, str);
            fileL.mkdirs();
            File file = new File(fileL, "thumb.jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                e2.a.k(fileOutputStream, null);
                String absolutePath = file.getAbsolutePath();
                g2.j.p(absolutePath, "getAbsolutePath(...)");
                x(mVar, o0.a(o0VarI, null, 0, absolutePath, 31));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    e2.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }
}
