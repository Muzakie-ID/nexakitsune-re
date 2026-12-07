package k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends a2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2922m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2923n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o2 f2924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j.q f2925p;

    public s2(Context context, boolean z3) {
        super(context, z3);
        if (1 == r2.a(context.getResources().getConfiguration())) {
            this.f2922m = 21;
            this.f2923n = 22;
        } else {
            this.f2922m = 22;
            this.f2923n = 21;
        }
    }

    @Override // k.a2, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        j.l lVar;
        int headersCount;
        int iPointToPosition;
        int i4;
        if (this.f2924o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                lVar = (j.l) headerViewListAdapter.getWrappedAdapter();
            } else {
                lVar = (j.l) adapter;
                headersCount = 0;
            }
            j.q qVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i4 = iPointToPosition - headersCount) < 0 || i4 >= lVar.getCount()) ? null : lVar.getItem(i4);
            j.q qVar = this.f2925p;
            if (qVar != qVarB) {
                j.o oVar = lVar.f2422a;
                if (qVar != null) {
                    this.f2924o.d(oVar, qVar);
                }
                this.f2925p = qVarB;
                if (qVarB != null) {
                    this.f2924o.k(oVar, qVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i4 == this.f2922m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i4 != this.f2923n) {
            return super.onKeyDown(i4, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (j.l) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (j.l) adapter).f2422a.c(false);
        return true;
    }

    public void setHoverListener(o2 o2Var) {
        this.f2924o = o2Var;
    }

    @Override // k.a2, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
