package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public interface Temporal extends TemporalAccessor {

    /* JADX INFO: renamed from: j$.time.temporal.Temporal$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        public static Temporal $default$minus(Temporal temporal, long j4, TemporalUnit temporalUnit) {
            long j5;
            if (j4 == Long.MIN_VALUE) {
                temporal = temporal.plus(Long.MAX_VALUE, temporalUnit);
                j5 = 1;
            } else {
                j5 = -j4;
            }
            return temporal.plus(j5, temporalUnit);
        }
    }

    Temporal minus(long j4, TemporalUnit temporalUnit);

    Temporal plus(long j4, TemporalUnit temporalUnit);

    Temporal with(TemporalAdjuster temporalAdjuster);

    Temporal with(TemporalField temporalField, long j4);
}
