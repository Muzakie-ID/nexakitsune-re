package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import f.c;
import j.e0;
import j.n;
import j.o;
import j.q;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements n, e0, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f198b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f199a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        c cVar = new c(context, context.obtainStyledAttributes(attributeSet, f198b, R.attr.listViewStyle, 0));
        if (cVar.u(0)) {
            setBackgroundDrawable(cVar.m(0));
        }
        if (cVar.u(1)) {
            setDivider(cVar.m(1));
        }
        cVar.x();
    }

    @Override // j.e0
    public final void a(o oVar) {
        this.f199a = oVar;
    }

    @Override // j.n
    public final boolean d(q qVar) {
        return this.f199a.q(qVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        d((q) getAdapter().getItem(i4));
    }
}
