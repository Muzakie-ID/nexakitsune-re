package top.niunaijun.blackbox.utils;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipInputStream;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public class JarUtils {
    private static final String TAG = "JarUtils";

    public static String calculateFileHash(File file) {
        int i4;
        if (file != null && file.exists()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[JarConfig.DEFAULT_BUFFER_SIZE];
                while (true) {
                    int i5 = fileInputStream.read(bArr);
                    if (i5 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i5);
                }
                fileInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b4 : bArrDigest) {
                    String hexString = Integer.toHexString(b4 & 255);
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (IOException e4) {
                e = e4;
                Log.w(TAG, "Failed to calculate file hash", e);
                return null;
            } catch (NoSuchAlgorithmException e5) {
                e = e5;
                Log.w(TAG, "Failed to calculate file hash", e);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x009b: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:156), block:B:27:0x009a */
    public static void copyFileWithProgress(InputStream inputStream, File file, String str) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        if (inputStream == null) {
            throw new IOException("Input stream is null");
        }
        if (file == null) {
            throw new IOException("Target file is null");
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create target directory: " + parentFile);
        }
        FileOutputStream fileOutputStream2 = null;
        File file2 = null;
        try {
            try {
                try {
                    File fileCreateTempFile = File.createTempFile(file.getName(), ".tmp", parentFile);
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(fileCreateTempFile);
                        try {
                            byte[] bArr = new byte[JarConfig.DEFAULT_BUFFER_SIZE];
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long j4 = 0;
                            while (true) {
                                int i4 = inputStream.read(bArr);
                                if (i4 == -1) {
                                    break;
                                }
                                fileOutputStream3.write(bArr, 0, i4);
                                j4 += (long) i4;
                                if (j4 % 102400 == 0 && System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                    Log.d(TAG, "Copying " + str + ": " + (j4 / 1024) + "KB");
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                }
                            }
                            fileOutputStream3.flush();
                            fileOutputStream3.close();
                            if (!fileCreateTempFile.renameTo(file)) {
                                throw new IOException("Failed to move temporary file to target: " + file);
                            }
                            Log.d(TAG, "Successfully copied " + str + " (" + j4 + " bytes)");
                        } catch (IOException e4) {
                            e = e4;
                            file2 = fileCreateTempFile;
                            if (file2 != null && file2.exists() && !file2.delete()) {
                                Log.w(TAG, "Failed to delete temporary file: " + file2);
                            }
                            throw e;
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        throw th;
                    }
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (IOException e6) {
                        Log.w(TAG, "Failed to close output stream", e6);
                        throw th;
                    }
                }
            } catch (IOException e7) {
                e = e7;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
                throw th;
            }
            fileOutputStream2.close();
            throw th;
        }
    }

    public static boolean createDirectory(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        if (!file.mkdirs()) {
            return false;
        }
        file.setReadable(true, true);
        file.setWritable(true, true);
        return true;
    }

    public static String getJarInfo(File file) {
        if (file == null || !file.exists()) {
            return "File not found";
        }
        StringBuilder sb = new StringBuilder("Size: ");
        sb.append(file.length());
        sb.append(" bytes, ");
        if (verifyJarFile(file)) {
            sb.append("Valid JAR");
        } else {
            sb.append("Invalid JAR");
        }
        String strCalculateFileHash = calculateFileHash(file);
        if (strCalculateFileHash != null) {
            sb.append(", Hash: ");
            sb.append(strCalculateFileHash.substring(0, Math.min(16, strCalculateFileHash.length())));
        }
        return sb.toString();
    }

    public static int getOptimalBufferSize() {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory > 536870912) {
            return JarConfig.MAX_BUFFER_SIZE;
        }
        if (jMaxMemory > 268435456) {
            return 16384;
        }
        return JarConfig.DEFAULT_BUFFER_SIZE;
    }

    public static boolean safeDelete(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        int i4 = 0;
        while (i4 < 3) {
            if (file.delete()) {
                return true;
            }
            i4++;
            if (i4 < 3) {
                try {
                    Thread.sleep(i4 * 100);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        Log.w(TAG, "Failed to delete file after " + i4 + " attempts: " + file);
        return false;
    }

    public static boolean verifyJarFile(File file) {
        if (file == null || !file.exists() || file.length() == 0) {
            return false;
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            int i4 = 0;
            while (zipInputStream.getNextEntry() != null && (i4 = i4 + 1) <= 10) {
                try {
                    zipInputStream.closeEntry();
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            boolean z3 = i4 > 0;
            zipInputStream.close();
            return z3;
        } catch (IOException e4) {
            Log.w(TAG, "JAR file verification failed: " + file.getName(), e4);
            return false;
        }
    }
}
