package p2;

import com.nexa_kitsune.amTcc.AmProjectActivity;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class t extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4138e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(AmProjectActivity amProjectActivity, int i4) {
        super(0);
        this.f4137d = i4;
        this.f4138e = amProjectActivity;
    }

    @Override // c3.a
    public final Object a() {
        int i4 = this.f4137d;
        AmProjectActivity amProjectActivity = this.f4138e;
        int i5 = 0;
        switch (i4) {
            case 0:
                return d();
            case 1:
                return d();
            case 2:
                return d();
            case 3:
                return d();
            case 4:
                return d();
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return d();
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return d();
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return d();
            case 8:
                return d();
            case 9:
                return e2.a.K(new w(new a0(amProjectActivity, i5)), new v("intensitas_buram_xy", "Motion blur XY"), new v("intensitas_buram_putar", "Rotation blur"), new v("intensitas_gelombang", "Wave intensity"), new u("media_trek_utama", "Main track media", "Photo or video that replaces the main track.", "Default (mentahan.mp4)"), new u("media_akhiran", "Ending media", "Photo or video that replaces the ending slot.", "Default (Vec_placeholder.png)"));
            default:
                return amProjectActivity.getSharedPreferences("am_pref_galeri", 0);
        }
    }

    public final Integer d() {
        int i4 = this.f4137d;
        AmProjectActivity amProjectActivity = this.f4138e;
        switch (i4) {
            case 0:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("accent", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case 1:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("border", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case 2:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("surface_variant", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case 3:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("error", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case 4:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("surface", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("success", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("text_primary", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("text_secondary", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
            default:
                g2.j.q(amProjectActivity, "ctx");
                return Integer.valueOf(amProjectActivity.getResources().getColor(amProjectActivity.getResources().getIdentifier("warn", "color", amProjectActivity.getPackageName()), amProjectActivity.getTheme()));
        }
    }
}
