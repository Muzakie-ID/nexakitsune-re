package top.niunaijun.blackbox.utils;

import android.content.Context;
import android.os.Process;
import java.io.File;
import java.io.FileWriter;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class BBDiag {
    private static final String FILE_NAME = "bb_diag.txt";
    private static final int MAX_LINES = 300;
    private static int sCount;

    public static synchronized void log(String str, String str2) {
        if (sCount >= MAX_LINES) {
            return;
        }
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null) {
                return;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            sCount++;
            FileWriter fileWriter = new FileWriter(new File(externalFilesDir, FILE_NAME), true);
            try {
                fileWriter.write(System.currentTimeMillis() + " [pid " + Process.myPid() + "] " + str + ": " + str2 + ShellUtils.COMMAND_LINE_END);
                fileWriter.close();
            } catch (Throwable th) {
                fileWriter.close();
                throw th;
            }
        } catch (Throwable unused) {
        }
    }
}
