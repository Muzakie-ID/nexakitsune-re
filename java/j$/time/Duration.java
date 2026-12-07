package j$.time;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements Comparable<Duration>, Serializable {
    private static final long serialVersionUID = 3078945930695997490L;
    private final int nanos;
    private final long seconds;
    public static final Duration ZERO = new Duration(0, 0);
    private static final BigInteger BI_NANOS_PER_SECOND = BigInteger.valueOf(1000000000);

    private Duration(long j4, int i4) {
        this.seconds = j4;
        this.nanos = i4;
    }

    private static Duration create(long j4, int i4) {
        return (((long) i4) | j4) == 0 ? ZERO : new Duration(j4, i4);
    }

    public static Duration ofMillis(long j4) {
        long j5 = j4 / 1000;
        int i4 = (int) (j4 % 1000);
        if (i4 < 0) {
            i4 += 1000;
            j5--;
        }
        return create(j5, i4 * 1000000);
    }

    public static Duration ofNanos(long j4) {
        long j5 = j4 / 1000000000;
        int i4 = (int) (j4 % 1000000000);
        if (i4 < 0) {
            i4 = (int) (((long) i4) + 1000000000);
            j5--;
        }
        return create(j5, i4);
    }

    public static Duration ofSeconds(long j4) {
        return create(j4, 0);
    }

    public static Duration ofSeconds(long j4, long j5) {
        return create(Clock$OffsetClock$$ExternalSyntheticBackport0.m(j4, DesugarLocalDate$$ExternalSyntheticBackport1.m(j5, 1000000000L)), (int) Clock$TickClock$$ExternalSyntheticBackport0.m(j5, 1000000000L));
    }

    static Duration readExternal(DataInput dataInput) {
        return ofSeconds(dataInput.readLong(), dataInput.readInt());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompare = Long.compare(this.seconds, duration.seconds);
        return iCompare != 0 ? iCompare : this.nanos - duration.nanos;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.seconds == duration.seconds && this.nanos == duration.nanos;
    }

    public int getNano() {
        return this.nanos;
    }

    public long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        long j4 = this.seconds;
        return ((int) (j4 ^ (j4 >>> 32))) + (this.nanos * 51);
    }

    public long toMillis() {
        long j4 = this.seconds;
        long j5 = this.nanos;
        if (j4 < 0) {
            j4++;
            j5 -= 1000000000;
        }
        return Clock$OffsetClock$$ExternalSyntheticBackport0.m(Duration$$ExternalSyntheticBackport0.m(j4, 1000), j5 / 1000000);
    }

    public String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j4 = this.seconds;
        if (j4 < 0 && this.nanos > 0) {
            j4++;
        }
        long j5 = j4 / 3600;
        int i4 = (int) ((j4 % 3600) / 60);
        int i5 = (int) (j4 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j5 != 0) {
            sb.append(j5);
            sb.append('H');
        }
        if (i4 != 0) {
            sb.append(i4);
            sb.append('M');
        }
        if (i5 == 0 && this.nanos == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.seconds >= 0 || this.nanos <= 0 || i5 != 0) {
            sb.append(i5);
        } else {
            sb.append("-0");
        }
        if (this.nanos > 0) {
            int length = sb.length();
            if (this.seconds < 0) {
                sb.append(2000000000 - ((long) this.nanos));
            } else {
                sb.append(((long) this.nanos) + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    void writeExternal(DataOutput dataOutput) {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }
}
