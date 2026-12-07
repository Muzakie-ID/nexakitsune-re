package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class Clock$OffsetClock$$ExternalSyntheticBackport0 {
    public static /* synthetic */ long m(long j4, long j5) {
        long j6 = j4 + j5;
        if (((j5 ^ j4) < 0) || ((j4 ^ j6) >= 0)) {
            return j6;
        }
        throw new ArithmeticException();
    }
}
