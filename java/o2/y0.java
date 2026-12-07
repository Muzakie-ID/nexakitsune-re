package o2;

import android.content.SharedPreferences;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.nexa_kitsune.HomeActivity;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends f1.x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f3909f;

    public y0(HomeActivity homeActivity) {
        this.f3909f = homeActivity;
        this.f1878a = -1;
        this.f1879b = 0;
        this.f1880c = 15;
    }

    @Override // f1.x
    public final void a(RecyclerView recyclerView, f1.l1 l1Var) {
        g2.j.q(recyclerView, "rv");
        g2.j.q(l1Var, "vh");
        View view = l1Var.f1711a;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.l0.s(view, fFloatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        int i4 = HomeActivity.A;
        HomeActivity homeActivity = this.f3909f;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) homeActivity.f1138y.a()).edit();
        c1 c1Var = homeActivity.f1137x;
        if (c1Var != null) {
            editorEdit.putString("TOOLS_ORDER", t2.j.A0(c1Var.f3664d, ",", null, null, x0.f3899f, 30)).apply();
        } else {
            g2.j.K0("homeAdapter");
            throw null;
        }
    }
}
