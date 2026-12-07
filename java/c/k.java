package c;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import k0.h2;
import k0.t;
import w.n;
import w.r;

/* JADX INFO: loaded from: classes.dex */
public final class k implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f699c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f700d;

    public k(Context context, XmlResourceParser xmlResourceParser) {
        this.f698b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f4943h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            if (index == 0) {
                this.f697a = typedArrayObtainStyledAttributes.getResourceId(index, this.f697a);
            } else if (index == 1) {
                this.f698b = typedArrayObtainStyledAttributes.getResourceId(index, this.f698b);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f698b);
                context.getResources().getResourceName(this.f698b);
                if ("layout".equals(resourceTypeName)) {
                    n nVar = new n();
                    this.f700d = nVar;
                    nVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.f698b, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // k0.t
    public final h2 m(View view, h2 h2Var) {
        int i4 = h2Var.f3068a.f(7).f1214b;
        int i5 = this.f697a;
        Object obj = this.f699c;
        if (i5 >= 0) {
            View view2 = (View) obj;
            view2.getLayoutParams().height = this.f697a + i4;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        View view3 = (View) obj;
        view3.setPadding(view3.getPaddingLeft(), this.f698b + i4, view3.getPaddingRight(), view3.getPaddingBottom());
        return h2Var;
    }
}
