package f;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static t0 f1513d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1516c;

    public final void a(long j4, double d4, double d5) {
        float f4 = (j4 - 946728000000L) / 8.64E7f;
        float f5 = (0.01720197f * f4) + 6.24006f;
        double d6 = f5;
        double dSin = (Math.sin(f5 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f5) * 3.4906598739326E-4d) + (Math.sin(d6) * 0.03341960161924362d) + d6 + 1.796593063d + 3.141592653589793d;
        double d7 = (-d5) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d6) * 0.0053d) + ((double) (Math.round(((double) (f4 - 9.0E-4f)) - d7) + 9.0E-4f)) + d7;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d8 = 0.01745329238474369d * d4;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d8))) / (Math.cos(dAsin) * Math.cos(d8));
        if (dSin3 >= 1.0d) {
            this.f1516c = 1;
            this.f1514a = -1L;
            this.f1515b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f1516c = 0;
                this.f1514a = -1L;
                this.f1515b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f1514a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f1515b = jRound;
            if (jRound >= j4 || this.f1514a <= j4) {
                this.f1516c = 1;
            } else {
                this.f1516c = 0;
            }
        }
    }
}
