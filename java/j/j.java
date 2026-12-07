package j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class j extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2414a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f2415b;

    public j(k kVar) {
        this.f2415b = kVar;
        a();
    }

    public final void a() {
        o oVar = this.f2415b.f2418c;
        q qVar = oVar.f2450v;
        if (qVar != null) {
            oVar.i();
            ArrayList arrayList = oVar.f2438j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((q) arrayList.get(i4)) == qVar) {
                    this.f2414a = i4;
                    return;
                }
            }
        }
        this.f2414a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q getItem(int i4) {
        k kVar = this.f2415b;
        o oVar = kVar.f2418c;
        oVar.i();
        ArrayList arrayList = oVar.f2438j;
        kVar.getClass();
        int i5 = this.f2414a;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return (q) arrayList.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        k kVar = this.f2415b;
        o oVar = kVar.f2418c;
        oVar.i();
        int size = oVar.f2438j.size();
        kVar.getClass();
        return this.f2414a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2415b.f2417b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((d0) view).c(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
