package j$.time.temporal;

import j$.time.DayOfWeek;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TemporalAdjusters {
    static /* synthetic */ Temporal lambda$nextOrSame$10(int i4, Temporal temporal) {
        int i5 = temporal.get(ChronoField.DAY_OF_WEEK);
        if (i5 == i4) {
            return temporal;
        }
        int i6 = i5 - i4;
        return temporal.plus(i6 >= 0 ? 7 - i6 : -i6, ChronoUnit.DAYS);
    }

    static /* synthetic */ Temporal lambda$previousOrSame$12(int i4, Temporal temporal) {
        int i5 = temporal.get(ChronoField.DAY_OF_WEEK);
        if (i5 == i4) {
            return temporal;
        }
        int i6 = i4 - i5;
        return temporal.minus(i6 >= 0 ? 7 - i6 : -i6, ChronoUnit.DAYS);
    }

    public static TemporalAdjuster nextOrSame(DayOfWeek dayOfWeek) {
        final int value = dayOfWeek.getValue();
        return new TemporalAdjuster() { // from class: j$.time.temporal.TemporalAdjusters$$ExternalSyntheticLambda11
            @Override // j$.time.temporal.TemporalAdjuster
            public final Temporal adjustInto(Temporal temporal) {
                return TemporalAdjusters.lambda$nextOrSame$10(value, temporal);
            }
        };
    }

    public static TemporalAdjuster previousOrSame(DayOfWeek dayOfWeek) {
        final int value = dayOfWeek.getValue();
        return new TemporalAdjuster() { // from class: j$.time.temporal.TemporalAdjusters$$ExternalSyntheticLambda3
            @Override // j$.time.temporal.TemporalAdjuster
            public final Temporal adjustInto(Temporal temporal) {
                return TemporalAdjusters.lambda$previousOrSame$12(value, temporal);
            }
        };
    }
}
