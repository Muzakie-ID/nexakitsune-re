package top.niunaijun.blackbox.app;

import a.d;
import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.Service;
import android.app.job.JobService;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.StrictMode;
import android.webkit.WebView;
import androidx.lifecycle.x;
import black.android.app.ActivityThreadAppBindDataContext;
import black.android.app.BRActivity;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityThread;
import black.android.app.BRActivityThreadActivityClientRecord;
import black.android.app.BRActivityThreadAppBindData;
import black.android.app.BRActivityThreadNMR1;
import black.android.app.BRActivityThreadQ;
import black.android.app.BRContextImpl;
import black.android.app.BRLoadedApk;
import black.android.app.BRService;
import black.android.content.BRBroadcastReceiver;
import black.android.content.BRContentProviderClient;
import black.android.graphics.BRCompatibility;
import black.android.security.net.config.BRNetworkSecurityConfigProvider;
import black.com.android.internal.content.BRReferrerIntent;
import black.dalvik.system.BRVMRuntime;
import dalvik.system.PathClassLoader;
import f.o0;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o2.t2;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback;
import top.niunaijun.blackbox.app.dispatcher.AppServiceDispatcher;
import top.niunaijun.blackbox.core.CrashHandler;
import top.niunaijun.blackbox.core.IBActivityThread;
import top.niunaijun.blackbox.core.IOCore;
import top.niunaijun.blackbox.core.NativeCore;
import top.niunaijun.blackbox.core.env.VirtualRuntime;
import top.niunaijun.blackbox.core.system.JarManager;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.am.ReceiverData;
import top.niunaijun.blackbox.fake.delegate.AppInstrumentation;
import top.niunaijun.blackbox.fake.delegate.ContentProviderDelegate;
import top.niunaijun.blackbox.fake.hook.HookManager;
import top.niunaijun.blackbox.fake.service.HCallbackProxy;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.ActivityManagerCompat;
import top.niunaijun.blackbox.utils.compat.BuildCompat;
import top.niunaijun.blackbox.utils.compat.ContextCompat;
import top.niunaijun.blackbox.utils.compat.StrictModeCompat;

/* JADX INFO: loaded from: classes.dex */
public class BActivityThread extends IBActivityThread.Stub {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG = "BActivityThread";
    private static final Object mConfigLock = new Object();
    private static BActivityThread sBActivityThread;
    private AppConfig mAppConfig;
    private AppBindData mBoundApplication;
    private Application mInitialApplication;
    private final List<ProviderInfo> mProviders = new ArrayList();
    private final Handler mH = BlackBoxCore.get().getHandler();

    public static class AppBindData {
        ApplicationInfo appInfo;
        Object info;
        String processName;
        List<ProviderInfo> providers;
    }

    private Application createApplication(ApplicationInfo applicationInfo) {
        try {
            Application application = (Application) getClassLoader(applicationInfo).loadClass(applicationInfo.className).newInstance();
            ensureApplicationBaseContext(application, applicationInfo);
            return application;
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error creating application: "), TAG);
            return null;
        }
    }

