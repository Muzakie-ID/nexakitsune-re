package j$.util.stream;

import j$.util.function.Consumer$CC;
import j$.util.function.DoubleConsumer$CC;
import j$.util.function.IntConsumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
abstract class StreamSpliterators$ArrayBuffer {
    int index;

    static final class OfDouble extends OfPrimitive implements DoubleConsumer {
        final double[] array;

        OfDouble(int i4) {
            this.array = new double[i4];
        }

        @Override // java.util.function.DoubleConsumer
        public void accept(double d4) {
            double[] dArr = this.array;
            int i4 = ((OfPrimitive) this).index;
            ((OfPrimitive) this).index = i4 + 1;
            dArr[i4] = d4;
        }

        public /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
            return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // j$.util.stream.StreamSpliterators$ArrayBuffer.OfPrimitive
        public void forEach(DoubleConsumer doubleConsumer, long j4) {
            for (int i4 = 0; i4 < j4; i4++) {
                doubleConsumer.accept(this.array[i4]);
            }
        }
    }

    static final class OfInt extends OfPrimitive implements IntConsumer {
        final int[] array;

        OfInt(int i4) {
            this.array = new int[i4];
        }

        @Override // java.util.function.IntConsumer
        public void accept(int i4) {
            int[] iArr = this.array;
            int i5 = ((OfPrimitive) this).index;
            ((OfPrimitive) this).index = i5 + 1;
            iArr[i5] = i4;
        }

        public /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
            return IntConsumer$CC.$default$andThen(this, intConsumer);
        }

        @Override // j$.util.stream.StreamSpliterators$ArrayBuffer.OfPrimitive
        public void forEach(IntConsumer intConsumer, long j4) {
            for (int i4 = 0; i4 < j4; i4++) {
                intConsumer.accept(this.array[i4]);
            }
        }
    }

    static final class OfLong extends OfPrimitive implements LongConsumer {
        final long[] array;

        OfLong(int i4) {
            this.array = new long[i4];
        }

        @Override // java.util.function.LongConsumer
        public void accept(long j4) {
            long[] jArr = this.array;
            int i4 = ((OfPrimitive) this).index;
            ((OfPrimitive) this).index = i4 + 1;
            jArr[i4] = j4;
        }

        public /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
            return LongConsumer$CC.$default$andThen(this, longConsumer);
        }

        @Override // j$.util.stream.StreamSpliterators$ArrayBuffer.OfPrimitive
        public void forEach(LongConsumer longConsumer, long j4) {
            for (int i4 = 0; i4 < j4; i4++) {
                longConsumer.accept(this.array[i4]);
            }
        }
    }

    static abstract class OfPrimitive extends StreamSpliterators$ArrayBuffer {
        int index;

        OfPrimitive() {
        }

        abstract void forEach(Object obj, long j4);

        @Override // j$.util.stream.StreamSpliterators$ArrayBuffer
        void reset() {
            this.index = 0;
        }
    }

    static final class OfRef extends StreamSpliterators$ArrayBuffer implements Consumer {
        final Object[] array;

        OfRef(int i4) {
            this.array = new Object[i4];
        }

        @Override // java.util.function.Consumer
        public void accept(Object obj) {
            Object[] objArr = this.array;
            int i4 = this.index;
            this.index = i4 + 1;
            objArr[i4] = obj;
        }

        public /* synthetic */ Consumer andThen(Consumer consumer) {
            return Consumer$CC.$default$andThen(this, consumer);
        }

        public void forEach(Consumer consumer, long j4) {
            for (int i4 = 0; i4 < j4; i4++) {
                consumer.accept(this.array[i4]);
            }
        }
    }

    StreamSpliterators$ArrayBuffer() {
    }

    void reset() {
        this.index = 0;
    }
}
