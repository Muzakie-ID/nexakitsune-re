package c;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.material.datepicker.q;
import f1.d0;
import f1.r1;
import f1.s1;
import java.util.ArrayList;
import k.u0;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;
import z0.g0;
import z0.k0;
import z0.n0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f675a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f675a) {
            case 0:
                return new b(parcel);
            case 1:
                g2.j.q(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                g2.j.n(parcelable);
                return new l((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 2:
                u0 u0Var = new u0(parcel);
                u0Var.f2938c = parcel.readByte() != 0;
                return u0Var;
            case 3:
                o0.l lVar = new o0.l(parcel);
                lVar.f3602c = parcel.readInt();
                return lVar;
            case 4:
                return new z0.b(parcel);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                g0 g0Var = new g0();
                g0Var.f5115c = parcel.readString();
                g0Var.f5116d = parcel.readInt();
                return g0Var;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                k0 k0Var = new k0();
                k0Var.f5154g = null;
                k0Var.f5155h = new ArrayList();
                k0Var.f5156i = new ArrayList();
                k0Var.f5150c = parcel.createTypedArrayList(n0.CREATOR);
                k0Var.f5151d = parcel.createStringArrayList();
                k0Var.f5152e = (z0.b[]) parcel.createTypedArray(z0.b.CREATOR);
                k0Var.f5153f = parcel.readInt();
                k0Var.f5154g = parcel.readString();
                k0Var.f5155h = parcel.createStringArrayList();
                k0Var.f5156i = parcel.createTypedArrayList(Bundle.CREATOR);
                k0Var.f5157j = parcel.createTypedArrayList(g0.CREATOR);
                return k0Var;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new n0(parcel);
            case 8:
                d0 d0Var = new d0();
                d0Var.f1600c = parcel.readInt();
                d0Var.f1601d = parcel.readInt();
                d0Var.f1602e = parcel.readInt() == 1;
                return d0Var;
            case 9:
                r1 r1Var = new r1();
                r1Var.f1795c = parcel.readInt();
                r1Var.f1796d = parcel.readInt();
                r1Var.f1798f = parcel.readInt() == 1;
                int i4 = parcel.readInt();
                if (i4 > 0) {
                    int[] iArr = new int[i4];
                    r1Var.f1797e = iArr;
                    parcel.readIntArray(iArr);
                }
                return r1Var;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                s1 s1Var = new s1();
                s1Var.f1807c = parcel.readInt();
                s1Var.f1808d = parcel.readInt();
                int i5 = parcel.readInt();
                s1Var.f1809e = i5;
                if (i5 > 0) {
                    int[] iArr2 = new int[i5];
                    s1Var.f1810f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i6 = parcel.readInt();
                s1Var.f1811g = i6;
                if (i6 > 0) {
                    int[] iArr3 = new int[i6];
                    s1Var.f1812h = iArr3;
                    parcel.readIntArray(iArr3);
                }
                s1Var.f1814j = parcel.readInt() == 1;
                s1Var.f1815k = parcel.readInt() == 1;
                s1Var.f1816l = parcel.readInt() == 1;
                s1Var.f1813i = parcel.readArrayList(r1.class.getClassLoader());
                return s1Var;
            case 11:
                return new ParcelImpl(parcel);
            case 12:
                t1.b bVar = new t1.b(parcel);
                bVar.f4535c = ((Integer) parcel.readValue(t1.b.class.getClassLoader())).intValue();
                return bVar;
            case 13:
                return new com.google.android.material.datepicker.c((q) parcel.readParcelable(q.class.getClassLoader()), (q) parcel.readParcelable(q.class.getClassLoader()), (com.google.android.material.datepicker.b) parcel.readParcelable(com.google.android.material.datepicker.b.class.getClassLoader()), (q) parcel.readParcelable(q.class.getClassLoader()), parcel.readInt());
            case 14:
                return new com.google.android.material.datepicker.e(parcel.readLong());
            case 15:
                return q.a(parcel.readInt(), parcel.readInt());
            default:
                return new com.google.android.material.timepicker.g(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f675a) {
            case 0:
                return new b[i4];
            case 1:
                return new l[i4];
            case 2:
                return new u0[i4];
            case 3:
                return new o0.l[i4];
            case 4:
                return new z0.b[i4];
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return new g0[i4];
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return new k0[i4];
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new n0[i4];
            case 8:
                return new d0[i4];
            case 9:
                return new r1[i4];
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return new s1[i4];
            case 11:
                return new ParcelImpl[i4];
            case 12:
                return new t1.b[i4];
            case 13:
                return new com.google.android.material.datepicker.c[i4];
            case 14:
                return new com.google.android.material.datepicker.e[i4];
            case 15:
                return new q[i4];
            default:
                return new com.google.android.material.timepicker.g[i4];
        }
    }
}
