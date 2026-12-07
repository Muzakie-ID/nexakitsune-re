package u0;

import a.k;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s0.e f4658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f4659h = new k(6, this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f4660i;

    public f(DrawerLayout drawerLayout, int i4) {
        this.f4660i = drawerLayout;
        this.f4657f = i4;
    }

    @Override // g2.j
    public final boolean L0(View view, int i4) {
        DrawerLayout drawerLayout = this.f4660i;
        drawerLayout.getClass();
        return DrawerLayout.m(view) && drawerLayout.a(view, this.f4657f) && drawerLayout.g(view) == 0;
    }

    @Override // g2.j
    public final int S(View view) {
        this.f4660i.getClass();
        if (DrawerLayout.m(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // g2.j
    public final void h0(int i4, int i5) {
        int i6 = i4 & 1;
        DrawerLayout drawerLayout = this.f4660i;
        View viewD = i6 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null || drawerLayout.g(viewD) != 0) {
            return;
        }
        this.f4658g.b(viewD, i5);
    }

    @Override // g2.j
    public final void i0() {
        this.f4660i.postDelayed(this.f4659h, 160L);
    }

    @Override // g2.j
    public final void p0(View view, int i4) {
        ((d) view.getLayoutParams()).f4650c = false;
        int i5 = this.f4657f == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.f4660i;
        View viewD = drawerLayout.d(i5);
        if (viewD != null) {
            drawerLayout.b(viewD);
        }
    }

    @Override // g2.j
    public final void q0(int i4) {
        this.f4660i.s(this.f4658g.f4393t, i4);
    }

    @Override // g2.j
    public final int r(View view, int i4) {
        DrawerLayout drawerLayout = this.f4660i;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i4, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i4, width));
    }

    @Override // g2.j
    public final void r0(View view, int i4, int i5) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f4660i;
        float width2 = (drawerLayout.a(view, 3) ? i4 + width : drawerLayout.getWidth() - i4) / width;
        drawerLayout.p(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // g2.j
    public final int s(View view, int i4) {
        return view.getTop();
    }

    @Override // g2.j
    public final void s0(View view, float f4, float f5) {
        int i4;
        DrawerLayout drawerLayout = this.f4660i;
        drawerLayout.getClass();
        float f6 = ((d) view.getLayoutParams()).f4649b;
        int width = view.getWidth();
        if (drawerLayout.a(view, 3)) {
            i4 = (f4 > 0.0f || (f4 == 0.0f && f6 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f4 < 0.0f || (f4 == 0.0f && f6 > 0.5f)) {
                width2 -= width;
            }
            i4 = width2;
        }
        this.f4658g.q(i4, view.getTop());
        drawerLayout.invalidate();
    }
}
