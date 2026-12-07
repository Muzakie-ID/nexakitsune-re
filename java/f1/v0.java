package f1;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class v0 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l1 f1866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f1867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1869d;

    public v0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1867b = new Rect();
        this.f1868c = true;
        this.f1869d = false;
    }

    public v0(int i4, int i5) {
        super(i4, i5);
        this.f1867b = new Rect();
        this.f1868c = true;
        this.f1869d = false;
    }

    public v0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1867b = new Rect();
        this.f1868c = true;
        this.f1869d = false;
    }

    public v0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1867b = new Rect();
        this.f1868c = true;
        this.f1869d = false;
    }

    public v0(v0 v0Var) {
        super((ViewGroup.LayoutParams) v0Var);
        this.f1867b = new Rect();
        this.f1868c = true;
        this.f1869d = false;
    }
}
