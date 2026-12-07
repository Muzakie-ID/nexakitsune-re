package com.google.android.material.datepicker;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Comparable, Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new c.a(15);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Calendar f911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f917i;

    public q(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = x.b(calendar);
        this.f911c = calendarB;
        this.f912d = calendarB.get(2);
        this.f913e = calendarB.get(1);
        this.f914f = calendarB.getMaximum(7);
        this.f915g = calendarB.getActualMaximum(5);
        this.f916h = calendarB.getTimeInMillis();
    }

    public static q a(int i4, int i5) {
        Calendar calendarD = x.d(null);
        calendarD.set(1, i4);
        calendarD.set(2, i5);
        return new q(calendarD);
    }

    public static q b(long j4) {
        Calendar calendarD = x.d(null);
        calendarD.setTimeInMillis(j4);
        return new q(calendarD);
    }

    public final String c() {
        if (this.f917i == null) {
            long timeInMillis = this.f911c.getTimeInMillis();
            this.f917i = Build.VERSION.SDK_INT >= 24 ? x.a("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228);
        }
        return this.f917i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f911c.compareTo(((q) obj).f911c);
    }

    public final int d(q qVar) {
        if (!(this.f911c instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (qVar.f912d - this.f912d) + ((qVar.f913e - this.f913e) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f912d == qVar.f912d && this.f913e == qVar.f913e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f912d), Integer.valueOf(this.f913e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f913e);
        parcel.writeInt(this.f912d);
    }
}
