package f1;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((d1) ((Observable) this).mObservers.get(size)).f1603a;
            recyclerView.k(null);
            recyclerView.f581h0.f1658f = true;
            recyclerView.Y(true);
            if (!recyclerView.f574e.g()) {
                recyclerView.requestLayout();
            }
        }
    }

    public final void c(int i4, int i5) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            d1 d1Var = (d1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = d1Var.f1603a;
            recyclerView.k(null);
            b bVar = recyclerView.f574e;
            bVar.getClass();
            if (i4 != i5) {
                ArrayList arrayList = bVar.f1564b;
                arrayList.add(bVar.h(null, 8, i4, i5));
                bVar.f1568f |= 8;
                if (arrayList.size() == 1) {
                    d1Var.a();
                }
            }
        }
    }

    public final void d(int i4) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            d1 d1Var = (d1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = d1Var.f1603a;
            recyclerView.k(null);
            b bVar = recyclerView.f574e;
            ArrayList arrayList = bVar.f1564b;
            arrayList.add(bVar.h(null, 4, i4, 1));
            bVar.f1568f |= 4;
            if (arrayList.size() == 1) {
                d1Var.a();
            }
        }
    }
}
