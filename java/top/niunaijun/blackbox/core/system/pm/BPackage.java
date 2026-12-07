package top.niunaijun.blackbox.core.system.pm;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class BPackage implements Parcelable {
    public static final Parcelable.Creator<BPackage> CREATOR = new Parcelable.Creator<BPackage>() { // from class: top.niunaijun.blackbox.core.system.pm.BPackage.1
        @Override // android.os.Parcelable.Creator
        public BPackage createFromParcel(Parcel parcel) {
            return new BPackage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BPackage[] newArray(int i4) {
            return new BPackage[i4];
        }
    };
    public ArrayList<Activity> activities;
    public ApplicationInfo applicationInfo;
    public String baseCodePath;
    public ArrayList<ConfigurationInfo> configPreferences;
    public InstallOption installOption;
    public ArrayList<Instrumentation> instrumentation;
    public Bundle mAppMetaData;
    public BPackageSettings mExtras;
    public int mPreferredOrder;
    public String mSharedUserId;
    public int mSharedUserLabel;
    public Signature[] mSignatures;
    public SigningDetails mSigningDetails;
    public int mVersionCode;
    public String mVersionName;
    public String packageName;
    public ArrayList<PermissionGroup> permissionGroups;
    public ArrayList<Permission> permissions;
    public ArrayList<Provider> providers;
    public ArrayList<Activity> receivers;
    public ArrayList<FeatureInfo> reqFeatures;
    public ArrayList<String> requestedPermissions;
    public ArrayList<Service> services;
    public ArrayList<String> usesLibraries;
    public ArrayList<String> usesOptionalLibraries;

    public static class ActivityIntentInfo extends IntentInfo {
        public Activity activity;

        public ActivityIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ActivityIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public static class ProviderIntentInfo extends IntentInfo {
        public Provider provider;

        public ProviderIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ProviderIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public static class ServiceIntentInfo extends IntentInfo {
        public Service service;

        public ServiceIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ServiceIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public BPackage(PackageParser.Package r5) {
        this.activities = new ArrayList<>(0);
        this.receivers = new ArrayList<>(0);
        this.providers = new ArrayList<>(0);
        this.services = new ArrayList<>(0);
        this.instrumentation = new ArrayList<>(0);
        this.permissions = new ArrayList<>(0);
        this.permissionGroups = new ArrayList<>(0);
        this.requestedPermissions = new ArrayList<>();
        this.configPreferences = null;
        this.reqFeatures = null;
        this.activities = new ArrayList<>(r5.activities.size());
        Iterator<PackageParser.Activity> it = r5.activities.iterator();
        while (it.hasNext()) {
            Activity activity = new Activity(it.next());
            Iterator it2 = activity.intents.iterator();
            while (it2.hasNext()) {
                ((ActivityIntentInfo) it2.next()).activity = activity;
            }
            activity.owner = this;
            this.activities.add(activity);
        }
        this.receivers = new ArrayList<>(r5.receivers.size());
        Iterator<PackageParser.Activity> it3 = r5.receivers.iterator();
        while (it3.hasNext()) {
            Activity activity2 = new Activity(it3.next());
            Iterator it4 = activity2.intents.iterator();
            while (it4.hasNext()) {
                ((ActivityIntentInfo) it4.next()).activity = activity2;
            }
            activity2.owner = this;
            this.receivers.add(activity2);
        }
        this.providers = new ArrayList<>(r5.providers.size());
        Iterator<PackageParser.Provider> it5 = r5.providers.iterator();
        while (it5.hasNext()) {
            Provider provider = new Provider(it5.next());
            Iterator it6 = provider.intents.iterator();
            while (it6.hasNext()) {
                ((ProviderIntentInfo) it6.next()).provider = provider;
            }
            provider.owner = this;
            this.providers.add(provider);
        }
        this.services = new ArrayList<>(r5.services.size());
        Iterator<PackageParser.Service> it7 = r5.services.iterator();
        while (it7.hasNext()) {
            Service service = new Service(it7.next());
            Iterator it8 = service.intents.iterator();
            while (it8.hasNext()) {
                ((ServiceIntentInfo) it8.next()).service = service;
            }
            service.owner = this;
            this.services.add(service);
        }
        this.instrumentation = new ArrayList<>(r5.instrumentation.size());
        Iterator<PackageParser.Instrumentation> it9 = r5.instrumentation.iterator();
        while (it9.hasNext()) {
            Instrumentation instrumentation = new Instrumentation(it9.next());
            instrumentation.owner = this;
            this.instrumentation.add(instrumentation);
        }
        this.permissions = new ArrayList<>(r5.permissions.size());
        Iterator<PackageParser.Permission> it10 = r5.permissions.iterator();
        while (it10.hasNext()) {
            Permission permission = new Permission(it10.next());
            permission.owner = this;
            this.permissions.add(permission);
        }
        this.permissionGroups = new ArrayList<>(r5.permissionGroups.size());
        Iterator<PackageParser.PermissionGroup> it11 = r5.permissionGroups.iterator();
        while (it11.hasNext()) {
            PermissionGroup permissionGroup = new PermissionGroup(it11.next());
            permissionGroup.owner = this;
            this.permissionGroups.add(permissionGroup);
        }
        this.requestedPermissions = r5.requestedPermissions;
        if (BuildCompat.isPie()) {
            SigningDetails signingDetails = new SigningDetails(r5.mSigningDetails);
            this.mSigningDetails = signingDetails;
            this.mSignatures = signingDetails.signatures;
        } else {
            this.mSignatures = r5.mSignatures;
        }
        this.mAppMetaData = r5.mAppMetaData;
        this.packageName = r5.packageName;
        this.mPreferredOrder = r5.mPreferredOrder;
        this.mSharedUserId = r5.mSharedUserId;
        this.usesLibraries = r5.usesLibraries;
        this.usesOptionalLibraries = r5.usesOptionalLibraries;
        this.mVersionCode = r5.mVersionCode;
        this.applicationInfo = r5.applicationInfo;
        this.mVersionName = r5.mVersionName;
        this.baseCodePath = r5.baseCodePath;
        this.mSharedUserLabel = r5.mSharedUserLabel;
        this.configPreferences = r5.configPreferences;
        this.reqFeatures = r5.reqFeatures;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.activities.size());
        for (Activity activity : this.activities) {
            parcel.writeString(activity.className);
            parcel.writeBundle(activity.metaData);
            parcel.writeParcelable(activity.info, i4);
            ArrayList<II> arrayList = activity.intents;
            if (arrayList != 0) {
                int size = arrayList.size();
                parcel.writeInt(size);
                while (true) {
                    int i5 = size - 1;
                    if (size > 0) {
                        parcel.writeParcelable((Parcelable) activity.intents.get(i5), i4);
                        size = i5;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.receivers.size());
        for (Activity activity2 : this.receivers) {
            parcel.writeString(activity2.className);
            parcel.writeBundle(activity2.metaData);
            parcel.writeParcelable(activity2.info, i4);
            ArrayList<II> arrayList2 = activity2.intents;
            if (arrayList2 != 0) {
                int size2 = arrayList2.size();
                parcel.writeInt(size2);
                while (true) {
                    int i6 = size2 - 1;
                    if (size2 > 0) {
                        parcel.writeParcelable((Parcelable) activity2.intents.get(i6), i4);
                        size2 = i6;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.providers.size());
        for (Provider provider : this.providers) {
            parcel.writeString(provider.className);
            parcel.writeBundle(provider.metaData);
            parcel.writeParcelable(provider.info, i4);
            ArrayList<II> arrayList3 = provider.intents;
            if (arrayList3 != 0) {
                int size3 = arrayList3.size();
                parcel.writeInt(size3);
                while (true) {
                    int i7 = size3 - 1;
                    if (size3 > 0) {
                        parcel.writeParcelable((Parcelable) provider.intents.get(i7), i4);
                        size3 = i7;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.services.size());
        for (Service service : this.services) {
            parcel.writeString(service.className);
            parcel.writeBundle(service.metaData);
            parcel.writeParcelable(service.info, i4);
            ArrayList<II> arrayList4 = service.intents;
            if (arrayList4 != 0) {
                int size4 = arrayList4.size();
                parcel.writeInt(size4);
                while (true) {
                    int i8 = size4 - 1;
                    if (size4 > 0) {
                        parcel.writeParcelable((Parcelable) service.intents.get(i8), i4);
                        size4 = i8;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.instrumentation.size());
        for (Instrumentation instrumentation : this.instrumentation) {
            parcel.writeString(instrumentation.className);
            parcel.writeBundle(instrumentation.metaData);
            parcel.writeParcelable(instrumentation.info, i4);
            ArrayList<II> arrayList5 = instrumentation.intents;
            if (arrayList5 != 0) {
                int size5 = arrayList5.size();
                parcel.writeInt(size5);
                while (true) {
                    int i9 = size5 - 1;
                    if (size5 > 0) {
                        parcel.writeParcelable((Parcelable) instrumentation.intents.get(i9), i4);
                        size5 = i9;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.permissions.size());
        for (Permission permission : this.permissions) {
            parcel.writeString(permission.className);
            parcel.writeBundle(permission.metaData);
            parcel.writeParcelable(permission.info, i4);
            ArrayList<II> arrayList6 = permission.intents;
            if (arrayList6 != 0) {
                int size6 = arrayList6.size();
                parcel.writeInt(size6);
                while (true) {
                    int i10 = size6 - 1;
                    if (size6 > 0) {
                        parcel.writeParcelable((Parcelable) permission.intents.get(i10), i4);
                        size6 = i10;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.permissionGroups.size());
        for (PermissionGroup permissionGroup : this.permissionGroups) {
            parcel.writeString(permissionGroup.className);
            parcel.writeBundle(permissionGroup.metaData);
            parcel.writeParcelable(permissionGroup.info, i4);
            ArrayList<II> arrayList7 = permissionGroup.intents;
            if (arrayList7 != 0) {
                int size7 = arrayList7.size();
                parcel.writeInt(size7);
                while (true) {
                    int i11 = size7 - 1;
                    if (size7 > 0) {
                        parcel.writeParcelable((Parcelable) permissionGroup.intents.get(i11), i4);
                        size7 = i11;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeStringList(this.requestedPermissions);
        if (BuildCompat.isPie()) {
            parcel.writeParcelable(this.mSigningDetails, i4);
        }
        parcel.writeTypedArray(this.mSignatures, i4);
        parcel.writeBundle(this.mAppMetaData);
        parcel.writeString(this.packageName);
        parcel.writeInt(this.mPreferredOrder);
        parcel.writeString(this.mSharedUserId);
        parcel.writeStringList(this.usesLibraries);
        parcel.writeStringList(this.usesOptionalLibraries);
        parcel.writeInt(this.mVersionCode);
        parcel.writeParcelable(this.applicationInfo, i4);
        parcel.writeString(this.mVersionName);
        parcel.writeString(this.baseCodePath);
        parcel.writeInt(this.mSharedUserLabel);
        parcel.writeTypedList(this.configPreferences);
        parcel.writeTypedList(this.reqFeatures);
        parcel.writeParcelable(this.installOption, i4);
    }

    public static class Component<II extends IntentInfo> {
        public String className;
        public ComponentName componentName;
        public ArrayList<II> intents;
        public Bundle metaData;
        public BPackage owner;

        public Component(Parcel parcel) {
            this.className = parcel.readString();
            this.metaData = parcel.readBundle(Bundle.class.getClassLoader());
        }

        public ComponentName getComponentName() {
            ComponentName componentName = this.componentName;
            if (componentName != null) {
                return componentName;
            }
            if (this.className != null) {
                this.componentName = new ComponentName(this.owner.packageName, this.className);
            }
            return this.componentName;
        }

        public Component(PackageParser.Component<?> component) {
            this.className = component.className;
            this.metaData = component.metaData;
        }
    }

    public static final class SigningDetails implements Parcelable {
        public static final Parcelable.Creator<SigningDetails> CREATOR = new Parcelable.Creator<SigningDetails>() { // from class: top.niunaijun.blackbox.core.system.pm.BPackage.SigningDetails.1
            @Override // android.os.Parcelable.Creator
            public SigningDetails createFromParcel(Parcel parcel) {
                return new SigningDetails(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SigningDetails[] newArray(int i4) {
                return new SigningDetails[i4];
            }
        };
        public static final PackageParser.SigningDetails UNKNOWN = null;
        public Signature[] signatures;

        public SigningDetails(PackageParser.SigningDetails signingDetails) {
            Signature[] signatureArr = signingDetails.pastSigningCertificates;
            if (signatureArr == null) {
                this.signatures = signingDetails.signatures;
            } else {
                this.signatures = signatureArr;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeTypedArray(this.signatures, i4);
        }

        public SigningDetails(Parcel parcel) {
            this.signatures = (Signature[]) parcel.createTypedArray(Signature.CREATOR);
        }
    }

    public static final class Activity extends Component<ActivityIntentInfo> {
        public ActivityInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Activity(PackageParser.Activity activity) {
            super(activity);
            this.info = activity.info;
            ArrayList<II> arrayList = activity.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = activity.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add(new ActivityIntentInfo((PackageParser.ActivityIntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Activity(Parcel parcel) {
            super(parcel);
            this.info = (ActivityInfo) parcel.readParcelable(ActivityInfo.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add(new ActivityIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public static final class Instrumentation extends Component<IntentInfo> {
        public InstrumentationInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Instrumentation(PackageParser.Instrumentation instrumentation) {
            super(instrumentation);
            this.info = instrumentation.info;
            ArrayList<II> arrayList = instrumentation.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = instrumentation.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Instrumentation(Parcel parcel) {
            super(parcel);
            this.info = (InstrumentationInfo) parcel.readParcelable(InstrumentationInfo.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public static class IntentInfo implements Parcelable {
        public static final Parcelable.Creator<IntentInfo> CREATOR = new Parcelable.Creator<IntentInfo>() { // from class: top.niunaijun.blackbox.core.system.pm.BPackage.IntentInfo.1
            @Override // android.os.Parcelable.Creator
            public IntentInfo createFromParcel(Parcel parcel) {
                return new IntentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public IntentInfo[] newArray(int i4) {
                return new IntentInfo[i4];
            }
        };
        public int banner;
        public boolean hasDefault;
        public int icon;
        public IntentFilter intentFilter;
        public int labelRes;
        public int logo;
        public String nonLocalizedLabel;

        public IntentInfo(PackageParser.IntentInfo intentInfo) {
            this.intentFilter = intentInfo;
            this.hasDefault = intentInfo.hasDefault;
            this.labelRes = intentInfo.labelRes;
            CharSequence charSequence = intentInfo.nonLocalizedLabel;
            this.nonLocalizedLabel = charSequence == null ? null : charSequence.toString();
            this.icon = intentInfo.icon;
            this.logo = intentInfo.logo;
            this.banner = intentInfo.banner;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.intentFilter, i4);
            parcel.writeByte(this.hasDefault ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.labelRes);
            parcel.writeString(this.nonLocalizedLabel);
            parcel.writeInt(this.icon);
            parcel.writeInt(this.logo);
            parcel.writeInt(this.banner);
        }

        public IntentInfo(IntentInfo intentInfo) {
            this.intentFilter = intentInfo.intentFilter;
            this.hasDefault = intentInfo.hasDefault;
            this.labelRes = intentInfo.labelRes;
            String str = intentInfo.nonLocalizedLabel;
            this.nonLocalizedLabel = str == null ? null : str.toString();
            this.icon = intentInfo.icon;
            this.logo = intentInfo.logo;
            this.banner = intentInfo.banner;
        }

        public IntentInfo(Parcel parcel) {
            this.intentFilter = (IntentFilter) parcel.readParcelable(BPackage.class.getClassLoader());
            this.hasDefault = parcel.readByte() != 0;
            this.labelRes = parcel.readInt();
            this.nonLocalizedLabel = parcel.readString();
            this.icon = parcel.readInt();
            this.logo = parcel.readInt();
            this.banner = parcel.readInt();
        }
    }

    public static final class Permission extends Component<IntentInfo> {
        public PermissionInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Permission(PackageParser.Permission permission) {
            super(permission);
            this.info = permission.info;
            ArrayList<II> arrayList = permission.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = permission.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Permission(Parcel parcel) {
            super(parcel);
            this.info = (PermissionInfo) parcel.readParcelable(Permission.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public static final class PermissionGroup extends Component<IntentInfo> {
        public PermissionGroupInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public PermissionGroup(PackageParser.PermissionGroup permissionGroup) {
            super(permissionGroup);
            this.info = permissionGroup.info;
            ArrayList<II> arrayList = permissionGroup.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = permissionGroup.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public PermissionGroup(Parcel parcel) {
            super(parcel);
            this.info = (PermissionGroupInfo) parcel.readParcelable(PermissionGroup.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public static final class Provider extends Component<ProviderIntentInfo> {
        public ProviderInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Provider(PackageParser.Provider provider) {
            super(provider);
            this.info = provider.info;
            ArrayList<II> arrayList = provider.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = provider.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add(new ProviderIntentInfo((PackageParser.ProviderIntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Provider(Parcel parcel) {
            super(parcel);
            this.info = (ProviderInfo) parcel.readParcelable(ProviderInfo.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add(new ProviderIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public static final class Service extends Component<ServiceIntentInfo> {
        public ServiceInfo info;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Service(PackageParser.Service service) {
            super(service);
            this.info = service.info;
            ArrayList<II> arrayList = service.intents;
            if (arrayList != 0) {
                this.intents = new ArrayList<>(arrayList.size());
                Iterator it = service.intents.iterator();
                while (it.hasNext()) {
                    this.intents.add(new ServiceIntentInfo((PackageParser.ServiceIntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public Service(Parcel parcel) {
            super(parcel);
            this.info = (ServiceInfo) parcel.readParcelable(ServiceInfo.class.getClassLoader());
            int i4 = parcel.readInt();
            this.intents = new ArrayList<>(i4);
            while (true) {
                int i5 = i4 - 1;
                if (i4 <= 0) {
                    return;
                }
                this.intents.add(new ServiceIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i4 = i5;
            }
        }
    }

    public BPackage(Parcel parcel) {
        this.activities = new ArrayList<>(0);
        this.receivers = new ArrayList<>(0);
        this.providers = new ArrayList<>(0);
        this.services = new ArrayList<>(0);
        this.instrumentation = new ArrayList<>(0);
        this.permissions = new ArrayList<>(0);
        this.permissionGroups = new ArrayList<>(0);
        this.requestedPermissions = new ArrayList<>();
        this.configPreferences = null;
        this.reqFeatures = null;
        int i4 = parcel.readInt();
        this.activities = new ArrayList<>(i4);
        while (true) {
            int i5 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            Activity activity = new Activity(parcel);
            Iterator it = activity.intents.iterator();
            while (it.hasNext()) {
                ((ActivityIntentInfo) it.next()).activity = activity;
            }
            activity.owner = this;
            this.activities.add(activity);
            i4 = i5;
        }
        int i6 = parcel.readInt();
        this.receivers = new ArrayList<>(i6);
        while (true) {
            int i7 = i6 - 1;
            if (i6 <= 0) {
                break;
            }
            Activity activity2 = new Activity(parcel);
            Iterator it2 = activity2.intents.iterator();
            while (it2.hasNext()) {
                ((ActivityIntentInfo) it2.next()).activity = activity2;
            }
            activity2.owner = this;
            this.receivers.add(activity2);
            i6 = i7;
        }
        int i8 = parcel.readInt();
        this.providers = new ArrayList<>(i8);
        while (true) {
            int i9 = i8 - 1;
            if (i8 <= 0) {
                break;
            }
            Provider provider = new Provider(parcel);
            Iterator it3 = provider.intents.iterator();
            while (it3.hasNext()) {
                ((ProviderIntentInfo) it3.next()).provider = provider;
            }
            provider.owner = this;
            this.providers.add(provider);
            i8 = i9;
        }
        int i10 = parcel.readInt();
        this.services = new ArrayList<>(i10);
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                break;
            }
            Service service = new Service(parcel);
            Iterator it4 = service.intents.iterator();
            while (it4.hasNext()) {
                ((ServiceIntentInfo) it4.next()).service = service;
            }
            service.owner = this;
            this.services.add(service);
            i10 = i11;
        }
        int i12 = parcel.readInt();
        this.instrumentation = new ArrayList<>(i12);
        while (true) {
            int i13 = i12 - 1;
            if (i12 <= 0) {
                break;
            }
            Instrumentation instrumentation = new Instrumentation(parcel);
            instrumentation.owner = this;
            this.instrumentation.add(instrumentation);
            i12 = i13;
        }
        int i14 = parcel.readInt();
        this.permissions = new ArrayList<>(i14);
        while (true) {
            int i15 = i14 - 1;
            if (i14 <= 0) {
                break;
            }
            Permission permission = new Permission(parcel);
            permission.owner = this;
            this.permissions.add(permission);
            i14 = i15;
        }
        int i16 = parcel.readInt();
        this.permissionGroups = new ArrayList<>(i16);
        while (true) {
            int i17 = i16 - 1;
            if (i16 <= 0) {
                break;
            }
            PermissionGroup permissionGroup = new PermissionGroup(parcel);
            permissionGroup.owner = this;
            this.permissionGroups.add(permissionGroup);
            i16 = i17;
        }
        parcel.readStringList(this.requestedPermissions);
        if (BuildCompat.isPie()) {
            this.mSigningDetails = (SigningDetails) parcel.readParcelable(SigningDetails.class.getClassLoader());
        }
        this.mSignatures = (Signature[]) parcel.createTypedArray(Signature.CREATOR);
        this.mAppMetaData = parcel.readBundle(Bundle.class.getClassLoader());
        this.packageName = parcel.readString();
        this.mPreferredOrder = parcel.readInt();
        this.mSharedUserId = parcel.readString();
        this.usesLibraries = parcel.createStringArrayList();
        this.usesOptionalLibraries = parcel.createStringArrayList();
        this.mVersionCode = parcel.readInt();
        this.applicationInfo = (ApplicationInfo) parcel.readParcelable(ApplicationInfo.class.getClassLoader());
        this.mVersionName = parcel.readString();
        this.baseCodePath = parcel.readString();
        this.mSharedUserLabel = parcel.readInt();
        this.configPreferences = parcel.createTypedArrayList(ConfigurationInfo.CREATOR);
        this.reqFeatures = parcel.createTypedArrayList(FeatureInfo.CREATOR);
        this.installOption = (InstallOption) parcel.readParcelable(InstallOption.class.getClassLoader());
    }
}
