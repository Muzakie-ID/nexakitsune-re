package a;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.drawerlayout.widget.DrawerLayout;
import com.nexa_kitsune.DaftarProyekActivity;
import com.nexa_kitsune.HomeActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import top.niunaijun.blackbox.R;
import z0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t2.g f15b = new t2.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f16c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f17d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f18e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20g;

    public d0(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA;
        this.f14a = runnable;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            if (i4 >= 34) {
                int i5 = 0;
                int i6 = 1;
                onBackInvokedCallbackA = z.f78a.a(new u(this, i5), new u(this, i6), new v(this, i5), new v(this, i6));
            } else {
                onBackInvokedCallbackA = x.f73a.a(new v(this, 2));
            }
            this.f17d = onBackInvokedCallbackA;
        }
    }

    public final void a(androidx.lifecycle.u uVar, z0.d0 d0Var) {
        g2.j.q(uVar, "owner");
        g2.j.q(d0Var, "onBackPressedCallback");
        androidx.lifecycle.w wVarH = uVar.h();
        if (wVarH.f546d == androidx.lifecycle.m.f515c) {
            return;
        }
        d0Var.f65b.add(new a0(this, wVarH, d0Var));
        d();
        d0Var.f66c = new c0(0, this);
    }

    public final void b() {
        Object objPrevious;
        t tVar = this.f16c;
        if (tVar == null) {
            t2.g gVar = this.f15b;
            gVar.getClass();
            ListIterator listIterator = gVar.listIterator(gVar.f4567e);
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((t) objPrevious).f64a);
            tVar = (t) objPrevious;
        }
        this.f16c = null;
        if (tVar == null) {
            Runnable runnable = this.f14a;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        z0.d0 d0Var = (z0.d0) tVar;
        int i4 = d0Var.f5088d;
        Object obj = d0Var.f5089e;
        switch (i4) {
            case 0:
                j0 j0Var = (j0) obj;
                j0Var.x(true);
                if (j0Var.f5129h.f64a) {
                    j0Var.K();
                    return;
                } else {
                    j0Var.f5128g.b();
                    return;
                }
            case 1:
                DaftarProyekActivity daftarProyekActivity = (DaftarProyekActivity) obj;
                Intent intent = new Intent(daftarProyekActivity, (Class<?>) HomeActivity.class);
                intent.putExtra("KODE_RAHASIA", "JALUR_KHUSUS_DAFTAR_PROYEK");
                intent.setFlags(335544320);
                daftarProyekActivity.startActivity(intent);
                daftarProyekActivity.finish();
                return;
            default:
                HomeActivity homeActivity = (HomeActivity) obj;
                DrawerLayout drawerLayout = (DrawerLayout) homeActivity.findViewById(R.id.drawerLayout);
                View viewD = drawerLayout.d(8388613);
                if (viewD == null || !DrawerLayout.l(viewD)) {
                    if (System.currentTimeMillis() - homeActivity.f1139z < 2000) {
                        homeActivity.finishAffinity();
                        return;
                    } else {
                        homeActivity.f1139z = System.currentTimeMillis();
                        Toast.makeText(homeActivity, "Tekan lagi untuk keluar", 0).show();
                        return;
                    }
                }
                View viewD2 = drawerLayout.d(8388613);
                if (viewD2 != null) {
                    drawerLayout.b(viewD2);
                    return;
                } else {
                    throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.i(8388613));
                }
        }
    }

    public final void c(boolean z3) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f18e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f17d) == null) {
            return;
        }
        x xVar = x.f73a;
        if (z3 && !this.f19f) {
            xVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f19f = true;
        } else {
            if (z3 || !this.f19f) {
                return;
            }
            xVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f19f = false;
        }
    }

    public final void d() {
        boolean z3 = this.f20g;
        t2.g gVar = this.f15b;
        boolean z4 = false;
        if (!(gVar instanceof Collection) || !gVar.isEmpty()) {
            Iterator it = gVar.iterator();
            while (it.hasNext()) {
                if (((t) it.next()).f64a) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f20g = z4;
        if (z4 == z3 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c(z4);
    }
}
