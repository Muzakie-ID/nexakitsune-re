package p2;

import com.nexa_kitsune.amTcc.AmActivity;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4037e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(AmActivity amActivity, int i4) {
        super(0);
        this.f4036d = i4;
        this.f4037e = amActivity;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f4036d) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                break;
        }
        return d();
    }

    public final Integer d() {
        int i4 = this.f4036d;
        AmActivity amActivity = this.f4037e;
        switch (i4) {
            case 0:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("accent", "color", amActivity.getPackageName()), amActivity.getTheme()));
            case 1:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("border", "color", amActivity.getPackageName()), amActivity.getTheme()));
            case 2:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("surface_variant", "color", amActivity.getPackageName()), amActivity.getTheme()));
            case 3:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("error", "color", amActivity.getPackageName()), amActivity.getTheme()));
            case 4:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("surface", "color", amActivity.getPackageName()), amActivity.getTheme()));
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("text_primary", "color", amActivity.getPackageName()), amActivity.getTheme()));
            default:
                g2.j.q(amActivity, "ctx");
                return Integer.valueOf(amActivity.getResources().getColor(amActivity.getResources().getIdentifier("text_secondary", "color", amActivity.getPackageName()), amActivity.getTheme()));
        }
    }
}
