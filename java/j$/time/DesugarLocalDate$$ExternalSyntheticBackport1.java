package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class DesugarLocalDate$$ExternalSyntheticBackport1 {
    public static /* synthetic */ long m(long j4, long j5) {
        long j6 = j4 / j5;
        return (j4 - (j5 * j6) != 0 && (((j4 ^ j5) >> 63) | 1) < 0) ? j6 - 1 : j6;
    }
}
