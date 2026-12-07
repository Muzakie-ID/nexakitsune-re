package p0;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import k.p3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4020a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((p3) this.f4020a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorG;
        p3 p3Var = (p3) this.f4020a;
        if (charSequence == null) {
            string = "";
        } else {
            p3Var.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = p3Var.f2876k;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorG = p3Var.g(p3Var.f2877l, string);
                if (cursorG != null) {
                    cursorG.getCount();
                } else {
                    cursorG = null;
                }
            } catch (RuntimeException e4) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e4);
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        c cVar = this.f4020a;
        Cursor cursor = ((b) cVar).f4015c;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((p3) cVar).b((Cursor) obj);
    }
}
