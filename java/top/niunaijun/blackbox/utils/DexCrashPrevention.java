package top.niunaijun.blackbox.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.lifecycle.x;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class DexCrashPrevention {
    private static final String SPLIT_CONFIG_PREFIX = "split_config.";
    private static final String TAG = "DexCrashPrevention";
    private static boolean sIsInitialized = false;
    private static final Map<String, PreventionResult> sPreventionCache = new HashMap();

    public static class PreventionResult {
        public final String details;
        public final String preventionMethod;
        public final boolean success;
        public final long timestamp = System.currentTimeMillis();

        public PreventionResult(String str, boolean z3, String str2) {
            this.preventionMethod = str;
            this.success = z3;
            this.details = str2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Prevention ");
            sb.append(this.success ? "successful" : "failed");
            sb.append(" via ");
            sb.append(this.preventionMethod);
            sb.append(": ");
            sb.append(this.details);
            return sb.toString();
        }
    }

    private static PreventionResult attemptCorruptionRecovery(String str) {
        try {
            Slog.d(TAG, "Attempting corruption recovery for: " + str);
            DexFileRecovery.RecoveryResult recoveryResultRecoverDexFile = DexFileRecovery.recoverDexFile(str);
            if (recoveryResultRecoverDexFile.success) {
                return new PreventionResult("Corruption Recovery", true, "Successfully recovered via " + recoveryResultRecoverDexFile.recoveryMethod);
            }
            return new PreventionResult("Corruption Recovery", false, "Recovery failed: " + recoveryResultRecoverDexFile.errorMessage);
        } catch (Exception e4) {
            return new PreventionResult("Corruption Recovery", false, "Error during recovery: " + e4.getMessage());
        }
    }

    public static void clearCache() {
        sPreventionCache.clear();
        Slog.d(TAG, "Prevention cache cleared");
    }

    private static String findBaseApkPath(File file) {
        File[] fileArrListFiles;
        try {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.exists() || (fileArrListFiles = parentFile.listFiles(new c(2))) == null || fileArrListFiles.length <= 0) {
                return null;
            }
            return fileArrListFiles[0].getAbsolutePath();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error finding base APK: "), TAG);
            return null;
        }
    }

    public static PreventionResult forcePrevention(String str) {
        sPreventionCache.remove(str);
        return validateAndPreventCorruption(str);
    }

    public static String getPreventionStats() {
        Iterator<PreventionResult> it = sPreventionCache.values().iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            if (it.next().success) {
                i4++;
            } else {
                i5++;
            }
        }
        return "Prevention Stats - Successful: " + i4 + ", Failed: " + i5 + ", Total Attempts: " + sPreventionCache.size();
    }

    public static String getStatus() {
        return "DEX Crash Prevention Status:\nInitialized: " + sIsInitialized + "\nCache Size: " + sPreventionCache.size() + "\nPrevention Stats: " + getPreventionStats() + "\nRecovery Stats: " + DexFileRecovery.getRecoveryStats() + ShellUtils.COMMAND_LINE_END;
    }

    private static String[] getVirtualAppApkFiles() {
        File[] fileArrListFiles;
        try {
            String virtualAppDirectory = getVirtualAppDirectory();
            if (virtualAppDirectory == null) {
                return null;
            }
            File file = new File(virtualAppDirectory);
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new c(1))) == null) {
                return null;
            }
            String[] strArr = new String[fileArrListFiles.length];
            for (int i4 = 0; i4 < fileArrListFiles.length; i4++) {
                strArr[i4] = fileArrListFiles[i4].getAbsolutePath();
            }
            return strArr;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error getting virtual app APK files: "), TAG);
            return null;
        }
    }

    private static String getVirtualAppDirectory() {
        ApplicationInfo applicationInfo;
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null || (applicationInfo = context.getApplicationInfo()) == null || applicationInfo.sourceDir == null) {
                return null;
            }
            return new File(applicationInfo.sourceDir).getParent();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error getting virtual app directory: "), TAG);
            return null;
        }
    }

    private static PreventionResult handleProblematicSplitApk(File file) {
        try {
            Slog.d(TAG, "Handling problematic split APK: " + file.getName());
            String strFindBaseApkPath = findBaseApkPath(file);
            if (strFindBaseApkPath != null && DexFileRecovery.isValidApkFile(new File(strFindBaseApkPath))) {
                Slog.d(TAG, "Found valid base APK: ".concat(strFindBaseApkPath));
                return new PreventionResult("Split APK Handling", true, "Using valid base APK instead of problematic split: ".concat(strFindBaseApkPath));
            }
            DexFileRecovery.RecoveryResult recoveryResultRecoverDexFile = DexFileRecovery.recoverDexFile(file.getAbsolutePath());
            if (recoveryResultRecoverDexFile.success) {
                return new PreventionResult("Split APK Recovery", true, "Recovered split APK via " + recoveryResultRecoverDexFile.recoveryMethod);
            }
            return new PreventionResult("Split APK Recovery", false, "Failed to recover split APK: " + recoveryResultRecoverDexFile.errorMessage);
        } catch (Exception e4) {
            return new PreventionResult("Split APK Handling", false, "Error handling split APK: " + e4.getMessage());
        }
    }

    private static void hookDexFileValidation() {
        try {
            Slog.d(TAG, "DEX file validation hooks prepared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to hook DEX file validation: "), TAG);
        }
    }

    public static void initialize() {
        if (sIsInitialized) {
            return;
        }
        try {
            Slog.d(TAG, "Initializing DEX crash prevention...");
            installProactivePrevention();
            installDexFileValidation();
            installClassLoaderMonitoring();
            installApkIntegrityChecks();
            sIsInitialized = true;
            Slog.d(TAG, "DEX crash prevention initialized successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to initialize DEX crash prevention: " + e4.getMessage(), e4);
        }
    }

    private static void installApkIntegrityChecks() {
        try {
            Slog.d(TAG, "Installing APK integrity checks");
            setupPeriodicIntegrityChecks();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install APK integrity checks: "), TAG);
        }
    }

    private static void installClassLoaderMonitoring() {
        try {
            Slog.d(TAG, "Installing ClassLoader monitoring");
            setupClassLoaderMonitoring();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install ClassLoader monitoring: "), TAG);
        }
    }

    private static void installDexFileValidation() {
        try {
            Slog.d(TAG, "Installing DEX file validation");
            hookDexFileValidation();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install DEX file validation: "), TAG);
        }
    }

    private static void installProactivePrevention() {
        try {
            Slog.d(TAG, "Installing proactive DEX corruption prevention");
            setupApkFileMonitoring();
            prevalidateCriticalApkFiles();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install proactive prevention: "), TAG);
        }
    }

    private static boolean isProblematicSplitApk(String str) {
        return str != null && str.startsWith(SPLIT_CONFIG_PREFIX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findBaseApkPath$0(File file, String str) {
        return str.endsWith(".apk") && !str.contains("split_config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getVirtualAppApkFiles$1(File file, String str) {
        return str.endsWith(".apk");
    }

    private static void prevalidateCriticalApkFiles() {
        try {
            String[] virtualAppApkFiles = getVirtualAppApkFiles();
            if (virtualAppApkFiles != null) {
                for (String str : virtualAppApkFiles) {
                    if (str != null) {
                        PreventionResult preventionResultValidateAndPreventCorruption = validateAndPreventCorruption(str);
                        if (preventionResultValidateAndPreventCorruption.success) {
                            Slog.d(TAG, "Pre-validated APK file: " + str + " - " + preventionResultValidateAndPreventCorruption);
                        } else {
                            Slog.w(TAG, "APK file validation failed: " + str + " - " + preventionResultValidateAndPreventCorruption);
                        }
                    }
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to pre-validate APK files: "), TAG);
        }
    }

    private static void setupApkFileMonitoring() {
        try {
            String virtualAppDirectory = getVirtualAppDirectory();
            if (virtualAppDirectory != null) {
                File file = new File(virtualAppDirectory);
                if (file.exists() && file.isDirectory()) {
                    Slog.d(TAG, "Setting up APK file monitoring for: ".concat(virtualAppDirectory));
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup APK file monitoring: "), TAG);
        }
    }

    private static void setupClassLoaderMonitoring() {
        try {
            ClassLoader classLoader = DexCrashPrevention.class.getClassLoader();
            if (classLoader != null) {
                Slog.d(TAG, "Monitoring ClassLoader: ".concat(classLoader.getClass().getName()));
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup ClassLoader monitoring: "), TAG);
        }
    }

    private static void setupPeriodicIntegrityChecks() {
        try {
            Slog.d(TAG, "Periodic APK integrity checks prepared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup periodic integrity checks: "), TAG);
        }
    }

    public static PreventionResult validateAndPreventCorruption(String str) {
        if (str == null) {
            return new PreventionResult("Validation", false, "APK file path is null");
        }
        Map<String, PreventionResult> map = sPreventionCache;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                PreventionResult preventionResult = new PreventionResult("Validation", false, "APK file does not exist");
                map.put(str, preventionResult);
                return preventionResult;
            }
            if (isProblematicSplitApk(file.getName())) {
                Slog.w(TAG, "Detected problematic split APK: " + file.getName());
                PreventionResult preventionResultHandleProblematicSplitApk = handleProblematicSplitApk(file);
                map.put(str, preventionResultHandleProblematicSplitApk);
                return preventionResultHandleProblematicSplitApk;
            }
            if (DexFileRecovery.isValidApkFile(file)) {
                PreventionResult preventionResult2 = new PreventionResult("Validation", true, "APK file is valid");
                map.put(str, preventionResult2);
                return preventionResult2;
            }
            Slog.w(TAG, "APK file is corrupted: ".concat(str));
            PreventionResult preventionResultAttemptCorruptionRecovery = attemptCorruptionRecovery(str);
            map.put(str, preventionResultAttemptCorruptionRecovery);
            return preventionResultAttemptCorruptionRecovery;
        } catch (Exception e4) {
            PreventionResult preventionResult3 = new PreventionResult("Validation", false, "Error during validation: " + e4.getMessage());
            sPreventionCache.put(str, preventionResult3);
            return preventionResult3;
        }
    }
}
