package a2;

import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f173c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d2.d f176f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f171a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u1.b f172b = new u1.b(1, this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f174d = true;

    public j(i iVar) {
        this.f175e = new WeakReference(null);
        this.f175e = new WeakReference(iVar);
    }

    public final float a(String str) {
        if (!this.f174d) {
            return this.f173c;
        }
        TextPaint textPaint = this.f171a;
        this.f173c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f174d = false;
        return this.f173c;
    }
}
