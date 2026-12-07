package j$.util.stream;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractSpinedBuffer {
    protected int elementIndex;
    protected final int initialChunkPower;
    protected long[] priorElementCount;
    protected int spineIndex;

    protected AbstractSpinedBuffer() {
        this.initialChunkPower = 4;
    }

    protected AbstractSpinedBuffer(int i4) {
        if (i4 >= 0) {
            this.initialChunkPower = Math.max(4, 32 - Integer.numberOfLeadingZeros(i4 - 1));
            return;
        }
        throw new IllegalArgumentException("Illegal Capacity: " + i4);
    }

    protected int chunkSize(int i4) {
        return 1 << ((i4 == 0 || i4 == 1) ? this.initialChunkPower : Math.min((this.initialChunkPower + i4) - 1, 30));
    }

    public abstract void clear();

    public long count() {
        int i4 = this.spineIndex;
        return i4 == 0 ? this.elementIndex : this.priorElementCount[i4] + ((long) this.elementIndex);
    }
}
