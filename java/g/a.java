package g;

import android.graphics.drawable.Animatable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Animatable f1936g;

    public /* synthetic */ a(Animatable animatable, int i4) {
        this.f1935f = i4;
        this.f1936g = animatable;
    }

    @Override // g2.j
    public final void H0() {
        int i4 = this.f1935f;
        Animatable animatable = this.f1936g;
        switch (i4) {
            case 0:
                animatable.start();
                break;
            default:
                ((k1.e) animatable).start();
                break;
        }
    }

    @Override // g2.j
    public final void I0() {
        int i4 = this.f1935f;
        Animatable animatable = this.f1936g;
        switch (i4) {
            case 0:
                animatable.stop();
                break;
            default:
                ((k1.e) animatable).stop();
                break;
        }
    }
}
