package j$.time.chrono;

import j$.time.Clock$TickClock$$ExternalSyntheticBackport0;
import j$.time.DesugarLocalDate$$ExternalSyntheticBackport1;
import j$.time.LocalTime;
import j$.time.Period$$ExternalSyntheticBackport3;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAdjuster;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalUnit;
import j$.time.temporal.UnsupportedTemporalTypeException;
import j$.time.temporal.ValueRange;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes2.dex */
public final class HijrahDate extends ChronoLocalDateImpl implements ChronoLocalDate, Serializable {
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient HijrahChronology chrono;
    private final transient int dayOfMonth;
    private final transient int monthOfYear;
    private final transient int prolepticYear;

    /* JADX INFO: renamed from: j$.time.chrono.HijrahDate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$time$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$java$time$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.DAY_OF_WEEK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.EPOCH_DAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MONTH_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.PROLEPTIC_MONTH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ERA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private HijrahDate(HijrahChronology hijrahChronology, int i4, int i5, int i6) {
        hijrahChronology.getEpochDay(i4, i5, i6);
        this.chrono = hijrahChronology;
        this.prolepticYear = i4;
        this.monthOfYear = i5;
        this.dayOfMonth = i6;
    }

    private HijrahDate(HijrahChronology hijrahChronology, long j4) {
        int[] hijrahDateInfo = hijrahChronology.getHijrahDateInfo((int) j4);
        this.chrono = hijrahChronology;
        this.prolepticYear = hijrahDateInfo[0];
        this.monthOfYear = hijrahDateInfo[1];
        this.dayOfMonth = hijrahDateInfo[2];
    }

    private int getDayOfWeek() {
        return HijrahDate$$ExternalSyntheticBackport0.m(toEpochDay() + 3, 7) + 1;
    }

    private int getDayOfYear() {
        return this.chrono.getDayOfYear(this.prolepticYear, this.monthOfYear) + this.dayOfMonth;
    }

    private int getEraValue() {
        return this.prolepticYear > 1 ? 1 : 0;
    }

    private long getProlepticMonth() {
        return ((((long) this.prolepticYear) * 12) + ((long) this.monthOfYear)) - 1;
    }

    static HijrahDate of(HijrahChronology hijrahChronology, int i4, int i5, int i6) {
        return new HijrahDate(hijrahChronology, i4, i5, i6);
    }

    static HijrahDate ofEpochDay(HijrahChronology hijrahChronology, long j4) {
        return new HijrahDate(hijrahChronology, j4);
    }

    static HijrahDate readExternal(ObjectInput objectInput) {
        return ((HijrahChronology) objectInput.readObject()).date(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private HijrahDate resolvePreviousValid(int i4, int i5, int i6) {
        int monthLength = this.chrono.getMonthLength(i4, i5);
        if (i6 > monthLength) {
            i6 = monthLength;
        }
        return of(this.chrono, i4, i5, i6);
    }

    private Object writeReplace() {
        return new Ser((byte) 6, this);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HijrahDate)) {
            return false;
        }
        HijrahDate hijrahDate = (HijrahDate) obj;
        return this.prolepticYear == hijrahDate.prolepticYear && this.monthOfYear == hijrahDate.monthOfYear && this.dayOfMonth == hijrahDate.dayOfMonth && getChronology().equals(hijrahDate.getChronology());
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public HijrahChronology getChronology() {
        return this.chrono;
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl
    public HijrahEra getEra() {
        return HijrahEra.AH;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        int dayOfYear;
        int dayOfYear2;
        int dayOfYear3;
        int i4;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                dayOfYear = this.dayOfMonth;
                return dayOfYear;
            case 2:
                dayOfYear = getDayOfYear();
                return dayOfYear;
            case 3:
                dayOfYear2 = this.dayOfMonth;
                i4 = (dayOfYear2 - 1) / 7;
                dayOfYear = i4 + 1;
                return dayOfYear;
            case 4:
                dayOfYear = getDayOfWeek();
                return dayOfYear;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                dayOfYear3 = this.dayOfMonth;
                i4 = (dayOfYear3 - 1) % 7;
                dayOfYear = i4 + 1;
                return dayOfYear;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                dayOfYear3 = getDayOfYear();
                i4 = (dayOfYear3 - 1) % 7;
                dayOfYear = i4 + 1;
                return dayOfYear;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return toEpochDay();
            case 8:
                dayOfYear2 = getDayOfYear();
                i4 = (dayOfYear2 - 1) / 7;
                dayOfYear = i4 + 1;
                return dayOfYear;
            case 9:
                dayOfYear = this.monthOfYear;
                return dayOfYear;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return getProlepticMonth();
            case 11:
            case 12:
                dayOfYear = this.prolepticYear;
                return dayOfYear;
            case 13:
                dayOfYear = getEraValue();
                return dayOfYear;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i4 = this.prolepticYear;
        int i5 = this.monthOfYear;
        int i6 = this.dayOfMonth;
        return (((i4 << 11) + (i5 << 6)) + i6) ^ (getChronology().getId().hashCode() ^ (i4 & (-2048)));
    }

    public int lengthOfMonth() {
        return this.chrono.getMonthLength(this.prolepticYear, this.monthOfYear);
    }

    public int lengthOfYear() {
        return this.chrono.getYearLength(this.prolepticYear);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.temporal.Temporal
    public HijrahDate minus(long j4, TemporalUnit temporalUnit) {
        return (HijrahDate) super.minus(j4, temporalUnit);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.temporal.Temporal
    public HijrahDate plus(long j4, TemporalUnit temporalUnit) {
        return (HijrahDate) super.plus(j4, temporalUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusDays(long j4) {
        return new HijrahDate(this.chrono, toEpochDay() + j4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusMonths(long j4) {
        if (j4 == 0) {
            return this;
        }
        long j5 = (((long) this.prolepticYear) * 12) + ((long) (this.monthOfYear - 1)) + j4;
        return resolvePreviousValid(this.chrono.checkValidYear(DesugarLocalDate$$ExternalSyntheticBackport1.m(j5, 12L)), ((int) Clock$TickClock$$ExternalSyntheticBackport0.m(j5, 12L)) + 1, this.dayOfMonth);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusYears(long j4) {
        return j4 == 0 ? this : resolvePreviousValid(Period$$ExternalSyntheticBackport3.m(this.prolepticYear, (int) j4), this.monthOfYear, this.dayOfMonth);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (!isSupported(temporalField)) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i4 = AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[chronoField.ordinal()];
        if (i4 == 1) {
            return ValueRange.of(1L, lengthOfMonth());
        }
        if (i4 != 2) {
            return i4 != 3 ? getChronology().range(chronoField) : ValueRange.of(1L, 5L);
        }
        return ValueRange.of(1L, lengthOfYear());
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        return this.chrono.getEpochDay(this.prolepticYear, this.monthOfYear, this.dayOfMonth);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.chrono.ChronoLocalDate
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.temporal.Temporal
    public HijrahDate with(TemporalAdjuster temporalAdjuster) {
        return (HijrahDate) super.with(temporalAdjuster);
    }

    @Override // j$.time.chrono.ChronoLocalDateImpl, j$.time.temporal.Temporal
    public HijrahDate with(TemporalField temporalField, long j4) {
        if (!(temporalField instanceof ChronoField)) {
            return (HijrahDate) super.with(temporalField, j4);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        this.chrono.range(chronoField).checkValidValue(j4, chronoField);
        int i4 = (int) j4;
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[chronoField.ordinal()]) {
            case 1:
                return resolvePreviousValid(this.prolepticYear, this.monthOfYear, i4);
            case 2:
                return plusDays(Math.min(i4, lengthOfYear()) - getDayOfYear());
            case 3:
                return plusDays((j4 - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return plusDays(j4 - ((long) getDayOfWeek()));
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return plusDays(j4 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return plusDays(j4 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return new HijrahDate(this.chrono, j4);
            case 8:
                return plusDays((j4 - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return resolvePreviousValid(this.prolepticYear, i4, this.dayOfMonth);
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return plusMonths(j4 - getProlepticMonth());
            case 11:
                if (this.prolepticYear < 1) {
                    i4 = 1 - i4;
                }
                return resolvePreviousValid(i4, this.monthOfYear, this.dayOfMonth);
            case 12:
                return resolvePreviousValid(i4, this.monthOfYear, this.dayOfMonth);
            case 13:
                return resolvePreviousValid(1 - this.prolepticYear, this.monthOfYear, this.dayOfMonth);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(getChronology());
        objectOutput.writeInt(get(ChronoField.YEAR));
        objectOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        objectOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }
}
