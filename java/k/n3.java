package k;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class n3 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2847f;

    public n3(Rect rect, Rect rect2, SearchView.SearchAutoComplete searchAutoComplete) {
        super(rect, searchAutoComplete);
        int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
        this.f2846e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f2843b = rect3;
        Rect rect4 = new Rect();
        this.f2845d = rect4;
        Rect rect5 = new Rect();
        this.f2844c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i4 = -scaledTouchSlop;
        rect4.inset(i4, i4);
        rect5.set(rect2);
        this.f2842a = searchAutoComplete;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int x3 = (int) motionEvent.getX();
        int y3 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z4 = this.f2847f;
                if (z4 && !this.f2845d.contains(x3, y3)) {
                    z5 = z4;
                    z3 = false;
                }
            } else if (action != 3) {
                z3 = true;
                z5 = false;
            } else {
                z4 = this.f2847f;
                this.f2847f = false;
            }
            z5 = z4;
            z3 = true;
        } else if (this.f2843b.contains(x3, y3)) {
            this.f2847f = true;
            z3 = true;
        } else {
            z3 = true;
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        Rect rect = this.f2844c;
        View view = this.f2842a;
        if (!z3 || rect.contains(x3, y3)) {
            motionEvent.setLocation(x3 - rect.left, y3 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
