package k;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f2636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f.r0 f2637b;

    public b0(TextView textView) {
        this.f2636a = textView;
        this.f2637b = new f.r0(textView);
    }

    public final void a(AttributeSet attributeSet, int i4) {
        TypedArray typedArrayObtainStyledAttributes = this.f2636a.getContext().obtainStyledAttributes(attributeSet, e.a.f1330i, i4, 0);
        try {
            boolean z3 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            c(z3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z3) {
        ((g2.e) this.f2637b.f1508b).k(z3);
    }

    public final void c(boolean z3) {
        ((g2.e) this.f2637b.f1508b).o(z3);
    }
}
