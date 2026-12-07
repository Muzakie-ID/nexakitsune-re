package j$.time;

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
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalTime implements Temporal, TemporalAdjuster, Comparable, Serializable {
    private static final LocalTime[] HOURS = new LocalTime[24];
    public static final LocalTime MAX;
    public static final LocalTime MIDNIGHT;
    public static final LocalTime MIN;
    public static final LocalTime NOON;
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte hour;
    private final byte minute;
    private final int nano;
    private final byte second;

    /* JADX INFO: renamed from: j$.time.LocalTime$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$time$temporal$ChronoField;
        static final /* synthetic */ int[] $SwitchMap$java$time$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$java$time$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoUnit[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$java$time$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.NANO_OF_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MICRO_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MICRO_OF_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MILLI_OF_SECOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MILLI_OF_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.SECOND_OF_MINUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.SECOND_OF_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MINUTE_OF_HOUR.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.MINUTE_OF_DAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.HOUR_OF_AMPM.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_AMPM.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.HOUR_OF_DAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_DAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$java$time$temporal$ChronoField[ChronoField.AMPM_OF_DAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    static {
        int i4 = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i4 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                NOON = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, 999999999);
                return;
            }
            localTimeArr[i4] = new LocalTime(i4, 0, 0, 0);
            i4++;
        }
    }

    private LocalTime(int i4, int i5, int i6, int i7) {
        this.hour = (byte) i4;
        this.minute = (byte) i5;
        this.second = (byte) i6;
        this.nano = i7;
    }

    private static LocalTime create(int i4, int i5, int i6, int i7) {
        return ((i5 | i6) | i7) == 0 ? HOURS[i4] : new LocalTime(i4, i5, i6, i7);
    }

    public static LocalTime from(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.query(TemporalQueries.localTime());
        if (localTime != null) {
            return localTime;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private int get0(TemporalField temporalField) {
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.nano;
            case 2:
                throw new UnsupportedTemporalTypeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.nano / 1000;
            case 4:
                throw new UnsupportedTemporalTypeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return this.nano / 1000000;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return (int) (toNanoOfDay() / 1000000);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return this.second;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.minute;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return (this.hour * 60) + this.minute;
            case 11:
                return this.hour % 12;
            case 12:
                int i4 = this.hour % 12;
                if (i4 % 12 == 0) {
                    return 12;
                }
                return i4;
            case 13:
                return this.hour;
            case 14:
                byte b4 = this.hour;
                if (b4 == 0) {
                    return 24;
                }
                return b4;
            case 15:
                return this.hour / 12;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public static LocalTime of(int i4, int i5) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i4);
        if (i5 == 0) {
            return HOURS[i4];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i5);
        return new LocalTime(i4, i5, 0, 0);
    }

    public static LocalTime of(int i4, int i5, int i6, int i7) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i4);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i5);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i6);
        ChronoField.NANO_OF_SECOND.checkValidValue(i7);
        return create(i4, i5, i6, i7);
    }

    public static LocalTime ofNanoOfDay(long j4) {
        ChronoField.NANO_OF_DAY.checkValidValue(j4);
        int i4 = (int) (j4 / 3600000000000L);
        long j5 = j4 - (((long) i4) * 3600000000000L);
        int i5 = (int) (j5 / 60000000000L);
        long j6 = j5 - (((long) i5) * 60000000000L);
        int i6 = (int) (j6 / 1000000000);
        return create(i4, i5, i6, (int) (j6 - (((long) i6) * 1000000000)));
    }

    public static LocalTime ofSecondOfDay(long j4) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j4);
        int i4 = (int) (j4 / 3600);
        long j5 = j4 - ((long) (i4 * 3600));
        int i5 = (int) (j5 / 60);
        return create(i4, i5, (int) (j5 - ((long) (i5 * 60))), 0);
    }

    static LocalTime readExternal(DataInput dataInput) throws IOException {
        int i4;
        int i5;
        int i6 = dataInput.readByte();
        int i7 = 0;
        if (i6 < 0) {
            i6 = ~i6;
            i4 = 0;
            i5 = 0;
        } else {
            byte b4 = dataInput.readByte();
            if (b4 < 0) {
                int i8 = ~b4;
                i5 = 0;
                i7 = i8;
                i4 = 0;
            } else {
                byte b5 = dataInput.readByte();
                if (b5 < 0) {
                    i4 = ~b5;
                } else {
                    i7 = dataInput.readInt();
                    i4 = b5;
                }
                i5 = i7;
                i7 = b4;
            }
        }
        return of(i6, i7, i4, i5);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // j$.time.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.NANO_OF_DAY, toNanoOfDay());
    }

    public OffsetTime atOffset(ZoneOffset zoneOffset) {
        return OffsetTime.of(this, zoneOffset);
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompare = Integer.compare(this.hour, localTime.hour);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.minute, localTime.minute);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Integer.compare(this.second, localTime.second);
        return iCompare3 == 0 ? Integer.compare(this.nano, localTime.nano) : iCompare3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTime)) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        return this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? get0(temporalField) : TemporalAccessor.CC.$default$get(this, temporalField);
    }

    public int getHour() {
        return this.hour;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        if (temporalField == ChronoField.NANO_OF_DAY) {
            return toNanoOfDay();
        }
        return temporalField == ChronoField.MICRO_OF_DAY ? toNanoOfDay() / 1000 : get0(temporalField);
    }

    public int getNano() {
        return this.nano;
    }

    public int getSecond() {
        return this.second;
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased();
        }
        return temporalField != null && temporalField.isSupportedBy(this);
    }

    @Override // j$.time.temporal.Temporal
    public LocalTime minus(long j4, TemporalUnit temporalUnit) {
        return j4 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j4, temporalUnit);
    }

    @Override // j$.time.temporal.Temporal
    public LocalTime plus(long j4, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalTime) temporalUnit.addTo(this, j4);
        }
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusNanos(j4);
            case 2:
                return plusNanos((j4 % 86400000000L) * 1000);
            case 3:
                return plusNanos((j4 % 86400000) * 1000000);
            case 4:
                return plusSeconds(j4);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return plusMinutes(j4);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return plusHours(j4);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return plusHours((j4 % 2) * 12);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    public LocalTime plusHours(long j4) {
        return j4 == 0 ? this : create(((((int) (j4 % 24)) + this.hour) + 24) % 24, this.minute, this.second, this.nano);
    }

    public LocalTime plusMinutes(long j4) {
        if (j4 == 0) {
            return this;
        }
        int i4 = (this.hour * 60) + this.minute;
        int i5 = ((((int) (j4 % 1440)) + i4) + 1440) % 1440;
        return i4 == i5 ? this : create(i5 / 60, i5 % 60, this.second, this.nano);
    }

    public LocalTime plusNanos(long j4) {
        if (j4 == 0) {
            return this;
        }
        long nanoOfDay = toNanoOfDay();
        long j5 = (((j4 % 86400000000000L) + nanoOfDay) + 86400000000000L) % 86400000000000L;
        return nanoOfDay == j5 ? this : create((int) (j5 / 3600000000000L), (int) ((j5 / 60000000000L) % 60), (int) ((j5 / 1000000000) % 60), (int) (j5 % 1000000000));
    }

    public LocalTime plusSeconds(long j4) {
        if (j4 == 0) {
            return this;
        }
        int i4 = (this.hour * 3600) + (this.minute * 60) + this.second;
        int i5 = ((((int) (j4 % 86400)) + i4) + 86400) % 86400;
        return i4 == i5 ? this : create(i5 / 3600, (i5 / 60) % 60, i5 % 60, this.nano);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public Object query(TemporalQuery temporalQuery) {
        if (temporalQuery == TemporalQueries.chronology() || temporalQuery == TemporalQueries.zoneId() || temporalQuery == TemporalQueries.zone() || temporalQuery == TemporalQueries.offset()) {
            return null;
        }
        if (temporalQuery == TemporalQueries.localTime()) {
            return this;
        }
        if (temporalQuery == TemporalQueries.localDate()) {
            return null;
        }
        return temporalQuery == TemporalQueries.precision() ? ChronoUnit.NANOS : temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        return TemporalAccessor.CC.$default$range(this, temporalField);
    }

    public long toNanoOfDay() {
        return (((long) this.hour) * 3600000000000L) + (((long) this.minute) * 60000000000L) + (((long) this.second) * 1000000000) + ((long) this.nano);
    }

    public int toSecondOfDay() {
        return (this.hour * 3600) + (this.minute * 60) + this.second;
    }

    public String toString() {
        int i4;
        StringBuilder sb = new StringBuilder(18);
        byte b4 = this.hour;
        byte b5 = this.minute;
        byte b6 = this.second;
        int i5 = this.nano;
        sb.append(b4 < 10 ? "0" : "");
        sb.append((int) b4);
        sb.append(b5 < 10 ? ":0" : ":");
        sb.append((int) b5);
        if (b6 > 0 || i5 > 0) {
            sb.append(b6 < 10 ? ":0" : ":");
            sb.append((int) b6);
            if (i5 > 0) {
                sb.append('.');
                int i6 = 1000000;
                if (i5 % 1000000 == 0) {
                    i4 = (i5 / 1000000) + 1000;
                } else {
                    if (i5 % 1000 == 0) {
                        i5 /= 1000;
                    } else {
                        i6 = 1000000000;
                    }
                    i4 = i5 + i6;
                }
                sb.append(Integer.toString(i4).substring(1));
            }
        }
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public LocalTime with(TemporalAdjuster temporalAdjuster) {
        return temporalAdjuster instanceof LocalTime ? (LocalTime) temporalAdjuster : (LocalTime) temporalAdjuster.adjustInto(this);
    }

    @Override // j$.time.temporal.Temporal
    public LocalTime with(TemporalField temporalField, long j4) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalTime) temporalField.adjustInto(this, j4);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.checkValidValue(j4);
        switch (AnonymousClass1.$SwitchMap$java$time$temporal$ChronoField[chronoField.ordinal()]) {
            case 1:
                return withNano((int) j4);
            case 2:
                return ofNanoOfDay(j4);
            case 3:
                return withNano(((int) j4) * 1000);
            case 4:
                return ofNanoOfDay(j4 * 1000);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return withNano(((int) j4) * 1000000);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return ofNanoOfDay(j4 * 1000000);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return withSecond((int) j4);
            case 8:
                return plusSeconds(j4 - ((long) toSecondOfDay()));
            case 9:
                return withMinute((int) j4);
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                return plusMinutes(j4 - ((long) ((this.hour * 60) + this.minute)));
            case 11:
                return plusHours(j4 - ((long) (this.hour % 12)));
            case 12:
                if (j4 == 12) {
                    j4 = 0;
                }
                return plusHours(j4 - ((long) (this.hour % 12)));
            case 13:
                return withHour((int) j4);
            case 14:
                if (j4 == 24) {
                    j4 = 0;
                }
                return withHour((int) j4);
            case 15:
                return plusHours((j4 - ((long) (this.hour / 12))) * 12);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public LocalTime withHour(int i4) {
        if (this.hour == i4) {
            return this;
        }
        ChronoField.HOUR_OF_DAY.checkValidValue(i4);
        return create(i4, this.minute, this.second, this.nano);
    }

    public LocalTime withMinute(int i4) {
        if (this.minute == i4) {
            return this;
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i4);
        return create(this.hour, i4, this.second, this.nano);
    }

    public LocalTime withNano(int i4) {
        if (this.nano == i4) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.checkValidValue(i4);
        return create(this.hour, this.minute, this.second, i4);
    }

    public LocalTime withSecond(int i4) {
        if (this.second == i4) {
            return this;
        }
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i4);
        return create(this.hour, this.minute, i4, this.nano);
    }

    void writeExternal(DataOutput dataOutput) {
        byte b4;
        if (this.nano != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(this.second);
            dataOutput.writeInt(this.nano);
            return;
        }
        if (this.second != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            b4 = this.second;
        } else if (this.minute == 0) {
            b4 = this.hour;
        } else {
            dataOutput.writeByte(this.hour);
            b4 = this.minute;
        }
        dataOutput.writeByte(~b4);
    }
}
