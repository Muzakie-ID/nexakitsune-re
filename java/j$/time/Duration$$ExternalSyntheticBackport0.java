package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class Duration$$ExternalSyntheticBackport0 {
    public static /* synthetic */ long m(long j4, long j5) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(~j5);
        if (iNumberOfLeadingZeros > 65) {
            return j4 * j5;
        }
        if (iNumberOfLeadingZeros >= 64) {
            if ((j5 != Long.MIN_VALUE) | (j4 >= 0)) {
                long j6 = j4 * j5;
                if (j4 == 0 || j6 / j4 == j5) {
                    return j6;
                }
            }
        }
        throw new ArithmeticException();
    }
}
