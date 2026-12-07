package z0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Parcelable {
    public static final Parcelable.Creator<n0> CREATOR = new c.a(7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bundle f5185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5186m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5187n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bundle f5188o;

    public n0(r rVar) {
        this.f5176c = rVar.getClass().getName();
        this.f5177d = rVar.f5230e;
        this.f5178e = rVar.f5238m;
        this.f5179f = rVar.f5247v;
        this.f5180g = rVar.f5248w;
        this.f5181h = rVar.f5249x;
        this.f5182i = rVar.A;
        this.f5183j = rVar.f5237l;
        this.f5184k = rVar.f5251z;
        this.f5185l = rVar.f5231f;
        this.f5186m = rVar.f5250y;
        this.f5187n = rVar.L.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f5176c);
        sb.append(" (");
        sb.append(this.f5177d);
        sb.append(")}:");
        if (this.f5178e) {
            sb.append(" fromLayout");
        }
        int i4 = this.f5180g;
        if (i4 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i4));
        }
        String str = this.f5181h;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f5182i) {
            sb.append(" retainInstance");
        }
        if (this.f5183j) {
            sb.append(" removing");
        }
        if (this.f5184k) {
            sb.append(" detached");
        }
        if (this.f5186m) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f5176c);
        parcel.writeString(this.f5177d);
        parcel.writeInt(this.f5178e ? 1 : 0);
        parcel.writeInt(this.f5179f);
        parcel.writeInt(this.f5180g);
        parcel.writeString(this.f5181h);
        parcel.writeInt(this.f5182i ? 1 : 0);
        parcel.writeInt(this.f5183j ? 1 : 0);
        parcel.writeInt(this.f5184k ? 1 : 0);
        parcel.writeBundle(this.f5185l);
        parcel.writeInt(this.f5186m ? 1 : 0);
        parcel.writeBundle(this.f5188o);
        parcel.writeInt(this.f5187n);
    }

    public n0(Parcel parcel) {
        this.f5176c = parcel.readString();
        this.f5177d = parcel.readString();
        this.f5178e = parcel.readInt() != 0;
        this.f5179f = parcel.readInt();
        this.f5180g = parcel.readInt();
        this.f5181h = parcel.readString();
        this.f5182i = parcel.readInt() != 0;
        this.f5183j = parcel.readInt() != 0;
        this.f5184k = parcel.readInt() != 0;
        this.f5185l = parcel.readBundle();
        this.f5186m = parcel.readInt() != 0;
        this.f5188o = parcel.readBundle();
        this.f5187n = parcel.readInt();
    }
}
