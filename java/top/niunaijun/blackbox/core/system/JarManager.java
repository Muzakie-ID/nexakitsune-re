package top.niunaijun.blackbox.core.system;

import a.d;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.x;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.utils.JarUtils;

/* JADX INFO: loaded from: classes.dex */
public class JarManager {
    private static final long MAX_RETRY_DELAY = 5000;
    private static final String TAG = "JarManager";
    private static volatile JarManager sInstance;
    private static final JarConfig.JarDefinition[] REQUIRED_JARS = JarConfig.getRequiredJars();
    private static final int BUFFER_SIZE = JarUtils.getOptimalBufferSize();
    private final ConcurrentHashMap<String, File> mJarCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> mJarHashes = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, JarConfig.JarDefinition> mJarDefinitions = new ConcurrentHashMap<>();
    private final AtomicBoolean mIsInitialized = new AtomicBoolean(false);
    private final AtomicBoolean mIsInitializing = new AtomicBoolean(false);

    private JarManager() {
    }

    private void copyJarFromAssets(Context context, JarConfig.JarDefinition jarDefinition, File file) {
        String assetName = jarDefinition.getAssetName();
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(assetName);
            if (inputStreamOpen == null) {
                throw new IOException("Asset not found: " + assetName);
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("Failed to create target directory: " + parentFile);
            }
            JarUtils.copyFileWithProgress(inputStreamOpen, file, assetName);
            try {
                inputStreamOpen.close();
            } catch (IOException e4) {
                Log.w(TAG, "Failed to close input stream for: " + assetName, e4);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    Log.w(TAG, "Failed to close input stream for: " + assetName, e5);
                }
            }
            throw th;
        }
    }

    public static JarManager getInstance() {
        if (sInstance == null) {
            synchronized (JarManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new JarManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private File getTargetFile(JarConfig.JarDefinition jarDefinition) {
        return new File(BEnvironment.getCacheDir(), jarDefinition.getFileName());
    }

    private void initializeJarEnvironment() {
        Context context = BlackBoxCore.getContext();
        if (context == null) {
            throw new IllegalStateException("BlackBoxCore context is null");
        }
        Log.d(TAG, "Starting JAR environment initialization");
        for (JarConfig.JarDefinition jarDefinition : REQUIRED_JARS) {
            try {
                processJarFile(context, jarDefinition);
            } catch (Exception e4) {
                Log.e(TAG, "Failed to process JAR file: " + jarDefinition.getAssetName(), e4);
            }
        }
        verifyJarEnvironment();
    }

    private boolean isFileValid(File file, JarConfig.JarDefinition jarDefinition) {
        if (!file.exists()) {
            Log.w(TAG, "File does not exist: " + file);
            return false;
        }
        if (file.length() == 0) {
            Log.w(TAG, "File is empty: " + file);
            return false;
        }
        if (JarConfig.validateFile(file, jarDefinition)) {
            String strCalculateFileHash = JarUtils.calculateFileHash(file);
            if (strCalculateFileHash == null) {
                return true;
            }
            this.mJarHashes.put(jarDefinition.getAssetName(), strCalculateFileHash);
            return true;
        }
        Log.w(TAG, "File validation failed for " + jarDefinition.getAssetName() + " (size: " + file.length() + ", min: " + jarDefinition.getMinSize() + ")");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeAsync$0() {
        try {
            try {
                initializeJarEnvironment();
                this.mIsInitialized.set(true);
                Log.i(TAG, "JAR environment initialized successfully");
            } catch (Exception e4) {
                Log.e(TAG, "Failed to initialize JAR environment", e4);
            }
        } finally {
            this.mIsInitializing.set(false);
        }
    }

    private void processJarFile(Context context, JarConfig.JarDefinition jarDefinition) throws IOException {
        String assetName = jarDefinition.getAssetName();
        StringBuilder sbI = x.i("Processing JAR file: ", assetName, " (");
        sbI.append(jarDefinition.getDescription());
        sbI.append(")");
        Log.d(TAG, sbI.toString());
        this.mJarDefinitions.put(assetName, jarDefinition);
        File targetFile = getTargetFile(jarDefinition);
        if (targetFile == null) {
            throw new IOException("Invalid JAR definition: " + assetName);
        }
        if (targetFile.exists() && isFileValid(targetFile, jarDefinition)) {
            Log.d(TAG, "JAR file already exists and is valid: " + assetName);
            this.mJarCache.put(assetName, targetFile);
            return;
        }
        copyJarFromAssets(context, jarDefinition, targetFile);
        if (!isFileValid(targetFile, jarDefinition)) {
            throw new IOException("JAR file verification failed: " + assetName);
        }
        this.mJarCache.put(assetName, targetFile);
        Log.d(TAG, "Successfully processed JAR file: " + assetName);
    }

    private void verifyJarEnvironment() {
        boolean z3 = true;
        for (JarConfig.JarDefinition jarDefinition : REQUIRED_JARS) {
            String assetName = jarDefinition.getAssetName();
            File file = this.mJarCache.get(assetName);
            if (file == null || !file.exists()) {
                if (jarDefinition.isRequired()) {
                    Log.e(TAG, "Required JAR file missing: " + assetName);
                    z3 = false;
                } else {
                    Log.w(TAG, "Optional JAR file missing: " + assetName);
                }
            }
        }
        if (z3) {
            Log.i(TAG, "JAR environment verification passed");
        } else {
            Log.w(TAG, "JAR environment verification failed - some required files are missing");
        }
    }

    public void clearCache() {
        this.mJarCache.clear();
        this.mJarHashes.clear();
        this.mJarDefinitions.clear();
        Log.d(TAG, "JAR cache cleared");
    }

    public String getCacheStats() {
        return String.format("JAR Cache Stats - Files: %d, Hashes: %d, Definitions: %d, Initialized: %s", Integer.valueOf(this.mJarCache.size()), Integer.valueOf(this.mJarHashes.size()), Integer.valueOf(this.mJarDefinitions.size()), Boolean.valueOf(this.mIsInitialized.get()));
    }

    public File getEmptyJar() {
        return getJarFile("empty.jar");
    }

    public File getJarFile(String str) {
        if (!this.mIsInitialized.get()) {
            Log.w(TAG, "JAR environment not initialized, attempting sync initialization");
            initializeSync();
        }
        File file = this.mJarCache.get(str);
        if (file != null && file.exists()) {
            return file;
        }
        Log.w(TAG, "JAR file not found in cache: " + str);
        return null;
    }

    public String getJarInfo(String str) {
        String str2;
        File file = this.mJarCache.get(str);
        JarConfig.JarDefinition jarDefinition = this.mJarDefinitions.get(str);
        String str3 = this.mJarHashes.get(str);
        if (file == null || jarDefinition == null) {
            return "JAR not found: " + str;
        }
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Long.valueOf(file.length());
        if (str3 != null) {
            str2 = str3.substring(0, Math.min(8, str3.length())) + "...";
        } else {
            str2 = "N/A";
        }
        objArr[2] = str2;
        objArr[3] = Boolean.valueOf(jarDefinition.isRequired());
        return String.format("JAR: %s, Size: %d bytes, Hash: %s, Required: %s", objArr);
    }

    public File getJunitJar() {
        return getJarFile("junit.jar");
    }

    public void initializeAsync() {
        if (this.mIsInitialized.get() || this.mIsInitializing.getAndSet(true)) {
            return;
        }
        new Thread(new d(23, this), "JarManager-Init").start();
    }

    public void initializeSync() {
        if (this.mIsInitialized.get()) {
            return;
        }
        try {
            initializeJarEnvironment();
            this.mIsInitialized.set(true);
            Log.i(TAG, "JAR environment initialized successfully");
        } catch (Exception e4) {
            Log.e(TAG, "Failed to initialize JAR environment", e4);
            throw new RuntimeException("JAR environment initialization failed", e4);
        }
    }

    public boolean isReady() {
        return this.mIsInitialized.get();
    }
}
