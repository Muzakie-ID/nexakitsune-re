package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new c.a(13);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f867i;

    public c(q qVar, q qVar2, b bVar, q qVar3, int i4) {
        Objects.requireNonNull(qVar, "start cannot be null");
        Objects.requireNonNull(qVar2, "end cannot be null");
        Objects.requireNonNull(bVar, "validator cannot be null");
        this.f861c = qVar;
        this.f862d = qVar2;
        this.f864f = qVar3;
        this.f865g = i4;
        this.f863e = bVar;
        if (qVar3 != null && qVar.f911c.compareTo(qVar3.f911c) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (qVar3 != null && qVar3.f911c.compareTo(qVar2.f911c) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i4 < 0 || i4 > x.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f867i = qVar.d(qVar2) + 1;
        this.f866h = (qVar2.f913e - qVar.f913e) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f861c.equals(cVar.f861c) && this.f862d.equals(cVar.f862d) && j0.b.a(this.f864f, cVar.f864f) && this.f865g == cVar.f865g && this.f863e.equals(cVar.f863e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f861c, this.f862d, this.f864f, Integer.valueOf(this.f865g), this.f863e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f861c, 0);
        parcel.writeParcelable(this.f862d, 0);
        parcel.writeParcelable(this.f864f, 0);
        parcel.writeParcelable(this.f863e, 0);
        parcel.writeInt(this.f865g);
    }
}
