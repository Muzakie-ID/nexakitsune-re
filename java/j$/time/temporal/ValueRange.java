package j$.time.temporal;

import j$.time.DateTimeException;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ValueRange implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;
    private final long maxLargest;
    private final long maxSmallest;
    private final long minLargest;
    private final long minSmallest;

    private ValueRange(long j4, long j5, long j6, long j7) {
        this.minSmallest = j4;
        this.minLargest = j5;
        this.maxSmallest = j6;
        this.maxLargest = j7;
    }

    private String genInvalidFieldMessage(TemporalField temporalField, long j4) {
        if (temporalField == null) {
            return "Invalid value (valid values " + this + "): " + j4;
        }
        return "Invalid value for " + temporalField + " (valid values " + this + "): " + j4;
    }

    public static ValueRange of(long j4, long j5) {
        if (j4 <= j5) {
            return new ValueRange(j4, j4, j5, j5);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public static ValueRange of(long j4, long j5, long j6) {
        return of(j4, j4, j5, j6);
    }

    public static ValueRange of(long j4, long j5, long j6, long j7) {
        if (j4 > j5) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j6 > j7) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (j5 <= j7) {
            return new ValueRange(j4, j5, j6, j7);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j4 = this.minSmallest;
        long j5 = this.minLargest;
        if (j4 > j5) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j6 = this.maxSmallest;
        long j7 = this.maxLargest;
        if (j6 > j7) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j5 > j7) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public int checkValidIntValue(long j4, TemporalField temporalField) {
        if (isValidIntValue(j4)) {
            return (int) j4;
        }
        throw new DateTimeException(genInvalidFieldMessage(temporalField, j4));
    }

    public long checkValidValue(long j4, TemporalField temporalField) {
        if (isValidValue(j4)) {
            return j4;
        }
        throw new DateTimeException(genInvalidFieldMessage(temporalField, j4));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ValueRange)) {
            return false;
        }
        ValueRange valueRange = (ValueRange) obj;
        return this.minSmallest == valueRange.minSmallest && this.minLargest == valueRange.minLargest && this.maxSmallest == valueRange.maxSmallest && this.maxLargest == valueRange.maxLargest;
    }

    public long getMaximum() {
        return this.maxLargest;
    }

    public long getMinimum() {
        return this.minSmallest;
    }

    public long getSmallestMaximum() {
        return this.maxSmallest;
    }

    public int hashCode() {
        long j4 = this.minSmallest;
        long j5 = this.minLargest;
        long j6 = j4 + (j5 << 16) + (j5 >> 48);
        long j7 = this.maxSmallest;
        long j8 = j6 + (j7 << 32) + (j7 >> 32);
        long j9 = this.maxLargest;
        long j10 = j8 + (j9 << 48) + (j9 >> 16);
        return (int) (j10 ^ (j10 >>> 32));
    }

    public boolean isFixed() {
        return this.minSmallest == this.minLargest && this.maxSmallest == this.maxLargest;
    }

    public boolean isIntValue() {
        return getMinimum() >= -2147483648L && getMaximum() <= 2147483647L;
    }

    public boolean isValidIntValue(long j4) {
        return isIntValue() && isValidValue(j4);
    }

    public boolean isValidValue(long j4) {
        return j4 >= getMinimum() && j4 <= getMaximum();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.minSmallest);
        if (this.minSmallest != this.minLargest) {
            sb.append('/');
            sb.append(this.minLargest);
        }
        sb.append(" - ");
        sb.append(this.maxSmallest);
        if (this.maxSmallest != this.maxLargest) {
            sb.append('/');
            sb.append(this.maxLargest);
        }
        return sb.toString();
    }
}
