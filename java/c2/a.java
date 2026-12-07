package c2;

import android.R;
import android.content.res.ColorStateList;
import k.i0;
import o0.b;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f757g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f759f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f758e == null) {
            int iX = e2.a.x(this, top.niunaijun.blackbox.R.attr.colorControlActivated);
            int iX2 = e2.a.x(this, top.niunaijun.blackbox.R.attr.colorOnSurface);
            int iX3 = e2.a.x(this, top.niunaijun.blackbox.R.attr.colorSurface);
            this.f758e = new ColorStateList(f757g, new int[]{e2.a.I(1.0f, iX3, iX), e2.a.I(0.54f, iX3, iX2), e2.a.I(0.38f, iX3, iX2), e2.a.I(0.38f, iX3, iX2)});
        }
        return this.f758e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f759f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.f759f = z3;
        if (z3) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }
}
