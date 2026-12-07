package k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class h2 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2753b;

    public /* synthetic */ h2(int i4, Object obj) {
        this.f2752a = i4;
        this.f2753b = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i4, long j4) {
        a2 a2Var;
        int i5 = this.f2752a;
        Object obj = this.f2753b;
        switch (i5) {
            case 0:
                if (i4 != -1 && (a2Var = ((n2) obj).f2818c) != null) {
                    a2Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).q(i4);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
