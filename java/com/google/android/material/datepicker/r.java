package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class r extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f918d = x.d(null).getMaximum(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f919e = (x.d(null).getMaximum(7) + x.d(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f922c;

    public r(q qVar, c cVar) {
        this.f920a = qVar;
        this.f922c = cVar;
        throw null;
    }

    public final int a() {
        int firstDayOfWeek = this.f922c.f865g;
        q qVar = this.f920a;
        Calendar calendar = qVar.f911c;
        int i4 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i5 = i4 - firstDayOfWeek;
        return i5 < 0 ? i5 + qVar.f914f : i5;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i4) {
        if (i4 < a() || i4 > c()) {
            return null;
        }
        int iA = (i4 - a()) + 1;
        Calendar calendarB = x.b(this.f920a.f911c);
        calendarB.set(5, iA);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f920a.f915g) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f919e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4 / this.f920a.f914f;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f921b == null) {
            this.f921b = new d(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i4 - a();
        if (iA >= 0) {
            q qVar = this.f920a;
            if (iA >= qVar.f915g) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(qVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iA + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i4);
        if (item != null) {
            item.longValue();
            if (textView != null) {
                textView.getContext();
                x.c().getTimeInMillis();
                throw null;
            }
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
