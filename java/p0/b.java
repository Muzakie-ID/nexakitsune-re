package p0;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.lifecycle.x;
import k.k2;
import k.p3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends BaseAdapter implements Filterable, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f4015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k2 f4018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f4019g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f4015c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f4017e;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                k2 k2Var = this.f4018f;
                if (k2Var != null) {
                    cursor2.unregisterDataSetObserver(k2Var);
                }
            }
            this.f4015c = cursor;
            if (cursor != null) {
                a aVar2 = this.f4017e;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                k2 k2Var2 = this.f4018f;
                if (k2Var2 != null) {
                    cursor.registerDataSetObserver(k2Var2);
                }
                this.f4016d = cursor.getColumnIndexOrThrow("_id");
                this.f4013a = true;
                notifyDataSetChanged();
            } else {
                this.f4016d = -1;
                this.f4013a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f4013a || (cursor = this.f4015c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f4013a) {
            return null;
        }
        this.f4015c.moveToPosition(i4);
        if (view == null) {
            p3 p3Var = (p3) this;
            view = p3Var.f2875j.inflate(p3Var.f2874i, viewGroup, false);
        }
        a(view, this.f4015c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f4019g == null) {
            d dVar = new d();
            dVar.f4020a = this;
            this.f4019g = dVar;
        }
        return this.f4019g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        Cursor cursor;
        if (!this.f4013a || (cursor = this.f4015c) == null) {
            return null;
        }
        cursor.moveToPosition(i4);
        return this.f4015c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        Cursor cursor;
        if (this.f4013a && (cursor = this.f4015c) != null && cursor.moveToPosition(i4)) {
            return this.f4015c.getLong(this.f4016d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f4013a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f4015c.moveToPosition(i4)) {
            throw new IllegalStateException(x.f("couldn't move cursor to position ", i4));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f4015c);
        return view;
    }
}
