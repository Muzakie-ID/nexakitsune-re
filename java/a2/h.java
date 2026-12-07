package a2;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f162d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f169k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f163e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f164f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f165g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f166h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f167i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f168j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f170l = null;

    public h(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f159a = charSequence;
        this.f160b = textPaint;
        this.f161c = i4;
        this.f162d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f159a == null) {
            this.f159a = "";
        }
        int iMax = Math.max(0, this.f161c);
        CharSequence charSequenceEllipsize = this.f159a;
        int i4 = this.f164f;
        TextPaint textPaint = this.f160b;
        if (i4 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f170l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f162d);
        this.f162d = iMin;
        if (this.f169k && this.f164f == 1) {
            this.f163e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f163e);
        builderObtain.setIncludePad(this.f168j);
        builderObtain.setTextDirection(this.f169k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f170l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f164f);
        float f4 = this.f165g;
        if (f4 != 0.0f || this.f166h != 1.0f) {
            builderObtain.setLineSpacing(f4, this.f166h);
        }
        if (this.f164f > 1) {
            builderObtain.setHyphenationFrequency(this.f167i);
        }
        return builderObtain.build();
    }
}
