package o2;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends f1.l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c3.l f3665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c3.l f3666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3667g;

    public c1(ArrayList arrayList, c3.l lVar, c3.l lVar2) {
        this.f3664d = arrayList;
        this.f3665e = lVar;
        this.f3666f = lVar2;
    }

    @Override // f1.l0
    public final int a() {
        return this.f3664d.size();
    }

    @Override // f1.l0
    public final void d(f1.l1 l1Var, int i4) {
        b1 b1Var = (b1) l1Var;
        q2 q2Var = (q2) this.f3664d.get(i4);
        g2.j.q(q2Var, "item");
        ImageView imageView = b1Var.f3649u;
        View view = b1Var.f1711a;
        Drawable drawable = q2Var.f3834e;
        if (drawable != null) {
            imageView.setImageTintList(null);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(q2Var.f3832c);
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(new int[]{R.attr.textColorPrimary});
            g2.j.p(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
                typedArrayObtainStyledAttributes.recycle();
                imageView.setImageTintList(colorStateList);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        b1Var.f3650v.setText(q2Var.f3831b);
        c1 c1Var = b1Var.f3651w;
        if (c1Var.f3667g) {
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), top.niunaijun.blackbox.R.anim.wiggle));
        } else {
            view.clearAnimation();
        }
        view.setOnClickListener(new a(c1Var, 2, q2Var));
        view.setOnLongClickListener(new p0(c1Var, q2Var, 1));
    }

    @Override // f1.l0
    public final f1.l1 e(RecyclerView recyclerView) {
        g2.j.q(recyclerView, "parent");
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(top.niunaijun.blackbox.R.layout.item_tool, (ViewGroup) recyclerView, false);
        g2.j.n(viewInflate);
        return new b1(this, viewInflate);
    }
}
