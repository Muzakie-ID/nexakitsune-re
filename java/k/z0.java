package k;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f3000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Typeface f3001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3002e;

    public z0(TextView textView, Typeface typeface, int i4) {
        this.f3000c = textView;
        this.f3001d = typeface;
        this.f3002e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3000c.setTypeface(this.f3001d, this.f3002e);
    }
}
