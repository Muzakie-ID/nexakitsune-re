package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class Clock$TickClock$$ExternalSyntheticBackport0 {
    public static /* synthetic */ long m(long j4, long j5) {
        long j6 = j4 % j5;
        if (j6 == 0) {
            return 0L;
        }
        return (((j4 ^ j5) >> 63) | 1) > 0 ? j6 : j6 + j5;
    }
}
