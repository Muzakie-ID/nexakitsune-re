package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.IsoChronology;
import j$.time.temporal.ChronoField;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalAdjuster;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQueries;
import j$.time.temporal.TemporalQuery;
import j$.time.temporal.TemporalUnit;
import j$.time.temporal.UnsupportedTemporalTypeException;
import j$.time.temporal.ValueRange;
import j$.util.Objects;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDate implements Temporal, TemporalAdjuster, ChronoLocalDate, Serializable {
    private static final long serialVersionUID = 2942565459149668126L;
    private final short day;
    private final short month;
    private final int year;
    public static final LocalDate MIN = of(-999999999, 1, 1);
    public static final LocalDate MAX = of(999999999, 12, 31);
    public static final LocalDate EPOCH = of(1970, 1, 1);

    /* JADX INFO: renamed from: j$.time.LocalDate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$time$temporal$ChronoField;
        static final /* synthetic */ int[] $SwitchMap$java$time$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$java$time$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.CENTURIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.MILLENNIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.ERAS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$java$time$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.DAY_OF_WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.EPOCH_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MONTH_OF_YEAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.PROLEPTIC_MONTH.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.ERA.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    private LocalDate(int i4, int i5, int i6) {
        this.year = i4;
        this.month = (short) i5;
        this.day = (short) i6;
    }

    private static LocalDate create(int i4, int i5, int i6) {
        int i7 = 28;
        if (i6 > 28) {
            if (i5 != 2) {
                i7 = (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) ? 30 : 31;
            } else if (IsoChronology.INSTANCE.isLeapYear(i4)) {
                i7 = 29;
            }
            if (i6 > i7) {
                if (i6 == 29) {
                    throw new DateTimeException("Invalid date 'February 29' as '" + i4 + "' is not a leap year");
                }
                throw new DateTimeException("Invalid date '" + Month.of(i5).name() + " " + i6 + "'");
            }
        }
        return new LocalDate(i4, i5, i6);
    }

    public static LocalDate from(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.query(TemporalQueries.localDate());
        if (localDate != null) {
            return localDate;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private int get0(TemporalField temporalField) {
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.day;
            case 2:
                return getDayOfYear();
            case 3:
                return ((this.day - 1) / 7) + 1;
            case 4:
                int i4 = this.year;
                return i4 >= 1 ? i4 : 1 - i4;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return getDayOfWeek().getValue();
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return ((this.day - 1) % 7) + 1;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return ((getDayOfYear() - 1) % 7) + 1;
            case 8:
                throw new UnsupportedTemporalTypeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((getDayOfYear() - 1) / 7) + 1;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return this.month;
            case 11:
                throw new UnsupportedTemporalTypeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.year;
            case 13:
                return this.year >= 1 ? 1 : 0;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    private long getProlepticMonth() {
        return ((((long) this.year) * 12) + ((long) this.month)) - 1;
    }

    public static LocalDate of(int i4, int i5, int i6) {
        ChronoField.YEAR.checkValidValue(i4);
        ChronoField.MONTH_OF_YEAR.checkValidValue(i5);
        ChronoField.DAY_OF_MONTH.checkValidValue(i6);
        return create(i4, i5, i6);
    }

    public static LocalDate of(int i4, Month month, int i5) {
        ChronoField.YEAR.checkValidValue(i4);
        Objects.requireNonNull(month, "month");
        ChronoField.DAY_OF_MONTH.checkValidValue(i5);
        return create(i4, month.getValue(), i5);
    }

    public static LocalDate ofEpochDay(long j4) {
        long j5;
        ChronoField.EPOCH_DAY.checkValidValue(j4);
        long j6 = 719468 + j4;
        if (j6 < 0) {
            long j7 = ((j4 + 719469) / 146097) - 1;
            j5 = j7 * 400;
            j6 += (-j7) * 146097;
        } else {
            j5 = 0;
        }
        long j8 = ((j6 * 400) + 591) / 146097;
        long j9 = j6 - ((((j8 * 365) + (j8 / 4)) - (j8 / 100)) + (j8 / 400));
        if (j9 < 0) {
            j8--;
            j9 = j6 - ((((365 * j8) + (j8 / 4)) - (j8 / 100)) + (j8 / 400));
        }
        int i4 = (int) j9;
        int i5 = ((i4 * 5) + 2) / 153;
        return new LocalDate(ChronoField.YEAR.checkValidIntValue(j8 + j5 + ((long) (i5 / 10))), ((i5 + 2) % 12) + 1, (i4 - (((i5 * 306) + 5) / 10)) + 1);
    }

    public static LocalDate ofYearDay(int i4, int i5) {
        long j4 = i4;
        ChronoField.YEAR.checkValidValue(j4);
        ChronoField.DAY_OF_YEAR.checkValidValue(i5);
        boolean zIsLeapYear = IsoChronology.INSTANCE.isLeapYear(j4);
        if (i5 != 366 || zIsLeapYear) {
            Month monthOf = Month.of(((i5 - 1) / 31) + 1);
            if (i5 > (monthOf.firstDayOfYear(zIsLeapYear) + monthOf.length(zIsLeapYear)) - 1) {
                monthOf = monthOf.plus(1L);
            }
            return new LocalDate(i4, monthOf.getValue(), (i5 - monthOf.firstDayOfYear(zIsLeapYear)) + 1);
        }
        throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i4 + "' is not a leap year");
    }

    static LocalDate readExternal(DataInput dataInput) {
        return of(dataInput.readInt(), dataInput.readByte(), dataInput.readByte());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static LocalDate resolvePreviousValid(int i4, int i5, int i6) {
        int i7;
        if (i5 != 2) {
            if (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) {
                i7 = 30;
            }
            return new LocalDate(i4, i5, i6);
        }
        i7 = IsoChronology.INSTANCE.isLeapYear((long) i4) ? 29 : 28;
        i6 = Math.min(i6, i7);
        return new LocalDate(i4, i5, i6);
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    @Override // j$.time.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.EPOCH_DAY, toEpochDay());
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public LocalDateTime atTime(LocalTime localTime) {
        return LocalDateTime.of(this, localTime);
    }

    @Override // java.lang.Comparable
    public int compareTo(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? compareTo0((LocalDate) chronoLocalDate) : ChronoLocalDate.CC.$default$compareTo((ChronoLocalDate) this, chronoLocalDate);
    }

    int compareTo0(LocalDate localDate) {
        int i4 = this.year - localDate.year;
        if (i4 != 0) {
            return i4;
        }
        int i5 = this.month - localDate.month;
        return i5 == 0 ? this.day - localDate.day : i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && compareTo0((LocalDate) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? get0(temporalField) : TemporalAccessor.CC.$default$get(this, temporalField);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public IsoChronology getChronology() {
        return IsoChronology.INSTANCE;
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.of(LocalDate$$ExternalSyntheticBackport0.m(toEpochDay() + 3, 7) + 1);
    }

    public int getDayOfYear() {
        return (getMonth().firstDayOfYear(isLeapYear()) + this.day) - 1;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        if (temporalField == ChronoField.EPOCH_DAY) {
            return toEpochDay();
        }
        return temporalField == ChronoField.PROLEPTIC_MONTH ? getProlepticMonth() : get0(temporalField);
    }

    public Month getMonth() {
        return Month.of(this.month);
    }

    public int getMonthValue() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i4 = this.year;
        return (((i4 << 11) + (this.month << 6)) + this.day) ^ (i4 & (-2048));
    }

    public boolean isBefore(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return compareTo0((LocalDate) chronoLocalDate) < 0;
        }
        return ChronoLocalDate.CC.$default$isBefore(this, chronoLocalDate);
    }

    public boolean isLeapYear() {
        return IsoChronology.INSTANCE.isLeapYear(this.year);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return ChronoLocalDate.CC.$default$isSupported(this, temporalField);
    }

    public int lengthOfMonth() {
        short s3 = this.month;
        if (s3 != 2) {
            return (s3 == 4 || s3 == 6 || s3 == 9 || s3 == 11) ? 30 : 31;
        }
        return isLeapYear() ? 29 : 28;
    }

    public int lengthOfYear() {
        return isLeapYear() ? 366 : 365;
    }

    @Override // j$.time.temporal.Temporal
    public LocalDate minus(long j4, TemporalUnit temporalUnit) {
        return j4 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j4, temporalUnit);
    }

    public LocalDate minusYears(long j4) {
        return j4 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j4);
    }

    @Override // j$.time.temporal.Temporal
    public LocalDate plus(long j4, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDate) temporalUnit.addTo(this, j4);
        }
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusDays(j4);
            case 2:
                return plusWeeks(j4);
            case 3:
                return plusMonths(j4);
            case 4:
                return plusYears(j4);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return plusYears(Duration$$ExternalSyntheticBackport0.m(j4, 10));
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return plusYears(Duration$$ExternalSyntheticBackport0.m(j4, 100));
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return plusYears(Duration$$ExternalSyntheticBackport0.m(j4, 1000));
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return with((TemporalField) chronoField, Clock$OffsetClock$$ExternalSyntheticBackport0.m(getLong(chronoField), j4));
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    public LocalDate plusDays(long j4) {
        if (j4 == 0) {
            return this;
        }
        long j5 = ((long) this.day) + j4;
        if (j5 > 0) {
            if (j5 <= 28) {
                return new LocalDate(this.year, this.month, (int) j5);
            }
            if (j5 <= 59) {
                long jLengthOfMonth = lengthOfMonth();
                if (j5 <= jLengthOfMonth) {
                    return new LocalDate(this.year, this.month, (int) j5);
                }
                short s3 = this.month;
                if (s3 < 12) {
                    return new LocalDate(this.year, s3 + 1, (int) (j5 - jLengthOfMonth));
                }
                ChronoField.YEAR.checkValidValue(this.year + 1);
                return new LocalDate(this.year + 1, 1, (int) (j5 - jLengthOfMonth));
            }
        }
        return ofEpochDay(Clock$OffsetClock$$ExternalSyntheticBackport0.m(toEpochDay(), j4));
    }

    public LocalDate plusMonths(long j4) {
        if (j4 == 0) {
            return this;
        }
        long j5 = (((long) this.year) * 12) + ((long) (this.month - 1)) + j4;
        return resolvePreviousValid(ChronoField.YEAR.checkValidIntValue(DesugarLocalDate$$ExternalSyntheticBackport1.m(j5, 12)), LocalDate$$ExternalSyntheticBackport7.m(j5, 12) + 1, this.day);
    }

    public LocalDate plusWeeks(long j4) {
        return plusDays(Duration$$ExternalSyntheticBackport0.m(j4, 7));
    }

    public LocalDate plusYears(long j4) {
        return j4 == 0 ? this : resolvePreviousValid(ChronoField.YEAR.checkValidIntValue(((long) this.year) + j4), this.month, this.day);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public Object query(TemporalQuery temporalQuery) {
        return temporalQuery == TemporalQueries.localDate() ? this : ChronoLocalDate.CC.$default$query(this, temporalQuery);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        int iLengthOfMonth;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (!chronoField.isDateBased()) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        int i4 = AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[chronoField.ordinal()];
        if (i4 == 1) {
            iLengthOfMonth = lengthOfMonth();
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    return ValueRange.of(1L, (getMonth() != Month.FEBRUARY || isLeapYear()) ? 5L : 4L);
                }
                if (i4 != 4) {
                    return temporalField.range();
                }
                return ValueRange.of(1L, getYear() <= 0 ? 1000000000L : 999999999L);
            }
            iLengthOfMonth = lengthOfYear();
        }
        return ValueRange.of(1L, iLengthOfMonth);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        long j4 = this.year;
        long j5 = this.month;
        long j6 = 365 * j4;
        long j7 = (j4 >= 0 ? j6 + (((3 + j4) / 4) - ((99 + j4) / 100)) + ((j4 + 399) / 400) : j6 - (((j4 / (-4)) - (j4 / (-100))) + (j4 / (-400)))) + (((367 * j5) - 362) / 12) + ((long) (this.day - 1));
        if (j5 > 2) {
            j7 = !isLeapYear() ? j7 - 2 : j7 - 1;
        }
        return j7 - 719528;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public String toString() {
        int i4;
        int i5 = this.year;
        short s3 = this.month;
        short s4 = this.day;
        int iAbs = Math.abs(i5);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs < 1000) {
            if (i5 < 0) {
                sb.append(i5 + BUserHandle.USER_NULL);
                i4 = 1;
            } else {
                sb.append(i5 + BUserHandle.AID_APP_START);
                i4 = 0;
            }
            sb.deleteCharAt(i4);
        } else {
            if (i5 > 9999) {
                sb.append('+');
            }
            sb.append(i5);
        }
        sb.append(s3 < 10 ? "-0" : "-");
        sb.append((int) s3);
        sb.append(s4 < 10 ? "-0" : "-");
        sb.append((int) s4);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public LocalDate with(TemporalAdjuster temporalAdjuster) {
        return temporalAdjuster instanceof LocalDate ? (LocalDate) temporalAdjuster : (LocalDate) temporalAdjuster.adjustInto(this);
    }

    @Override // j$.time.temporal.Temporal
    public LocalDate with(TemporalField temporalField, long j4) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalDate) temporalField.adjustInto(this, j4);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.checkValidValue(j4);
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[chronoField.ordinal()]) {
            case 1:
                return withDayOfMonth((int) j4);
            case 2:
                return withDayOfYear((int) j4);
            case 3:
                return plusWeeks(j4 - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.year < 1) {
                    j4 = 1 - j4;
                }
                return withYear((int) j4);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return plusDays(j4 - ((long) getDayOfWeek().getValue()));
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return plusDays(j4 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return plusDays(j4 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return ofEpochDay(j4);
            case 9:
                return plusWeeks(j4 - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR));
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return withMonth((int) j4);
            case 11:
                return plusMonths(j4 - getProlepticMonth());
            case 12:
                return withYear((int) j4);
            case 13:
                return getLong(ChronoField.ERA) == j4 ? this : withYear(1 - this.year);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public LocalDate withDayOfMonth(int i4) {
        return this.day == i4 ? this : of(this.year, this.month, i4);
    }

    public LocalDate withDayOfYear(int i4) {
        return getDayOfYear() == i4 ? this : ofYearDay(this.year, i4);
    }

    public LocalDate withMonth(int i4) {
        if (this.month == i4) {
            return this;
        }
        ChronoField.MONTH_OF_YEAR.checkValidValue(i4);
        return resolvePreviousValid(this.year, i4, this.day);
    }

    public LocalDate withYear(int i4) {
        if (this.year == i4) {
            return this;
        }
        ChronoField.YEAR.checkValidValue(i4);
        return resolvePreviousValid(i4, this.month, this.day);
    }

    void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.year);
        dataOutput.writeByte(this.month);
        dataOutput.writeByte(this.day);
    }
}
