package top.niunaijun.blackbox.core.system.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.ArrayMap;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.List;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ComponentResolver {
    public static final String TAG = "ComponentResolver";
    private final ActivityIntentResolver mActivities;
    private final ProviderIntentResolver mProviders;
    private final ActivityIntentResolver mReceivers;
    private final ServiceIntentResolver mServices;
    private final Object mLock = new Object();
    private final ArrayMap<String, BPackage.Provider> mProvidersByAuthority = new ArrayMap<>();

    public static final class ActivityIntentResolver extends IntentResolver<BPackage.ActivityIntentInfo, ResolveInfo> {
        private final ArrayMap<ComponentName, BPackage.Activity> mActivities;
        private int mFlags;

        public /* synthetic */ ActivityIntentResolver(int i4) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addActivity(BPackage.Activity activity, String str, List<BPackage.ActivityIntentInfo> list) {
            this.mActivities.put(activity.getComponentName(), activity);
            int size = activity.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                BPackage.ActivityIntentInfo activityIntentInfo = (BPackage.ActivityIntentInfo) activity.intents.get(i4);
                if (list != null && "activity".equals(str)) {
                    list.add(activityIntentInfo);
                }
                addFilter(activityIntentInfo);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeActivity(BPackage.Activity activity, String str) {
            this.mActivities.remove(activity.getComponentName());
            int size = activity.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                removeFilter((BPackage.ActivityIntentInfo) activity.intents.get(i4));
            }
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public List<ResolveInfo> queryIntent(Intent intent, String str, boolean z3, int i4) {
            this.mFlags = z3 ? 65536 : 0;
            return super.queryIntent(intent, str, z3, i4);
        }

        public List<ResolveInfo> queryIntentForPackage(Intent intent, String str, int i4, List<BPackage.Activity> list, int i5) {
            if (list == null) {
                return null;
            }
            this.mFlags = i4;
            boolean z3 = (i4 & 65536) != 0;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                ArrayList<II> arrayList2 = list.get(i6).intents;
                if (arrayList2 != 0 && arrayList2.size() > 0) {
                    BPackage.ActivityIntentInfo[] activityIntentInfoArr = new BPackage.ActivityIntentInfo[arrayList2.size()];
                    arrayList2.toArray(activityIntentInfoArr);
                    arrayList.add(activityIntentInfoArr);
                }
            }
            return super.queryIntentFromList(intent, str, z3, arrayList, i5);
        }

        private ActivityIntentResolver() {
            this.mActivities = new ArrayMap<>();
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public boolean isPackageForFilter(String str, BPackage.ActivityIntentInfo activityIntentInfo) {
            return str.equals(activityIntentInfo.activity.owner.packageName);
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public BPackage.ActivityIntentInfo[] newArray(int i4) {
            return new BPackage.ActivityIntentInfo[i4];
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public ResolveInfo newResult(BPackage.ActivityIntentInfo activityIntentInfo, int i4, int i5) {
            BPackage.Activity activity = activityIntentInfo.activity;
            BPackageSettings bPackageSettings = activity.owner.mExtras;
            if (bPackageSettings == null) {
                return null;
            }
            ActivityInfo activityInfoGenerateActivityInfo = PackageManagerCompat.generateActivityInfo(activity, this.mFlags, bPackageSettings.readUserState(i5), i5);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.activityInfo = activityInfoGenerateActivityInfo;
            if ((this.mFlags & 64) != 0) {
                resolveInfo.filter = activityIntentInfo.intentFilter;
            }
            resolveInfo.priority = activityIntentInfo.intentFilter.getPriority();
            resolveInfo.preferredOrder = activity.owner.mPreferredOrder;
            resolveInfo.match = i4;
            resolveInfo.isDefault = activityIntentInfo.hasDefault;
            resolveInfo.labelRes = activityIntentInfo.labelRes;
            resolveInfo.nonLocalizedLabel = activityIntentInfo.nonLocalizedLabel;
            resolveInfo.icon = activityIntentInfo.icon;
            return resolveInfo;
        }

        public List<ResolveInfo> queryIntent(Intent intent, String str, int i4, int i5) {
            this.mFlags = i4;
            return super.queryIntent(intent, str, (i4 & 65536) != 0, i5);
        }
    }

    public static final class ProviderIntentResolver extends IntentResolver<BPackage.ProviderIntentInfo, ResolveInfo> {
        private int mFlags;
        private final ArrayMap<ComponentName, BPackage.Provider> mProviders;

        public /* synthetic */ ProviderIntentResolver(int i4) {
            this();
        }

        public void addProvider(BPackage.Provider provider) {
            this.mProviders.put(provider.getComponentName(), provider);
            int size = provider.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                addFilter((BPackage.ProviderIntentInfo) provider.intents.get(i4));
            }
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public List<ResolveInfo> queryIntent(Intent intent, String str, boolean z3, int i4) {
            this.mFlags = z3 ? 65536 : 0;
            return super.queryIntent(intent, str, z3, i4);
        }

        public List<ResolveInfo> queryIntentForPackage(Intent intent, String str, int i4, List<BPackage.Provider> list, int i5) {
            if (list == null) {
                return null;
            }
            this.mFlags = i4;
            boolean z3 = (i4 & 65536) != 0;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                ArrayList<II> arrayList2 = list.get(i6).intents;
                if (arrayList2 != 0 && arrayList2.size() > 0) {
                    BPackage.ProviderIntentInfo[] providerIntentInfoArr = new BPackage.ProviderIntentInfo[arrayList2.size()];
                    arrayList2.toArray(providerIntentInfoArr);
                    arrayList.add(providerIntentInfoArr);
                }
            }
            return super.queryIntentFromList(intent, str, z3, arrayList, i5);
        }

        public void removeProvider(BPackage.Provider provider) {
            this.mProviders.remove(provider.getComponentName());
            int size = provider.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                removeFilter((BPackage.ProviderIntentInfo) provider.intents.get(i4));
            }
        }

        private ProviderIntentResolver() {
            this.mProviders = new ArrayMap<>();
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public boolean allowFilterResult(BPackage.ProviderIntentInfo providerIntentInfo, List<ResolveInfo> list) {
            ProviderInfo providerInfo = providerIntentInfo.provider.info;
            for (int size = list.size() - 1; size >= 0; size--) {
                ProviderInfo providerInfo2 = list.get(size).providerInfo;
                if (providerInfo2.name.equals(providerInfo.name) && providerInfo2.packageName.equals(providerInfo.packageName)) {
                    return false;
                }
            }
            return true;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public boolean isPackageForFilter(String str, BPackage.ProviderIntentInfo providerIntentInfo) {
            return str.equals(providerIntentInfo.provider.owner.packageName);
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public BPackage.ProviderIntentInfo[] newArray(int i4) {
            return new BPackage.ProviderIntentInfo[i4];
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public ResolveInfo newResult(BPackage.ProviderIntentInfo providerIntentInfo, int i4, int i5) {
            BPackage.Provider provider = providerIntentInfo.provider;
            BPackageSettings bPackageSettings = provider.owner.mExtras;
            if (bPackageSettings == null) {
                return null;
            }
            ProviderInfo providerInfoGenerateProviderInfo = PackageManagerCompat.generateProviderInfo(provider, this.mFlags, bPackageSettings.readUserState(i5), i5);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.providerInfo = providerInfoGenerateProviderInfo;
            if ((this.mFlags & 64) != 0) {
                resolveInfo.filter = providerIntentInfo.intentFilter;
            }
            resolveInfo.priority = providerIntentInfo.intentFilter.getPriority();
            resolveInfo.preferredOrder = provider.owner.mPreferredOrder;
            resolveInfo.match = i4;
            resolveInfo.isDefault = providerIntentInfo.hasDefault;
            resolveInfo.labelRes = providerIntentInfo.labelRes;
            resolveInfo.nonLocalizedLabel = providerIntentInfo.nonLocalizedLabel;
            resolveInfo.icon = providerIntentInfo.icon;
            return resolveInfo;
        }

        public List<ResolveInfo> queryIntent(Intent intent, String str, int i4, int i5) {
            this.mFlags = i4;
            return super.queryIntent(intent, str, (i4 & 65536) != 0, i5);
        }
    }

    public static final class ServiceIntentResolver extends IntentResolver<BPackage.ServiceIntentInfo, ResolveInfo> {
        private int mFlags;
        private final ArrayMap<ComponentName, BPackage.Service> mServices;

        public /* synthetic */ ServiceIntentResolver(int i4) {
            this();
        }

        public void addService(BPackage.Service service) {
            this.mServices.put(service.getComponentName(), service);
            int size = service.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                addFilter((BPackage.ServiceIntentInfo) service.intents.get(i4));
            }
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public List<ResolveInfo> queryIntent(Intent intent, String str, boolean z3, int i4) {
            this.mFlags = z3 ? 65536 : 0;
            return super.queryIntent(intent, str, z3, i4);
        }

        public List<ResolveInfo> queryIntentForPackage(Intent intent, String str, int i4, List<BPackage.Service> list, int i5) {
            if (list == null) {
                return null;
            }
            this.mFlags = i4;
            boolean z3 = (i4 & 65536) != 0;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                ArrayList<II> arrayList2 = list.get(i6).intents;
                if (arrayList2 != 0 && arrayList2.size() > 0) {
                    BPackage.ServiceIntentInfo[] serviceIntentInfoArr = new BPackage.ServiceIntentInfo[arrayList2.size()];
                    arrayList2.toArray(serviceIntentInfoArr);
                    arrayList.add(serviceIntentInfoArr);
                }
            }
            return super.queryIntentFromList(intent, str, z3, arrayList, i5);
        }

        public void removeService(BPackage.Service service) {
            this.mServices.remove(service.getComponentName());
            int size = service.intents.size();
            for (int i4 = 0; i4 < size; i4++) {
                removeFilter((BPackage.ServiceIntentInfo) service.intents.get(i4));
            }
        }

        private ServiceIntentResolver() {
            this.mServices = new ArrayMap<>();
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public boolean isPackageForFilter(String str, BPackage.ServiceIntentInfo serviceIntentInfo) {
            return str.equals(serviceIntentInfo.service.owner.packageName);
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public BPackage.ServiceIntentInfo[] newArray(int i4) {
            return new BPackage.ServiceIntentInfo[i4];
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IntentResolver
        public ResolveInfo newResult(BPackage.ServiceIntentInfo serviceIntentInfo, int i4, int i5) {
            BPackage.Service service = serviceIntentInfo.service;
            BPackageSettings bPackageSettings = service.owner.mExtras;
            if (bPackageSettings == null) {
                return null;
            }
            ServiceInfo serviceInfoGenerateServiceInfo = PackageManagerCompat.generateServiceInfo(service, this.mFlags, bPackageSettings.readUserState(i5), i5);
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.serviceInfo = serviceInfoGenerateServiceInfo;
            if ((this.mFlags & 64) != 0) {
                resolveInfo.filter = serviceIntentInfo.intentFilter;
            }
            resolveInfo.priority = serviceIntentInfo.intentFilter.getPriority();
            resolveInfo.preferredOrder = service.owner.mPreferredOrder;
            resolveInfo.match = i4;
            resolveInfo.isDefault = serviceIntentInfo.hasDefault;
            resolveInfo.labelRes = serviceIntentInfo.labelRes;
            resolveInfo.nonLocalizedLabel = serviceIntentInfo.nonLocalizedLabel;
            resolveInfo.icon = serviceIntentInfo.icon;
            return resolveInfo;
        }

        public List<ResolveInfo> queryIntent(Intent intent, String str, int i4, int i5) {
            this.mFlags = i4;
            return super.queryIntent(intent, str, (i4 & 65536) != 0, i5);
        }
    }

    public ComponentResolver() {
        int i4 = 0;
        this.mActivities = new ActivityIntentResolver(i4);
        this.mProviders = new ProviderIntentResolver(i4);
        this.mReceivers = new ActivityIntentResolver(i4);
        this.mServices = new ServiceIntentResolver(i4);
    }

    private void addActivitiesLocked(BPackage bPackage, List<BPackage.ActivityIntentInfo> list) {
        int size = bPackage.activities.size();
        for (int i4 = 0; i4 < size; i4++) {
            BPackage.Activity activity = bPackage.activities.get(i4);
            ActivityInfo activityInfo = activity.info;
            activityInfo.processName = BPackageManagerService.fixProcessName(bPackage.applicationInfo.processName, activityInfo.processName);
            this.mActivities.addActivity(activity, "activity", list);
        }
    }

    private void addProvidersLocked(BPackage bPackage) {
        int size = bPackage.providers.size();
        for (int i4 = 0; i4 < size; i4++) {
            BPackage.Provider provider = bPackage.providers.get(i4);
            ProviderInfo providerInfo = provider.info;
            providerInfo.processName = BPackageManagerService.fixProcessName(bPackage.applicationInfo.processName, providerInfo.processName);
            this.mProviders.addProvider(provider);
            String str = provider.info.authority;
            if (str != null) {
                String[] strArrSplit = str.split(";");
                provider.info.authority = null;
                for (String str2 : strArrSplit) {
                    if (this.mProvidersByAuthority.containsKey(str2)) {
                        BPackage.Provider provider2 = this.mProvidersByAuthority.get(str2);
                        ComponentName componentName = (provider2 == null || provider2.getComponentName() == null) ? null : provider2.getComponentName();
                        String packageName = componentName != null ? componentName.getPackageName() : "?";
                        StringBuilder sbI = x.i("Skipping provider name ", str2, " (in package ");
                        sbI.append(bPackage.applicationInfo.packageName);
                        sbI.append("): name already used by ");
                        sbI.append(packageName);
                        Slog.w(TAG, sbI.toString());
                    } else {
                        this.mProvidersByAuthority.put(str2, provider);
                        ProviderInfo providerInfo2 = provider.info;
                        if (providerInfo2.authority == null) {
                            providerInfo2.authority = str2;
                        } else {
                            providerInfo2.authority = provider.info.authority + ";" + str2;
                        }
                    }
                }
            }
        }
    }

    private void addReceiversLocked(BPackage bPackage) {
        int size = bPackage.receivers.size();
        for (int i4 = 0; i4 < size; i4++) {
            BPackage.Activity activity = bPackage.receivers.get(i4);
            ActivityInfo activityInfo = activity.info;
            activityInfo.processName = BPackageManagerService.fixProcessName(bPackage.applicationInfo.processName, activityInfo.processName);
            this.mReceivers.addActivity(activity, "receiver", null);
        }
    }

    private void addServicesLocked(BPackage bPackage) {
        int size = bPackage.services.size();
        for (int i4 = 0; i4 < size; i4++) {
            BPackage.Service service = bPackage.services.get(i4);
            ServiceInfo serviceInfo = service.info;
            serviceInfo.processName = BPackageManagerService.fixProcessName(bPackage.applicationInfo.processName, serviceInfo.processName);
            this.mServices.addService(service);
        }
    }

    private void removeAllComponentsLocked(BPackage bPackage) {
        int size = bPackage.activities.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.mActivities.removeActivity(bPackage.activities.get(i4), "activity");
        }
        int size2 = bPackage.providers.size();
        for (int i5 = 0; i5 < size2; i5++) {
            BPackage.Provider provider = bPackage.providers.get(i5);
            this.mProviders.removeProvider(provider);
            String str = provider.info.authority;
            if (str != null) {
                String[] strArrSplit = str.split(";");
                for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                    if (this.mProvidersByAuthority.get(strArrSplit[i6]) == provider) {
                        this.mProvidersByAuthority.remove(strArrSplit[i6]);
                    }
                }
                this.mProvidersByAuthority.remove(provider.info.authority);
            }
        }
        int size3 = bPackage.receivers.size();
        for (int i7 = 0; i7 < size3; i7++) {
            this.mReceivers.removeActivity(bPackage.receivers.get(i7), "receiver");
        }
        int size4 = bPackage.services.size();
        for (int i8 = 0; i8 < size4; i8++) {
            this.mServices.removeService(bPackage.services.get(i8));
        }
    }

    public void addAllComponents(BPackage bPackage) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            addActivitiesLocked(bPackage, arrayList);
            addServicesLocked(bPackage);
            addProvidersLocked(bPackage);
            addReceiversLocked(bPackage);
        }
    }

    public BPackage.Activity getActivity(ComponentName componentName) {
        BPackage.Activity activity;
        synchronized (this.mLock) {
            activity = (BPackage.Activity) this.mActivities.mActivities.get(componentName);
        }
        return activity;
    }

    public BPackage.Provider getProvider(ComponentName componentName) {
        BPackage.Provider provider;
        synchronized (this.mLock) {
            provider = (BPackage.Provider) this.mProviders.mProviders.get(componentName);
        }
        return provider;
    }

    public BPackage.Activity getReceiver(ComponentName componentName) {
        BPackage.Activity activity;
        synchronized (this.mLock) {
            activity = (BPackage.Activity) this.mReceivers.mActivities.get(componentName);
        }
        return activity;
    }

    public BPackage.Service getService(ComponentName componentName) {
        BPackage.Service service;
        synchronized (this.mLock) {
            service = (BPackage.Service) this.mServices.mServices.get(componentName);
        }
        return service;
    }

    public List<ResolveInfo> queryActivities(Intent intent, String str, int i4, int i5) {
        List<ResolveInfo> listQueryIntent;
        synchronized (this.mLock) {
            listQueryIntent = this.mActivities.queryIntent(intent, str, i4, i5);
        }
        return listQueryIntent;
    }

    public ProviderInfo queryProvider(String str, int i4, int i5) {
        synchronized (this.mLock) {
            try {
                BPackage.Provider provider = this.mProvidersByAuthority.get(str);
                if (provider == null) {
                    return null;
                }
                return PackageManagerCompat.generateProviderInfo(provider, i4, provider.owner.mExtras.readUserState(i5), i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<ResolveInfo> queryProviders(Intent intent, String str, int i4, int i5) {
        List<ResolveInfo> listQueryIntent;
        synchronized (this.mLock) {
            listQueryIntent = this.mProviders.queryIntent(intent, str, i4, i5);
        }
        return listQueryIntent;
    }

    public List<ResolveInfo> queryReceivers(Intent intent, String str, int i4, int i5) {
        List<ResolveInfo> listQueryIntent;
        synchronized (this.mLock) {
            listQueryIntent = this.mReceivers.queryIntent(intent, str, i4, i5);
        }
        return listQueryIntent;
    }

    public List<ResolveInfo> queryServices(Intent intent, String str, int i4, int i5) {
        List<ResolveInfo> listQueryIntent;
        synchronized (this.mLock) {
            listQueryIntent = this.mServices.queryIntent(intent, str, i4, i5);
        }
        return listQueryIntent;
    }

    public void removeAllComponents(BPackage bPackage) {
        synchronized (this.mLock) {
            removeAllComponentsLocked(bPackage);
        }
    }

    public List<ResolveInfo> queryActivities(Intent intent, String str, int i4, List<BPackage.Activity> list, int i5) {
        List<ResolveInfo> listQueryIntentForPackage;
        synchronized (this.mLock) {
            listQueryIntentForPackage = this.mActivities.queryIntentForPackage(intent, str, i4, list, i5);
        }
        return listQueryIntentForPackage;
    }

    public List<ResolveInfo> queryProviders(Intent intent, String str, int i4, List<BPackage.Provider> list, int i5) {
        List<ResolveInfo> listQueryIntentForPackage;
        synchronized (this.mLock) {
            listQueryIntentForPackage = this.mProviders.queryIntentForPackage(intent, str, i4, list, i5);
        }
        return listQueryIntentForPackage;
    }

    public List<ResolveInfo> queryReceivers(Intent intent, String str, int i4, List<BPackage.Activity> list, int i5) {
        List<ResolveInfo> listQueryIntentForPackage;
        synchronized (this.mLock) {
            listQueryIntentForPackage = this.mReceivers.queryIntentForPackage(intent, str, i4, list, i5);
        }
        return listQueryIntentForPackage;
    }

    public List<ResolveInfo> queryServices(Intent intent, String str, int i4, List<BPackage.Service> list, int i5) {
        List<ResolveInfo> listQueryIntentForPackage;
        synchronized (this.mLock) {
            listQueryIntentForPackage = this.mServices.queryIntentForPackage(intent, str, i4, list, i5);
        }
        return listQueryIntentForPackage;
    }

    public List<ProviderInfo> queryProviders(String str, String str2, int i4, int i5) {
        ProviderInfo providerInfoGenerateProviderInfo;
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            try {
                for (int size = this.mProviders.mProviders.size() - 1; size >= 0; size--) {
                    BPackage.Provider provider = (BPackage.Provider) this.mProviders.mProviders.valueAt(size);
                    BPackageSettings bPackageSettings = provider.owner.mExtras;
                    if (bPackageSettings != null) {
                        ProviderInfo providerInfo = provider.info;
                        if (providerInfo.authority != null && ((str == null || providerInfo.processName.equals(str)) && ((str2 == null || ((bundle = provider.metaData) != null && bundle.containsKey(str2))) && (providerInfoGenerateProviderInfo = PackageManagerCompat.generateProviderInfo(provider, i4, bPackageSettings.readUserState(i5), i5)) != null))) {
                            arrayList.add(providerInfoGenerateProviderInfo);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
