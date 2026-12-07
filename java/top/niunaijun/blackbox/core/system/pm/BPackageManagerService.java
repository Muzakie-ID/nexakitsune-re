package top.niunaijun.blackbox.core.system.pm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.GmsCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.user.BUserManagerService;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.entity.pm.InstallResult;
import top.niunaijun.blackbox.entity.pm.InstalledPackage;
import top.niunaijun.blackbox.utils.AbiUtils;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.ShellUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.PackageParserCompat;

/* JADX INFO: loaded from: classes.dex */
public class BPackageManagerService extends IBPackageManagerService.Stub implements ISystemService {
    public static final String TAG = "BPackageManagerService";
    public static BPackageManagerService sService = new BPackageManagerService();
    private static final BUserManagerService sUserManager = BUserManagerService.get();
    private final ComponentResolver mComponentResolver;
    final Object mInstallLock;
    private final BroadcastReceiver mPackageChangedHandler;
    private final List<PackageMonitor> mPackageMonitors;
    final Map<String, BPackageSettings> mPackages;
    private final Settings mSettings;

    public BPackageManagerService() {
        Settings settings = new Settings();
        this.mSettings = settings;
        this.mPackageMonitors = new ArrayList();
        this.mPackages = settings.mPackages;
        this.mInstallLock = new Object();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: top.niunaijun.blackbox.core.system.pm.BPackageManagerService.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REMOVED".equals(action)) {
                    BPackageManagerService.this.mSettings.scanPackage();
                }
            }
        };
        this.mPackageChangedHandler = broadcastReceiver;
        this.mComponentResolver = new ComponentResolver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        BlackBoxCore.getContext().registerReceiver(broadcastReceiver, intentFilter);
    }

    private ResolveInfo chooseBestActivity(Intent intent, String str, int i4, List<ResolveInfo> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        if (size == 1) {
            return list.get(0);
        }
        if (size <= 1) {
            return null;
        }
        ResolveInfo resolveInfo = list.get(0);
        ResolveInfo resolveInfo2 = list.get(1);
        if (resolveInfo.priority == resolveInfo2.priority && resolveInfo.preferredOrder == resolveInfo2.preferredOrder && resolveInfo.isDefault == resolveInfo2.isDefault) {
            return null;
        }
        return list.get(0);
    }

    public static String fixProcessName(String str, String str2) {
        return str2 == null ? str : str2;
    }

    public static BPackageManagerService get() {
        return sService;
    }

    private ActivityInfo getActivity(ComponentName componentName, int i4, int i5) {
        int iUpdateFlags = updateFlags(i4, i5);
        synchronized (this.mPackages) {
            try {
                BPackage.Activity activity = this.mComponentResolver.getActivity(componentName);
                if (activity == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.mSettings.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateActivityInfo(activity, iUpdateFlags, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<ApplicationInfo> getInstalledApplicationsListInternal(int i4, int i5, int i6) {
        ArrayList arrayList;
        if (!sUserManager.exists(i5)) {
            return Collections.emptyList();
        }
        synchronized (this.mPackages) {
            try {
                arrayList = new ArrayList(this.mPackages.size());
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    ApplicationInfo applicationInfoGenerateApplicationInfo = PackageManagerCompat.generateApplicationInfo(bPackageSettings.pkg, i4, bPackageSettings.readUserState(i5), i5);
                    if (applicationInfoGenerateApplicationInfo != null) {
                        arrayList.add(applicationInfoGenerateApplicationInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private InstallResult installPackageAsUserLocked(String str, InstallOption installOption, int i4) {
        File file;
        InstallResult installResultInstallError;
        String str2;
        StringBuilder sb;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InstallResult installResult = new InstallResult();
        File file2 = null;
        try {
            BUserManagerService bUserManagerService = sUserManager;
            if (!bUserManagerService.exists(i4)) {
                bUserManagerService.createUser(i4);
            }
            if (installOption.isFlag(8)) {
                file = new File(BEnvironment.getCacheDir(), UUID.randomUUID().toString() + ".apk");
                try {
                    FileUtils.copyFile(BlackBoxCore.getContext().getContentResolver().openInputStream(Uri.parse(str)), file);
                } catch (Throwable th) {
                    th = th;
                    file2 = file;
                }
            } else {
                file = new File(str);
            }
            file2 = file;
            PackageInfo packageArchiveInfo = BlackBoxCore.getPackageManager().getPackageArchiveInfo(file2.getAbsolutePath(), 0);
            if (packageArchiveInfo == null) {
                installResultInstallError = installResult.installError("getPackageArchiveInfo error.Please check whether APK is normal.");
                if (installOption.isFlag(8)) {
                    FileUtils.deleteDir(file2);
                }
                str2 = TAG;
                sb = new StringBuilder("install finish: ");
            } else {
                String str3 = packageArchiveInfo.packageName;
                if (str3.equals(BlackBoxCore.getHostPkg())) {
                    installResultInstallError = installResult.installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
                    if (installOption.isFlag(8)) {
                        FileUtils.deleteDir(file2);
                    }
                    str2 = TAG;
                    sb = new StringBuilder("install finish: ");
                } else {
                    if (str3.contains("blackbox") || str3.contains("niunaijun") || str3.contains("vspace") || str3.contains("virtual")) {
                        Slog.w(TAG, "Installing potentially BlackBox-related app: " + str3 + ". Proceed with caution.");
                    }
                    if (AbiUtils.isSupport(file2)) {
                        PackageParser.Package r11 = parserApk(file2.getAbsolutePath());
                        if (r11 != null) {
                            installResult.packageName = r11.packageName;
                            if (installOption.isFlag(1)) {
                                r11.applicationInfo = BlackBoxCore.getPackageManager().getPackageInfo(r11.packageName, 0).applicationInfo;
                            }
                            BPackageSettings packageLPw = this.mSettings.getPackageLPw(r11.packageName, r11, installOption);
                            BProcessManagerService.get().killPackageAsUser(r11.packageName, i4);
                            if (BPackageInstallerService.get().installPackageAsUser(packageLPw, i4) >= 0) {
                                synchronized (this.mPackages) {
                                    packageLPw.setInstalled(true, i4);
                                    packageLPw.save();
                                }
                                this.mComponentResolver.removeAllComponents(packageLPw.pkg);
                                this.mComponentResolver.addAllComponents(packageLPw.pkg);
                                this.mSettings.scanPackage(r11.packageName);
                                onPackageInstalled(packageLPw.pkg.packageName, i4);
                                if (installOption.isFlag(8)) {
                                    FileUtils.deleteDir(file2);
                                }
                                Slog.d(TAG, "install finish: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                return installResult;
                            }
                            installResultInstallError = installResult.installError("install apk error.");
                            if (installOption.isFlag(8)) {
                                FileUtils.deleteDir(file2);
                            }
                            str2 = TAG;
                            sb = new StringBuilder("install finish: ");
                            try {
                                th.printStackTrace();
                                return installResult;
                            } finally {
                                if (file2 != null && installOption.isFlag(8)) {
                                    FileUtils.deleteDir(file2);
                                }
                                Slog.d(TAG, "install finish: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                            }
                        }
                        installResultInstallError = installResult.installError("parser apk error.");
                        if (installOption.isFlag(8)) {
                            FileUtils.deleteDir(file2);
                        }
                        str2 = TAG;
                        sb = new StringBuilder("install finish: ");
                    } else {
                        String str4 = ((Object) packageArchiveInfo.applicationInfo.loadLabel(BlackBoxCore.getPackageManager())) + "[" + packageArchiveInfo.packageName + "]";
                        String str5 = packageArchiveInfo.packageName;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str4);
                        sb2.append(ShellUtils.COMMAND_LINE_END);
                        sb2.append(BlackBoxCore.is64Bit() ? "The box does not support 32-bit Application" : "The box does not support 64-bit Application");
                        installResultInstallError = installResult.installError(str5, sb2.toString());
                        if (installOption.isFlag(8)) {
                            FileUtils.deleteDir(file2);
                        }
                        str2 = TAG;
                        sb = new StringBuilder("install finish: ");
                    }
                }
            }
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            Slog.d(str2, sb.toString());
            return installResultInstallError;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private PackageParser.Package parserApk(String str) {
        try {
            PackageParser packageParserCreateParser = PackageParserCompat.createParser(new File(str));
            PackageParser.Package r3 = PackageParserCompat.parsePackage(packageParserCreateParser, new File(str), 0);
            PackageParserCompat.collectCertificates(packageParserCreateParser, r3, 0);
            return r3;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private List<ResolveInfo> queryIntentActivities(Intent intent, String str, int i4, int i5) {
        List<ResolveInfo> listQueryActivities;
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo activity = getActivity(component, i4, i5);
            if (activity != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activity;
                arrayList.add(resolveInfo);
                return arrayList;
            }
        }
        synchronized (this.mPackages) {
            listQueryActivities = this.mComponentResolver.queryActivities(intent, str, i4, i5);
        }
        return listQueryActivities;
    }

    private List<ResolveInfo> queryIntentServicesInternal(Intent intent, String str, int i4, int i5) {
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ServiceInfo serviceInfo = getServiceInfo(component, i4, i5);
            if (serviceInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.serviceInfo = serviceInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            try {
                String str2 = intent2.getPackage();
                if (str2 == null) {
                    return this.mComponentResolver.queryServices(intent2, str, i4, i5);
                }
                BPackageSettings bPackageSettings = this.mPackages.get(str2);
                if (bPackageSettings == null) {
                    return Collections.emptyList();
                }
                return this.mComponentResolver.queryServices(intent2, str, i4, bPackageSettings.pkg.services, i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int updateFlags(int i4, int i5) {
        return (i4 & 786432) != 0 ? i4 : i4 | 786432;
    }

    public void addPackageMonitor(PackageMonitor packageMonitor) {
        this.mPackageMonitors.add(packageMonitor);
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public void clearPackage(String str, int i4) {
        if (isInstalled(str, i4)) {
            BProcessManagerService.get().killPackageAsUser(str, i4);
            BPackageSettings bPackageSettings = this.mPackages.get(str);
            if (bPackageSettings == null) {
                return;
            }
            BPackageInstallerService.get().clearPackage(bPackageSettings, i4);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public void deleteUser(int i4) {
        synchronized (this.mPackages) {
            try {
                Iterator<BPackageSettings> it = this.mPackages.values().iterator();
                while (it.hasNext()) {
                    uninstallPackageAsUser(it.next().pkg.packageName, i4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ActivityInfo getActivityInfo(ComponentName componentName, int i4, int i5) {
        if (!sUserManager.exists(i5)) {
            return null;
        }
        synchronized (this.mPackages) {
            try {
                BPackage.Activity activity = this.mComponentResolver.getActivity(componentName);
                if (activity == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateActivityInfo(activity, i4, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getAppId(String str) {
        BPackageSettings bPackageSettings = this.mPackages.get(str);
        if (bPackageSettings != null) {
            return bPackageSettings.appId;
        }
        return -1;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ApplicationInfo getApplicationInfo(String str, int i4, int i5) {
        if (!sUserManager.exists(i5)) {
            return null;
        }
        if (Objects.equals(str, BlackBoxCore.getHostPkg())) {
            try {
                return BlackBoxCore.getPackageManager().getApplicationInfo(str, i4);
            } catch (PackageManager.NameNotFoundException e4) {
                e4.printStackTrace();
                return null;
            }
        }
        int iUpdateFlags = updateFlags(i4, i5);
        synchronized (this.mPackages) {
            try {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateApplicationInfo(bPackageSettings.pkg, iUpdateFlags, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public BPackageSettings getBPackageSetting(String str) {
        return this.mPackages.get(str);
    }

    public List<BPackageSettings> getBPackageSettings() {
        return new ArrayList(this.mPackages.values());
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<ApplicationInfo> getInstalledApplications(int i4, int i5) {
        return getInstalledApplicationsListInternal(i4, i5, Binder.getCallingUid());
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<PackageInfo> getInstalledPackages(int i4, int i5) {
        ArrayList arrayList;
        Binder.getCallingUid();
        if (!sUserManager.exists(i5)) {
            return Collections.emptyList();
        }
        synchronized (this.mPackages) {
            try {
                ArrayList arrayList2 = new ArrayList(this.mPackages.size());
                Iterator<BPackageSettings> it = this.mPackages.values().iterator();
                while (it.hasNext()) {
                    PackageInfo packageInfo = getPackageInfo(it.next().pkg.packageName, i4, i5);
                    if (packageInfo != null) {
                        arrayList2.add(packageInfo);
                    }
                }
                arrayList = new ArrayList(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<InstalledPackage> getInstalledPackagesAsUser(int i4) {
        ArrayList arrayList;
        if (!sUserManager.exists(i4)) {
            return Collections.emptyList();
        }
        synchronized (this.mPackages) {
            try {
                arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    if (bPackageSettings.getInstalled(i4) && !GmsCore.isGoogleAppOrService(bPackageSettings.pkg.packageName)) {
                        InstalledPackage installedPackage = new InstalledPackage();
                        installedPackage.userId = i4;
                        installedPackage.packageName = bPackageSettings.pkg.packageName;
                        arrayList.add(installedPackage);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public PackageInfo getPackageInfo(String str, int i4, int i5) {
        BPackageSettings bPackageSettings;
        if (!sUserManager.exists(i5)) {
            return null;
        }
        if (Objects.equals(str, BlackBoxCore.getHostPkg())) {
            try {
                return BlackBoxCore.getPackageManager().getPackageInfo(str, i4);
            } catch (PackageManager.NameNotFoundException e4) {
                e4.printStackTrace();
                return null;
            }
        }
        int iUpdateFlags = updateFlags(i4, i5);
        synchronized (this.mPackages) {
            bPackageSettings = this.mPackages.get(str);
        }
        if (bPackageSettings != null) {
            return PackageManagerCompat.generatePackageInfo(bPackageSettings, iUpdateFlags, bPackageSettings.readUserState(i5), i5);
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public String[] getPackagesForUid(int i4, int i5) {
        String[] strArr;
        ProcessRecord processRecordFindProcessByPid;
        if (!sUserManager.exists(i5)) {
            return new String[0];
        }
        synchronized (this.mPackages) {
            try {
                ArrayList arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    String str = bPackageSettings.pkg.packageName;
                    if (bPackageSettings.getInstalled(i5) && getAppId(str) == i4) {
                        arrayList.add(str);
                    }
                }
                if (arrayList.isEmpty() && (processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid())) != null) {
                    arrayList.add(processRecordFindProcessByPid.getPackageName());
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strArr;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ProviderInfo getProviderInfo(ComponentName componentName, int i4, int i5) {
        if (!sUserManager.exists(i5)) {
            return null;
        }
        synchronized (this.mPackages) {
            try {
                BPackage.Provider provider = this.mComponentResolver.getProvider(componentName);
                if (provider == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateProviderInfo(provider, i4, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ActivityInfo getReceiverInfo(ComponentName componentName, int i4, int i5) {
        if (!sUserManager.exists(i5)) {
            return null;
        }
        synchronized (this.mPackages) {
            try {
                BPackage.Activity receiver = this.mComponentResolver.getReceiver(componentName);
                if (receiver == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateActivityInfo(receiver, i4, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ServiceInfo getServiceInfo(ComponentName componentName, int i4, int i5) {
        if (!sUserManager.exists(i5)) {
            return null;
        }
        synchronized (this.mPackages) {
            try {
                BPackage.Service service = this.mComponentResolver.getService(componentName);
                if (service == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateServiceInfo(service, i4, bPackageSettings.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Settings getSettings() {
        return this.mSettings;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public InstallResult installPackageAsUser(String str, InstallOption installOption, int i4) {
        InstallResult installResultInstallPackageAsUserLocked;
        synchronized (this.mInstallLock) {
            installResultInstallPackageAsUserLocked = installPackageAsUserLocked(str, installOption, i4);
        }
        return installResultInstallPackageAsUserLocked;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public boolean isInstalled(String str, int i4) {
        if (!sUserManager.exists(i4)) {
            return false;
        }
        synchronized (this.mPackages) {
            try {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return false;
                }
                return bPackageSettings.getInstalled(i4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onPackageInstalled(String str, int i4) {
        Iterator<PackageMonitor> it = this.mPackageMonitors.iterator();
        while (it.hasNext()) {
            it.next().onPackageInstalled(str, i4);
        }
        Slog.d(TAG, "onPackageInstalled: " + str + ", userId: " + i4);
    }

    public void onPackageUninstalled(String str, boolean z3, int i4) {
        Iterator<PackageMonitor> it = this.mPackageMonitors.iterator();
        while (it.hasNext()) {
            it.next().onPackageUninstalled(str, z3, i4);
        }
        Slog.d(TAG, "onPackageUninstalled: " + str + ", userId: " + i4);
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i4, String str, int i5) {
        if (!sUserManager.exists(i5)) {
            return Collections.emptyList();
        }
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo receiverInfo = getReceiverInfo(component, i4, i5);
            if (receiverInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = receiverInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            try {
                BPackageSettings bPackageSettings = this.mPackages.get(intent2.getPackage());
                if (bPackageSettings == null) {
                    return this.mComponentResolver.queryReceivers(intent2, str, i4, i5);
                }
                return this.mComponentResolver.queryReceivers(intent2, str, i4, bPackageSettings.pkg.receivers, i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<ProviderInfo> queryContentProviders(String str, int i4, int i5, int i6) {
        if (!sUserManager.exists(i6)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        arrayList.addAll(this.mComponentResolver.queryProviders(str, (String) null, i5, i6));
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryIntentServices(Intent intent, int i4, int i5) {
        return queryIntentServicesInternal(intent, intent.resolveTypeIfNeeded(BlackBoxCore.getContext().getContentResolver()), i4, i5);
    }

    public void removePackageMonitor(PackageMonitor packageMonitor) {
        this.mPackageMonitors.remove(packageMonitor);
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveActivity(Intent intent, int i4, String str, int i5) {
        if (sUserManager.exists(i5)) {
            return chooseBestActivity(intent, str, i4, queryIntentActivities(intent, str, i4, i5));
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ProviderInfo resolveContentProvider(String str, int i4, int i5) {
        if (sUserManager.exists(i5)) {
            return this.mComponentResolver.queryProvider(str, i4, i5);
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveIntent(Intent intent, String str, int i4, int i5) {
        if (sUserManager.exists(i5)) {
            return chooseBestActivity(intent, str, i4, queryIntentActivities(intent, str, i4, i5));
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveService(Intent intent, int i4, String str, int i5) {
        List<ResolveInfo> listQueryIntentServicesInternal;
        if (sUserManager.exists(i5) && (listQueryIntentServicesInternal = queryIntentServicesInternal(intent, str, i4, i5)) != null && listQueryIntentServicesInternal.size() >= 1) {
            return listQueryIntentServicesInternal.get(0);
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public void stopPackage(String str, int i4) {
        BProcessManagerService.get().killPackageAsUser(str, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
        this.mSettings.scanPackage();
        for (BPackageSettings bPackageSettings : this.mPackages.values()) {
            this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
            this.mComponentResolver.addAllComponents(bPackageSettings.pkg);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public void uninstallPackage(String str) {
        synchronized (this.mInstallLock) {
            try {
                synchronized (this.mPackages) {
                    BPackageSettings bPackageSettings = this.mPackages.get(str);
                    if (bPackageSettings == null) {
                        return;
                    }
                    BProcessManagerService.get().killAllByPackageName(str);
                    for (Integer num : bPackageSettings.getUserIds()) {
                        if (BPackageInstallerService.get().uninstallPackageAsUser(bPackageSettings, true, num.intValue()) >= 0) {
                            onPackageUninstalled(str, true, num.intValue());
                        }
                    }
                    this.mSettings.removePackage(str);
                    this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public void uninstallPackageAsUser(String str, int i4) {
        synchronized (this.mInstallLock) {
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return;
                }
                if (isInstalled(str, i4)) {
                    boolean z3 = true;
                    if (bPackageSettings.getUserState().size() > 1) {
                        z3 = false;
                    }
                    BProcessManagerService.get().killPackageAsUser(str, i4);
                    BPackageInstallerService.get().uninstallPackageAsUser(bPackageSettings, z3, i4);
                    if (z3) {
                        this.mSettings.removePackage(str);
                        this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
                    } else {
                        bPackageSettings.removeUser(i4);
                        bPackageSettings.save();
                    }
                    onPackageUninstalled(str, z3, i4);
                }
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryIntentActivities(Intent intent, int i4, String str, int i5) {
        List<ResolveInfo> arrayList;
        if (!sUserManager.exists(i5)) {
            return Collections.emptyList();
        }
        String str2 = intent.getPackage();
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList2 = new ArrayList(1);
            ActivityInfo activityInfo = getActivityInfo(component, i4, i5);
            if (activityInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activityInfo;
                arrayList2.add(resolveInfo);
            }
            return arrayList2;
        }
        synchronized (this.mPackages) {
            try {
                if (str2 != null) {
                    BPackageSettings bPackageSettings = this.mPackages.get(str2);
                    if (bPackageSettings != null) {
                        arrayList = this.mComponentResolver.queryActivities(intent2, str, i4, bPackageSettings.pkg.activities, i5);
                    } else {
                        arrayList = null;
                    }
                    if ((arrayList == null || arrayList.size() == 0) && arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    return arrayList;
                }
                return Collections.emptyList();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
