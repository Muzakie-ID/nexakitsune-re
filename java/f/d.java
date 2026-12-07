package f;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1376c;

    public /* synthetic */ d(Object obj, int i4, Object obj2) {
        this.f1374a = i4;
        this.f1376c = obj;
        this.f1375b = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        int i5 = this.f1374a;
        Object obj = this.f1376c;
        switch (i5) {
            case 0:
                e eVar = (e) obj;
                DialogInterface.OnClickListener onClickListener = eVar.f1390l;
                h hVar = (h) this.f1375b;
                onClickListener.onClick(hVar.f1442b, i4);
                if (!eVar.f1392n) {
                    hVar.f1442b.dismiss();
                }
                break;
            default:
                k.t0 t0Var = (k.t0) obj;
                t0Var.H.setSelection(i4);
                k.w0 w0Var = t0Var.H;
                if (w0Var.getOnItemClickListener() != null) {
                    w0Var.performItemClick(view, i4, t0Var.E.getItemId(i4));
                }
                t0Var.dismiss();
                break;
        }
    }
}
