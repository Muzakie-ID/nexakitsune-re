package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new c.a(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1073f;

    public g(Parcel parcel) {
        int i4 = parcel.readInt();
        int i5 = parcel.readInt();
        int i6 = parcel.readInt();
        int i7 = parcel.readInt();
        this.f1071d = i4;
        this.f1072e = i5;
        this.f1073f = i6;
        this.f1070c = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f1071d == gVar.f1071d && this.f1072e == gVar.f1072e && this.f1070c == gVar.f1070c && this.f1073f == gVar.f1073f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1070c), Integer.valueOf(this.f1071d), Integer.valueOf(this.f1072e), Integer.valueOf(this.f1073f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f1071d);
        parcel.writeInt(this.f1072e);
        parcel.writeInt(this.f1073f);
        parcel.writeInt(this.f1070c);
    }
}
