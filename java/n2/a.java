package n2;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y1.a f3557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f3558d;

    public a(ExpandableBehavior expandableBehavior, View view, int i4, y1.a aVar) {
        this.f3558d = expandableBehavior;
        this.f3555a = view;
        this.f3556b = i4;
        this.f3557c = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f3555a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f3558d;
        if (expandableBehavior.f1078a == this.f3556b) {
            Object obj = this.f3557c;
            expandableBehavior.w((View) obj, view, ((FloatingActionButton) obj).f946o.f2250a, false);
        }
        return false;
    }
}
