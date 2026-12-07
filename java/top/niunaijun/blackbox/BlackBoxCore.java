package top.niunaijun.blackbox;

import a.d;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.job.a;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.provider.MediaStore;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.lifecycle.x;
import black.android.app.BRActivityThread;
import black.android.os.BRUserHandle;
import f.o0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import me.weishu.reflection.Reflection;
import o2.t2;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.app.LauncherActivity;
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback;
import top.niunaijun.blackbox.app.configuration.ClientConfiguration;
import top.niunaijun.blackbox.closecode.Entry;
import top.niunaijun.blackbox.core.GmsCore;
import top.niunaijun.blackbox.core.NativeCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.DaemonService;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.am.ActivityRecord;
import top.niunaijun.blackbox.core.system.am.ActivityStack;
import top.niunaijun.blackbox.core.system.am.TaskRecord;
import top.niunaijun.blackbox.core.system.user.BUserInfo;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.entity.pm.InstallResult;
import top.niunaijun.blackbox.fake.delegate.ContentProviderDelegate;
import top.niunaijun.blackbox.fake.frameworks.BActivityManager;
import top.niunaijun.blackbox.fake.frameworks.BJobManager;
import top.niunaijun.blackbox.fake.frameworks.BPackageManager;
import top.niunaijun.blackbox.fake.frameworks.BStorageManager;
import top.niunaijun.blackbox.fake.frameworks.BUserManager;
import top.niunaijun.blackbox.fake.hook.HookManager;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.proxy.ProxyVpnService;
import top.niunaijun.blackbox.utils.CrashMonitor;
import top.niunaijun.blackbox.utils.DexCrashPrevention;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.LogSender;
import top.niunaijun.blackbox.utils.NativeCrashPrevention;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.ShellUtils;
import top.niunaijun.blackbox.utils.SimpleCrashFix;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.SocialMediaAppCrashPrevention;
import top.niunaijun.blackbox.utils.StackTraceFilter;
import top.niunaijun.blackbox.utils.StoragePermissionHelper;
import top.niunaijun.blackbox.utils.compat.BuildCompat;
import top.niunaijun.blackbox.utils.compat.BundleCompat;
import top.niunaijun.blackbox.utils.provider.ProviderCall;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak", "NewApi"})
public class BlackBoxCore extends ClientConfiguration {
    private static final long SERVICE_INIT_TIMEOUT_MS = 10000;
    public static final String TAG = "BlackBoxCore";
    private static final BlackBoxCore sBlackBoxCore = new BlackBoxCore();
    private static Context sContext;
    private ClientConfiguration mClientConfiguration;
    private Thread.UncaughtExceptionHandler mExceptionHandler;
    private ProcessType mProcessType;
    private final Map<String, IBinder> mServices = new HashMap();
    private final List<AppLifecycleCallback> mAppLifecycleCallbacks = new ArrayList();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final int mHostUid = Process.myUid();
    private final int mHostUserId = BRUserHandle.get().myUserId().intValue();
    private boolean mServicesInitialized = false;
    private long mLastServiceInitAttempt = 0;
    private final List<Runnable> mServiceAvailableCallbacks = new ArrayList();
    private final Object mServiceCallbackLock = new Object();
    private int mCurrentAppUid = -1;
    private String mCurrentAppPackage = null;
    private boolean mIsSandboxedEnvironment = false;

    public interface LogSendListener {
        void onFailure(String str);

        void onSuccess();
    }

    public enum ProcessType {
        Server,
        BAppClient,
        Main
    }

    static {
        try {
            SimpleCrashFix.installSimpleFix();
            Slog.d("BlackBoxCore", "Simple crash fix installed at class loading time");
            StackTraceFilter.install();
            Slog.d("BlackBoxCore", "Stack trace filter installed at class loading time");
            SocialMediaAppCrashPrevention.initialize();
            Slog.d("BlackBoxCore", "Social media app crash prevention initialized at class loading time");
            DexCrashPrevention.initialize();
            Slog.d("BlackBoxCore", "DEX crash prevention initialized at class loading time");
            NativeCrashPrevention.initialize();
            Slog.d("BlackBoxCore", "Native crash prevention initialized at class loading time");
            CrashMonitor.initialize();
            Slog.d("BlackBoxCore", "Comprehensive crash monitoring initialized at class loading time");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install simple crash fix or stack trace filter at class loading: "), "BlackBoxCore");
        }
    }

    private IBinder createFallbackService(String str) {
        try {
            Slog.w("BlackBoxCore", "No fallback available for service: " + str + " (avoiding circular dependency)");
            return null;
        } catch (Exception e4) {
            Slog.e("BlackBoxCore", "Error creating fallback service for " + str, e4);
            return null;
        }
    }

    public static BActivityThread currentActivityThread() {
        try {
            return BActivityThread.currentActivityThread();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.currentActivityThread() failed, returning null", e4);
            return null;
        }
    }

    public static void ensureActivityContext(Activity activity) {
        try {
            BActivityThread.ensureActivityContext(activity);
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.ensureActivityContext() failed", e4);
        }
    }

    private static void ensureProperInitialization() {
        try {
            Slog.d("BlackBoxCore", "Ensuring proper initialization order...");
            try {
                NativeCore.init(Build.VERSION.SDK_INT);
                Slog.d("BlackBoxCore", "NativeCore initialized successfully");
            } catch (Exception e4) {
                Slog.w("BlackBoxCore", "NativeCore initialization failed: " + e4.getMessage());
            }
            try {
                ServiceManager.initBlackManager();
                Slog.d("BlackBoxCore", "ServiceManager initialized successfully");
            } catch (Exception e5) {
                Slog.w("BlackBoxCore", "ServiceManager initialization failed: " + e5.getMessage());
            }
            try {
                BActivityThread.hookActivityThread();
                Slog.d("BlackBoxCore", "BActivityThread hooks initialized successfully");
            } catch (Exception e6) {
                Slog.w("BlackBoxCore", "BActivityThread hooks initialization failed: " + e6.getMessage());
            }
            Slog.d("BlackBoxCore", "Proper initialization order ensured");
        } catch (Exception e7) {
            Slog.e("BlackBoxCore", "Failed to ensure proper initialization order", e7);
        }
    }

    public static BlackBoxCore get() {
        return sBlackBoxCore;
    }

    public static int getAllFilesAccessRequestCode() {
        return StoragePermissionHelper.REQUEST_CODE_MANAGE_STORAGE;
    }

