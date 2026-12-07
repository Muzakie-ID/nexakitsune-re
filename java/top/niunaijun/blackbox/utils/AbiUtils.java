package top.niunaijun.blackbox.utils;

import java.io.Closeable;
import java.io.File;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class AbiUtils {
    private static final Map<File, AbiUtils> sAbiUtilsMap = new HashMap();
    private final Set<String> mLibs = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public AbiUtils(File file) throws Throwable {
        boolean zHasMoreElements;
        ?? r3 = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                    while (true) {
                        zHasMoreElements = enumerationEntries.hasMoreElements();
                        if (!zHasMoreElements) {
                            break;
                        }
                        String name = enumerationEntries.nextElement().getName();
                        if (name.startsWith("lib/arm64-v8a")) {
                            this.mLibs.add("arm64-v8a");
                        } else if (name.startsWith("lib/armeabi")) {
                            this.mLibs.add("armeabi");
                        } else if (name.startsWith("lib/armeabi-v7a")) {
                            this.mLibs.add("armeabi-v7a");
                        }
                    }
                    CloseUtils.close(zipFile2);
                    r3 = zHasMoreElements;
                } catch (Exception e4) {
                    e = e4;
                    zipFile = zipFile2;
                    e.printStackTrace();
                    CloseUtils.close(zipFile);
                    r3 = zipFile;
                } catch (Throwable th) {
                    th = th;
                    r3 = zipFile2;
                    CloseUtils.close(new Closeable[]{r3});
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static boolean isSupport(File file) {
        Map<File, AbiUtils> map = sAbiUtilsMap;
        AbiUtils abiUtils = map.get(file);
        if (abiUtils == null) {
            abiUtils = new AbiUtils(file);
            map.put(file, abiUtils);
        }
        if (abiUtils.isEmptyAib()) {
            return true;
        }
        return BlackBoxCore.is64Bit() ? abiUtils.is64Bit() : abiUtils.is32Bit();
    }

    public boolean is32Bit() {
        return this.mLibs.contains("armeabi") || this.mLibs.contains("armeabi-v7a");
    }

    public boolean is64Bit() {
        return this.mLibs.contains("arm64-v8a");
    }

    public boolean isEmptyAib() {
        return this.mLibs.isEmpty();
    }
}
