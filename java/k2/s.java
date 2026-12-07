package k2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f3329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f3330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f3331c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, int i4, String[] strArr) {
        super(context, i4, strArr);
        this.f3331c = tVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        t tVar = this.f3331c;
        ColorStateList colorStateList2 = tVar.f3339l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f3330b = colorStateList;
        if (tVar.f3338k != 0 && tVar.f3339l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{d0.a.b(tVar.f3339l.getColorForState(iArr3, 0), tVar.f3338k), d0.a.b(tVar.f3339l.getColorForState(iArr2, 0), tVar.f3338k), tVar.f3338k});
        }
        this.f3329a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i4, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            t tVar = this.f3331c;
            Drawable rippleDrawable = null;
            if (tVar.getText().toString().contentEquals(textView.getText()) && tVar.f3338k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(tVar.f3338k);
                if (this.f3330b != null) {
                    e0.b.h(colorDrawable, this.f3329a);
                    rippleDrawable = new RippleDrawable(this.f3330b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = w0.f3122a;
            f0.q(textView, rippleDrawable);
        }
        return view2;
    }
}