    private Context getAlternativeContext() {
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext != null) {
                return applicationContext;
            }
            return null;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to get application context: "), "BlackBoxCore");
            return null;
        }
    }

    public static AppConfig getAppConfig() {
        try {
            return BActivityThread.getAppConfig();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getAppConfig() failed, returning null", e4);
            return null;
        }
    }

    public static String getAppPackageName() {
        try {
            return BActivityThread.getAppPackageName();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getAppPackageName() failed, returning null", e4);
            return null;
        }
    }

    public static int getAppPid() {
        try {
            return BActivityThread.getAppPid();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getAppPid() failed, returning -1", e4);
            return -1;
        }
    }

    public static String getAppProcessName() {
        try {
            return BActivityThread.getAppProcessName();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getAppProcessName() failed, returning null", e4);
            return null;
        }
    }

    public static Application getApplication() {
        try {
            return BActivityThread.getApplication();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getApplication() failed, returning null", e4);
            return null;
        }
    }

    public static BActivityManager getBActivityManager() {
        return BActivityManager.get();
    }

    public static BJobManager getBJobManager() {
        return BJobManager.get();
    }

    public static BPackageManager getBPackageManager() {
        return BPackageManager.get();
    }

    public static BStorageManager getBStorageManager() {
        return BStorageManager.get();
    }

    public static int getBUid() {
        try {
            return BActivityThread.getBUid();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getBUid() failed, returning -1", e4);
            return -1;
        }
    }

    public static int getCallingBUid() {
        try {
            return BActivityThread.getCallingBUid();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getCallingBUid() failed, returning -1", e4);
            return -1;
        }
    }

    public static Context getContext() {
        return sContext;
    }

    private String getDeviceInfoString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("DEVICE INFORMATION\n");
            sb.append("------------------\n");
            sb.append("Android Version: ");
            sb.append(Build.VERSION.RELEASE);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("SDK Level: ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Build ID: ");
            sb.append(Build.ID);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Build Display: ");
            sb.append(Build.DISPLAY);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Security Patch: ");
            sb.append(Build.VERSION.SECURITY_PATCH);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Brand: ");
            sb.append(Build.BRAND);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Model: ");
            sb.append(Build.MODEL);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Device: ");
            sb.append(Build.DEVICE);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Product: ");
            sb.append(Build.PRODUCT);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Board: ");
            sb.append(Build.BOARD);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Hardware: ");
            sb.append(Build.HARDWARE);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append("Supported ABIs: ");
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb2 = new StringBuilder();
            if (strArr.length > 0) {
                sb2.append((CharSequence) strArr[0]);
                for (int i4 = 1; i4 < strArr.length; i4++) {
                    sb2.append((CharSequence) ", ");
                    sb2.append((CharSequence) strArr[i4]);
                }
            }
            sb.append(sb2.toString());
            sb.append(ShellUtils.COMMAND_LINE_END);
            String[] strArr2 = Build.SUPPORTED_32_BIT_ABIS;
            if (strArr2.length > 0) {
                sb.append("32-bit ABIs: ");
                StringBuilder sb3 = new StringBuilder();
                if (strArr2.length > 0) {
                    sb3.append((CharSequence) strArr2[0]);
                    for (int i5 = 1; i5 < strArr2.length; i5++) {
                        sb3.append((CharSequence) ", ");
                        sb3.append((CharSequence) strArr2[i5]);
                    }
                }
                sb.append(sb3.toString());
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
            String[] strArr3 = Build.SUPPORTED_64_BIT_ABIS;
            if (strArr3.length > 0) {
                sb.append("64-bit ABIs: ");
                StringBuilder sb4 = new StringBuilder();
                if (strArr3.length > 0) {
                    sb4.append((CharSequence) strArr3[0]);
                    for (int i6 = 1; i6 < strArr3.length; i6++) {
                        sb4.append((CharSequence) ", ");
                        sb4.append((CharSequence) strArr3[i6]);
                    }
                }
                sb.append(sb4.toString());
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
            try {
                Runtime runtime = Runtime.getRuntime();
                long jMaxMemory = runtime.maxMemory() / 1048576;
                long j4 = runtime.totalMemory() / 1048576;
                long jFreeMemory = runtime.freeMemory() / 1048576;
                sb.append("Max Heap: ");
                sb.append(jMaxMemory);
                sb.append(" MB\n");
                sb.append("Total Heap: ");
                sb.append(j4);
                sb.append(" MB\n");
                sb.append("Free Heap: ");
                sb.append(jFreeMemory);
                sb.append(" MB\n");
                sb.append("Used Heap: ");
                sb.append(j4 - jFreeMemory);
                sb.append(" MB\n");
            } catch (Exception e4) {
                sb.append("Memory info unavailable: ");
                sb.append(e4.getMessage());
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
            try {
                Context context = getContext();
                if (context != null) {
                    sb.append("Package: ");
                    sb.append(context.getPackageName());
                    sb.append(ShellUtils.COMMAND_LINE_END);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    sb.append("App Version: ");
                    sb.append(packageInfo.versionName);
                    sb.append(ShellUtils.COMMAND_LINE_END);
                    if (Build.VERSION.SDK_INT >= 28) {
                        sb.append("Version Code: ");
                        sb.append(packageInfo.getLongVersionCode());
                        sb.append(ShellUtils.COMMAND_LINE_END);
                    } else {
                        sb.append("Version Code: ");
                        sb.append(packageInfo.versionCode);
                        sb.append(ShellUtils.COMMAND_LINE_END);
                    }
                }
            } catch (Exception e5) {
                sb.append("App info unavailable: ");
                sb.append(e5.getMessage());
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
            sb.append("Timestamp: ");
            sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.getDefault()).format(new Date()));
            sb.append(ShellUtils.COMMAND_LINE_END);
        } catch (Exception e6) {
            sb.append("Failed to build device info: ");
            sb.append(e6.getMessage());
        }
        return sb.toString();
    }

    public static String getHostPkg() {
        return get().getHostPackageName();
    }

    public static int getHostUid() {
        return get().mHostUid;
    }

    public static int getHostUserId() {
        return get().mHostUserId;
    }

    public static PackageManager getPackageManager() {
        return sContext.getPackageManager();
    }

    private static String getProcessName(Context context) {
        int iMyPid = Process.myPid();
        String str = null;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.pid == iMyPid) {
                            str = runningAppProcessInfo.processName;
                            break;
                        }
                    }
                }
            } catch (Exception e4) {
                Slog.w("BlackBoxCore", "Failed to get process name using modern API", e4);
            }
        }
        if (str == null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses2 = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                if (runningAppProcesses2 != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 : runningAppProcesses2) {
                        if (runningAppProcessInfo2.pid == iMyPid) {
                            str = runningAppProcessInfo2.processName;
                            break;
                        }
                    }
                }
            } catch (Exception e5) {
                Slog.w("BlackBoxCore", "Failed to get process name using deprecated API", e5);
            }
        }
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    private IBinder getServiceInternal(String str) {
        IBinder iBinder = this.mServices.get(str);
        if (iBinder != null && iBinder.isBinderAlive()) {
            return iBinder;
        }
        if (isMainProcess() && !isBlackProcessRunning()) {
            Slog.w("BlackBoxCore", "Main process trying to access service " + str + " but black process not running, starting it...");
            startBlackProcess();
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_B_|_server_name_", str);
            try {
                Bundle bundleCallSafely = ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle);
                if (bundleCallSafely == null) {
                    Slog.w("BlackBoxCore", "Provider call returned null for service: " + str);
                    return createFallbackService(str);
                }
                IBinder binder = BundleCompat.getBinder(bundleCallSafely, "_B_|_server_");
                Slog.d("BlackBoxCore", "getService: " + str + ", " + binder);
                if (binder != null) {
                    this.mServices.put(str, binder);
                    return binder;
                }
                Slog.w("BlackBoxCore", "Failed to get binder for service: " + str);
                return createFallbackService(str);
            } catch (Exception e4) {
                if (System.currentTimeMillis() - jCurrentTimeMillis <= 3000) {
                    throw e4;
                }
                Slog.w("BlackBoxCore", "Provider call timeout for service: " + str + ", using fallback");
                return createFallbackService(str);
            }
        } catch (Exception e5) {
            x.l(e5, x.i("Error getting service: ", str, ", creating fallback: "), "BlackBoxCore");
            return createFallbackService(str);
        }
    }

    public static int getStoragePermissionRequestCode() {
        return StoragePermissionHelper.REQUEST_CODE_STORAGE_PERMISSION;
    }

    public static int getUid() {
        try {
            return BActivityThread.getUid();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getUid() failed, returning -1", e4);
            return -1;
        }
    }

    public static int getUserId() {
        try {
            return BActivityThread.getUserId();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.getUserId() failed, returning -1", e4);
            return -1;
        }
    }

    private void handleProcessBadError(int i4, int i5) {
        if (i4 >= i5 - 1) {
            Slog.e("BlackBoxCore", "Process recovery failed after " + i5 + " attempts");
            tryAlternativeStartupMethods();
            return;
        }
        Slog.w("BlackBoxCore", "Process is bad, attempting recovery. Attempt " + (i4 + 1) + " of " + i5);
        try {
            scheduleProcessRecovery(i4, i5);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Process recovery failed: "), "BlackBoxCore");
        }
    }

    private void handleServerProcessBadError(int i4, int i5) {
        if (i4 >= i5 - 1) {
            Slog.e("BlackBoxCore", "Server process recovery failed after " + i5 + " attempts");
            tryAlternativeServerStartupMethods();
            return;
        }
        Slog.w("BlackBoxCore", "Server process is bad, attempting recovery. Attempt " + (i4 + 1) + " of " + i5);
        try {
            scheduleServerProcessRecovery(i4, i5);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Server process recovery failed: "), "BlackBoxCore");
        }
    }

    private void handleServerServiceStartFailure(int i4, int i5, Exception exc) {
        if (i4 < i5 - 1) {
            Slog.w("BlackBoxCore", "Server service start failed, will retry. Attempt " + (i4 + 1) + " of " + i5);
            return;
        }
        StringBuilder sb = new StringBuilder("Server service start failed after ");
        sb.append(i5);
        sb.append(" attempts: ");
        x.l(exc, sb, "BlackBoxCore");
        tryAlternativeServerStartupMethods();
    }

    private void handleServiceStartFailure(int i4, int i5, Exception exc) {
        if (i4 < i5 - 1) {
            Slog.w("BlackBoxCore", "Service start failed, will retry. Attempt " + (i4 + 1) + " of " + i5);
            return;
        }
        StringBuilder sb = new StringBuilder("Service start failed after ");
        sb.append(i5);
        sb.append(" attempts: ");
        x.l(exc, sb, "BlackBoxCore");
        tryAlternativeStartupMethods();
    }

    private void initNotificationManager() {
        NotificationManager notificationManager = (NotificationManager) getContext().getSystemService("notification");
        String str = getContext().getPackageName() + ".blackbox_core";
        if (BuildCompat.isOreo()) {
            NotificationChannel notificationChannelD = a.d(str);
            notificationChannelD.enableLights(true);
            notificationChannelD.setLightColor(-65536);
            notificationChannelD.setShowBadge(true);
            notificationChannelD.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannelD);
        }
    }

    private void initVpnService() {
        try {
            ClientConfiguration clientConfiguration = this.mClientConfiguration;
            if (clientConfiguration != null && clientConfiguration.isUseVpnNetwork()) {
                new Thread(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Intent intent = new Intent(BlackBoxCore.getContext(), (Class<?>) ProxyVpnService.class);
                            intent.setAction("android.net.VpnService");
                            if (BuildCompat.isOreo()) {
                                BlackBoxCore.getContext().startForegroundService(intent);
                            } else {
                                BlackBoxCore.getContext().startService(intent);
                            }
                            Slog.d("BlackBoxCore", "VPN service started successfully for internet access");
                        } catch (Exception e4) {
                            x.p(e4, new StringBuilder("Failed to start VPN service: "), "BlackBoxCore");
                        }
                    }
                }, "VPNServiceInit").start();
                return;
            }
            Slog.d("BlackBoxCore", "VPN network mode disabled, using normal network");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to initialize VPN service: "), "BlackBoxCore");
        }
    }

    public static void installSystemHooks() {
        try {
            SimpleCrashFix.installSimpleFix();
            Slog.d("BlackBoxCore", "System hooks installed successfully");
        } catch (Exception e4) {
            Slog.e("BlackBoxCore", "Failed to install system hooks", e4);
        }
    }

    public static boolean is64Bit() {
        return BuildCompat.isM() ? Process.is64Bit() : Build.CPU_ABI.equals("arm64-v8a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBlackProcessRunning() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_B_|_server_name_", "test");
            try {
                if (ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle) != null) {
                    Slog.d("BlackBoxCore", "Black process is running - SystemCallProvider accessible");
                    return true;
                }
                try {
                    String bindProvider = ProxyManifest.getBindProvider();
                    if (bindProvider != null && !bindProvider.isEmpty() && getContext().getPackageManager().resolveContentProvider(bindProvider, 0) != null) {
                        Slog.d("BlackBoxCore", "Provider exists but call failed - black process may be starting");
                        return false;
                    }
                    try {
                        ActivityManager activityManager = (ActivityManager) getContext().getSystemService("activity");
                        if (activityManager != null) {
                            Iterator<ActivityManager.RunningServiceInfo> it = activityManager.getRunningServices(Integer.MAX_VALUE).iterator();
                            while (it.hasNext()) {
                                if (it.next().service.getClassName().contains(DaemonService.TAG)) {
                                    Slog.d("BlackBoxCore", "DaemonService is running - black process active");
                                    return true;
                                }
                            }
                        }
                    } catch (Exception e4) {
                        Slog.w("BlackBoxCore", "Service check failed: " + e4.getMessage());
                    }
                    Slog.d("BlackBoxCore", "Black process is not running");
                    return false;
                } catch (Exception e5) {
                    Slog.w("BlackBoxCore", "Provider resolution failed: " + e5.getMessage());
                }
            } catch (Exception e6) {
                Slog.w("BlackBoxCore", "Provider call failed: " + e6.getMessage());
            }
        } catch (Exception e7) {
            x.p(e7, new StringBuilder("Error checking black process status: "), "BlackBoxCore");
            return false;
        }
        x.p(e7, new StringBuilder("Error checking black process status: "), "BlackBoxCore");
        return false;
    }

    public static boolean isRunningApplication(String str, int i4) {
        Map map;
        String str2;
        try {
            if (((ActivityManager) getContext().getSystemService("activity")) == null) {
                return false;
            }
            ServiceManager.get();
            ActivityStack activityStack = (ActivityStack) ServiceManager.getService(ServiceManager.ACTIVITY_MANAGER);
            if (activityStack == null || (map = (Map) Reflector.with(activityStack).field("mTasks").get()) == null) {
                return false;
            }
            for (TaskRecord taskRecord : map.values()) {
                if (taskRecord.userId == i4 && (str2 = taskRecord.taskAffinity) != null && str2.contains(str)) {
                    Iterator<ActivityRecord> it = taskRecord.activities.iterator();
                    while (it.hasNext()) {
                        if (!it.next().finished) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("isRunningApplication failed: "), "BlackBoxCore");
        }
        return false;
    }

    public static boolean isThreadInit() {
        try {
            return BActivityThread.isThreadInit();
        } catch (Exception e4) {
            Slog.w("BlackBoxCore", "BActivityThread.isThreadInit() failed, returning false", e4);
            return false;
        }
    }

    private boolean isValidProcessState() {
        try {
            if (getContext() == null) {
                Slog.w("BlackBoxCore", "Context is null, process state invalid");
                return false;
            }
            if (!isMainProcess()) {
                Slog.w("BlackBoxCore", "Not in main process, skipping service start");
                return false;
            }
            try {
                getContext().getPackageName();
                return true;
            } catch (Exception e4) {
                Slog.w("BlackBoxCore", "Package name access failed, process state invalid: " + e4.getMessage());
                return false;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Process state validation failed: "), "BlackBoxCore");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendLogs$1(String str, LogSendListener logSendListener) {
        try {
            Toast.makeText(getContext(), "Log Upload Failed: " + str, 1).show();
        } catch (Exception unused) {
        }
        if (logSendListener != null) {
            logSendListener.onFailure(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendLogs$2(LogSendListener logSendListener) {
        try {
            Toast.makeText(getContext(), "Log Upload Success", 0).show();
        } catch (Exception unused) {
        }
        if (logSendListener != null) {
            logSendListener.onSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendLogs$3(LogSendListener logSendListener, Exception exc) {
        if (logSendListener != null) {
            logSendListener.onFailure(exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendLogs$4(String str, String str2, LogSendListener logSendListener) {
        NotificationManager notificationManager;
        NotificationManager notificationManager2;
        try {
            File fileCreateTempFile = File.createTempFile("crash_log_", ".txt", getContext().getCacheDir());
            String deviceInfoString = getDeviceInfoString();
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(("Caption: " + str + "\n\n" + deviceInfoString + "\n\n--- LOGCAT ---\n").getBytes("UTF-8"));
                InputStream inputStream = Runtime.getRuntime().exec("logcat -d -v threadtime").getInputStream();
                try {
                    byte[] bArr = new byte[JarConfig.DEFAULT_BUFFER_SIZE];
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i4);
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                    inputStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    String strSend = LogSender.send(str2, fileCreateTempFile, deviceInfoString);
                    if (strSend != null) {
                        Slog.e("BlackBoxCore", "Log upload failed: " + strSend);
                        new Handler(Looper.getMainLooper()).post(new o0(strSend, 4, logSendListener));
                        if (getContext() != null && (notificationManager2 = (NotificationManager) getContext().getSystemService("notification")) != null) {
                            Notification.Builder builderB = Build.VERSION.SDK_INT >= 26 ? a.b(getContext(), getContext().getPackageName() + ".blackbox_core") : new Notification.Builder(getContext());
                            builderB.setSmallIcon(android.R.drawable.stat_notify_error).setContentTitle("BlackBox Log Upload Failed").setContentText(strSend).setAutoCancel(true);
                            notificationManager2.notify(9999, builderB.build());
                        }
                    } else {
                        new Handler(Looper.getMainLooper()).post(new d(17, logSendListener));
                        if (getContext() != null && (notificationManager = (NotificationManager) getContext().getSystemService("notification")) != null) {
                            Notification.Builder builderB2 = Build.VERSION.SDK_INT >= 26 ? a.b(getContext(), getContext().getPackageName() + ".blackbox_core") : new Notification.Builder(getContext());
                            builderB2.setSmallIcon(android.R.drawable.stat_sys_upload_done).setContentTitle("BlackBox Log Upload").setContentText("Logs sent successfully").setAutoCancel(true);
                            notificationManager.notify(9999, builderB2.build());
                        }
                    }
                    fileCreateTempFile.delete();
                } catch (Throwable th2) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                fileOutputStream.close();
                throw th4;
            }
        } catch (Exception e4) {
            Slog.e("BlackBoxCore", "Failed to send logs: " + e4.getMessage());
            new Handler(Looper.getMainLooper()).post(new o0(logSendListener, 5, e4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public /* synthetic */ void lambda$startLogcat$0() {
        Context context = getContext();
        String str = context.getPackageName() + "_logcat.txt";
        boolean z3 = Build.VERSION.SDK_INT >= 29;
        logDeviceInfo();
        try {
            if (!z3) {
                File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "logs");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str);
                FileUtils.deleteDir(file2);
                ShellUtils.execCommand("logcat -c", false);
                ShellUtils.execCommand("logcat -f " + file2.getAbsolutePath(), false);
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "text/plain");
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/logs");
            Uri uriInsert = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert != null) {
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                try {
                    ShellUtils.execCommand("logcat -c", false);
                    InputStream inputStream = Runtime.getRuntime().exec("logcat").getInputStream();
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i4 = inputStream.read(bArr);
                            if (i4 == -1) {
                                break;
                            } else {
                                outputStreamOpenOutputStream.write(bArr, 0, i4);
                            }
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    outputStreamOpenOutputStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                            throw th;
                        }
                        inputStream.close();
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                    throw th4;
                }
            }
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Failed to save logcat: "), "BlackBoxCore");
        }
    }

    private void logDeviceInfo() {
        try {
            Slog.i("BlackBoxCore", "╔══════════════════════════════════════════════════════════════╗");
            Slog.i("BlackBoxCore", "║                    DEVICE INFORMATION                        ║");
            Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
            Slog.i("BlackBoxCore", "║ Android Version: " + Build.VERSION.RELEASE);
            Slog.i("BlackBoxCore", "║ SDK Level: " + Build.VERSION.SDK_INT);
            Slog.i("BlackBoxCore", "║ Build ID: " + Build.ID);
            Slog.i("BlackBoxCore", "║ Build Display: " + Build.DISPLAY);
            Slog.i("BlackBoxCore", "║ Security Patch: " + Build.VERSION.SECURITY_PATCH);
            Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
            Slog.i("BlackBoxCore", "║ Manufacturer: " + Build.MANUFACTURER);
            Slog.i("BlackBoxCore", "║ Brand: " + Build.BRAND);
            Slog.i("BlackBoxCore", "║ Model: " + Build.MODEL);
            Slog.i("BlackBoxCore", "║ Device: " + Build.DEVICE);
            Slog.i("BlackBoxCore", "║ Product: " + Build.PRODUCT);
            Slog.i("BlackBoxCore", "║ Board: " + Build.BOARD);
            Slog.i("BlackBoxCore", "║ Hardware: " + Build.HARDWARE);
            Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
            StringBuilder sb = new StringBuilder();
            sb.append("║ Supported ABIs: ");
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb2 = new StringBuilder();
            if (strArr.length > 0) {
                sb2.append((CharSequence) strArr[0]);
                for (int i4 = 1; i4 < strArr.length; i4++) {
                    sb2.append((CharSequence) ", ");
                    sb2.append((CharSequence) strArr[i4]);
                }
            }
            sb.append(sb2.toString());
            Slog.i("BlackBoxCore", sb.toString());
            String[] strArr2 = Build.SUPPORTED_32_BIT_ABIS;
            if (strArr2.length > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("║ 32-bit ABIs: ");
                StringBuilder sb4 = new StringBuilder();
                if (strArr2.length > 0) {
                    sb4.append((CharSequence) strArr2[0]);
                    for (int i5 = 1; i5 < strArr2.length; i5++) {
                        sb4.append((CharSequence) ", ");
                        sb4.append((CharSequence) strArr2[i5]);
                    }
                }
                sb3.append(sb4.toString());
                Slog.i("BlackBoxCore", sb3.toString());
            }
            String[] strArr3 = Build.SUPPORTED_64_BIT_ABIS;
            if (strArr3.length > 0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("║ 64-bit ABIs: ");
                StringBuilder sb6 = new StringBuilder();
                if (strArr3.length > 0) {
                    sb6.append((CharSequence) strArr3[0]);
                    for (int i6 = 1; i6 < strArr3.length; i6++) {
                        sb6.append((CharSequence) ", ");
                        sb6.append((CharSequence) strArr3[i6]);
                    }
                }
                sb5.append(sb6.toString());
                Slog.i("BlackBoxCore", sb5.toString());
            }
            Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
            Slog.i("BlackBoxCore", "║ Fingerprint: " + Build.FINGERPRINT);
            Slog.i("BlackBoxCore", "║ Type: " + Build.TYPE);
            Slog.i("BlackBoxCore", "║ Tags: " + Build.TAGS);
            try {
                Runtime runtime = Runtime.getRuntime();
                long jMaxMemory = runtime.maxMemory() / 1048576;
                long j4 = runtime.totalMemory() / 1048576;
                long jFreeMemory = runtime.freeMemory() / 1048576;
                Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
                Slog.i("BlackBoxCore", "║ Max Heap: " + jMaxMemory + " MB");
                Slog.i("BlackBoxCore", "║ Total Heap: " + j4 + " MB");
                Slog.i("BlackBoxCore", "║ Free Heap: " + jFreeMemory + " MB");
                Slog.i("BlackBoxCore", "║ Used Heap: " + (j4 - jFreeMemory) + " MB");
            } catch (Exception e4) {
                Slog.w("BlackBoxCore", "║ Memory info unavailable: " + e4.getMessage());
            }
            try {
                Context context = getContext();
                if (context != null) {
                    Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
                    Slog.i("BlackBoxCore", "║ Package: " + context.getPackageName());
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    Slog.i("BlackBoxCore", "║ App Version: " + packageInfo.versionName);
                    if (Build.VERSION.SDK_INT >= 28) {
                        Slog.i("BlackBoxCore", "║ Version Code: " + packageInfo.getLongVersionCode());
                    } else {
                        Slog.i("BlackBoxCore", "║ Version Code: " + packageInfo.versionCode);
                    }
                }
            } catch (Exception e5) {
                Slog.w("BlackBoxCore", "║ App info unavailable: " + e5.getMessage());
            }
            Slog.i("BlackBoxCore", "╠══════════════════════════════════════════════════════════════╣");
            Slog.i("BlackBoxCore", "║ Timestamp: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.getDefault()).format(new Date()));
            Slog.i("BlackBoxCore", "╚══════════════════════════════════════════════════════════════╝");
        } catch (Exception e6) {
            x.l(e6, new StringBuilder("Failed to log device info: "), "BlackBoxCore");
        }
    }

    public static Object mainThread() {
        return BRActivityThread.get().currentActivityThread();
    }

    private void notifyServiceAvailableCallbacks() {
        synchronized (this.mServiceCallbackLock) {
            if (!this.mServiceAvailableCallbacks.isEmpty()) {
                Slog.d("BlackBoxCore", "Notifying " + this.mServiceAvailableCallbacks.size() + " callbacks that services are available");
                Iterator<Runnable> it = this.mServiceAvailableCallbacks.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().run();
                    } catch (Exception e4) {
                        Slog.e("BlackBoxCore", "Error in service available callback", e4);
                    }
                }
                this.mServiceAvailableCallbacks.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshProcessContext() {
        try {
            Slog.d("BlackBoxCore", "Attempting to refresh process context");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Context refresh failed: "), "BlackBoxCore");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshServerProcessContext() {
        try {
            Slog.d("BlackBoxCore", "Attempting to refresh server process context");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Server process context refresh failed: "), "BlackBoxCore");
        }
    }

    private void scheduleDelayedRetry(final Intent intent, int i4) {
        int i5 = i4 * 1000;
        try {
            Slog.d("BlackBoxCore", "Scheduling delayed retry in " + i5 + "ms");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Slog.d("BlackBoxCore", "Executing delayed retry for DaemonService");
                        if (BuildCompat.isOreo()) {
                            BlackBoxCore.getContext().startForegroundService(intent);
                        } else {
                            BlackBoxCore.getContext().startService(intent);
                        }
                        Slog.d("BlackBoxCore", "Delayed retry successful");
                    } catch (Exception e4) {
                        x.l(e4, new StringBuilder("Delayed retry failed: "), "BlackBoxCore");
                        BlackBoxCore.this.tryAlternativeStartupMethods();
                    }
                }
            }, (long) i5);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule delayed retry: "), "BlackBoxCore");
            tryAlternativeStartupMethods();
        }
    }

    private void scheduleDelayedServerRetry(final Intent intent, int i4) {
        int i5 = i4 * 1000;
        try {
            Slog.d("BlackBoxCore", "Scheduling delayed server retry in " + i5 + "ms");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Slog.d("BlackBoxCore", "Executing delayed server retry for DaemonService");
                        if (BuildCompat.isOreo()) {
                            BlackBoxCore.getContext().startForegroundService(intent);
                        } else {
                            BlackBoxCore.getContext().startService(intent);
                        }
                        Slog.d("BlackBoxCore", "Delayed server retry successful");
                    } catch (Exception e4) {
                        x.l(e4, new StringBuilder("Delayed server retry failed: "), "BlackBoxCore");
                        BlackBoxCore.this.tryAlternativeServerStartupMethods();
                    }
                }
            }, (long) i5);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule delayed server retry: "), "BlackBoxCore");
            tryAlternativeServerStartupMethods();
        }
    }

    private void scheduleDelayedServerServiceStart() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.7
                @Override // java.lang.Runnable
                public void run() {
                    Slog.d("BlackBoxCore", "Executing delayed server service start");
                    if (BlackBoxCore.this.isServerProcess() && BlackBoxCore.this.mClientConfiguration.isEnableDaemonService()) {
                        try {
                            Intent intent = new Intent();
                            intent.setClass(BlackBoxCore.getContext(), DaemonService.class);
                            intent.addFlags(268435456);
                            if (BuildCompat.isOreo()) {
                                BlackBoxCore.getContext().startForegroundService(intent);
                            } else {
                                BlackBoxCore.getContext().startService(intent);
                            }
                            Slog.d("BlackBoxCore", "Delayed server service start successful");
                        } catch (Exception e4) {
                            x.l(e4, new StringBuilder("Delayed server service start failed: "), "BlackBoxCore");
                        }
                    }
                }
            }, JarConfig.MAX_RETRY_DELAY_MS);
            Slog.d("BlackBoxCore", "Scheduled delayed server service start in 5 seconds");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule delayed server service start: "), "BlackBoxCore");
        }
    }

    private void scheduleDelayedServiceStart() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.4
                @Override // java.lang.Runnable
                public void run() {
                    Slog.d("BlackBoxCore", "Executing delayed service start");
                    if (!BlackBoxCore.this.isMainProcess() || BlackBoxCore.this.isBlackProcessRunning()) {
                        return;
                    }
                    BlackBoxCore.this.startBlackProcess();
                }
            }, JarConfig.MAX_RETRY_DELAY_MS);
            Slog.d("BlackBoxCore", "Scheduled delayed service start in 5 seconds");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule delayed service start: "), "BlackBoxCore");
        }
    }

    private void scheduleProcessRecovery(int i4, int i5) {
        try {
            Slog.d("BlackBoxCore", "Scheduling process recovery in 2000ms");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Slog.d("BlackBoxCore", "Executing process recovery");
                        BlackBoxCore.this.refreshProcessContext();
                        if (!BlackBoxCore.this.isMainProcess() || BlackBoxCore.this.isBlackProcessRunning()) {
                            return;
                        }
                        BlackBoxCore.this.startBlackProcess();
                    } catch (Exception e4) {
                        x.p(e4, new StringBuilder("Process recovery execution failed: "), "BlackBoxCore");
                    }
                }
            }, 2000);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule process recovery: "), "BlackBoxCore");
        }
    }

    private void scheduleProviderCheck() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("_B_|_server_name_", "test");
                        if (ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle) != null) {
                            Slog.d("BlackBoxCore", "Black process started successfully, SystemCallProvider is accessible");
                        } else {
                            Slog.w("BlackBoxCore", "Black process started but SystemCallProvider is not accessible yet");
                        }
                    } catch (Exception e4) {
                        x.p(e4, new StringBuilder("SystemCallProvider not accessible yet, will retry later: "), "BlackBoxCore");
                    }
                }
            }, 1000L);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule provider check: "), "BlackBoxCore");
        }
    }

    private void scheduleServerProcessRecovery(int i4, int i5) {
        try {
            Slog.d("BlackBoxCore", "Scheduling server process recovery in 2000ms");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.BlackBoxCore.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Slog.d("BlackBoxCore", "Executing server process recovery");
                        BlackBoxCore.this.refreshServerProcessContext();
                        if (BlackBoxCore.this.isServerProcess() && BlackBoxCore.this.mClientConfiguration.isEnableDaemonService()) {
                            Intent intent = new Intent();
                            intent.setClass(BlackBoxCore.getContext(), DaemonService.class);
                            intent.addFlags(268435456);
                            if (BuildCompat.isOreo()) {
                                BlackBoxCore.getContext().startForegroundService(intent);
                            } else {
                                BlackBoxCore.getContext().startService(intent);
                            }
                        }
                    } catch (Exception e4) {
                        x.p(e4, new StringBuilder("Server process recovery execution failed: "), "BlackBoxCore");
                    }
                }
            }, 2000);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to schedule server process recovery: "), "BlackBoxCore");
        }
    }

    private void setEssentialProperties(Context context, ClientConfiguration clientConfiguration) {
        if (clientConfiguration == null) {
            throw new IllegalArgumentException("ClientConfiguration is null!");
        }
        if (!NativeCore.disableHiddenApi()) {
            try {
                Reflection.a(context);
            } catch (Throwable th) {
                Slog.w("BlackBoxCore", "Reflection.unseal failed: " + th.getMessage());
            }
        }
        try {
            NativeCore.disableResourceLoading();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to call native resource disabling: "), "BlackBoxCore");
        }
        try {
            System.setProperty("android.view.WindowManager.IGNORE_WINDOW_LEAKS", "true");
            System.setProperty("android.app.Activity.IGNORE_WINDOW_LEAKS", "true");
            System.setProperty("android.view.WindowManager.SUPPRESS_WINDOW_LEAK_WARNINGS", "true");
            try {
                Class.forName("android.app.ResourcesManager").getDeclaredField("mDisableOverlayLoading").setAccessible(true);
            } catch (Exception e5) {
                Slog.w("BlackBoxCore", "Could not access ResourcesManager overlay field: " + e5.getMessage());
            }
        } catch (Exception e6) {
            x.p(e6, new StringBuilder("Failed to set essential properties: "), "BlackBoxCore");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: Exception -> 0x0059, SecurityException -> 0x005b, TryCatch #4 {SecurityException -> 0x005b, Exception -> 0x0059, blocks: (B:16:0x0036, B:18:0x0053, B:23:0x005d, B:25:0x0061, B:27:0x0067, B:28:0x0074), top: B:57:0x0036, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0074 A[Catch: Exception -> 0x0059, SecurityException -> 0x005b, TRY_LEAVE, TryCatch #4 {SecurityException -> 0x005b, Exception -> 0x0059, blocks: (B:16:0x0036, B:18:0x0053, B:23:0x005d, B:25:0x0061, B:27:0x0067, B:28:0x0074), top: B:57:0x0036, outer: #2 }] */
    public void startBlackProcess() {
        try {
            Slog.d("BlackBoxCore", "Starting black process...");
            if (!isValidProcessState()) {
                Slog.w("BlackBoxCore", "Process state is invalid, delaying service start");
                scheduleDelayedServiceStart();
                return;
            }
            Intent intent = new Intent();
            intent.setClass(getContext(), DaemonService.class);
            intent.addFlags(268435456);
            boolean z3 = false;
            for (int i4 = 0; i4 < 3 && !z3; i4++) {
                if (i4 > 0) {
                    try {
                        Slog.d("BlackBoxCore", "Retry attempt " + (i4 + 1) + " for starting DaemonService");
                        if (i4 != 1) {
                            scheduleDelayedRetry(intent, i4);
                            return;
                        }
                        Slog.d("BlackBoxCore", "First retry - continuing immediately");
                        if (BuildCompat.isOreo()) {
                            getContext().startForegroundService(intent);
                            Slog.d("BlackBoxCore", "Started DaemonService as foreground service");
                        } else {
                            getContext().startService(intent);
                            Slog.d("BlackBoxCore", "Started DaemonService as regular service");
                        }
                    } catch (SecurityException e4) {
                        if (e4.getMessage() != null && e4.getMessage().contains("MissingForegroundServiceTypeException")) {
                            Slog.w("BlackBoxCore", "Foreground service type missing, falling back to regular service");
                            try {
                                getContext().startService(intent);
                                Slog.d("BlackBoxCore", "Started DaemonService as regular service (fallback)");
                            } catch (Exception e5) {
                                Slog.e("BlackBoxCore", "Failed to start DaemonService even as regular service: " + e5.getMessage(), e5);
                                handleServiceStartFailure(i4, 3, e4);
                            }
                        } else if (e4.getMessage() == null || !e4.getMessage().contains("process is bad")) {
                            Slog.e("BlackBoxCore", "Security exception starting DaemonService: " + e4.getMessage(), e4);
                            handleServiceStartFailure(i4, 3, e4);
                        } else {
                            Slog.w("BlackBoxCore", "Process is bad, attempting to recover and retry");
                            handleProcessBadError(i4, 3);
                        }
                    } catch (Exception e6) {
                        Slog.e("BlackBoxCore", "Failed to start DaemonService: " + e6.getMessage(), e6);
                        handleServiceStartFailure(i4, 3, e6);
                    }
                } else if (BuildCompat.isOreo()) {
                    getContext().startForegroundService(intent);
                    Slog.d("BlackBoxCore", "Started DaemonService as foreground service");
                } else {
                    getContext().startService(intent);
                    Slog.d("BlackBoxCore", "Started DaemonService as regular service");
                }
                z3 = true;
            }
            if (z3) {
                scheduleProviderCheck();
                Slog.d("BlackBoxCore", "Started DaemonService to initialize black process");
                return;
            }
            Slog.e("BlackBoxCore", "Failed to start DaemonService after 3 attempts");
            tryAlternativeStartupMethods();
        } catch (Exception e7) {
            Slog.e("BlackBoxCore", "Failed to start black process", e7);
            scheduleDelayedServiceStart();
        }
    }

    private void startLogcat() {
        new Thread(new d(18, this)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryAlternativeServerStartupMethods() {
        Slog.w("BlackBoxCore", "Trying alternative startup methods for server process...");
        try {
            Context alternativeContext = getAlternativeContext();
            if (alternativeContext != null) {
                Intent intent = new Intent();
                intent.setClass(alternativeContext, DaemonService.class);
                alternativeContext.startService(intent);
                Slog.d("BlackBoxCore", "Alternative context startup successful for server process");
                return;
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Alternative context startup failed for server process: "), "BlackBoxCore");
        }
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext != null && applicationContext != getContext()) {
                Intent intent2 = new Intent();
                intent2.setClass(applicationContext, DaemonService.class);
                applicationContext.startService(intent2);
                Slog.d("BlackBoxCore", "Application context startup successful for server process");
                return;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Application context startup failed for server process: "), "BlackBoxCore");
        }
        Slog.e("BlackBoxCore", "All alternative startup methods failed for server process");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryAlternativeStartupMethods() {
        Slog.w("BlackBoxCore", "Trying alternative startup methods...");
        try {
            Context alternativeContext = getAlternativeContext();
            if (alternativeContext != null) {
                Intent intent = new Intent();
                intent.setClass(alternativeContext, DaemonService.class);
                alternativeContext.startService(intent);
                Slog.d("BlackBoxCore", "Alternative context startup successful");
                return;
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Alternative context startup failed: "), "BlackBoxCore");
        }
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext != null && applicationContext != getContext()) {
                Intent intent2 = new Intent();
                intent2.setClass(applicationContext, DaemonService.class);
                applicationContext.startService(intent2);
                Slog.d("BlackBoxCore", "Application context startup successful");
                return;
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Application context startup failed: "), "BlackBoxCore");
        }
        Slog.e("BlackBoxCore", "All alternative startup methods failed");
    }

    public void addAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.add(appLifecycleCallback);
    }

    public void addServiceAvailableCallback(Runnable runnable) {
        synchronized (this.mServiceCallbackLock) {
            try {
                if (this.mServicesInitialized) {
                    runnable.run();
                } else {
                    this.mServiceAvailableCallbacks.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010d A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #3 {Exception -> 0x0131, blocks: (B:39:0x00f1, B:41:0x010d, B:48:0x012e, B:47:0x011c, B:51:0x0133, B:42:0x010f, B:44:0x0115), top: B:60:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0115 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #1 {Exception -> 0x011b, blocks: (B:42:0x010f, B:44:0x0115), top: B:57:0x010f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x012e A[SYNTHETIC] */
    public boolean areServicesAvailable() {
        String[] strArr;
        int i4;
        String str;
        IBinder iBinderCreateFallbackService;
        String[] strArr2;
        boolean z3 = true;
        if (this.mServicesInitialized) {
            return true;
        }
        int i5 = 0;
        try {
            if (isMainProcess() && !isBlackProcessRunning()) {
                Slog.w("BlackBoxCore", "Black process not running, starting it and using fallback services...");
                startBlackProcess();
                String[] strArr3 = {ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
                for (int i6 = 8; i5 < i6; i6 = 8) {
                    String str2 = strArr3[i5];
                    try {
                        IBinder iBinderCreateFallbackService2 = createFallbackService(str2);
                        if (iBinderCreateFallbackService2 != null) {
                            this.mServices.put(str2, iBinderCreateFallbackService2);
                        }
                    } catch (Exception e4) {
                        Slog.w("BlackBoxCore", "Failed to create fallback service: " + str2, e4);
                    }
                    i5++;
                    z3 = true;
                }
                this.mServicesInitialized = z3;
                Slog.d("BlackBoxCore", "Services initialized with fallbacks");
                notifyServiceAvailableCallbacks();
                return z3;
            }
            String[] strArr4 = {ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
            int i7 = 0;
            while (i7 < 8) {
                String str3 = strArr4[i7];
                try {
                    getServiceInternal(str3);
                    strArr2 = strArr4;
                } catch (Exception e5) {
                    StringBuilder sb = new StringBuilder();
                    strArr2 = strArr4;
                    sb.append("Failed to initialize service: ");
                    sb.append(str3);
                    sb.append(", trying fallback");
                    Slog.w("BlackBoxCore", sb.toString(), e5);
                    IBinder iBinderCreateFallbackService3 = createFallbackService(str3);
                    if (iBinderCreateFallbackService3 != null) {
                        this.mServices.put(str3, iBinderCreateFallbackService3);
                    }
                }
                i7++;
                strArr4 = strArr2;
            }
            Slog.d("BlackBoxCore", "Services initialized successfully");
            this.mServicesInitialized = true;
            notifyServiceAvailableCallbacks();
            return true;
        } catch (Exception e6) {
            x.l(e6, new StringBuilder("Failed to initialize services, using fallbacks: "), "BlackBoxCore");
            strArr = new String[]{ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
            for (i4 = 0; i4 < 8; i4++) {
                str = strArr[i4];
                try {
                    iBinderCreateFallbackService = createFallbackService(str);
                    if (iBinderCreateFallbackService != null) {
                        this.mServices.put(str, iBinderCreateFallbackService);
                    }
                } catch (Exception e7) {
                    Slog.w("BlackBoxCore", "Failed to create fallback service: " + str, e7);
                }
            }
            this.mServicesInitialized = true;
            Slog.d("BlackBoxCore", "Services initialized with fallbacks after error");
            notifyServiceAvailableCallbacks();
            return true;
        }
        x.l(e6, new StringBuilder("Failed to initialize services, using fallbacks: "), "BlackBoxCore");
        try {
            strArr = new String[]{ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
            while (i4 < 8) {
                str = strArr[i4];
                iBinderCreateFallbackService = createFallbackService(str);
                if (iBinderCreateFallbackService != null) {
                    this.mServices.put(str, iBinderCreateFallbackService);
                }
            }
            this.mServicesInitialized = true;
            Slog.d("BlackBoxCore", "Services initialized with fallbacks after error");
            notifyServiceAvailableCallbacks();
            return true;
        } catch (Exception e8) {
            Slog.e("BlackBoxCore", "Failed to create fallback services", e8);
            this.mServicesInitialized = false;
            return false;
        }
    }

    public void clearPackage(String str, int i4) {
        BPackageManager.get().clearPackage(str, i4);
    }

    public void closeCodeInit() {
        try {
            Entry.class.getDeclaredMethod("attach", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("closeCodeInit reflection failed: "), "BlackBoxCore");
        }
    }

    public BUserInfo createUser(int i4) {
        return BUserManager.get().createUser(i4);
    }

    public void deleteUser(int i4) {
        BUserManager.get().deleteUser(i4);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00eb A[Catch: Exception -> 0x00dd, SecurityException -> 0x00df, TryCatch #6 {SecurityException -> 0x00df, Exception -> 0x00dd, blocks: (B:37:0x00ba, B:39:0x00d7, B:44:0x00e1, B:46:0x00e5, B:48:0x00eb, B:49:0x00f8), top: B:82:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[Catch: Exception -> 0x00dd, SecurityException -> 0x00df, TRY_LEAVE, TryCatch #6 {SecurityException -> 0x00df, Exception -> 0x00dd, blocks: (B:37:0x00ba, B:39:0x00d7, B:44:0x00e1, B:46:0x00e5, B:48:0x00eb, B:49:0x00f8), top: B:82:0x00ba, outer: #1 }] */
    public void doAttachBaseContext(Context context, ClientConfiguration clientConfiguration) {
        try {
            setEssentialProperties(context, clientConfiguration);
            try {
                WindowManager.class.getDeclaredField("mIgnoreWindowLeaks").setAccessible(true);
            } catch (Exception e4) {
                Slog.w("BlackBoxCore", "Could not access WindowManager leak field: " + e4.getMessage());
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Failed to set essential properties: "), "BlackBoxCore");
        }
        sContext = context;
        this.mClientConfiguration = clientConfiguration;
        installSystemHooks();
        initNotificationManager();
        String processName = getProcessName(getContext());
        if (processName.equals(getHostPkg())) {
            this.mProcessType = ProcessType.Main;
        } else if (processName.endsWith(getContext().getString(R.string.black_box_service_name))) {
            this.mProcessType = ProcessType.Server;
        } else {
            this.mProcessType = ProcessType.BAppClient;
        }
        if (get().isBlackProcess()) {
            BEnvironment.load();
            processName.endsWith("p0");
        }
        if (isServerProcess() && clientConfiguration.isEnableDaemonService()) {
            try {
                if (!isValidProcessState()) {
                    Slog.w("BlackBoxCore", "Server process state is invalid, delaying service start");
                    scheduleDelayedServerServiceStart();
                    return;
                }
                Intent intent = new Intent();
                intent.setClass(getContext(), DaemonService.class);
                intent.addFlags(268435456);
                boolean z3 = false;
                for (int i4 = 0; i4 < 3 && !z3; i4++) {
                    if (i4 > 0) {
                        try {
                            Slog.d("BlackBoxCore", "Retry attempt " + (i4 + 1) + " for starting DaemonService in server process");
                            if (i4 != 1) {
                                scheduleDelayedServerRetry(intent, i4);
                                return;
                            }
                            Slog.d("BlackBoxCore", "First retry for server process - continuing immediately");
                            if (BuildCompat.isOreo()) {
                                getContext().startForegroundService(intent);
                                Slog.d("BlackBoxCore", "Started DaemonService as foreground service in server process");
                            } else {
                                getContext().startService(intent);
                                Slog.d("BlackBoxCore", "Started DaemonService as regular service in server process");
                            }
                        } catch (SecurityException e6) {
                            if (e6.getMessage() != null && e6.getMessage().contains("MissingForegroundServiceTypeException")) {
                                Slog.w("BlackBoxCore", "Foreground service type missing in server process, falling back to regular service");
                                try {
                                    getContext().startService(intent);
                                    Slog.d("BlackBoxCore", "Started DaemonService as regular service in server process (fallback)");
                                } catch (Exception e7) {
                                    Slog.e("BlackBoxCore", "Failed to start DaemonService in server process even as regular service: " + e7.getMessage(), e7);
                                    handleServerServiceStartFailure(i4, 3, e7);
                                }
                            } else if (e6.getMessage() == null || !e6.getMessage().contains("process is bad")) {
                                Slog.e("BlackBoxCore", "Security exception starting DaemonService in server process: " + e6.getMessage(), e6);
                                handleServerServiceStartFailure(i4, 3, e6);
                            } else {
                                Slog.w("BlackBoxCore", "Server process is bad, attempting to recover and retry");
                                handleServerProcessBadError(i4, 3);
                            }
                        } catch (Exception e8) {
                            Slog.e("BlackBoxCore", "Failed to start DaemonService in server process: " + e8.getMessage(), e8);
                            handleServerServiceStartFailure(i4, 3, e8);
                        }
                    } else if (BuildCompat.isOreo()) {
                        getContext().startForegroundService(intent);
                        Slog.d("BlackBoxCore", "Started DaemonService as foreground service in server process");
                    } else {
                        getContext().startService(intent);
                        Slog.d("BlackBoxCore", "Started DaemonService as regular service in server process");
                    }
                    z3 = true;
                }
                if (!z3) {
                    Slog.e("BlackBoxCore", "Failed to start DaemonService in server process after 3 attempts");
                    tryAlternativeServerStartupMethods();
                }
            } catch (Exception e9) {
                Slog.e("BlackBoxCore", "Unexpected error starting DaemonService in server process: " + e9.getMessage(), e9);
                scheduleDelayedServerServiceStart();
            }
        }
        initVpnService();
        HookManager.get().init();
    }

    public void doCreate() {
        installSystemHooks();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ensureBlackProcessInitialized();
            if (System.currentTimeMillis() - jCurrentTimeMillis > SERVICE_INIT_TIMEOUT_MS) {
                Slog.w("BlackBoxCore", "Initialization timeout exceeded, proceeding with fallback services");
            }
            ensureProperInitialization();
            if (isBlackProcess()) {
                ContentProviderDelegate.init();
            }
            if (!isServerProcess()) {
                try {
                    ServiceManager.initBlackManager();
                } catch (Exception e4) {
                    Slog.w("BlackBoxCore", "Failed to initialize ServiceManager, continuing with fallback: " + e4.getMessage());
                }
                getBPackageManager().resetTransactionThrottler();
            }
            Slog.d("BlackBoxCore", "BlackBox initialization completed in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        } catch (Exception e5) {
            Slog.e("BlackBoxCore", "BlackBox initialization failed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", e5);
            try {
                if (isServerProcess()) {
                    return;
                }
                ServiceManager.initBlackManager();
            } catch (Exception e6) {
                Slog.e("BlackBoxCore", "Fallback initialization also failed", e6);
            }
        }
    }

    public void ensureBlackProcessInitialized() {
        if (!isMainProcess() || isBlackProcessRunning()) {
            return;
        }
        Slog.w("BlackBoxCore", "Ensuring black process is initialized...");
        startBlackProcess();
        for (int i4 = 0; i4 < 5 && !isBlackProcessRunning(); i4++) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (isBlackProcessRunning()) {
            Slog.d("BlackBoxCore", "Black process initialized successfully");
        } else {
            Slog.w("BlackBoxCore", "Black process failed to initialize, using fallback services");
        }
    }

    public List<AppLifecycleCallback> getAppLifecycleCallbacks() {
        return this.mAppLifecycleCallbacks;
    }

    public String getCurrentAppPackage() {
        String str = this.mCurrentAppPackage;
        return str != null ? str : getHostPackageName();
    }

    public int getCurrentAppUid() {
        int i4 = this.mCurrentAppUid;
        return i4 > 0 ? i4 : this.mHostUid;
    }

    public Thread.UncaughtExceptionHandler getExceptionHandler() {
        return this.mExceptionHandler;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public String getHostPackageName() {
        return this.mClientConfiguration.getHostPackageName();
    }

    public List<ApplicationInfo> getInstalledApplications(int i4, int i5) {
        return getBPackageManager().getInstalledApplications(i4, i5);
    }

    public List<PackageInfo> getInstalledPackages(int i4, int i5) {
        return getBPackageManager().getInstalledPackages(i4, i5);
    }

    public IBinder getService(String str) {
        if (areServicesAvailable()) {
            return getServiceInternal(str);
        }
        Slog.w("BlackBoxCore", "Services not available, skipping service request: " + str);
        return null;
    }

    public List<BUserInfo> getUsers() {
        return BUserManager.get().getUsers();
    }

    public boolean handleAllFilesAccessResult(int i4) {
        return StoragePermissionHelper.handleAllFilesAccessResult(i4);
    }

    public boolean handleStoragePermissionResult(Activity activity, int i4, String[] strArr, int[] iArr) {
        return StoragePermissionHelper.handlePermissionResult(activity, i4, strArr, iArr);
    }

    public boolean hasAllFilesAccess() {
        return StoragePermissionHelper.hasAllFilesAccess();
    }

    public boolean hasFullFileAccess() {
        return StoragePermissionHelper.hasFullFileAccess(sContext);
    }

    public boolean hasStoragePermission() {
        return StoragePermissionHelper.hasStoragePermission(sContext);
    }

    public InstallResult installGms(int i4) {
        return GmsCore.installGApps(i4);
    }

    public InstallResult installPackageAsUser(String str, int i4) {
        try {
            if (str.equals(getHostPkg())) {
                return new InstallResult().installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
            }
            return getBPackageManager().installPackageAsUser(getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem(), i4);
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            return new InstallResult().installError(e4.getMessage());
        }
    }

    public boolean isBlackBoxApp(File file) {
        PackageInfo packageArchiveInfo;
        if (file != null) {
            try {
                if (file.exists() && (packageArchiveInfo = getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) != null) {
                    return packageArchiveInfo.packageName.equals(getHostPkg());
                }
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error checking if APK is BlackBox app: "), "BlackBoxCore");
            }
        }
        return false;
    }

    public boolean isBlackProcess() {
        return this.mProcessType == ProcessType.BAppClient;
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public boolean isDisableFlagSecure() {
        return this.mClientConfiguration.isDisableFlagSecure();
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public boolean isHideRoot() {
        return this.mClientConfiguration.isHideRoot();
    }

    public boolean isInstallGms(int i4) {
        return GmsCore.isInstalledGoogleService(i4);
    }

    public boolean isInstalled(String str, int i4) {
        return getBPackageManager().isInstalled(str, i4);
    }

    public boolean isMainProcess() {
        return this.mProcessType == ProcessType.Main;
    }

    public boolean isSandboxedEnvironment() {
        return this.mIsSandboxedEnvironment;
    }

    public boolean isServerProcess() {
        return this.mProcessType == ProcessType.Server;
    }

    public boolean isServicesAvailable() {
        return this.mServicesInitialized;
    }

    public boolean isSupportGms() {
        return GmsCore.isSupportGms();
    }

    public boolean launchApk(String str, int i4) {
        onBeforeMainLaunchApk(str, i4);
        if (Build.VERSION.SDK_INT >= 30 && !hasAllFilesAccess()) {
            Slog.w("BlackBoxCore", "All files access not granted for launching: " + str);
            Iterator<AppLifecycleCallback> it = this.mAppLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                if (it.next().onStoragePermissionNeeded(str, i4)) {
                    Slog.d("BlackBoxCore", "Launch cancelled - host app handling permission request");
                    return false;
                }
            }
            Slog.w("BlackBoxCore", "Launching without all files access - some file operations may fail");
        }
        Intent launchIntentForPackage = getBPackageManager().getLaunchIntentForPackage(str, i4);
        if (launchIntentForPackage == null) {
            return false;
        }
        startActivity(launchIntentForPackage, i4);
        return true;
    }

    public void onAfterMainActivityOnCreate(Activity activity) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterMainActivityOnCreate(activity);
        }
    }

    public void onAfterMainApplicationAttach(Application application, Context context) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterMainApplicationAttach(application, context);
        }
    }

    public void onBeforeMainActivityOnCreate(Activity activity) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainActivityOnCreate(activity);
        }
    }

    public void onBeforeMainApplicationAttach(Application application, Context context) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainApplicationAttach(application, context);
        }
    }

    public void onBeforeMainLaunchApk(String str, int i4) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainLaunchApk(str, i4);
        }
    }

    public void removeAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.remove(appLifecycleCallback);
    }

    public void removeServiceAvailableCallback(Runnable runnable) {
        synchronized (this.mServiceCallbackLock) {
            this.mServiceAvailableCallbacks.remove(runnable);
        }
    }

    public void requestAllFilesAccess(Activity activity) {
        StoragePermissionHelper.requestAllFilesAccess(activity);
    }

    public void requestFullFileAccess(Activity activity) {
        StoragePermissionHelper.requestFullFileAccess(activity);
    }

    @Override // top.niunaijun.blackbox.app.configuration.ClientConfiguration
    public boolean requestInstallPackage(File file, int i4) {
        return this.mClientConfiguration.requestInstallPackage(file, i4);
    }

    public void requestStoragePermission(Activity activity) {
        StoragePermissionHelper.requestStoragePermission(activity);
    }

    public int resolveUidForOperation(int i4, String str) {
        if ((i4 > 0 && i4 < 10000) || i4 > 19999) {
            return i4;
        }
        try {
            if (!this.mIsSandboxedEnvironment || this.mCurrentAppUid <= 0) {
                return i4;
            }
            Slog.d("BlackBoxCore", "Resolving UID for " + str + ": " + i4 + " -> " + this.mCurrentAppUid);
            return this.mCurrentAppUid;
        } catch (Exception e4) {
            x.l(e4, x.i("Error resolving UID for ", str, ": "), "BlackBoxCore");
            return i4;
        }
    }

    public void sendLogs(String str, boolean z3) {
        sendLogs(str, z3, null);
    }

    public void setCurrentAppUid(int i4, String str) {
        this.mCurrentAppUid = i4;
        this.mCurrentAppPackage = str;
        if (i4 == this.mHostUid || i4 <= 10000 || i4 >= 19999) {
            return;
        }
        this.mIsSandboxedEnvironment = true;
        Slog.d("BlackBoxCore", "Detected sandboxed environment for " + str + " with UID: " + i4);
    }

    public void setExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.mExceptionHandler = uncaughtExceptionHandler;
    }

    public void startActivity(Intent intent, int i4) {
        if (this.mClientConfiguration.isEnableLauncherActivity()) {
            LauncherActivity.launch(intent, i4);
        } else {
            getBActivityManager().startActivity(intent, i4);
        }
    }

    public void stopPackage(String str, int i4) {
        BPackageManager.get().stopPackage(str, i4);
    }

    public boolean uninstallGms(int i4) {
        GmsCore.uninstallGApps(i4);
        return !GmsCore.isInstalledGoogleService(i4);
    }

    public void uninstallPackage(String str) {
        getBPackageManager().uninstallPackage(str);
    }

    public void uninstallPackageAsUser(String str, int i4) {
        getBPackageManager().uninstallPackageAsUser(str, i4);
    }

    public boolean waitForServicesAvailable(long j4) {
        if (this.mServicesInitialized) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.mServicesInitialized && System.currentTimeMillis() - jCurrentTimeMillis < j4) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return this.mServicesInitialized;
    }

    public void sendLogs(String str, boolean z3, LogSendListener logSendListener) {
        ClientConfiguration clientConfiguration = this.mClientConfiguration;
        String logSenderChatId = clientConfiguration != null ? clientConfiguration.getLogSenderChatId() : null;
        if (logSenderChatId == null || logSenderChatId.isEmpty()) {
            return;
        }
        t2 t2Var = new t2(this, str, logSenderChatId, logSendListener, 1);
        if (z3) {
            new Thread(t2Var).start();
        } else {
            t2Var.run();
        }
    }

    public InstallResult installPackageAsUser(File file, int i4) {
        try {
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
            if (packageArchiveInfo != null && packageArchiveInfo.packageName.equals(getHostPkg())) {
                return new InstallResult().installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
            }
        } catch (Exception unused) {
            Slog.w("BlackBoxCore", "Could not verify package info for APK: " + file.getAbsolutePath());
        }
        return getBPackageManager().installPackageAsUser(file.getAbsolutePath(), InstallOption.installByStorage(), i4);
    }

    public boolean isBlackBoxApp(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.equals(getHostPkg());
    }

    public InstallResult installPackageAsUser(Uri uri, int i4) {
        return getBPackageManager().installPackageAsUser(uri.toString(), InstallOption.installByStorage().makeUriFile(), i4);
    }
}
