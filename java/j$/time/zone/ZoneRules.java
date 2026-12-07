package j$.time.zone;

import j$.time.Clock;
import j$.time.DesugarLocalDate$$ExternalSyntheticBackport1;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ZoneRules implements Serializable {
    private static final long serialVersionUID = 3044319355680032515L;
    private final ZoneOffsetTransitionRule[] lastRules;
    private final transient ConcurrentMap lastRulesCache = new ConcurrentHashMap();
    private final long[] savingsInstantTransitions;
    private final LocalDateTime[] savingsLocalTransitions;
    private final ZoneOffset[] standardOffsets;
    private final long[] standardTransitions;
    private final TimeZone timeZone;
    private final ZoneOffset[] wallOffsets;
    private static final long[] EMPTY_LONG_ARRAY = new long[0];
    private static final ZoneOffsetTransitionRule[] EMPTY_LASTRULES = new ZoneOffsetTransitionRule[0];
    private static final LocalDateTime[] EMPTY_LDT_ARRAY = new LocalDateTime[0];
    private static final ZoneOffsetTransition[] NO_TRANSITIONS = new ZoneOffsetTransition[0];

    private ZoneRules(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.standardOffsets = zoneOffsetArr;
        long[] jArr = EMPTY_LONG_ARRAY;
        this.standardTransitions = jArr;
        this.savingsInstantTransitions = jArr;
        this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        this.wallOffsets = zoneOffsetArr;
        this.lastRules = EMPTY_LASTRULES;
        this.timeZone = null;
    }

    ZoneRules(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {offsetFromMillis(timeZone.getRawOffset())};
        this.standardOffsets = zoneOffsetArr;
        long[] jArr = EMPTY_LONG_ARRAY;
        this.standardTransitions = jArr;
        this.savingsInstantTransitions = jArr;
        this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        this.wallOffsets = zoneOffsetArr;
        this.lastRules = EMPTY_LASTRULES;
        this.timeZone = timeZone;
    }

    private ZoneRules(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr) {
        LocalDateTime dateTimeBefore;
        this.standardTransitions = jArr;
        this.standardOffsets = zoneOffsetArr;
        this.savingsInstantTransitions = jArr2;
        this.wallOffsets = zoneOffsetArr2;
        this.lastRules = zoneOffsetTransitionRuleArr;
        if (jArr2.length == 0) {
            this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        } else {
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (i4 < jArr2.length) {
                int i5 = i4 + 1;
                ZoneOffsetTransition zoneOffsetTransition = new ZoneOffsetTransition(jArr2[i4], zoneOffsetArr2[i4], zoneOffsetArr2[i5]);
                if (zoneOffsetTransition.isGap()) {
                    arrayList.add(zoneOffsetTransition.getDateTimeBefore());
                    dateTimeBefore = zoneOffsetTransition.getDateTimeAfter();
                } else {
                    arrayList.add(zoneOffsetTransition.getDateTimeAfter());
                    dateTimeBefore = zoneOffsetTransition.getDateTimeBefore();
                }
                arrayList.add(dateTimeBefore);
                i4 = i5;
            }
            this.savingsLocalTransitions = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.timeZone = null;
    }

    private Object findOffsetInfo(LocalDateTime localDateTime, ZoneOffsetTransition zoneOffsetTransition) {
        LocalDateTime dateTimeBefore = zoneOffsetTransition.getDateTimeBefore();
        boolean zIsGap = zoneOffsetTransition.isGap();
        boolean zIsBefore = localDateTime.isBefore(dateTimeBefore);
        if (zIsGap) {
            if (zIsBefore) {
                return zoneOffsetTransition.getOffsetBefore();
            }
            return localDateTime.isBefore(zoneOffsetTransition.getDateTimeAfter()) ? zoneOffsetTransition : zoneOffsetTransition.getOffsetAfter();
        }
        if (zIsBefore) {
            return localDateTime.isBefore(zoneOffsetTransition.getDateTimeAfter()) ? zoneOffsetTransition.getOffsetBefore() : zoneOffsetTransition;
        }
        return zoneOffsetTransition.getOffsetAfter();
    }

    private ZoneOffsetTransition[] findTransitionArray(int i4) {
        long j4;
        long j5;
        Integer numValueOf = Integer.valueOf(i4);
        ZoneOffsetTransition[] zoneOffsetTransitionArr = (ZoneOffsetTransition[]) this.lastRulesCache.get(numValueOf);
        if (zoneOffsetTransitionArr != null) {
            return zoneOffsetTransitionArr;
        }
        if (this.timeZone == null) {
            ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr = this.lastRules;
            ZoneOffsetTransition[] zoneOffsetTransitionArr2 = new ZoneOffsetTransition[zoneOffsetTransitionRuleArr.length];
            for (int i5 = 0; i5 < zoneOffsetTransitionRuleArr.length; i5++) {
                zoneOffsetTransitionArr2[i5] = zoneOffsetTransitionRuleArr[i5].createTransition(i4);
            }
            if (i4 < 2100) {
                this.lastRulesCache.putIfAbsent(numValueOf, zoneOffsetTransitionArr2);
            }
            return zoneOffsetTransitionArr2;
        }
        if (i4 < 1800) {
            return NO_TRANSITIONS;
        }
        long epochSecond = LocalDateTime.of(i4 - 1, 12, 31, 0, 0).toEpochSecond(this.standardOffsets[0]);
        long j6 = 1000;
        int offset = this.timeZone.getOffset(epochSecond * 1000);
        long j7 = 31968000 + epochSecond;
        ZoneOffsetTransition[] zoneOffsetTransitionArr3 = NO_TRANSITIONS;
        while (epochSecond < j7) {
            long j8 = 7776000 + epochSecond;
            long j9 = epochSecond;
            if (offset != this.timeZone.getOffset(j8 * j6)) {
                epochSecond = j9;
                while (j8 - epochSecond > 1) {
                    long j10 = j7;
                    long jM = DesugarLocalDate$$ExternalSyntheticBackport1.m(j8 + epochSecond, 2L);
                    long j11 = j8;
                    if (this.timeZone.getOffset(jM * 1000) == offset) {
                        epochSecond = jM;
                        j8 = j11;
                    } else {
                        j8 = jM;
                    }
                    j6 = 1000;
                    j7 = j10;
                }
                j4 = j7;
                long j12 = j8;
                j5 = j6;
                if (this.timeZone.getOffset(epochSecond * j5) == offset) {
                    epochSecond = j12;
                }
                ZoneOffset zoneOffsetOffsetFromMillis = offsetFromMillis(offset);
                int offset2 = this.timeZone.getOffset(epochSecond * j5);
                ZoneOffset zoneOffsetOffsetFromMillis2 = offsetFromMillis(offset2);
                if (findYear(epochSecond, zoneOffsetOffsetFromMillis2) == i4) {
                    ZoneOffsetTransition[] zoneOffsetTransitionArr4 = (ZoneOffsetTransition[]) Arrays.copyOf(zoneOffsetTransitionArr3, zoneOffsetTransitionArr3.length + 1);
                    zoneOffsetTransitionArr4[zoneOffsetTransitionArr4.length - 1] = new ZoneOffsetTransition(epochSecond, zoneOffsetOffsetFromMillis, zoneOffsetOffsetFromMillis2);
                    offset = offset2;
                    zoneOffsetTransitionArr3 = zoneOffsetTransitionArr4;
                } else {
                    offset = offset2;
                }
            } else {
                j4 = j7;
                j5 = j6;
                epochSecond = j8;
            }
            j6 = j5;
            j7 = j4;
        }
        if (1916 <= i4 && i4 < 2100) {
            this.lastRulesCache.putIfAbsent(numValueOf, zoneOffsetTransitionArr3);
        }
        return zoneOffsetTransitionArr3;
    }

    private int findYear(long j4, ZoneOffset zoneOffset) {
        return LocalDate.ofEpochDay(DesugarLocalDate$$ExternalSyntheticBackport1.m(j4 + ((long) zoneOffset.getTotalSeconds()), 86400)).getYear();
    }

    private Object getOffsetInfo(LocalDateTime localDateTime) {
        Object obj = null;
        int i4 = 0;
        if (this.timeZone != null) {
            ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray = findTransitionArray(localDateTime.getYear());
            if (zoneOffsetTransitionArrFindTransitionArray.length == 0) {
                return offsetFromMillis(this.timeZone.getOffset(localDateTime.toEpochSecond(this.standardOffsets[0]) * 1000));
            }
            int length = zoneOffsetTransitionArrFindTransitionArray.length;
            while (i4 < length) {
                ZoneOffsetTransition zoneOffsetTransition = zoneOffsetTransitionArrFindTransitionArray[i4];
                Object objFindOffsetInfo = findOffsetInfo(localDateTime, zoneOffsetTransition);
                if ((objFindOffsetInfo instanceof ZoneOffsetTransition) || objFindOffsetInfo.equals(zoneOffsetTransition.getOffsetBefore())) {
                    return objFindOffsetInfo;
                }
                i4++;
                obj = objFindOffsetInfo;
            }
            return obj;
        }
        if (this.savingsInstantTransitions.length == 0) {
            return this.standardOffsets[0];
        }
        if (this.lastRules.length > 0) {
            LocalDateTime[] localDateTimeArr = this.savingsLocalTransitions;
            if (localDateTime.isAfter(localDateTimeArr[localDateTimeArr.length - 1])) {
                ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray2 = findTransitionArray(localDateTime.getYear());
                int length2 = zoneOffsetTransitionArrFindTransitionArray2.length;
                while (i4 < length2) {
                    ZoneOffsetTransition zoneOffsetTransition2 = zoneOffsetTransitionArrFindTransitionArray2[i4];
                    Object objFindOffsetInfo2 = findOffsetInfo(localDateTime, zoneOffsetTransition2);
                    if ((objFindOffsetInfo2 instanceof ZoneOffsetTransition) || objFindOffsetInfo2.equals(zoneOffsetTransition2.getOffsetBefore())) {
                        return objFindOffsetInfo2;
                    }
                    i4++;
                    obj = objFindOffsetInfo2;
                }
                return obj;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.savingsLocalTransitions, localDateTime);
        if (iBinarySearch == -1) {
            return this.wallOffsets[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else {
            Object[] objArr = this.savingsLocalTransitions;
            if (iBinarySearch < objArr.length - 1) {
                int i5 = iBinarySearch + 1;
                if (objArr[iBinarySearch].equals(objArr[i5])) {
                    iBinarySearch = i5;
                }
            }
        }
        if ((iBinarySearch & 1) != 0) {
            return this.wallOffsets[(iBinarySearch / 2) + 1];
        }
        LocalDateTime[] localDateTimeArr2 = this.savingsLocalTransitions;
        LocalDateTime localDateTime2 = localDateTimeArr2[iBinarySearch];
        LocalDateTime localDateTime3 = localDateTimeArr2[iBinarySearch + 1];
        ZoneOffset[] zoneOffsetArr = this.wallOffsets;
        int i6 = iBinarySearch / 2;
        ZoneOffset zoneOffset = zoneOffsetArr[i6];
        ZoneOffset zoneOffset2 = zoneOffsetArr[i6 + 1];
        return zoneOffset2.getTotalSeconds() > zoneOffset.getTotalSeconds() ? new ZoneOffsetTransition(localDateTime2, zoneOffset, zoneOffset2) : new ZoneOffsetTransition(localDateTime3, zoneOffset, zoneOffset2);
    }

    public static ZoneRules of(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return new ZoneRules(zoneOffset);
    }

    private static ZoneOffset offsetFromMillis(int i4) {
        return ZoneOffset.ofTotalSeconds(i4 / 1000);
    }

    static ZoneRules readExternal(DataInput dataInput) throws IOException {
        int i4 = dataInput.readInt();
        long[] jArr = i4 == 0 ? EMPTY_LONG_ARRAY : new long[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            jArr[i5] = Ser.readEpochSec(dataInput);
        }
        int i6 = i4 + 1;
        ZoneOffset[] zoneOffsetArr = new ZoneOffset[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            zoneOffsetArr[i7] = Ser.readOffset(dataInput);
        }
        int i8 = dataInput.readInt();
        long[] jArr2 = i8 == 0 ? EMPTY_LONG_ARRAY : new long[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            jArr2[i9] = Ser.readEpochSec(dataInput);
        }
        int i10 = i8 + 1;
        ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            zoneOffsetArr2[i11] = Ser.readOffset(dataInput);
        }
        int i12 = dataInput.readByte();
        ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr = i12 == 0 ? EMPTY_LASTRULES : new ZoneOffsetTransitionRule[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            zoneOffsetTransitionRuleArr[i13] = ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        return new ZoneRules(jArr, zoneOffsetArr, jArr2, zoneOffsetArr2, zoneOffsetTransitionRuleArr);
    }

    static ZoneRules readExternalTimeZone(DataInput dataInput) {
        return new ZoneRules(TimeZone.getTimeZone(dataInput.readUTF()));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser(this.timeZone != null ? (byte) 100 : (byte) 1, this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZoneRules)) {
            return false;
        }
        ZoneRules zoneRules = (ZoneRules) obj;
        return Objects.equals(this.timeZone, zoneRules.timeZone) && Arrays.equals(this.standardTransitions, zoneRules.standardTransitions) && Arrays.equals(this.standardOffsets, zoneRules.standardOffsets) && Arrays.equals(this.savingsInstantTransitions, zoneRules.savingsInstantTransitions) && Arrays.equals(this.wallOffsets, zoneRules.wallOffsets) && Arrays.equals(this.lastRules, zoneRules.lastRules);
    }

    public ZoneOffset getOffset(Instant instant) {
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            return offsetFromMillis(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.savingsInstantTransitions.length == 0) {
            return this.standardOffsets[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.lastRules.length > 0) {
            long[] jArr = this.savingsInstantTransitions;
            if (epochSecond > jArr[jArr.length - 1]) {
                ZoneOffset[] zoneOffsetArr = this.wallOffsets;
                ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray = findTransitionArray(findYear(epochSecond, zoneOffsetArr[zoneOffsetArr.length - 1]));
                ZoneOffsetTransition zoneOffsetTransition = null;
                for (int i4 = 0; i4 < zoneOffsetTransitionArrFindTransitionArray.length; i4++) {
                    zoneOffsetTransition = zoneOffsetTransitionArrFindTransitionArray[i4];
                    if (epochSecond < zoneOffsetTransition.toEpochSecond()) {
                        return zoneOffsetTransition.getOffsetBefore();
                    }
                }
                return zoneOffsetTransition.getOffsetAfter();
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.savingsInstantTransitions, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.wallOffsets[iBinarySearch + 1];
    }

    public ZoneOffsetTransition getTransition(LocalDateTime localDateTime) {
        Object offsetInfo = getOffsetInfo(localDateTime);
        if (offsetInfo instanceof ZoneOffsetTransition) {
            return (ZoneOffsetTransition) offsetInfo;
        }
        return null;
    }

    public List getValidOffsets(LocalDateTime localDateTime) {
        Object offsetInfo = getOffsetInfo(localDateTime);
        return offsetInfo instanceof ZoneOffsetTransition ? ((ZoneOffsetTransition) offsetInfo).getValidOffsets() : Collections.singletonList((ZoneOffset) offsetInfo);
    }

    public int hashCode() {
        return ((((Objects.hashCode(this.timeZone) ^ Arrays.hashCode(this.standardTransitions)) ^ Arrays.hashCode(this.standardOffsets)) ^ Arrays.hashCode(this.savingsInstantTransitions)) ^ Arrays.hashCode(this.wallOffsets)) ^ Arrays.hashCode(this.lastRules);
    }

    public boolean isFixedOffset() {
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            return !timeZone.useDaylightTime() && this.timeZone.getDSTSavings() == 0 && previousTransition(Instant.now()) == null;
        }
        return this.savingsInstantTransitions.length == 0;
    }

    public boolean isValidOffset(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return getValidOffsets(localDateTime).contains(zoneOffset);
    }

    public ZoneOffsetTransition previousTransition(Instant instant) {
        if (this.timeZone == null) {
            if (this.savingsInstantTransitions.length == 0) {
                return null;
            }
            long epochSecond = instant.getEpochSecond();
            if (instant.getNano() > 0 && epochSecond < Long.MAX_VALUE) {
                epochSecond++;
            }
            long[] jArr = this.savingsInstantTransitions;
            long j4 = jArr[jArr.length - 1];
            if (this.lastRules.length > 0 && epochSecond > j4) {
                ZoneOffset[] zoneOffsetArr = this.wallOffsets;
                ZoneOffset zoneOffset = zoneOffsetArr[zoneOffsetArr.length - 1];
                int iFindYear = findYear(epochSecond, zoneOffset);
                ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray = findTransitionArray(iFindYear);
                for (int length = zoneOffsetTransitionArrFindTransitionArray.length - 1; length >= 0; length--) {
                    if (epochSecond > zoneOffsetTransitionArrFindTransitionArray[length].toEpochSecond()) {
                        return zoneOffsetTransitionArrFindTransitionArray[length];
                    }
                }
                int i4 = iFindYear - 1;
                if (i4 > findYear(j4, zoneOffset)) {
                    ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray2 = findTransitionArray(i4);
                    return zoneOffsetTransitionArrFindTransitionArray2[zoneOffsetTransitionArrFindTransitionArray2.length - 1];
                }
            }
            int iBinarySearch = Arrays.binarySearch(this.savingsInstantTransitions, epochSecond);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 1;
            }
            if (iBinarySearch <= 0) {
                return null;
            }
            int i5 = iBinarySearch - 1;
            long j5 = this.savingsInstantTransitions[i5];
            ZoneOffset[] zoneOffsetArr2 = this.wallOffsets;
            return new ZoneOffsetTransition(j5, zoneOffsetArr2[i5], zoneOffsetArr2[iBinarySearch]);
        }
        long epochSecond2 = instant.getEpochSecond();
        if (instant.getNano() > 0 && epochSecond2 < Long.MAX_VALUE) {
            epochSecond2++;
        }
        int iFindYear2 = findYear(epochSecond2, getOffset(instant));
        ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray3 = findTransitionArray(iFindYear2);
        for (int length2 = zoneOffsetTransitionArrFindTransitionArray3.length - 1; length2 >= 0; length2--) {
            if (epochSecond2 > zoneOffsetTransitionArrFindTransitionArray3[length2].toEpochSecond()) {
                return zoneOffsetTransitionArrFindTransitionArray3[length2];
            }
        }
        if (iFindYear2 > 1800) {
            ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray4 = findTransitionArray(iFindYear2 - 1);
            for (int length3 = zoneOffsetTransitionArrFindTransitionArray4.length - 1; length3 >= 0; length3--) {
                if (epochSecond2 > zoneOffsetTransitionArrFindTransitionArray4[length3].toEpochSecond()) {
                    return zoneOffsetTransitionArrFindTransitionArray4[length3];
                }
            }
            int offset = this.timeZone.getOffset((epochSecond2 - 1) * 1000);
            long epochDay = LocalDate.of(1800, 1, 1).toEpochDay() * 86400;
            for (long jMin = Math.min(epochSecond2 - 31104000, (Clock.systemUTC().millis() / 1000) + 31968000); epochDay <= jMin; jMin -= 7776000) {
                int offset2 = this.timeZone.getOffset(jMin * 1000);
                if (offset != offset2) {
                    int iFindYear3 = findYear(jMin, offsetFromMillis(offset2));
                    ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray5 = findTransitionArray(iFindYear3 + 1);
                    for (int length4 = zoneOffsetTransitionArrFindTransitionArray5.length - 1; length4 >= 0; length4--) {
                        if (epochSecond2 > zoneOffsetTransitionArrFindTransitionArray5[length4].toEpochSecond()) {
                            return zoneOffsetTransitionArrFindTransitionArray5[length4];
                        }
                    }
                    ZoneOffsetTransition[] zoneOffsetTransitionArrFindTransitionArray6 = findTransitionArray(iFindYear3);
                    return zoneOffsetTransitionArrFindTransitionArray6[zoneOffsetTransitionArrFindTransitionArray6.length - 1];
                }
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb;
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            String id = timeZone.getID();
            sb = new StringBuilder();
            sb.append("ZoneRules[timeZone=");
            sb.append(id);
        } else {
            ZoneOffset[] zoneOffsetArr = this.standardOffsets;
            ZoneOffset zoneOffset = zoneOffsetArr[zoneOffsetArr.length - 1];
            sb = new StringBuilder();
            sb.append("ZoneRules[currentStandardOffset=");
            sb.append(zoneOffset);
        }
        sb.append("]");
        return sb.toString();
    }

    void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.standardTransitions.length);
        for (long j4 : this.standardTransitions) {
            Ser.writeEpochSec(j4, dataOutput);
        }
        for (ZoneOffset zoneOffset : this.standardOffsets) {
            Ser.writeOffset(zoneOffset, dataOutput);
        }
        dataOutput.writeInt(this.savingsInstantTransitions.length);
        for (long j5 : this.savingsInstantTransitions) {
            Ser.writeEpochSec(j5, dataOutput);
        }
        for (ZoneOffset zoneOffset2 : this.wallOffsets) {
            Ser.writeOffset(zoneOffset2, dataOutput);
        }
        dataOutput.writeByte(this.lastRules.length);
        for (ZoneOffsetTransitionRule zoneOffsetTransitionRule : this.lastRules) {
            zoneOffsetTransitionRule.writeExternal(dataOutput);
        }
    }

    void writeExternalTimeZone(DataOutput dataOutput) {
        dataOutput.writeUTF(this.timeZone.getID());
    }
}
