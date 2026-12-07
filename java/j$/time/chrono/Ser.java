package j$.time.chrono;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes2.dex */
final class Ser implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;
    private Object object;
    private byte type;

    public Ser() {
    }

    Ser(byte b4, Object obj) {
        this.type = b4;
        this.object = obj;
    }

    private static Object readInternal(byte b4, ObjectInput objectInput) throws StreamCorruptedException {
        switch (b4) {
            case 1:
                return AbstractChronology.readExternal(objectInput);
            case 2:
                return ChronoLocalDateTimeImpl.readExternal(objectInput);
            case 3:
                return ChronoZonedDateTimeImpl.readExternal(objectInput);
            case 4:
                return JapaneseDate.readExternal(objectInput);
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return JapaneseEra.readExternal(objectInput);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return HijrahDate.readExternal(objectInput);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return MinguoDate.readExternal(objectInput);
            case 8:
                return ThaiBuddhistDate.readExternal(objectInput);
            case 9:
                return ChronoPeriodImpl.readExternal(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.object;
    }

    private static void writeInternal(byte b4, Object obj, ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(b4);
        switch (b4) {
            case 1:
                ((AbstractChronology) obj).writeExternal(objectOutput);
                return;
            case 2:
                ((ChronoLocalDateTimeImpl) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((ChronoZonedDateTimeImpl) obj).writeExternal(objectOutput);
                return;
            case 4:
                ((JapaneseDate) obj).writeExternal(objectOutput);
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                ((JapaneseEra) obj).writeExternal(objectOutput);
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                ((HijrahDate) obj).writeExternal(objectOutput);
                return;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                ((MinguoDate) obj).writeExternal(objectOutput);
                return;
            case 8:
                ((ThaiBuddhistDate) obj).writeExternal(objectOutput);
                return;
            case 9:
                ((ChronoPeriodImpl) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        byte b4 = objectInput.readByte();
        this.type = b4;
        this.object = readInternal(b4, objectInput);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        writeInternal(this.type, this.object, objectOutput);
    }
}
