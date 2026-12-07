package top.niunaijun.blackbox.core.system;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class JarManagerTest {
    private static final String TAG = "JarManagerTest";

    public static void testConfiguration() {
        Log.i(TAG, "Testing JAR configuration");
        JarConfig.JarDefinition[] requiredJars = JarConfig.getRequiredJars();
        Log.d(TAG, "Found " + requiredJars.length + " JAR definitions");
        for (JarConfig.JarDefinition jarDefinition : requiredJars) {
            Log.d(TAG, "JAR: " + jarDefinition.getAssetName() + ", File: " + jarDefinition.getFileName() + ", MinSize: " + jarDefinition.getMinSize() + ", Required: " + jarDefinition.isRequired() + ", Description: " + jarDefinition.getDescription());
        }
        Log.d(TAG, "Optimal buffer size: " + JarConfig.getOptimalBufferSize() + " bytes");
        Log.d(TAG, "Validation enabled: true");
        Log.d(TAG, "Hashing enabled: true");
        Log.d(TAG, "Async loading enabled: true");
    }

    private static void testJarFileRetrieval(JarManager jarManager) {
        if (jarManager.getEmptyJar() != null) {
            Log.d(TAG, "Empty JAR retrieved successfully");
        } else {
            Log.w(TAG, "Empty JAR retrieval failed");
        }
        if (jarManager.getJunitJar() != null) {
            Log.d(TAG, "JUnit JAR retrieved successfully");
        } else {
            Log.w(TAG, "JUnit JAR retrieval failed");
        }
        if (jarManager.getJarFile("empty.jar") != null) {
            Log.d(TAG, "Generic JAR retrieval for empty.jar successful");
        } else {
            Log.w(TAG, "Generic JAR retrieval for empty.jar failed");
        }
    }

    public static void testJarManager() {
        Log.i(TAG, "Starting JAR Manager test");
        try {
            JarManager jarManager = JarManager.getInstance();
            Log.d(TAG, "Testing async initialization");
            jarManager.initializeAsync();
            Thread.sleep(2000L);
            if (!jarManager.isReady()) {
                Log.d(TAG, "Async initialization not complete, trying sync");
                jarManager.initializeSync();
            }
            Log.d(TAG, "Testing JAR file retrieval");
            testJarFileRetrieval(jarManager);
            Log.d(TAG, "Testing cache statistics");
            Log.i(TAG, "Cache stats: " + jarManager.getCacheStats());
            Log.d(TAG, "Testing individual JAR info");
            String jarInfo = jarManager.getJarInfo("empty.jar");
            String jarInfo2 = jarManager.getJarInfo("junit.jar");
            Log.i(TAG, "Empty JAR info: " + jarInfo);
            Log.i(TAG, "JUnit JAR info: " + jarInfo2);
            Log.i(TAG, "JAR Manager test completed successfully");
        } catch (Exception e4) {
            Log.e(TAG, "JAR Manager test failed", e4);
        }
    }
}
