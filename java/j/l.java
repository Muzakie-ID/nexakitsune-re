package j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2423b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f2426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2427f;

    public l(o oVar, LayoutInflater layoutInflater, boolean z3, int i4) {
        this.f2425d = z3;
        this.f2426e = layoutInflater;
        this.f2422a = oVar;
        this.f2427f = i4;
        a();
    }

    public final void a() {
        o oVar = this.f2422a;
        q qVar = oVar.f2450v;
        if (qVar != null) {
            oVar.i();
            ArrayList arrayList = oVar.f2438j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((q) arrayList.get(i4)) == qVar) {
                    this.f2423b = i4;
                    return;
                }
            }
        }
        this.f2423b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q getItem(int i4) {
        ArrayList arrayListL;
        boolean z3 = this.f2425d;
        o oVar = this.f2422a;
        if (z3) {
            oVar.i();
            arrayListL = oVar.f2438j;
        } else {
            arrayListL = oVar.l();
        }
        int i5 = this.f2423b;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return (q) arrayListL.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z3 = this.f2425d;
        o oVar = this.f2422a;
        if (z3) {
            oVar.i();
            arrayListL = oVar.f2438j;
        } else {
            arrayListL = oVar.l();
        }
        return this.f2423b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        boolean z3 = false;
        if (view == null) {
            view = this.f2426e.inflate(this.f2427f, viewGroup, false);
        }
        int i5 = getItem(i4).f2457b;
        int i6 = i4 - 1;
        int i7 = i6 >= 0 ? getItem(i6).f2457b : i5;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f2422a.m() && i5 != i7) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        d0 d0Var = (d0) view;
        if (this.f2424c) {
            listMenuItemView.setForceShowIcon(true);
        }
        d0Var.c(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
