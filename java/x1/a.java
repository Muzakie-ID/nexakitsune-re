package x1;

import android.content.Context;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4986f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4991e;

    public a(Context context) {
        boolean zD0 = e2.a.d0(context, R.attr.elevationOverlayEnabled, false);
        int iW = e2.a.w(context, R.attr.elevationOverlayColor, 0);
        int iW2 = e2.a.w(context, R.attr.elevationOverlayAccentColor, 0);
        int iW3 = e2.a.w(context, R.attr.colorSurface, 0);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.f4987a = zD0;
        this.f4988b = iW;
        this.f4989c = iW2;
        this.f4990d = iW3;
        this.f4991e = f4;
    }
}
