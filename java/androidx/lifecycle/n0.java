package androidx.lifecycle;

import android.content.SharedPreferences;
import com.nexa_kitsune.HomeActivity;
import com.nexa_kitsune.SettingsActivity;
import com.nexa_kitsune.WelcomeActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(u0 u0Var, int i4) {
        super(0);
        this.f525d = i4;
        this.f526e = u0Var;
    }

    @Override // c3.a
    public final Object a() {
        switch (this.f525d) {
            case 0:
                u0 u0Var = this.f526e;
                g2.j.q(u0Var, "<this>");
                return (p0) new f.c(u0Var, new g2.e(1)).h(p0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
            case 1:
                return d();
            case 2:
                return d();
            default:
                return d();
        }
    }

    public final SharedPreferences d() {
        int i4 = this.f525d;
        u0 u0Var = this.f526e;
        switch (i4) {
            case 1:
                return ((HomeActivity) u0Var).getSharedPreferences("NexaPrefs", 0);
            case 2:
                return ((SettingsActivity) u0Var).getSharedPreferences("NexaPrefs", 0);
            default:
                return ((WelcomeActivity) u0Var).getSharedPreferences("NexaLicensePrefs", 0);
        }
    }
}
