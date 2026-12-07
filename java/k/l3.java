package k;

import android.os.Parcel;
import android.os.Parcelable;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class l3 implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2783a;

    public /* synthetic */ l3(int i4) {
        this.f2783a = i4;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f2783a) {
            case 0:
                return new m3(parcel, classLoader);
            case 1:
                return new a4(parcel, classLoader);
            case 2:
                return new y.g(parcel, classLoader);
            case 3:
                if (parcel.readParcelable(classLoader) == null) {
                    return r0.b.f4314d;
                }
                throw new IllegalStateException("superState must be null");
            case 4:
                return new u0.e(parcel, classLoader);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return new f1.e1(parcel, classLoader);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return new o1.b(parcel, classLoader);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new q1.d(parcel, classLoader);
            case 8:
                return new r1.b(parcel, classLoader);
            case 9:
                return new a2.a(parcel, classLoader);
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return new h2.e(parcel, classLoader);
            case 11:
                return new j2.a(parcel, classLoader);
            default:
                return new k2.z(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f2783a) {
            case 0:
                return new m3[i4];
            case 1:
                return new a4[i4];
            case 2:
                return new y.g[i4];
            case 3:
                return new r0.b[i4];
            case 4:
                return new u0.e[i4];
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return new f1.e1[i4];
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return new o1.b[i4];
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new q1.d[i4];
            case 8:
                return new r1.b[i4];
            case 9:
                return new a2.a[i4];
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return new h2.e[i4];
            case 11:
                return new j2.a[i4];
            default:
                return new k2.z[i4];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2783a) {
            case 0:
                return new m3(parcel, null);
            case 1:
                return new a4(parcel, null);
            case 2:
                return new y.g(parcel, null);
            case 3:
                if (parcel.readParcelable(null) == null) {
                    return r0.b.f4314d;
                }
                throw new IllegalStateException("superState must be null");
            case 4:
                return new u0.e(parcel, null);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return new f1.e1(parcel, null);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return new o1.b(parcel, null);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new q1.d(parcel, (ClassLoader) null);
            case 8:
                return new r1.b(parcel, null);
            case 9:
                return new a2.a(parcel, null);
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return new h2.e(parcel, (ClassLoader) null);
            case 11:
                return new j2.a(parcel, null);
            default:
                return new k2.z(parcel, null);
        }
    }
}
