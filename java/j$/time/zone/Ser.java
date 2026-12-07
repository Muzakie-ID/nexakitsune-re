package j$.time.zone;

import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes2.dex */
final class Ser implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;
    private Object object;
    private byte type;

    public Ser() {
    }

    Ser(byte b4, Object obj) {
        this.type = b4;
        this.object = obj;
    }

    static long readEpochSec(DataInput dataInput) {
        int i4 = dataInput.readByte() & 255;
        if (i4 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i4 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    private static Object readInternal(byte b4, DataInput dataInput) throws StreamCorruptedException {
        if (b4 == 1) {
            return ZoneRules.readExternal(dataInput);
        }
        if (b4 == 2) {
            return ZoneOffsetTransition.readExternal(dataInput);
        }
        if (b4 == 3) {
            return ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        if (b4 == 100) {
            return ZoneRules.readExternalTimeZone(dataInput);
        }
        throw new StreamCorruptedException("Unknown serialized type");
    }

    static ZoneOffset readOffset(DataInput dataInput) throws IOException {
        byte b4 = dataInput.readByte();
        return b4 == 127 ? ZoneOffset.ofTotalSeconds(dataInput.readInt()) : ZoneOffset.ofTotalSeconds(b4 * 900);
    }

    private Object readResolve() {
        return this.object;
    }

    static void writeEpochSec(long j4, DataOutput dataOutput) throws IOException {
        if (j4 < -4575744000L || j4 >= 10413792000L || j4 % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j4);
        } else {
            int i4 = (int) ((j4 + 4575744000L) / 900);
            dataOutput.writeByte((i4 >>> 16) & 255);
            dataOutput.writeByte((i4 >>> 8) & 255);
            dataOutput.writeByte(i4 & 255);
        }
    }

    private static void writeInternal(byte b4, Object obj, DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(b4);
        if (b4 == 1) {
            ((ZoneRules) obj).writeExternal(dataOutput);
            return;
        }
        if (b4 == 2) {
            ((ZoneOffsetTransition) obj).writeExternal(dataOutput);
        } else if (b4 == 3) {
            ((ZoneOffsetTransitionRule) obj).writeExternal(dataOutput);
        } else {
            if (b4 != 100) {
                throw new InvalidClassException("Unknown serialized type");
            }
            ((ZoneRules) obj).writeExternalTimeZone(dataOutput);
        }
    }

    static void writeOffset(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int totalSeconds = zoneOffset.getTotalSeconds();
        int i4 = totalSeconds % 900 == 0 ? totalSeconds / 900 : 127;
        dataOutput.writeByte(i4);
        if (i4 == 127) {
            dataOutput.writeInt(totalSeconds);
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
