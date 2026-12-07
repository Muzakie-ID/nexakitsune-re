package h2;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SideSheetBehavior f2174g;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i4) {
        this.f2173f = i4;
        this.f2174g = sideSheetBehavior;
    }

    public final float P0(int i4) {
        switch (this.f2173f) {
            case 0:
                float fR0 = R0();
                return (i4 - fR0) / (Q0() - fR0);
            default:
                float fR1 = R0();
                return (fR1 - i4) / (fR1 - Q0());
        }
    }

    public final int Q0() {
        int i4 = this.f2173f;
        SideSheetBehavior sideSheetBehavior = this.f2174g;
        switch (i4) {
            case 0:
                return Math.max(0, sideSheetBehavior.f973n + sideSheetBehavior.f974o);
            default:
                return Math.max(0, (R0() - sideSheetBehavior.f971l) - sideSheetBehavior.f974o);
        }
    }

    public final int R0() {
        int i4 = this.f2173f;
        SideSheetBehavior sideSheetBehavior = this.f2174g;
        switch (i4) {
            case 0:
                return (-sideSheetBehavior.f971l) - sideSheetBehavior.f974o;
            default:
                return sideSheetBehavior.f972m;
        }
    }

    public final boolean S0(float f4) {
        switch (this.f2173f) {
            case 0:
                return f4 > 0.0f;
            default:
                return f4 < 0.0f;
        }
    }

    public final boolean T0(View view) {
        switch (this.f2173f) {
            case 0:
                return view.getRight() < (Q0() - R0()) / 2;
            default:
                return view.getLeft() > (Q0() + R0()) / 2;
        }
    }

    public final boolean U0(float f4, float f5) {
        int i4 = this.f2173f;
        SideSheetBehavior sideSheetBehavior = this.f2174g;
        switch (i4) {
            case 0:
                if (Math.abs(f4) <= Math.abs(f5)) {
                    return false;
                }
                float fAbs = Math.abs(f4);
                sideSheetBehavior.getClass();
                return fAbs > ((float) 500);
            default:
                if (Math.abs(f4) <= Math.abs(f5)) {
                    return false;
                }
                float fAbs2 = Math.abs(f4);
                sideSheetBehavior.getClass();
                return fAbs2 > ((float) 500);
        }
    }

    public final boolean V0(View view, float f4) {
        int i4 = this.f2173f;
        SideSheetBehavior sideSheetBehavior = this.f2174g;
        switch (i4) {
            case 0:
                return Math.abs((f4 * sideSheetBehavior.f970k) + ((float) view.getLeft())) > 0.5f;
            default:
                return Math.abs((f4 * sideSheetBehavior.f970k) + ((float) view.getRight())) > 0.5f;
        }
    }
}
