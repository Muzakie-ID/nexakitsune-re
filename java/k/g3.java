package k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class g3 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2744b;

    public /* synthetic */ g3(View view, int i4) {
        this.f2743a = i4;
        this.f2744b = view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        Object item;
        int i5 = this.f2743a;
        View view2 = this.f2744b;
        switch (i5) {
            case 0:
                ((SearchView) view2).p(i4);
                break;
            default:
                k2.t tVar = (k2.t) view2;
                if (i4 < 0) {
                    n2 n2Var = tVar.f3332e;
                    item = !n2Var.f2841z.isShowing() ? null : n2Var.f2818c.getSelectedItem();
                } else {
                    item = tVar.getAdapter().getItem(i4);
                }
                k2.t tVar2 = (k2.t) view2;
                k2.t.a(tVar2, item);
                AdapterView.OnItemClickListener onItemClickListener = tVar2.getOnItemClickListener();
                n2 n2Var2 = tVar2.f3332e;
                if (onItemClickListener != null) {
                    if (view == null || i4 < 0) {
                        view = n2Var2.f2841z.isShowing() ? n2Var2.f2818c.getSelectedView() : null;
                        i4 = !n2Var2.f2841z.isShowing() ? -1 : n2Var2.f2818c.getSelectedItemPosition();
                        j4 = !n2Var2.f2841z.isShowing() ? Long.MIN_VALUE : n2Var2.f2818c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(n2Var2.f2818c, view, i4, j4);
                }
                n2Var2.dismiss();
                break;
        }
    }
}