    private Application createApplicationWithFallback(ApplicationInfo applicationInfo) {
        try {
            Application applicationCreateApplication = createApplication(applicationInfo);
            if (applicationCreateApplication != null) {
                Slog.d(TAG, "Application created successfully: " + applicationInfo.className);
                return applicationCreateApplication;
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to create application normally: "), TAG);
        }
        try {
            Slog.d(TAG, "Attempting fallback application creation");
            ClassLoader classLoader = getClassLoader(applicationInfo);
            if (classLoader == null) {
                Slog.w(TAG, "ClassLoader is null, using system class loader");
                classLoader = ClassLoader.getSystemClassLoader();
            }
            Application application = (Application) classLoader.loadClass(applicationInfo.className).newInstance();
            ensureApplicationBaseContext(application, applicationInfo);
            Slog.d(TAG, "Fallback application creation successful");
            return application;
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Fallback application creation failed: "), TAG);
            try {
                Slog.d(TAG, "Creating minimal application wrapper");
                Application application2 = new Application() { // from class: top.niunaijun.blackbox.app.BActivityThread.4
                    @Override // android.app.Application
                    public void onCreate() {
                        super.onCreate();
                        Slog.d(BActivityThread.TAG, "Minimal application wrapper onCreate called");
                    }
                };
                ensureApplicationBaseContext(application2, applicationInfo);
                return application2;
            } catch (Exception e6) {
                Slog.e(TAG, "Failed to create minimal application wrapper", e6);
                return null;
            }
        }
    }

    private Object createBindApplicationData(String str, String str2) {
        try {
            final PackageInfo packageInfo = BlackBoxCore.getBPackageManager().getPackageInfo(str, 8, getUserId());
            final ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            return new Object() { // from class: top.niunaijun.blackbox.app.BActivityThread.2
                public ApplicationInfo getInfo() {
                    return applicationInfo;
                }

                public List<ProviderInfo> getProviders() {
                    ProviderInfo[] providerInfoArr = packageInfo.providers;
                    return providerInfoArr != null ? Arrays.asList(providerInfoArr) : new ArrayList();
                }
            };
        } catch (Exception e4) {
            Slog.e(TAG, "Error creating bind application data", e4);
            return new Object() { // from class: top.niunaijun.blackbox.app.BActivityThread.3
                public ApplicationInfo getInfo() {
                    return null;
                }

                public List<ProviderInfo> getProviders() {
                    return new ArrayList();
                }
            };
        }
    }

    private Context createFallbackContext(final String str) {
        try {
            final Context context = BlackBoxCore.getContext();
            if (context != null) {
                return new ContextWrapper(context) { // from class: top.niunaijun.blackbox.app.BActivityThread.5
                    @Override // android.content.ContextWrapper, android.content.Context
                    public Context getApplicationContext() {
                        try {
                            return context.getApplicationContext();
                        } catch (Exception e4) {
                            x.p(e4, new StringBuilder("Error getting application context from base context: "), BActivityThread.TAG);
                            return this;
                        }
                    }

                    @Override // android.content.ContextWrapper, android.content.Context
                    public ClassLoader getClassLoader() {
                        try {
                            return context.getClassLoader();
                        } catch (Exception e4) {
                            x.p(e4, new StringBuilder("Error getting class loader from base context: "), BActivityThread.TAG);
                            try {
                                return ClassLoader.getSystemClassLoader();
                            } catch (Exception e5) {
                                x.l(e5, new StringBuilder("Error getting system class loader: "), BActivityThread.TAG);
                                return null;
                            }
                        }
                    }

                    @Override // android.content.ContextWrapper, android.content.Context
                    public PackageManager getPackageManager() {
                        try {
                            return context.getPackageManager();
                        } catch (Exception e4) {
                            x.p(e4, new StringBuilder("Error getting package manager from base context: "), BActivityThread.TAG);
                            return null;
                        }
                    }

                    @Override // android.content.ContextWrapper, android.content.Context
                    public String getPackageName() {
                        return str;
                    }

                    @Override // android.content.ContextWrapper, android.content.Context
                    public Resources getResources() {
                        try {
                            return context.getResources();
                        } catch (Exception e4) {
                            x.p(e4, new StringBuilder("Error getting resources from base context: "), BActivityThread.TAG);
                            try {
                                return Resources.getSystem();
                            } catch (Exception e5) {
                                x.l(e5, new StringBuilder("Error getting system resources: "), BActivityThread.TAG);
                                return null;
                            }
                        }
                    }
                };
            }
            Slog.e(TAG, "BlackBoxCore.getContext() is null, cannot create fallback context");
            return null;
        } catch (Exception e4) {
            x.l(e4, x.i("Failed to create fallback context for ", str, ": "), TAG);
            return null;
        }
    }

    private Application createMinimalApplication(Context context, final String str) {
        try {
            Slog.d(TAG, "Creating minimal application for " + str);
            Application application = new Application() { // from class: top.niunaijun.blackbox.app.BActivityThread.7
                @Override // android.content.ContextWrapper, android.content.Context
                public Context getApplicationContext() {
                    return this;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public String getPackageName() {
                    return str;
                }

                @Override // android.app.Application
                public void onCreate() {
                    super.onCreate();
                    Slog.d(BActivityThread.TAG, "Minimal application onCreate called for " + str);
                }
            };
            if (context != null) {
                try {
                    Method declaredMethod = Application.class.getDeclaredMethod("attachBaseContext", Context.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(application, context);
                    Slog.d(TAG, "Successfully attached base context to minimal application for " + str);
                } catch (Exception e4) {
                    Slog.w(TAG, "Could not attach base context to minimal application: " + e4.getMessage());
                }
            } else {
                Slog.w(TAG, "Package context is null, cannot attach base context to minimal application");
            }
            Slog.d(TAG, "Minimal application created successfully for " + str);
            return application;
        } catch (Exception e5) {
            Slog.e(TAG, "Error creating minimal application for " + str, e5);
            return null;
        }
    }

    private static Context createMinimalPackageContext(ApplicationInfo applicationInfo) {
        try {
            Context context = BlackBoxCore.getContext();
            try {
                Context contextCreatePackageContext = context.createPackageContext(applicationInfo.packageName, 0);
                if (contextCreatePackageContext != null) {
                    Slog.d(TAG, "Successfully created package context with minimal flags for " + applicationInfo.packageName);
                    return contextCreatePackageContext;
                }
                try {
                    Context contextCreatePackageContext2 = context.createPackageContext(applicationInfo.packageName, 2);
                    if (contextCreatePackageContext2 != null) {
                        Slog.d(TAG, "Successfully created package context with ignore security for " + applicationInfo.packageName);
                        return contextCreatePackageContext2;
                    }
                    try {
                        Context contextCreatePackageContext3 = context.createPackageContext(applicationInfo.packageName, 1);
                        if (contextCreatePackageContext3 != null) {
                            Slog.d(TAG, "Successfully created package context with include code for " + applicationInfo.packageName);
                            return contextCreatePackageContext3;
                        }
                    } catch (Exception e4) {
                        Slog.w(TAG, "Failed to create package context with include code for " + applicationInfo.packageName + ": " + e4.getMessage());
                    }
                    Slog.w(TAG, "Using base context as fallback for " + applicationInfo.packageName);
                    return createWrappedBaseContext(applicationInfo.packageName);
                } catch (Exception e5) {
                    Slog.w(TAG, "Failed to create package context with ignore security for " + applicationInfo.packageName + ": " + e5.getMessage());
                }
            } catch (Exception e6) {
                Slog.w(TAG, "Failed to create package context with minimal flags for " + applicationInfo.packageName + ": " + e6.getMessage());
            }
        } catch (Exception e7) {
            Slog.e(TAG, "Failed to create minimal package context for " + applicationInfo.packageName + ": " + e7.getMessage());
        }
        Slog.e(TAG, "Failed to create minimal package context for " + applicationInfo.packageName + ": " + e7.getMessage());
        Slog.w(TAG, "Using base context as fallback for " + applicationInfo.packageName);
        return createWrappedBaseContext(applicationInfo.packageName);
    }

    public static Context createPackageContext(ApplicationInfo applicationInfo) {
        try {
            return BlackBoxCore.getContext().createPackageContext(applicationInfo.packageName, 3);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    private static Context createWrappedBaseContext(final String str) {
        try {
            final Context context = BlackBoxCore.getContext();
            return new ContextWrapper(context) { // from class: top.niunaijun.blackbox.app.BActivityThread.6
                @Override // android.content.ContextWrapper, android.content.Context
                public Context getApplicationContext() {
                    return context.getApplicationContext();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public ClassLoader getClassLoader() {
                    return context.getClassLoader();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public PackageManager getPackageManager() {
                    return context.getPackageManager();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public String getPackageName() {
                    return str;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public Resources getResources() {
                    return context.getResources();
                }
            };
        } catch (Exception e4) {
            StringBuilder sbI = x.i("Failed to create wrapped base context for ", str, ": ");
            sbI.append(e4.getMessage());
            Slog.e(TAG, sbI.toString());
            return BlackBoxCore.getContext();
        }
    }

    public static BActivityThread currentActivityThread() {
        if (sBActivityThread == null) {
            synchronized (BActivityThread.class) {
                try {
                    if (sBActivityThread == null) {
                        sBActivityThread = new BActivityThread();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sBActivityThread;
    }

    public static void ensureActivityContext(Activity activity) {
        Context context;
        if (activity == null) {
            return;
        }
        try {
            if (activity.getBaseContext() != null) {
                Slog.d(TAG, "Activity already has context: ".concat(activity.getClass().getName()));
                return;
            }
            Slog.w(TAG, "Activity has null context, ensuring valid context: ".concat(activity.getClass().getName()));
            try {
                context = getApplication();
                if (context == null) {
                    context = BlackBoxCore.getContext();
                }
            } catch (Exception e4) {
                Slog.w(TAG, "Could not get application context: " + e4.getMessage());
                context = BlackBoxCore.getContext();
            }
            if (context != null) {
                try {
                    Context contextCreatePackageContext = context.createPackageContext(activity.getPackageName(), 3);
                    Method declaredMethod = Activity.class.getDeclaredMethod("attachBaseContext", Context.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(activity, contextCreatePackageContext);
                    Slog.d(TAG, "Successfully attached package context to activity: ".concat(activity.getClass().getName()));
                } catch (Exception e5) {
                    Slog.w(TAG, "Could not attach base context to activity: " + e5.getMessage());
                }
            }
        } catch (Exception e6) {
            x.l(e6, new StringBuilder("Error ensuring activity context: "), TAG);
        }
    }

    private void ensureApplicationBaseContext(Application application, ApplicationInfo applicationInfo) {
        try {
            if (application.getBaseContext() != null) {
                Slog.d(TAG, "Application already has base context: " + applicationInfo.className);
                return;
            }
            Context contextCreatePackageContext = createPackageContext(applicationInfo);
            if (contextCreatePackageContext == null) {
                Slog.w(TAG, "Could not create package context for application: " + applicationInfo.className + ", using fallback");
                contextCreatePackageContext = createFallbackContext(applicationInfo.packageName);
            }
            if (contextCreatePackageContext == null) {
                Slog.e(TAG, "Failed to create any context for application: " + applicationInfo.className);
                return;
            }
            try {
                Method declaredMethod = Application.class.getDeclaredMethod("attachBaseContext", Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(application, contextCreatePackageContext);
                Slog.d(TAG, "Successfully attached base context to application: " + applicationInfo.className);
            } catch (Exception e4) {
                Slog.w(TAG, "Could not attach base context to application: " + e4.getMessage());
            }
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Error ensuring application base context: "), TAG);
        }
    }

    public static Activity getActivityByToken(IBinder iBinder) {
        return BRActivityThreadActivityClientRecord.get(BRActivityThread.get(BlackBoxCore.mainThread()).mActivities().get(iBinder)).activity();
    }

    public static AppConfig getAppConfig() {
        AppConfig appConfig;
        synchronized (mConfigLock) {
            appConfig = currentActivityThread().mAppConfig;
        }
        return appConfig;
    }

    public static String getAppPackageName() {
        if (getAppConfig() != null) {
            return getAppConfig().packageName;
        }
        if (currentActivityThread().mInitialApplication != null) {
            return currentActivityThread().mInitialApplication.getPackageName();
        }
        return null;
    }

    public static int getAppPid() {
        if (getAppConfig() == null) {
            return -1;
        }
        return getAppConfig().bpid;
    }

    public static String getAppProcessName() {
        if (getAppConfig() != null) {
            return getAppConfig().processName;
        }
        if (currentActivityThread().mBoundApplication != null) {
            return currentActivityThread().mBoundApplication.processName;
        }
        return null;
    }

    public static Application getApplication() {
        return currentActivityThread().mInitialApplication;
    }

    private ApplicationInfo getApplicationInfo(Object obj) {
        if (obj != null) {
            try {
                try {
                    ApplicationInfo applicationInfo = (ApplicationInfo) obj.getClass().getMethod("getInfo", new Class[0]).invoke(obj, new Object[0]);
                    if (applicationInfo != null) {
                        return applicationInfo;
                    }
                } catch (Exception e4) {
                    Slog.w(TAG, "Error getting info from custom data object: " + e4.getMessage());
                }
            } catch (Exception e5) {
                Slog.e(TAG, "Error getting application info", e5);
                return null;
            }
        }
        String appPackageName = BlackBoxCore.getAppPackageName();
        if (appPackageName != null) {
            return BlackBoxCore.getBPackageManager().getPackageInfo(appPackageName, 0, getUserId()).applicationInfo;
        }
        return null;
    }

    public static int getBAppId() {
        return BUserHandle.getAppId(getBUid());
    }

    public static int getBUid() {
        return getAppConfig() == null ? BUserHandle.AID_APP_START : getAppConfig().buid;
    }

    public static int getCallingBUid() {
        return getAppConfig() == null ? BlackBoxCore.getHostUid() : getAppConfig().callingBUid;
    }

    private ClassLoader getClassLoader(ApplicationInfo applicationInfo) {
        try {
            String str = applicationInfo.sourceDir;
            return str != null ? new PathClassLoader(str, ClassLoader.getSystemClassLoader()) : ClassLoader.getSystemClassLoader();
        } catch (Exception e4) {
            Slog.w(TAG, "Error getting class loader: " + e4.getMessage());
            return ClassLoader.getSystemClassLoader();
        }
    }

    private List<ProviderInfo> getProviderInfoList(Object obj) {
        if (obj != null) {
            try {
                try {
                    List<ProviderInfo> list = (List) obj.getClass().getMethod("getProviders", new Class[0]).invoke(obj, new Object[0]);
                    if (list != null) {
                        return list;
                    }
                } catch (Exception e4) {
                    Slog.w(TAG, "Error getting providers from custom data object: " + e4.getMessage());
                }
            } catch (Exception e5) {
                Slog.e(TAG, "Error getting provider info list", e5);
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    public static List<ProviderInfo> getProviders() {
        return currentActivityThread().mProviders;
    }

    public static int getUid() {
        if (getAppConfig() == null) {
            return -1;
        }
        return getAppConfig().uid;
    }

    public static int getUserId() {
        if (getAppConfig() == null) {
            return 0;
        }
        return getAppConfig().userId;
    }

    private void handleSecurityException(SecurityException securityException, String str, String str2, Context context) {
        Slog.w(TAG, "Handling SecurityException for " + str);
        try {
            Application applicationCreateMinimalApplication = createMinimalApplication(context, str);
            if (applicationCreateMinimalApplication != null) {
                this.mInitialApplication = applicationCreateMinimalApplication;
                BRActivityThread.get(BlackBoxCore.mainThread())._set_mInitialApplication(this.mInitialApplication);
                ContextCompat.fix(this.mInitialApplication);
                Slog.w(TAG, "Created basic application, skipping problematic operations");
                return;
            }
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Failed to create basic application after SecurityException: "), TAG);
        }
        throw new RuntimeException("Unable to handle SecurityException", securityException);
    }

    public static void hookActivityThread() {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null) {
                Instrumentation instrumentationMInstrumentation = BRActivityThread.get(objMainThread).mInstrumentation();
                if (instrumentationMInstrumentation != null) {
                    Slog.d(TAG, "Found ActivityThread instrumentation, ensuring it's our AppInstrumentation");
                    if (instrumentationMInstrumentation instanceof AppInstrumentation) {
                        Slog.d(TAG, "ActivityThread instrumentation is already our AppInstrumentation");
                    } else {
                        Slog.w(TAG, "ActivityThread instrumentation is not our AppInstrumentation, attempting to replace");
                        try {
                            AppInstrumentation.get().injectHook();
                            Slog.d(TAG, "Successfully replaced ActivityThread instrumentation with AppInstrumentation");
                        } catch (Exception e4) {
                            Slog.w(TAG, "Could not replace ActivityThread instrumentation: " + e4.getMessage());
                        }
                    }
                } else {
                    Slog.w(TAG, "ActivityThread instrumentation is null");
                }
            } else {
                Slog.w(TAG, "ActivityThread is null");
            }
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Error hooking ActivityThread: "), TAG);
        }
    }

    private void initializeJarEnvironment() {
        try {
            Slog.d(TAG, "Initializing JAR environment for DEX loading");
            JarManager jarManager = JarManager.getInstance();
            if (!jarManager.isReady()) {
                Slog.d(TAG, "JarManager not ready, initializing synchronously");
                jarManager.initializeSync();
            }
            File emptyJar = jarManager.getEmptyJar();
            if (emptyJar == null || !emptyJar.exists()) {
                Slog.w(TAG, "Empty JAR not available, attempting to recreate");
                jarManager.clearCache();
                jarManager.initializeSync();
                emptyJar = jarManager.getEmptyJar();
            }
            if (emptyJar == null || !emptyJar.exists()) {
                Slog.w(TAG, "Empty JAR still not available after retry");
                return;
            }
            Slog.d(TAG, "Empty JAR verified: " + emptyJar.getAbsolutePath());
        } catch (Exception e4) {
            Slog.e(TAG, "Error initializing JAR environment", e4);
        }
    }

    private void installContentProvider(Application application, ProviderInfo providerInfo) {
        try {
            if (application == null) {
                Slog.w(TAG, "Application is null, cannot install content provider: " + providerInfo.name);
                return;
            }
            String str = providerInfo.name;
            if (str != null && isAntiDetectProvider(str)) {
                Slog.w(TAG, "Skipping anti-detect ContentProvider: " + providerInfo.name);
                return;
            }
            ClassLoader classLoader = application.getClassLoader();
            if (classLoader == null) {
                Slog.w(TAG, "Application class loader is null, using system class loader for: " + providerInfo.name);
                classLoader = ClassLoader.getSystemClassLoader();
            }
            ((ContentProvider) classLoader.loadClass(providerInfo.name).newInstance()).attachInfo(application, providerInfo);
            Slog.d(TAG, "Content provider installed: " + providerInfo.name);
        } catch (Exception e4) {
            Slog.e(TAG, "Error installing content provider " + providerInfo.name, e4);
        }
    }

    private void installContentProvidersWithFallback(Application application, Object obj) {
        try {
            List<ProviderInfo> providerInfoList = getProviderInfoList(obj);
            if (providerInfoList != null && !providerInfoList.isEmpty()) {
                Slog.d(TAG, "Installing " + providerInfoList.size() + " content providers");
                for (ProviderInfo providerInfo : providerInfoList) {
                    try {
                        installContentProvider(application, providerInfo);
                        Slog.d(TAG, "Successfully installed provider: " + providerInfo.name);
                    } catch (Exception e4) {
                        Slog.w(TAG, "Failed to install provider " + providerInfo.name + ": " + e4.getMessage());
                    }
                }
                return;
            }
            Slog.d(TAG, "No content providers to install");
        } catch (Exception e5) {
            Slog.e(TAG, "Error installing content providers", e5);
        }
    }

    public static void installProvider(Object obj, Context context, ProviderInfo providerInfo, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method methodFindMethodByFirstName = Reflector.findMethodByFirstName(obj.getClass(), "installProvider");
        if (methodFindMethodByFirstName != null) {
            methodFindMethodByFirstName.setAccessible(true);
            Boolean bool = Boolean.TRUE;
            methodFindMethodByFirstName.invoke(obj, context, obj2, providerInfo, Boolean.FALSE, bool, bool);
        }
    }

    private void installProviders(Context context, String str, List<ProviderInfo> list) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    String str2 = providerInfo.name;
                    if (str2 != null && isAntiDetectProvider(str2)) {
                        Slog.w(TAG, "Skipping anti-detect ContentProvider: " + providerInfo.name);
                    } else if (str.equals(providerInfo.processName) || providerInfo.processName.equals(context.getPackageName()) || providerInfo.multiprocess) {
                        installProvider(BlackBoxCore.mainThread(), context, providerInfo, null);
                    }
                } catch (Throwable unused) {
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            ContentProviderDelegate.init();
        }
    }

    private void installProvidersWithErrorHandling(Context context, String str, List<ProviderInfo> list) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    try {
                        if (str.equals(providerInfo.processName) || providerInfo.processName.equals(context.getPackageName()) || providerInfo.multiprocess) {
                            installProvider(BlackBoxCore.mainThread(), context, providerInfo, null);
                        }
                    } catch (Throwable th) {
                        Slog.w(TAG, "Error installing provider " + providerInfo.name + ": " + th.getMessage());
                    }
                } catch (SecurityException e4) {
                    Slog.w(TAG, "SecurityException installing provider " + providerInfo.name + ": " + e4.getMessage());
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            try {
                ContentProviderDelegate.init();
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error initializing ContentProviderDelegate: "), TAG);
            }
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            try {
                ContentProviderDelegate.init();
            } catch (Exception e6) {
                x.p(e6, new StringBuilder("Error initializing ContentProviderDelegate: "), TAG);
            }
            throw th2;
        }
    }

    private static boolean isAntiDetectProvider(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains("hades") || lowerCase.contains("ztuni") || lowerCase.contains("securityguard") || lowerCase.contains("avdetector") || lowerCase.contains("virtualdetect") || lowerCase.contains("sandboxdetect") || lowerCase.contains("emulatordetect") || lowerCase.contains("fridadetect") || lowerCase.contains("hookdetect") || lowerCase.contains("xposeddetect") || lowerCase.contains("magiskdetect")) {
            return true;
        }
        return $assertionsDisabled;
    }

    public static boolean isThreadInit() {
        if (sBActivityThread != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindApplication$0(String str, String str2, ConditionVariable conditionVariable) {
        createBindApplicationData(str, str2);
        handleBindApplication(str, str2);
        conditionVariable.open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$finishActivity$1(IBinder iBinder) {
        Map<IBinder, Object> mapMActivities = BRActivityThread.get(BlackBoxCore.mainThread()).mActivities();
        if (mapMActivities.isEmpty() || mapMActivities.get(iBinder) == null) {
            return;
        }
        Activity activityByToken = getActivityByToken(iBinder);
        while (activityByToken.getParent() != null) {
            activityByToken = activityByToken.getParent();
        }
        ActivityManagerCompat.finishActivity(iBinder, BRActivity.get(activityByToken).mResultCode().intValue(), BRActivity.get(activityByToken).mResultData());
        BRActivity.get(activityByToken)._set_mFinished(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleNewIntent$2(Intent intent, IBinder iBinder) {
        Intent intent_new = BRReferrerIntent.get()._new(intent, BlackBoxCore.getHostPkg());
        Object objMainThread = BlackBoxCore.mainThread();
        if (BRActivityThread.get(BlackBoxCore.mainThread())._check_performNewIntents(null, null) != null) {
            BRActivityThread.get(objMainThread).performNewIntents(iBinder, Collections.singletonList(intent_new));
        } else if (BRActivityThreadNMR1.get(objMainThread)._check_performNewIntents(null, null, $assertionsDisabled) != null) {
            BRActivityThreadNMR1.get(objMainThread).performNewIntents(iBinder, Collections.singletonList(intent_new), true);
        } else if (BRActivityThreadQ.get(objMainThread)._check_handleNewIntent(null, null) != null) {
            BRActivityThreadQ.get(objMainThread).handleNewIntent(iBinder, Collections.singletonList(intent_new));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleReceiver$3(ReceiverData receiverData) {
        Intent intent = receiverData.intent;
        ActivityInfo activityInfo = receiverData.activityInfo;
        BroadcastReceiver.PendingResult pendingResultBuild = receiverData.data.build();
        BroadcastReceiver broadcastReceiver = null;
        try {
            Context baseContext = this.mInitialApplication.getBaseContext();
            ClassLoader classLoader = baseContext.getClassLoader();
            intent.setExtrasClassLoader(classLoader);
            BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) classLoader.loadClass(activityInfo.name).newInstance();
            try {
                BRBroadcastReceiver.get(broadcastReceiver2).setPendingResult(pendingResultBuild);
                broadcastReceiver2.onReceive(baseContext, intent);
                BroadcastReceiver.PendingResult pendingResult = BRBroadcastReceiver.get(broadcastReceiver2).getPendingResult();
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                BlackBoxCore.getBActivityManager().finishBroadcast(receiverData.data);
            } catch (Throwable th) {
                th = th;
                broadcastReceiver = broadcastReceiver2;
                th.printStackTrace();
                Slog.e(TAG, "Error receiving broadcast " + intent + " in " + broadcastReceiver);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void onAfterApplicationOnCreate(String str, String str2, Application application) {
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeApplicationOnCreate(String str, String str2, Application application) {
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeCreateApplication(String str, String str2, Context context) {
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeCreateApplication(str, str2, context, getUserId());
        }
    }

    private void setApplication(Application application) {
        try {
            this.mInitialApplication = application;
            BRActivityThread.get(BlackBoxCore.mainThread())._set_mInitialApplication(application);
            Slog.d(TAG, "Application set in ActivityThread successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Error setting application in ActivityThread", e4);
        }
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        if (!isInit()) {
            bindApplication(getAppConfig().packageName, getAppConfig().processName);
        }
        for (String str : providerInfo.authority.split(";")) {
            IInterface iInterfaceMContentProvider = BRContentProviderClient.get(BlackBoxCore.getContext().getContentResolver().acquireContentProviderClient(str)).mContentProvider();
            if (iInterfaceMContentProvider != null) {
                return iInterfaceMContentProvider.asBinder();
            }
        }
        return null;
    }

    public void bindApplication(String str, String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            createBindApplicationData(str, str2);
            handleBindApplication(str, str2);
        } else {
            ConditionVariable conditionVariable = new ConditionVariable();
            BlackBoxCore.get().getHandler().post(new t2(this, str, str2, conditionVariable, 2));
            conditionVariable.block();
        }
    }

    public JobService createJobService(ServiceInfo serviceInfo) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            JobService jobService = (JobService) BRLoadedApk.get(this.mBoundApplication.info).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context contextCreatePackageContext = BlackBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                BRContextImpl.get(contextCreatePackageContext).setOuterContext(jobService);
                BRService.get(jobService).attach(contextCreatePackageContext, BlackBoxCore.mainThread(), serviceInfo.name, currentActivityThread().getActivityThread(), this.mInitialApplication, BRActivityManagerNative.get().getDefault());
                ContextCompat.fix(contextCreatePackageContext);
                jobService.onCreate();
                jobService.onBind(null);
                return jobService;
            } catch (Exception e4) {
                if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                    Slog.w(TAG, "Google Play Services JobService creation failed, skipping: " + serviceInfo.name);
                    return null;
                }
                Slog.w(TAG, "JobService creation failed, but continuing: " + serviceInfo.name + " - " + e4.getMessage());
                return null;
            }
        } catch (ClassNotFoundException e5) {
            if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                Slog.w(TAG, "Google Play Services JobService class not found, skipping: " + serviceInfo.name);
                return null;
            }
            e5.printStackTrace();
            Slog.e(TAG, "Unable to create JobService " + serviceInfo.name + ": " + e5.toString());
            return null;
        } catch (Exception e6) {
            e6.printStackTrace();
            Slog.e(TAG, "Unable to create JobService " + serviceInfo.name + ": " + e6.toString());
            return null;
        }
    }

    public Service createService(ServiceInfo serviceInfo, IBinder iBinder) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            Service service = (Service) BRLoadedApk.get(this.mBoundApplication.info).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context contextCreatePackageContext = BlackBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                BRContextImpl.get(contextCreatePackageContext).setOuterContext(service);
                BRService.get(service).attach(contextCreatePackageContext, BlackBoxCore.mainThread(), serviceInfo.name, iBinder, this.mInitialApplication, BRActivityManagerNative.get().getDefault());
                ContextCompat.fix(contextCreatePackageContext);
                service.onCreate();
                return service;
            } catch (Exception e4) {
                if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                    Slog.w(TAG, "Google Play Services service creation failed, skipping: " + serviceInfo.name);
                    return null;
                }
                Slog.w(TAG, "Service creation failed, but continuing: " + serviceInfo.name + " - " + e4.getMessage());
                return null;
            }
        } catch (ClassNotFoundException e5) {
            if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                Slog.w(TAG, "Google Play Services class not found, skipping: " + serviceInfo.name);
                return null;
            }
            e5.printStackTrace();
            Slog.e(TAG, "Unable to instantiate service " + serviceInfo.name + ": " + e5.toString());
            return null;
        } catch (Exception e6) {
            e6.printStackTrace();
            Slog.e(TAG, "Unable to instantiate service " + serviceInfo.name + ": " + e6.toString());
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void finishActivity(IBinder iBinder) {
        this.mH.post(new d(19, iBinder));
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public IBinder getActivityThread() {
        return BRActivityThread.get(BlackBoxCore.mainThread()).getApplicationThread();
    }

    public Object getPackageInfo() {
        return this.mBoundApplication.info;
    }

    public synchronized void handleBindApplication(String str, String str2) {
        Application applicationMakeApplication;
        try {
            if (isInit()) {
                return;
            }
            try {
                CrashHandler.create();
            } catch (Throwable unused) {
            }
            PackageInfo packageInfo = BlackBoxCore.getBPackageManager().getPackageInfo(str, 8, getUserId());
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (packageInfo.providers == null) {
                packageInfo.providers = new ProviderInfo[0];
            }
            this.mProviders.addAll(Arrays.asList(packageInfo.providers));
            Object objMBoundApplication = BRActivityThread.get(BlackBoxCore.mainThread()).mBoundApplication();
            Context contextCreatePackageContext = createPackageContext(applicationInfo);
            Object objMPackageInfo = BRContextImpl.get(contextCreatePackageContext).mPackageInfo();
            BRLoadedApk.get(objMPackageInfo)._set_mSecurityViolation(Boolean.FALSE);
            BRLoadedApk.get(objMPackageInfo)._set_mApplicationInfo(applicationInfo);
            int i4 = applicationInfo.targetSdkVersion;
            if (i4 < 9) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24 && i4 < 24) {
                StrictModeCompat.disableDeathOnFileUriExposure();
            }
            if (i5 >= 28) {
                WebView.setDataDirectorySuffix(getUserId() + ":" + str + ":" + str2);
            }
            VirtualRuntime.setupRuntime(str2, applicationInfo);
            BRVMRuntime.get(BRVMRuntime.get().getRuntime()).setTargetSdkVersion(applicationInfo.targetSdkVersion);
            if (BuildCompat.isS()) {
                BRCompatibility.get().setTargetSdkVersion(applicationInfo.targetSdkVersion);
            }
            NativeCore.init(i5);
            IOCore.get().enableRedirect(contextCreatePackageContext);
            AppBindData appBindData = new AppBindData();
            appBindData.appInfo = applicationInfo;
            appBindData.processName = str2;
            appBindData.info = objMPackageInfo;
            appBindData.providers = this.mProviders;
            ActivityThreadAppBindDataContext activityThreadAppBindDataContext = BRActivityThreadAppBindData.get(objMBoundApplication);
            activityThreadAppBindDataContext._set_instrumentationName(new ComponentName(appBindData.appInfo.packageName, Instrumentation.class.getName()));
            activityThreadAppBindDataContext._set_appInfo(appBindData.appInfo);
            activityThreadAppBindDataContext._set_info(appBindData.info);
            activityThreadAppBindDataContext._set_processName(appBindData.processName);
            activityThreadAppBindDataContext._set_providers(appBindData.providers);
            this.mBoundApplication = appBindData;
            if (BRNetworkSecurityConfigProvider.getRealClass() != null) {
                Security.removeProvider("AndroidNSSP");
                BRNetworkSecurityConfigProvider.get().install(contextCreatePackageContext);
            }
            try {
                onBeforeCreateApplication(str, str2, contextCreatePackageContext);
                try {
                    applicationMakeApplication = BRLoadedApk.get(objMPackageInfo).makeApplication($assertionsDisabled, null);
                } catch (Exception e4) {
                    Slog.e(TAG, "Failed to makeApplication, trying fallback approach", e4);
                    applicationMakeApplication = null;
                }
                if (applicationMakeApplication == null) {
                    Slog.w(TAG, "makeApplication returned null, attempting fallback creation");
                    try {
                        applicationMakeApplication = BRLoadedApk.get(objMPackageInfo).makeApplication(true, null);
                    } catch (Exception e5) {
                        Slog.e(TAG, "Fallback makeApplication also failed", e5);
                    }
                    if (applicationMakeApplication == null) {
                        Slog.w(TAG, "Creating minimal application context as fallback");
                        try {
                            applicationMakeApplication = (Application) contextCreatePackageContext;
                            if (applicationMakeApplication == null) {
                                Slog.e(TAG, "Even package context is null, this is critical");
                                throw new RuntimeException("Unable to create application context");
                            }
                        } catch (Exception e6) {
                            Slog.e(TAG, "Failed to create fallback application context", e6);
                            throw new RuntimeException("Unable to makeApplication - all fallback attempts failed", e6);
                        }
                    }
                }
                this.mInitialApplication = applicationMakeApplication;
                BRActivityThread.get(BlackBoxCore.mainThread())._set_mInitialApplication(this.mInitialApplication);
                ContextCompat.fix((Context) BRActivityThread.get(BlackBoxCore.mainThread()).getSystemContext());
                ContextCompat.fix(this.mInitialApplication);
                installProviders(this.mInitialApplication, appBindData.processName, appBindData.providers);
                onBeforeApplicationOnCreate(str, str2, applicationMakeApplication);
                AppInstrumentation.get().callApplicationOnCreate(applicationMakeApplication);
                onAfterApplicationOnCreate(str, str2, applicationMakeApplication);
                HookManager.get().checkEnv(HCallbackProxy.class);
            } catch (Exception e7) {
                Slog.e(TAG, "Critical error in handleBindApplication", e7);
                throw new RuntimeException("Unable to makeApplication", e7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void handleNewIntent(IBinder iBinder, Intent intent) {
        this.mH.post(new o0(intent, 7, iBinder));
    }

    public void initProcess(AppConfig appConfig) {
        synchronized (mConfigLock) {
            try {
                AppConfig appConfig2 = this.mAppConfig;
                if (appConfig2 != null && !appConfig2.packageName.equals(appConfig.packageName)) {
                    throw new RuntimeException("reject init process: " + appConfig.processName + ", this process is : " + this.mAppConfig.processName);
                }
                this.mAppConfig = appConfig;
                final IBinder iBinderAsBinder = asBinder();
                try {
                    iBinderAsBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: top.niunaijun.blackbox.app.BActivityThread.1
                        @Override // android.os.IBinder.DeathRecipient
                        public void binderDied() {
                            synchronized (BActivityThread.mConfigLock) {
                                try {
                                    iBinderAsBinder.linkToDeath(this, 0);
                                } catch (RemoteException unused) {
                                }
                                BActivityThread.this.mAppConfig = null;
                            }
                        }
                    }, 0);
                } catch (RemoteException e4) {
                    e4.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isInit() {
        if (this.mBoundApplication != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public IBinder peekService(Intent intent) {
        return AppServiceDispatcher.get().peekService(intent);
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void restartJobService(String str) {
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void scheduleReceiver(ReceiverData receiverData) {
        if (!isInit()) {
            bindApplication();
        }
        this.mH.post(new o0(this, 6, receiverData));
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void stopService(Intent intent) {
        AppServiceDispatcher.get().stopService(intent);
    }

    @Override // top.niunaijun.blackbox.core.IBActivityThread
    public void bindApplication() {
        if (isInit()) {
            return;
        }
        bindApplication(getAppPackageName(), getAppProcessName());
    }
}
