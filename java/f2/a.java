package f2;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f1923i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f1924j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1925k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f1926l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f1933g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f1934h;

    public a() {
        Paint paint = new Paint();
        this.f1934h = paint;
        this.f1927a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f1928b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f1929c = new Paint(paint2);
    }

    public final void a(int i4) {
        this.f1930d = d0.a.d(i4, 68);
        this.f1931e = d0.a.d(i4, 20);
        this.f1932f = d0.a.d(i4, 0);
        this.f1927a.setColor(this.f1930d);
    }
}
