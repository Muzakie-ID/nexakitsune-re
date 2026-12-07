package d1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.x;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2.e f1259a = new g2.e(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f1260b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f1261c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f1262d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f1263e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f1264f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f1265g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f1266h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f1267i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f1268j = {48, 48, 50, 0};

    public static byte[] a(c[] cVarArr, byte[] bArr) throws IOException {
        int i4 = 0;
        int length = 0;
        for (c cVar : cVarArr) {
            length += ((((cVar.f1256g * 2) + 7) & (-8)) / 8) + (cVar.f1254e * 2) + b(cVar.f1250a, cVar.f1251b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + cVar.f1255f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f1264f)) {
            int length2 = cVarArr.length;
            while (i4 < length2) {
                c cVar2 = cVarArr[i4];
                m(byteArrayOutputStream, cVar2, b(cVar2.f1250a, cVar2.f1251b, bArr));
                o(byteArrayOutputStream, cVar2);
                l(byteArrayOutputStream, cVar2);
                n(byteArrayOutputStream, cVar2);
                i4++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                m(byteArrayOutputStream, cVar3, b(cVar3.f1250a, cVar3.f1251b, bArr));
            }
            int length3 = cVarArr.length;
            while (i4 < length3) {
                c cVar4 = cVarArr[i4];
                o(byteArrayOutputStream, cVar4);
                l(byteArrayOutputStream, cVar4);
                n(byteArrayOutputStream, cVar4);
                i4++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f1266h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f1265g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return x.h(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static int c(int i4, int i5, int i6) {
        if (i4 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i4 == 2) {
            return i5;
        }
        if (i4 == 4) {
            return i5 + i6;
        }
        throw new IllegalStateException(x.f("Unexpected flag: ", i4));
    }

    public static void d(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static int[] e(ByteArrayInputStream byteArrayInputStream, int i4) {
        int[] iArr = new int[i4];
        int iZ = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iZ += (int) e2.a.Z(byteArrayInputStream, 2);
            iArr[i5] = iZ;
        }
        return iArr;
    }

    public static c[] f(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) throws IOException {
        byte[] bArr3 = f1267i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f1268j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iZ = (int) e2.a.Z(fileInputStream, 2);
            byte[] bArrX = e2.a.X(fileInputStream, (int) e2.a.Z(fileInputStream, 4), (int) e2.a.Z(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrX);
            try {
                c[] cVarArrH = h(byteArrayInputStream, bArr2, iZ, cVarArr);
                byteArrayInputStream.close();
                return cVarArrH;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f1262d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iZ2 = (int) e2.a.Z(fileInputStream, 1);
        byte[] bArrX2 = e2.a.X(fileInputStream, (int) e2.a.Z(fileInputStream, 4), (int) e2.a.Z(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrX2);
        try {
            c[] cVarArrG = g(byteArrayInputStream2, iZ2, cVarArr);
            byteArrayInputStream2.close();
            return cVarArrG;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static c[] g(ByteArrayInputStream byteArrayInputStream, int i4, c[] cVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i4 != cVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i4];
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iZ = (int) e2.a.Z(byteArrayInputStream, 2);
            iArr[i5] = (int) e2.a.Z(byteArrayInputStream, 2);
            strArr[i5] = new String(e2.a.W(byteArrayInputStream, iZ), StandardCharsets.UTF_8);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            c cVar = cVarArr[i6];
            if (!cVar.f1251b.equals(strArr[i6])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i7 = iArr[i6];
            cVar.f1254e = i7;
            cVar.f1257h = e(byteArrayInputStream, i7);
        }
        return cVarArr;
    }

    public static c[] h(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i4, c[] cVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i4 != cVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            e2.a.Z(byteArrayInputStream, 2);
            String str = new String(e2.a.W(byteArrayInputStream, (int) e2.a.Z(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jZ = e2.a.Z(byteArrayInputStream, 4);
            int iZ = (int) e2.a.Z(byteArrayInputStream, 2);
            c cVar = null;
            if (cVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i6 = 0; i6 < cVarArr.length; i6++) {
                    if (cVarArr[i6].f1251b.equals(strSubstring)) {
                        cVar = cVarArr[i6];
                        break;
                    }
                }
            }
            if (cVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            cVar.f1253d = jZ;
            int[] iArrE = e(byteArrayInputStream, iZ);
            if (Arrays.equals(bArr, f1266h)) {
                cVar.f1254e = iZ;
                cVar.f1257h = iArrE;
            }
        }
        return cVarArr;
    }

    public static c[] i(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f1263e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iZ = (int) e2.a.Z(fileInputStream, 1);
        byte[] bArrX = e2.a.X(fileInputStream, (int) e2.a.Z(fileInputStream, 4), (int) e2.a.Z(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrX);
        try {
            c[] cVarArrJ = j(byteArrayInputStream, str, iZ);
            byteArrayInputStream.close();
            return cVarArrJ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static c[] j(ByteArrayInputStream byteArrayInputStream, String str, int i4) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iZ = (int) e2.a.Z(byteArrayInputStream, 2);
            int iZ2 = (int) e2.a.Z(byteArrayInputStream, 2);
            cVarArr[i5] = new c(str, new String(e2.a.W(byteArrayInputStream, iZ), StandardCharsets.UTF_8), e2.a.Z(byteArrayInputStream, 4), iZ2, (int) e2.a.Z(byteArrayInputStream, 4), (int) e2.a.Z(byteArrayInputStream, 4), new int[iZ2], new TreeMap());
        }
        for (int i6 = 0; i6 < i4; i6++) {
            c cVar = cVarArr[i6];
            int iAvailable = byteArrayInputStream.available() - cVar.f1255f;
            int iZ3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = cVar.f1258i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iZ3 += (int) e2.a.Z(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iZ3), 1);
                for (int iZ4 = (int) e2.a.Z(byteArrayInputStream, 2); iZ4 > 0; iZ4--) {
                    e2.a.Z(byteArrayInputStream, 2);
                    int iZ5 = (int) e2.a.Z(byteArrayInputStream, 1);
                    if (iZ5 != 6 && iZ5 != 7) {
                        while (iZ5 > 0) {
                            e2.a.Z(byteArrayInputStream, 1);
                            for (int iZ6 = (int) e2.a.Z(byteArrayInputStream, 1); iZ6 > 0; iZ6--) {
                                e2.a.Z(byteArrayInputStream, 2);
                            }
                            iZ5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            cVar.f1257h = e(byteArrayInputStream, cVar.f1254e);
            int i7 = cVar.f1256g;
            BitSet bitSetValueOf = BitSet.valueOf(e2.a.W(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = bitSetValueOf.get(c(2, i8, i7)) ? 2 : 0;
                if (bitSetValueOf.get(c(4, i8, i7))) {
                    i9 |= 4;
                }
                if (i9 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i8));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i8), Integer.valueOf(i9 | num.intValue()));
                }
            }
        }
        return cVarArr;
    }

    public static boolean k(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, c[] cVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f1262d;
        int i4 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f1263e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(cVarArr, bArr3);
                e2.a.q0(byteArrayOutputStream, cVarArr.length, 1);
                e2.a.q0(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrO = e2.a.o(bArrA);
                e2.a.q0(byteArrayOutputStream, bArrO.length, 4);
                byteArrayOutputStream.write(bArrO);
                return true;
            }
            byte[] bArr4 = f1265g;
            if (Arrays.equals(bArr, bArr4)) {
                e2.a.q0(byteArrayOutputStream, cVarArr.length, 1);
                for (c cVar : cVarArr) {
                    int size = cVar.f1258i.size() * 4;
                    String strB = b(cVar.f1250a, cVar.f1251b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    e2.a.r0(byteArrayOutputStream, strB.getBytes(charset).length);
                    e2.a.r0(byteArrayOutputStream, cVar.f1257h.length);
                    e2.a.q0(byteArrayOutputStream, size, 4);
                    e2.a.q0(byteArrayOutputStream, cVar.f1252c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = cVar.f1258i.keySet().iterator();
                    while (it.hasNext()) {
                        e2.a.r0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        e2.a.r0(byteArrayOutputStream, 0);
                    }
                    for (int i5 : cVar.f1257h) {
                        e2.a.r0(byteArrayOutputStream, i5);
                    }
                }
                return true;
            }
            byte[] bArr5 = f1264f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(cVarArr, bArr5);
                e2.a.q0(byteArrayOutputStream, cVarArr.length, 1);
                e2.a.q0(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrO2 = e2.a.o(bArrA2);
                e2.a.q0(byteArrayOutputStream, bArrO2.length, 4);
                byteArrayOutputStream.write(bArrO2);
                return true;
            }
            byte[] bArr6 = f1266h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            e2.a.r0(byteArrayOutputStream, cVarArr.length);
            for (c cVar2 : cVarArr) {
                String strB2 = b(cVar2.f1250a, cVar2.f1251b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                e2.a.r0(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap treeMap = cVar2.f1258i;
                e2.a.r0(byteArrayOutputStream, treeMap.size());
                e2.a.r0(byteArrayOutputStream, cVar2.f1257h.length);
                e2.a.q0(byteArrayOutputStream, cVar2.f1252c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    e2.a.r0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i6 : cVar2.f1257h) {
                    e2.a.r0(byteArrayOutputStream, i6);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            e2.a.r0(byteArrayOutputStream2, cVarArr.length);
            int i7 = 2;
            int i8 = 2;
            for (c cVar3 : cVarArr) {
                e2.a.q0(byteArrayOutputStream2, cVar3.f1252c, 4);
                e2.a.q0(byteArrayOutputStream2, cVar3.f1253d, 4);
                e2.a.q0(byteArrayOutputStream2, cVar3.f1256g, 4);
                String strB3 = b(cVar3.f1250a, cVar3.f1251b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                e2.a.r0(byteArrayOutputStream2, length2);
                i8 = i8 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i8 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            }
            l lVar = new l(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(lVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            for (int i10 = 0; i10 < cVarArr.length; i10++) {
                try {
                    c cVar4 = cVarArr[i10];
                    e2.a.r0(byteArrayOutputStream3, i10);
                    e2.a.r0(byteArrayOutputStream3, cVar4.f1254e);
                    i9 = i9 + 4 + (cVar4.f1254e * 2);
                    l(byteArrayOutputStream3, cVar4);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            l lVar2 = new l(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(lVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < cVarArr.length) {
                try {
                    c cVar5 = cVarArr[i11];
                    Iterator it3 = cVar5.f1258i.entrySet().iterator();
                    int iIntValue = i4;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        n(byteArrayOutputStream5, cVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            o(byteArrayOutputStream6, cVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            e2.a.r0(byteArrayOutputStream4, i11);
                            int length3 = byteArray3.length + i7 + byteArray4.length;
                            int i13 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            e2.a.q0(byteArrayOutputStream4, length3, 4);
                            e2.a.r0(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length3;
                            i11++;
                            arrayList3 = arrayList4;
                            i4 = 0;
                            i7 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            l lVar3 = new l(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(lVar3);
            long j4 = 4;
            long size2 = j4 + j4 + 4 + ((long) (arrayList2.size() * 16));
            e2.a.q0(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                l lVar4 = (l) arrayList2.get(i14);
                e2.a.q0(byteArrayOutputStream, x.d(lVar4.f1277a), 4);
                e2.a.q0(byteArrayOutputStream, size2, 4);
                boolean z3 = lVar4.f1279c;
                byte[] bArr7 = lVar4.f1278b;
                if (z3) {
                    long length4 = bArr7.length;
                    byte[] bArrO3 = e2.a.o(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrO3);
                    e2.a.q0(byteArrayOutputStream, bArrO3.length, 4);
                    e2.a.q0(byteArrayOutputStream, length4, 4);
                    length = bArrO3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    e2.a.q0(byteArrayOutputStream, bArr7.length, 4);
                    e2.a.q0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i14++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        int iIntValue = 0;
        for (int i4 : cVar.f1257h) {
            Integer numValueOf = Integer.valueOf(i4);
            e2.a.r0(byteArrayOutputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, c cVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        e2.a.r0(byteArrayOutputStream, str.getBytes(charset).length);
        e2.a.r0(byteArrayOutputStream, cVar.f1254e);
        e2.a.q0(byteArrayOutputStream, cVar.f1255f, 4);
        e2.a.q0(byteArrayOutputStream, cVar.f1252c, 4);
        e2.a.q0(byteArrayOutputStream, cVar.f1256g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        byte[] bArr = new byte[(((cVar.f1256g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : cVar.f1258i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = iIntValue2 & 2;
            int i5 = cVar.f1256g;
            if (i4 != 0) {
                int iC = c(2, iIntValue, i5);
                int i6 = iC / 8;
                bArr[i6] = (byte) ((1 << (iC % 8)) | bArr[i6]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iC2 = c(4, iIntValue, i5);
                int i7 = iC2 / 8;
                bArr[i7] = (byte) ((1 << (iC2 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        int i4 = 0;
        for (Map.Entry entry : cVar.f1258i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                e2.a.r0(byteArrayOutputStream, iIntValue - i4);
                e2.a.r0(byteArrayOutputStream, 0);
                i4 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0197 A[Catch: all -> 0x0194, TRY_ENTER, TryCatch #25 {all -> 0x0194, blocks: (B:96:0x0172, B:98:0x017e, B:109:0x0197, B:110:0x019c), top: B:258:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a9 A[Catch: IllegalStateException -> 0x018d, IOException -> 0x018f, FileNotFoundException -> 0x0192, TRY_LEAVE, TryCatch #28 {FileNotFoundException -> 0x0192, IOException -> 0x018f, IllegalStateException -> 0x018d, blocks: (B:94:0x016a, B:99:0x0188, B:118:0x01a9, B:116:0x01a6, B:115:0x01a3), top: B:270:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3 A[Catch: all -> 0x01f2, TRY_LEAVE, TryCatch #10 {all -> 0x01f2, blocks: (B:135:0x01d7, B:137:0x01e3, B:146:0x01f5), top: B:244:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x01f5 A[Catch: all -> 0x01f2, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x01f2, blocks: (B:135:0x01d7, B:137:0x01e3, B:146:0x01f5), top: B:244:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0213  */
    /* JADX WARN: Code duplicated, block: B:162:0x021d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0221  */
    /* JADX WARN: Code duplicated, block: B:171:0x023b A[Catch: all -> 0x025e, TRY_LEAVE, TryCatch #31 {all -> 0x025e, blocks: (B:168:0x0233, B:169:0x0235, B:171:0x023b), top: B:259:0x0233 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x028d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0296  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:258:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x016a A[EXC_TOP_SPLITTER, PHI: r6
  0x016a: PHI (r6v24 char) = (r6v31 char), (r6v32 char), (r6v28 char) binds: [B:89:0x0160, B:91:0x0164, B:92:0x0166] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    /* JADX WARN: Code duplicated, block: B:98:0x017e A[Catch: all -> 0x0194, TRY_LEAVE, TryCatch #25 {all -> 0x0194, blocks: (B:96:0x0172, B:98:0x017e, B:109:0x0197, B:110:0x019c), top: B:258:0x0172 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void p(Context context, l.a aVar, d dVar, boolean z3) {
        ?? A;
        IOException iOException;
        int i4;
        c[] cVarArrI;
        c[] cVarArr;
        b bVar;
        d dVar2;
        c[] cVarArr2;
        ?? r6;
        byte[] bArr;
        ?? r7;
        boolean z4;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr2;
        int i5;
        ?? r8;
        ?? r11;
        byte[] bArr3;
        ByteArrayOutputStream byteArrayOutputStream;
        int i6;
        FileInputStream fileInputStreamA;
        boolean zEquals;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z3) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j4 = dataInputStream.readLong();
                            dataInputStream.close();
                            boolean z5 = j4 == packageInfo.lastUpdateTime;
                            if (z5) {
                                dVar.n(2, null);
                            }
                            if (z5) {
                                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                                k.c(context, false);
                                return;
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i7 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            b bVar2 = new b(assets, aVar, dVar, name, file2);
            byte[] bArr4 = bVar2.f1244c;
            if (bArr4 == null) {
                bVar2.b(3, Integer.valueOf(i7));
            } else if (file2.canWrite()) {
                bVar2.f1247f = true;
                byte[] bArr5 = f1260b;
                try {
                    A = bVar2.a(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e4) {
                    dVar.n(6, e4);
                    A = 0;
                } catch (IOException e5) {
                    dVar.n(7, e5);
                    A = 0;
                }
                try {
                    if (A != 0) {
                        try {
                            if (!Arrays.equals(bArr5, e2.a.W(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            cVarArrI = i(A, e2.a.W(A, 4), bVar2.f1246e);
                            try {
                                A.close();
                                A = A;
                            } catch (IOException e6) {
                                IOException iOException2 = e6;
                                dVar.n(7, iOException2);
                                A = iOException2;
                            }
                            bVar2.f1248g = cVarArrI;
                        } catch (IOException e7) {
                            i4 = 7;
                            dVar.n(7, e7);
                            try {
                                A.close();
                            } catch (IOException e8) {
                                iOException = e8;
                                dVar.n(i4, iOException);
                                cVarArrI = null;
                                A = A;
                                bVar2.f1248g = cVarArrI;
                                cVarArr = bVar2.f1248g;
                                if (cVarArr != null) {
                                    i6 = Build.VERSION.SDK_INT;
                                    A = 24;
                                    char c4 = 24;
                                    A = 24;
                                    if (i6 >= 24) {
                                        bVar = bVar2;
                                    } else {
                                        bVar = bVar2;
                                    }
                                } else {
                                    bVar = bVar2;
                                }
                                dVar2 = bVar.f1243b;
                                cVarArr2 = bVar.f1248g;
                                r6 = A;
                                if (cVarArr2 != null) {
                                    bArr3 = bVar.f1244c;
                                    r6 = bArr3;
                                    if (bArr3 != null) {
                                        if (!bVar.f1247f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(bArr5);
                                                byteArrayOutputStream.write(bArr3);
                                                if (k(byteArrayOutputStream, bArr3, cVarArr2)) {
                                                    bVar.f1249h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    bVar.f1248g = null;
                                                    r6 = bArr3;
                                                } else {
                                                    dVar2.n(5, null);
                                                    bVar.f1248g = null;
                                                    byteArrayOutputStream.close();
                                                    r6 = bArr3;
                                                }
                                            } catch (Throwable th4) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    th4.addSuppressed(th5);
                                                    throw th4;
                                                }
                                            }
                                        } catch (IOException e9) {
                                            dVar2.n(7, e9);
                                        } catch (IllegalStateException e10) {
                                            dVar2.n(8, e10);
                                        }
                                    }
                                }
                                bArr = bVar.f1249h;
                                if (bArr == null) {
                                    z4 = false;
                                    r8 = 1;
                                } else {
                                    try {
                                        if (!bVar.f1247f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                try {
                                                    fileOutputStream = new FileOutputStream(bVar.f1245d);
                                                    try {
                                                        try {
                                                            bArr2 = new byte[512];
                                                            while (true) {
                                                                i5 = byteArrayInputStream.read(bArr2);
                                                                if (i5 > 0) {
                                                                    fileOutputStream.write(bArr2, 0, i5);
                                                                } else {
                                                                    r8 = 1;
                                                                    try {
                                                                        bVar.b(1, null);
                                                                        fileOutputStream.close();
                                                                        byteArrayInputStream.close();
                                                                        bVar.f1249h = null;
                                                                        bVar.f1248g = null;
                                                                        z4 = true;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                    }
                                                                }
                                                                th = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th;
                                                                } catch (Throwable th7) {
                                                                    th.addSuppressed(th7);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            Throwable th9 = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th9;
                                                            } catch (Throwable th10) {
                                                                th9.addSuppressed(th10);
                                                                throw th9;
                                                            }
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                }
                                            } catch (FileNotFoundException e11) {
                                                e = e11;
                                                r6 = 1;
                                                bVar.b(6, e);
                                                r7 = r6;
                                                bVar.f1249h = null;
                                                bVar.f1248g = null;
                                                z4 = false;
                                                r8 = r7;
                                            } catch (IOException e12) {
                                                e = e12;
                                                r6 = 1;
                                                bVar.b(7, e);
                                                r7 = r6;
                                                bVar.f1249h = null;
                                                bVar.f1248g = null;
                                                z4 = false;
                                                r8 = r7;
                                            }
                                        } catch (FileNotFoundException e13) {
                                            e = e13;
                                            bVar.b(6, e);
                                            r7 = r6;
                                            bVar.f1249h = null;
                                            bVar.f1248g = null;
                                            z4 = false;
                                            r8 = r7;
                                        } catch (IOException e14) {
                                            e = e14;
                                            bVar.b(7, e);
                                            r7 = r6;
                                            bVar.f1249h = null;
                                            bVar.f1248g = null;
                                            z4 = false;
                                            r8 = r7;
                                        }
                                    } catch (Throwable th13) {
                                        bVar.f1249h = null;
                                        bVar.f1248g = null;
                                        throw th13;
                                    }
                                }
                                if (z4) {
                                    d(packageInfo, filesDir);
                                }
                                if (!z4) {
                                    r11 = 0;
                                } else {
                                    r11 = 0;
                                }
                                k.c(context, r11);
                            }
                            cVarArrI = null;
                            A = A;
                        } catch (IllegalStateException e15) {
                            try {
                                dVar.n(8, e15);
                                try {
                                    A.close();
                                } catch (IOException e16) {
                                    iOException = e16;
                                    i4 = 7;
                                    dVar.n(i4, iOException);
                                    cVarArrI = null;
                                    A = A;
                                    bVar2.f1248g = cVarArrI;
                                    cVarArr = bVar2.f1248g;
                                    if (cVarArr != null) {
                                        i6 = Build.VERSION.SDK_INT;
                                        A = 24;
                                        char c5 = 24;
                                        A = 24;
                                        if (i6 >= 24) {
                                            bVar = bVar2;
                                        } else {
                                            bVar = bVar2;
                                        }
                                    } else {
                                        bVar = bVar2;
                                    }
                                    dVar2 = bVar.f1243b;
                                    cVarArr2 = bVar.f1248g;
                                    r6 = A;
                                    if (cVarArr2 != null) {
                                        bArr3 = bVar.f1244c;
                                        r6 = bArr3;
                                        if (bArr3 != null) {
                                            if (!bVar.f1247f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(bArr5);
                                            byteArrayOutputStream.write(bArr3);
                                            if (k(byteArrayOutputStream, bArr3, cVarArr2)) {
                                                dVar2.n(5, null);
                                                bVar.f1248g = null;
                                                byteArrayOutputStream.close();
                                                r6 = bArr3;
                                            } else {
                                                bVar.f1249h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                bVar.f1248g = null;
                                                r6 = bArr3;
                                            }
                                        }
                                    }
                                    bArr = bVar.f1249h;
                                    if (bArr == null) {
                                        if (!bVar.f1247f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayInputStream = new ByteArrayInputStream(bArr);
                                        fileOutputStream = new FileOutputStream(bVar.f1245d);
                                        bArr2 = new byte[512];
                                        while (true) {
                                            i5 = byteArrayInputStream.read(bArr2);
                                            if (i5 > 0) {
                                                fileOutputStream.write(bArr2, 0, i5);
                                            } else {
                                                r8 = 1;
                                                bVar.b(1, null);
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                bVar.f1249h = null;
                                                bVar.f1248g = null;
                                                z4 = true;
                                            }
                                            th = th;
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    z4 = false;
                                    r8 = 1;
                                    if (z4) {
                                        d(packageInfo, filesDir);
                                    }
                                    if (!z4) {
                                        r11 = 0;
                                    } else {
                                        r11 = 0;
                                    }
                                    k.c(context, r11);
                                }
                                cVarArrI = null;
                                A = A;
                            } catch (Throwable th14) {
                                th = th14;
                                Throwable th15 = th;
                                try {
                                    A.close();
                                    throw th15;
                                } catch (IOException e17) {
                                    dVar.n(7, e17);
                                    throw th15;
                                }
                            }
                        }
                    }
                    cVarArr = bVar2.f1248g;
                    if (cVarArr != null) {
                        i6 = Build.VERSION.SDK_INT;
                        A = 24;
                        char c6 = 24;
                        A = 24;
                        if (i6 >= 24 || i6 > 33) {
                            bVar = bVar2;
                        } else if (i6 != 24) {
                            c6 = 25;
                            A = 25;
                            c6 = 25;
                            if (i6 != 25) {
                                switch (i6) {
                                    case 31:
                                    case 32:
                                    case 33:
                                        try {
                                            fileInputStreamA = bVar2.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                try {
                                                    zEquals = Arrays.equals(f1261c, e2.a.W(fileInputStreamA, 4));
                                                    if (!zEquals) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    bVar2.f1248g = f(fileInputStreamA, e2.a.W(fileInputStreamA, 4), bArr4, cVarArr);
                                                    fileInputStreamA.close();
                                                    bVar = bVar2;
                                                    A = zEquals;
                                                } catch (Throwable th16) {
                                                    try {
                                                        fileInputStreamA.close();
                                                        throw th16;
                                                    } catch (Throwable th17) {
                                                        th16.addSuppressed(th17);
                                                        throw th16;
                                                    }
                                                }
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                bVar = null;
                                                A = c6;
                                            }
                                        } catch (FileNotFoundException e18) {
                                            dVar.n(9, e18);
                                        } catch (IOException e19) {
                                            dVar.n(7, e19);
                                        } catch (IllegalStateException e20) {
                                            bVar2.f1248g = null;
                                            dVar.n(8, e20);
                                        }
                                        if (bVar == null) {
                                            bVar = bVar2;
                                        }
                                        break;
                                    default:
                                        bVar = bVar2;
                                        break;
                                }
                            } else {
                                fileInputStreamA = bVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA != null) {
                                    zEquals = Arrays.equals(f1261c, e2.a.W(fileInputStreamA, 4));
                                    if (!zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    bVar2.f1248g = f(fileInputStreamA, e2.a.W(fileInputStreamA, 4), bArr4, cVarArr);
                                    fileInputStreamA.close();
                                    bVar = bVar2;
                                    A = zEquals;
                                } else {
                                    if (fileInputStreamA != null) {
                                        fileInputStreamA.close();
                                    }
                                    bVar = null;
                                    A = c6;
                                }
                                if (bVar == null) {
                                    bVar = bVar2;
                                }
                            }
                        } else {
                            fileInputStreamA = bVar2.a(assets, "dexopt/baseline.profm");
                            if (fileInputStreamA != null) {
                                zEquals = Arrays.equals(f1261c, e2.a.W(fileInputStreamA, 4));
                                if (!zEquals) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                bVar2.f1248g = f(fileInputStreamA, e2.a.W(fileInputStreamA, 4), bArr4, cVarArr);
                                fileInputStreamA.close();
                                bVar = bVar2;
                                A = zEquals;
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                }
                                bVar = null;
                                A = c6;
                            }
                            if (bVar == null) {
                                bVar = bVar2;
                            }
                        }
                    } else {
                        bVar = bVar2;
                    }
                    dVar2 = bVar.f1243b;
                    cVarArr2 = bVar.f1248g;
                    r6 = A;
                    if (cVarArr2 != null) {
                        bArr3 = bVar.f1244c;
                        r6 = bArr3;
                        if (bArr3 != null) {
                            if (!bVar.f1247f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr5);
                            byteArrayOutputStream.write(bArr3);
                            if (k(byteArrayOutputStream, bArr3, cVarArr2)) {
                                dVar2.n(5, null);
                                bVar.f1248g = null;
                                byteArrayOutputStream.close();
                                r6 = bArr3;
                            } else {
                                bVar.f1249h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                bVar.f1248g = null;
                                r6 = bArr3;
                            }
                        }
                    }
                    bArr = bVar.f1249h;
                    if (bArr == null) {
                        if (!bVar.f1247f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr);
                        fileOutputStream = new FileOutputStream(bVar.f1245d);
                        bArr2 = new byte[512];
                        while (true) {
                            i5 = byteArrayInputStream.read(bArr2);
                            if (i5 > 0) {
                                fileOutputStream.write(bArr2, 0, i5);
                            } else {
                                r8 = 1;
                                bVar.b(1, null);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                bVar.f1249h = null;
                                bVar.f1248g = null;
                                z4 = true;
                            }
                            th = th;
                            fileOutputStream.close();
                            throw th;
                        }
                    }
                    z4 = false;
                    r8 = 1;
                    if (z4) {
                        d(packageInfo, filesDir);
                    }
                    if (!z4 && z3) {
                        r11 = r8;
                    }
                    k.c(context, r11);
                } catch (Throwable th18) {
                    th = th18;
                }
            } else {
                bVar2.b(4, null);
            }
            r11 = 0;
            k.c(context, r11);
        } catch (PackageManager.NameNotFoundException e21) {
            dVar.n(7, e21);
            k.c(context, false);
        }
    }
}
