package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f871d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f874c;

    static {
        f871d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar calendarD = x.d(null);
        this.f872a = calendarD;
        this.f873b = calendarD.getMaximum(7);
        this.f874c = calendarD.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f873b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        int i5 = this.f873b;
        if (i4 >= i5) {
            return null;
        }
        int i6 = i4 + this.f874c;
        if (i6 > i5) {
            i6 -= i5;
        }
        return Integer.valueOf(i6);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i5 = i4 + this.f874c;
        int i6 = this.f873b;
        if (i5 > i6) {
            i5 -= i6;
        }
        Calendar calendar = this.f872a;
        calendar.set(7, i5);
        textView.setText(calendar.getDisplayName(7, f871d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public f(int i4) {
        Calendar calendarD = x.d(null);
        this.f872a = calendarD;
        this.f873b = calendarD.getMaximum(7);
        this.f874c = i4;
    }
}
