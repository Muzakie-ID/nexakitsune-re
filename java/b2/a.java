package b2;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import g2.j;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a.b f640f;

    public a(View view) {
        this.f636b = view;
        Context context = view.getContext();
        this.f635a = j.B0(context, R.attr.motionEasingStandardDecelerateInterpolator, m0.a.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f637c = j.A0(context, R.attr.motionDurationMedium2, 300);
        this.f638d = j.A0(context, R.attr.motionDurationShort3, 150);
        this.f639e = j.A0(context, R.attr.motionDurationShort2, 100);
    }
}
