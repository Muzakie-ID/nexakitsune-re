package b3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e2.a {
    public static List s0(Object[] objArr) {
        g2.j.q(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        g2.j.p(listAsList, "asList(...)");
        return listAsList;
    }

    public static int t0(Iterable iterable, int i4) {
        g2.j.q(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i4;
    }

    public static boolean u0(char[] cArr, char c4) {
        int length = cArr.length;
        int i4 = 0;
        while (i4 < length) {
            if (c4 == cArr[i4]) {
                return i4 >= 0;
            }
            i4++;
        }
        return false;
    }

    public static final void v0(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        g2.j.q(objArr, "<this>");
        g2.j.q(objArr2, "destination");
        System.arraycopy(objArr, i5, objArr2, i4, i6 - i5);
    }

    public static void w0(File file, File file2) {
        if (!file.exists()) {
            throw new a(file, null, "The source file doesn't exist.", 2);
        }
        if (file2.exists() && !file2.delete()) {
            throw new a(file, file2, "Tried to overwrite the destination, but failed to delete it.", 1);
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new b(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                g2.j.y(fileInputStream, fileOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
                e2.a.k(fileOutputStream, null);
                e2.a.k(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    e2.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                e2.a.k(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean x0(File file) {
        g gVar = new g(new i(file));
        while (true) {
            boolean z3 = true;
            while (gVar.hasNext()) {
                File file2 = (File) gVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z3) {
                    }
                }
                z3 = false;
            }
            return z3;
        }
    }

    public static char y0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }
}
