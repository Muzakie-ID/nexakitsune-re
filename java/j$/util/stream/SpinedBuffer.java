package j$.util.stream;

import j$.util.DesugarArrays;
import j$.util.Objects;
import j$.util.PrimitiveIterator;
import j$.util.Spliterator;
import j$.util.Spliterators;
import j$.util.function.Consumer$CC;
import j$.util.function.DoubleConsumer$CC;
import j$.util.function.IntConsumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
class SpinedBuffer extends AbstractSpinedBuffer implements Consumer, Iterable {
    protected Object[] curChunk = new Object[1 << this.initialChunkPower];
    protected Object[][] spine;

    /* JADX INFO: renamed from: j$.util.stream.SpinedBuffer$1Splitr, reason: invalid class name */
    class C1Splitr implements Spliterator {
        final int lastSpineElementFence;
        final int lastSpineIndex;
        Object[] splChunk;
        int splElementIndex;
        int splSpineIndex;

        C1Splitr(int i4, int i5, int i6, int i7) {
            this.splSpineIndex = i4;
            this.lastSpineIndex = i5;
            this.splElementIndex = i6;
            this.lastSpineElementFence = i7;
            Object[][] objArr = SpinedBuffer.this.spine;
            this.splChunk = objArr == null ? SpinedBuffer.this.curChunk : objArr[i4];
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 16464;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            int i4 = this.splSpineIndex;
            int i5 = this.lastSpineIndex;
            if (i4 == i5) {
                return ((long) this.lastSpineElementFence) - ((long) this.splElementIndex);
            }
            long[] jArr = SpinedBuffer.this.priorElementCount;
            return ((jArr[i5] + ((long) this.lastSpineElementFence)) - jArr[i4]) - ((long) this.splElementIndex);
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            int i4;
            Objects.requireNonNull(consumer);
            int i5 = this.splSpineIndex;
            int i6 = this.lastSpineIndex;
            if (i5 < i6 || (i5 == i6 && this.splElementIndex < this.lastSpineElementFence)) {
                int i7 = this.splElementIndex;
                while (true) {
                    i4 = this.lastSpineIndex;
                    if (i5 >= i4) {
                        break;
                    }
                    Object[] objArr = SpinedBuffer.this.spine[i5];
                    while (i7 < objArr.length) {
                        consumer.accept(objArr[i7]);
                        i7++;
                    }
                    i5++;
                    i7 = 0;
                }
                Object[] objArr2 = this.splSpineIndex == i4 ? this.splChunk : SpinedBuffer.this.spine[i4];
                int i8 = this.lastSpineElementFence;
                while (i7 < i8) {
                    consumer.accept(objArr2[i7]);
                    i7++;
                }
                this.splSpineIndex = this.lastSpineIndex;
                this.splElementIndex = this.lastSpineElementFence;
            }
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ Comparator getComparator() {
            return Spliterator.CC.$default$getComparator(this);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ long getExactSizeIfKnown() {
            return Spliterator.CC.$default$getExactSizeIfKnown(this);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ boolean hasCharacteristics(int i4) {
            return Spliterator.CC.$default$hasCharacteristics(this, i4);
        }

        @Override // j$.util.Spliterator
        public boolean tryAdvance(Consumer consumer) {
            Objects.requireNonNull(consumer);
            int i4 = this.splSpineIndex;
            int i5 = this.lastSpineIndex;
            if (i4 >= i5 && (i4 != i5 || this.splElementIndex >= this.lastSpineElementFence)) {
                return false;
            }
            Object[] objArr = this.splChunk;
            int i6 = this.splElementIndex;
            this.splElementIndex = i6 + 1;
            consumer.accept(objArr[i6]);
            if (this.splElementIndex == this.splChunk.length) {
                this.splElementIndex = 0;
                int i7 = this.splSpineIndex + 1;
                this.splSpineIndex = i7;
                Object[][] objArr2 = SpinedBuffer.this.spine;
                if (objArr2 != null && i7 <= this.lastSpineIndex) {
                    this.splChunk = objArr2[i7];
                }
            }
            return true;
        }

        @Override // j$.util.Spliterator
        public Spliterator trySplit() {
            int i4 = this.splSpineIndex;
            int i5 = this.lastSpineIndex;
            if (i4 < i5) {
                SpinedBuffer spinedBuffer = SpinedBuffer.this;
                C1Splitr c1Splitr = spinedBuffer.new C1Splitr(i4, i5 - 1, this.splElementIndex, spinedBuffer.spine[i5 - 1].length);
                int i6 = this.lastSpineIndex;
                this.splSpineIndex = i6;
                this.splElementIndex = 0;
                this.splChunk = SpinedBuffer.this.spine[i6];
                return c1Splitr;
            }
            if (i4 != i5) {
                return null;
            }
            int i7 = this.lastSpineElementFence;
            int i8 = this.splElementIndex;
            int i9 = (i7 - i8) / 2;
            if (i9 == 0) {
                return null;
            }
            Spliterator spliterator = DesugarArrays.spliterator(this.splChunk, i8, i8 + i9);
            this.splElementIndex += i9;
            return spliterator;
        }
    }

    static class OfDouble extends OfPrimitive implements DoubleConsumer {

        /* JADX INFO: renamed from: j$.util.stream.SpinedBuffer$OfDouble$1Splitr, reason: invalid class name */
        class C1Splitr extends OfPrimitive.BaseSpliterator implements Spliterator.OfDouble {
            C1Splitr(int i4, int i5, int i6, int i7) {
                super(i4, i5, i6, i7);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(double[] dArr, int i4, DoubleConsumer doubleConsumer) {
                doubleConsumer.accept(dArr[i4]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfDouble arraySpliterator(double[] dArr, int i4, int i5) {
                return DesugarArrays.spliterator(dArr, i4, i5 + i4);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ void forEachRemaining(Consumer consumer) {
                Spliterator.OfDouble.CC.$default$forEachRemaining(this, consumer);
            }

            @Override // j$.util.Spliterator.OfDouble
            public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
                super.forEachRemaining((Object) doubleConsumer);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public C1Splitr newSpliterator(int i4, int i5, int i6, int i7) {
                return OfDouble.this.new C1Splitr(i4, i5, i6, i7);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ boolean tryAdvance(Consumer consumer) {
                return Spliterator.OfDouble.CC.$default$tryAdvance(this, consumer);
            }

            @Override // j$.util.Spliterator.OfDouble
            public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
                return super.tryAdvance((Object) doubleConsumer);
            }

            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
                return (Spliterator.OfDouble) super.trySplit();
            }
        }

        OfDouble() {
        }

        OfDouble(int i4) {
            super(i4);
        }

        public void accept(double d4) {
            preAccept();
            double[] dArr = (double[]) this.curChunk;
            int i4 = this.elementIndex;
            this.elementIndex = i4 + 1;
            dArr[i4] = d4;
        }

        public /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
            return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(double[] dArr, int i4, int i5, DoubleConsumer doubleConsumer) {
            while (i4 < i5) {
                doubleConsumer.accept(dArr[i4]);
                i4++;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(double[] dArr) {
            return dArr.length;
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer consumer) {
            if (consumer instanceof DoubleConsumer) {
                forEach((DoubleConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        public double get(long j4) {
            int iChunkFor = chunkFor(j4);
            return (this.spineIndex == 0 && iChunkFor == 0) ? ((double[]) this.curChunk)[(int) j4] : ((double[][]) this.spine)[iChunkFor][(int) (j4 - this.priorElementCount[iChunkFor])];
        }

        @Override // java.lang.Iterable
        public PrimitiveIterator.OfDouble iterator() {
            return Spliterators.iterator(spliterator());
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public double[] newArray(int i4) {
            return new double[i4];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public double[][] newArrayArray(int i4) {
            return new double[i4][];
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, j$.util.stream.Node.OfPrimitive, j$.util.stream.Node
        public Spliterator.OfDouble spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            double[] dArr = (double[]) asPrimitiveArray();
            return dArr.length < 200 ? String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(dArr)) : String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(Arrays.copyOf(dArr, 200)));
        }
    }

    static class OfInt extends OfPrimitive implements IntConsumer {

        /* JADX INFO: renamed from: j$.util.stream.SpinedBuffer$OfInt$1Splitr, reason: invalid class name */
        class C1Splitr extends OfPrimitive.BaseSpliterator implements Spliterator.OfInt {
            C1Splitr(int i4, int i5, int i6, int i7) {
                super(i4, i5, i6, i7);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(int[] iArr, int i4, IntConsumer intConsumer) {
                intConsumer.accept(iArr[i4]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfInt arraySpliterator(int[] iArr, int i4, int i5) {
                return DesugarArrays.spliterator(iArr, i4, i5 + i4);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ void forEachRemaining(Consumer consumer) {
                Spliterator.OfInt.CC.$default$forEachRemaining(this, consumer);
            }

            @Override // j$.util.Spliterator.OfInt
            public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
                super.forEachRemaining((Object) intConsumer);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public C1Splitr newSpliterator(int i4, int i5, int i6, int i7) {
                return OfInt.this.new C1Splitr(i4, i5, i6, i7);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ boolean tryAdvance(Consumer consumer) {
                return Spliterator.OfInt.CC.$default$tryAdvance(this, consumer);
            }

            @Override // j$.util.Spliterator.OfInt
            public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
                return super.tryAdvance((Object) intConsumer);
            }

            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
                return (Spliterator.OfInt) super.trySplit();
            }
        }

        OfInt() {
        }

        OfInt(int i4) {
            super(i4);
        }

        public void accept(int i4) {
            preAccept();
            int[] iArr = (int[]) this.curChunk;
            int i5 = this.elementIndex;
            this.elementIndex = i5 + 1;
            iArr[i5] = i4;
        }

        public /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
            return IntConsumer$CC.$default$andThen(this, intConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(int[] iArr, int i4, int i5, IntConsumer intConsumer) {
            while (i4 < i5) {
                intConsumer.accept(iArr[i4]);
                i4++;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(int[] iArr) {
            return iArr.length;
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer consumer) {
            if (consumer instanceof IntConsumer) {
                forEach((IntConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        public int get(long j4) {
            int iChunkFor = chunkFor(j4);
            return (this.spineIndex == 0 && iChunkFor == 0) ? ((int[]) this.curChunk)[(int) j4] : ((int[][]) this.spine)[iChunkFor][(int) (j4 - this.priorElementCount[iChunkFor])];
        }

        @Override // java.lang.Iterable
        public PrimitiveIterator.OfInt iterator() {
            return Spliterators.iterator(spliterator());
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public int[] newArray(int i4) {
            return new int[i4];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public int[][] newArrayArray(int i4) {
            return new int[i4][];
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, j$.util.stream.Node.OfPrimitive, j$.util.stream.Node
        public Spliterator.OfInt spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            int[] iArr = (int[]) asPrimitiveArray();
            return iArr.length < 200 ? String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(iArr)) : String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(Arrays.copyOf(iArr, 200)));
        }
    }

    static class OfLong extends OfPrimitive implements LongConsumer {

        /* JADX INFO: renamed from: j$.util.stream.SpinedBuffer$OfLong$1Splitr, reason: invalid class name */
        class C1Splitr extends OfPrimitive.BaseSpliterator implements Spliterator.OfLong {
            C1Splitr(int i4, int i5, int i6, int i7) {
                super(i4, i5, i6, i7);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(long[] jArr, int i4, LongConsumer longConsumer) {
                longConsumer.accept(jArr[i4]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfLong arraySpliterator(long[] jArr, int i4, int i5) {
                return DesugarArrays.spliterator(jArr, i4, i5 + i4);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ void forEachRemaining(Consumer consumer) {
                Spliterator.OfLong.CC.$default$forEachRemaining(this, consumer);
            }

            @Override // j$.util.Spliterator.OfLong
            public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
                super.forEachRemaining((Object) longConsumer);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public C1Splitr newSpliterator(int i4, int i5, int i6, int i7) {
                return OfLong.this.new C1Splitr(i4, i5, i6, i7);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ boolean tryAdvance(Consumer consumer) {
                return Spliterator.OfLong.CC.$default$tryAdvance(this, consumer);
            }

            @Override // j$.util.Spliterator.OfLong
            public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
                return super.tryAdvance((Object) longConsumer);
            }

            @Override // j$.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
                return (Spliterator.OfLong) super.trySplit();
            }
        }

        OfLong() {
        }

        OfLong(int i4) {
            super(i4);
        }

        public void accept(long j4) {
            preAccept();
            long[] jArr = (long[]) this.curChunk;
            int i4 = this.elementIndex;
            this.elementIndex = i4 + 1;
            jArr[i4] = j4;
        }

        public /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
            return LongConsumer$CC.$default$andThen(this, longConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(long[] jArr, int i4, int i5, LongConsumer longConsumer) {
            while (i4 < i5) {
                longConsumer.accept(jArr[i4]);
                i4++;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(long[] jArr) {
            return jArr.length;
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer consumer) {
            if (consumer instanceof LongConsumer) {
                forEach((LongConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        public long get(long j4) {
            int iChunkFor = chunkFor(j4);
            return (this.spineIndex == 0 && iChunkFor == 0) ? ((long[]) this.curChunk)[(int) j4] : ((long[][]) this.spine)[iChunkFor][(int) (j4 - this.priorElementCount[iChunkFor])];
        }

        @Override // java.lang.Iterable
        public PrimitiveIterator.OfLong iterator() {
            return Spliterators.iterator(spliterator());
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public long[] newArray(int i4) {
            return new long[i4];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.SpinedBuffer.OfPrimitive
        public long[][] newArrayArray(int i4) {
            return new long[i4][];
        }

        @Override // j$.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, j$.util.stream.Node.OfPrimitive, j$.util.stream.Node
        public Spliterator.OfLong spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            long[] jArr = (long[]) asPrimitiveArray();
            return jArr.length < 200 ? String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(jArr)) : String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.spineIndex), Arrays.toString(Arrays.copyOf(jArr, 200)));
        }
    }

    static abstract class OfPrimitive extends AbstractSpinedBuffer implements Iterable {
        Object curChunk;
        Object[] spine;

        abstract class BaseSpliterator implements Spliterator.OfPrimitive {
            final int lastSpineElementFence;
            final int lastSpineIndex;
            Object splChunk;
            int splElementIndex;
            int splSpineIndex;

            BaseSpliterator(int i4, int i5, int i6, int i7) {
                this.splSpineIndex = i4;
                this.lastSpineIndex = i5;
                this.splElementIndex = i6;
                this.lastSpineElementFence = i7;
                Object[] objArr = OfPrimitive.this.spine;
                this.splChunk = objArr == null ? OfPrimitive.this.curChunk : objArr[i4];
            }

            abstract void arrayForOne(Object obj, int i4, Object obj2);

            abstract Spliterator.OfPrimitive arraySpliterator(Object obj, int i4, int i5);

            @Override // j$.util.Spliterator
            public int characteristics() {
                return 16464;
            }

            @Override // j$.util.Spliterator
            public long estimateSize() {
                int i4 = this.splSpineIndex;
                int i5 = this.lastSpineIndex;
                if (i4 == i5) {
                    return ((long) this.lastSpineElementFence) - ((long) this.splElementIndex);
                }
                long[] jArr = OfPrimitive.this.priorElementCount;
                return ((jArr[i5] + ((long) this.lastSpineElementFence)) - jArr[i4]) - ((long) this.splElementIndex);
            }

            @Override // j$.util.Spliterator.OfPrimitive
            public void forEachRemaining(Object obj) {
                int i4;
                Objects.requireNonNull(obj);
                int i5 = this.splSpineIndex;
                int i6 = this.lastSpineIndex;
                if (i5 < i6 || (i5 == i6 && this.splElementIndex < this.lastSpineElementFence)) {
                    int i7 = this.splElementIndex;
                    while (true) {
                        i4 = this.lastSpineIndex;
                        if (i5 >= i4) {
                            break;
                        }
                        OfPrimitive ofPrimitive = OfPrimitive.this;
                        Object obj2 = ofPrimitive.spine[i5];
                        ofPrimitive.arrayForEach(obj2, i7, ofPrimitive.arrayLength(obj2), obj);
                        i5++;
                        i7 = 0;
                    }
                    OfPrimitive.this.arrayForEach(this.splSpineIndex == i4 ? this.splChunk : OfPrimitive.this.spine[i4], i7, this.lastSpineElementFence, obj);
                    this.splSpineIndex = this.lastSpineIndex;
                    this.splElementIndex = this.lastSpineElementFence;
                }
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ Comparator getComparator() {
                return Spliterator.CC.$default$getComparator(this);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ long getExactSizeIfKnown() {
                return Spliterator.CC.$default$getExactSizeIfKnown(this);
            }

            @Override // j$.util.Spliterator
            public /* synthetic */ boolean hasCharacteristics(int i4) {
                return Spliterator.CC.$default$hasCharacteristics(this, i4);
            }

            abstract Spliterator.OfPrimitive newSpliterator(int i4, int i5, int i6, int i7);

            @Override // j$.util.Spliterator.OfPrimitive
            public boolean tryAdvance(Object obj) {
                Objects.requireNonNull(obj);
                int i4 = this.splSpineIndex;
                int i5 = this.lastSpineIndex;
                if (i4 >= i5 && (i4 != i5 || this.splElementIndex >= this.lastSpineElementFence)) {
                    return false;
                }
                Object obj2 = this.splChunk;
                int i6 = this.splElementIndex;
                this.splElementIndex = i6 + 1;
                arrayForOne(obj2, i6, obj);
                if (this.splElementIndex == OfPrimitive.this.arrayLength(this.splChunk)) {
                    this.splElementIndex = 0;
                    int i7 = this.splSpineIndex + 1;
                    this.splSpineIndex = i7;
                    Object[] objArr = OfPrimitive.this.spine;
                    if (objArr != null && i7 <= this.lastSpineIndex) {
                        this.splChunk = objArr[i7];
                    }
                }
                return true;
            }

            @Override // j$.util.Spliterator
            public Spliterator.OfPrimitive trySplit() {
                int i4 = this.splSpineIndex;
                int i5 = this.lastSpineIndex;
                if (i4 < i5) {
                    int i6 = this.splElementIndex;
                    OfPrimitive ofPrimitive = OfPrimitive.this;
                    Spliterator.OfPrimitive ofPrimitiveNewSpliterator = newSpliterator(i4, i5 - 1, i6, ofPrimitive.arrayLength(ofPrimitive.spine[i5 - 1]));
                    int i7 = this.lastSpineIndex;
                    this.splSpineIndex = i7;
                    this.splElementIndex = 0;
                    this.splChunk = OfPrimitive.this.spine[i7];
                    return ofPrimitiveNewSpliterator;
                }
                if (i4 != i5) {
                    return null;
                }
                int i8 = this.lastSpineElementFence;
                int i9 = this.splElementIndex;
                int i10 = (i8 - i9) / 2;
                if (i10 == 0) {
                    return null;
                }
                Spliterator.OfPrimitive ofPrimitiveArraySpliterator = arraySpliterator(this.splChunk, i9, i10);
                this.splElementIndex += i10;
                return ofPrimitiveArraySpliterator;
            }
        }

        OfPrimitive() {
            this.curChunk = newArray(1 << this.initialChunkPower);
        }

        OfPrimitive(int i4) {
            super(i4);
            this.curChunk = newArray(1 << this.initialChunkPower);
        }

        private void inflateSpine() {
            if (this.spine == null) {
                Object[] objArrNewArrayArray = newArrayArray(8);
                this.spine = objArrNewArrayArray;
                this.priorElementCount = new long[8];
                objArrNewArrayArray[0] = this.curChunk;
            }
        }

        protected abstract void arrayForEach(Object obj, int i4, int i5, Object obj2);

        protected abstract int arrayLength(Object obj);

        public Object asPrimitiveArray() {
            long jCount = count();
            if (jCount >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            Object objNewArray = newArray((int) jCount);
            copyInto(objNewArray, 0);
            return objNewArray;
        }

        protected long capacity() {
            int i4 = this.spineIndex;
            if (i4 == 0) {
                return arrayLength(this.curChunk);
            }
            return ((long) arrayLength(this.spine[i4])) + this.priorElementCount[i4];
        }

        protected int chunkFor(long j4) {
            if (this.spineIndex == 0) {
                if (j4 < this.elementIndex) {
                    return 0;
                }
                throw new IndexOutOfBoundsException(Long.toString(j4));
            }
            if (j4 >= count()) {
                throw new IndexOutOfBoundsException(Long.toString(j4));
            }
            for (int i4 = 0; i4 <= this.spineIndex; i4++) {
                if (j4 < this.priorElementCount[i4] + ((long) arrayLength(this.spine[i4]))) {
                    return i4;
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j4));
        }

        @Override // j$.util.stream.AbstractSpinedBuffer
        public void clear() {
            Object[] objArr = this.spine;
            if (objArr != null) {
                this.curChunk = objArr[0];
                this.spine = null;
                this.priorElementCount = null;
            }
            this.elementIndex = 0;
            this.spineIndex = 0;
        }

        public void copyInto(Object obj, int i4) {
            long j4 = i4;
            long jCount = count() + j4;
            if (jCount > arrayLength(obj) || jCount < j4) {
                throw new IndexOutOfBoundsException("does not fit");
            }
            if (this.spineIndex == 0) {
                System.arraycopy(this.curChunk, 0, obj, i4, this.elementIndex);
                return;
            }
            for (int i5 = 0; i5 < this.spineIndex; i5++) {
                Object obj2 = this.spine[i5];
                System.arraycopy(obj2, 0, obj, i4, arrayLength(obj2));
                i4 += arrayLength(this.spine[i5]);
            }
            int i6 = this.elementIndex;
            if (i6 > 0) {
                System.arraycopy(this.curChunk, 0, obj, i4, i6);
            }
        }

        protected final void ensureCapacity(long j4) {
            long jCapacity = capacity();
            if (j4 <= jCapacity) {
                return;
            }
            inflateSpine();
            int i4 = this.spineIndex;
            while (true) {
                i4++;
                if (j4 <= jCapacity) {
                    return;
                }
                Object[] objArr = this.spine;
                if (i4 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.spine = Arrays.copyOf(objArr, length);
                    this.priorElementCount = Arrays.copyOf(this.priorElementCount, length);
                }
                int iChunkSize = chunkSize(i4);
                this.spine[i4] = newArray(iChunkSize);
                long[] jArr = this.priorElementCount;
                int i5 = i4 - 1;
                jArr[i4] = jArr[i5] + ((long) arrayLength(this.spine[i5]));
                jCapacity += (long) iChunkSize;
            }
        }

        public void forEach(Object obj) {
            for (int i4 = 0; i4 < this.spineIndex; i4++) {
                Object obj2 = this.spine[i4];
                arrayForEach(obj2, 0, arrayLength(obj2), obj);
            }
            arrayForEach(this.curChunk, 0, this.elementIndex, obj);
        }

        protected void increaseCapacity() {
            ensureCapacity(capacity() + 1);
        }

        public abstract Object newArray(int i4);

        protected abstract Object[] newArrayArray(int i4);

        protected void preAccept() {
            if (this.elementIndex == arrayLength(this.curChunk)) {
                inflateSpine();
                int i4 = this.spineIndex;
                int i5 = i4 + 1;
                Object[] objArr = this.spine;
                if (i5 >= objArr.length || objArr[i4 + 1] == null) {
                    increaseCapacity();
                }
                this.elementIndex = 0;
                int i6 = this.spineIndex + 1;
                this.spineIndex = i6;
                this.curChunk = this.spine[i6];
            }
        }

        public abstract Spliterator spliterator();

        @Override // java.lang.Iterable
        public /* synthetic */ java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(spliterator());
        }
    }

    SpinedBuffer() {
    }

    private void inflateSpine() {
        if (this.spine == null) {
            Object[][] objArr = new Object[8][];
            this.spine = objArr;
            this.priorElementCount = new long[8];
            objArr[0] = this.curChunk;
        }
    }

    public void accept(Object obj) {
        if (this.elementIndex == this.curChunk.length) {
            inflateSpine();
            int i4 = this.spineIndex;
            int i5 = i4 + 1;
            Object[][] objArr = this.spine;
            if (i5 >= objArr.length || objArr[i4 + 1] == null) {
                increaseCapacity();
            }
            this.elementIndex = 0;
            int i6 = this.spineIndex + 1;
            this.spineIndex = i6;
            this.curChunk = this.spine[i6];
        }
        Object[] objArr2 = this.curChunk;
        int i7 = this.elementIndex;
        this.elementIndex = i7 + 1;
        objArr2[i7] = obj;
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public Object[] asArray(IntFunction intFunction) {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) jCount);
        copyInto(objArr, 0);
        return objArr;
    }

    protected long capacity() {
        int i4 = this.spineIndex;
        if (i4 == 0) {
            return this.curChunk.length;
        }
        return ((long) this.spine[i4].length) + this.priorElementCount[i4];
    }

    @Override // j$.util.stream.AbstractSpinedBuffer
    public void clear() {
        Object[][] objArr = this.spine;
        if (objArr != null) {
            this.curChunk = objArr[0];
            int i4 = 0;
            while (true) {
                Object[] objArr2 = this.curChunk;
                if (i4 >= objArr2.length) {
                    break;
                }
                objArr2[i4] = null;
                i4++;
            }
            this.spine = null;
            this.priorElementCount = null;
        } else {
            for (int i5 = 0; i5 < this.elementIndex; i5++) {
                this.curChunk[i5] = null;
            }
        }
        this.elementIndex = 0;
        this.spineIndex = 0;
    }

    public void copyInto(Object[] objArr, int i4) {
        long j4 = i4;
        long jCount = count() + j4;
        if (jCount > objArr.length || jCount < j4) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.spineIndex == 0) {
            System.arraycopy(this.curChunk, 0, objArr, i4, this.elementIndex);
            return;
        }
        for (int i5 = 0; i5 < this.spineIndex; i5++) {
            Object[] objArr2 = this.spine[i5];
            System.arraycopy(objArr2, 0, objArr, i4, objArr2.length);
            i4 += this.spine[i5].length;
        }
        int i6 = this.elementIndex;
        if (i6 > 0) {
            System.arraycopy(this.curChunk, 0, objArr, i4, i6);
        }
    }

    protected final void ensureCapacity(long j4) {
        long jCapacity = capacity();
        if (j4 <= jCapacity) {
            return;
        }
        inflateSpine();
        int i4 = this.spineIndex;
        while (true) {
            i4++;
            if (j4 <= jCapacity) {
                return;
            }
            Object[][] objArr = this.spine;
            if (i4 >= objArr.length) {
                int length = objArr.length * 2;
                this.spine = (Object[][]) Arrays.copyOf(objArr, length);
                this.priorElementCount = Arrays.copyOf(this.priorElementCount, length);
            }
            int iChunkSize = chunkSize(i4);
            Object[][] objArr2 = this.spine;
            objArr2[i4] = new Object[iChunkSize];
            long[] jArr = this.priorElementCount;
            int i5 = i4 - 1;
            jArr[i4] = jArr[i5] + ((long) objArr2[i5].length);
            jCapacity += (long) iChunkSize;
        }
    }

    public void forEach(Consumer consumer) {
        for (int i4 = 0; i4 < this.spineIndex; i4++) {
            for (Object obj : this.spine[i4]) {
                consumer.accept(obj);
            }
        }
        for (int i5 = 0; i5 < this.elementIndex; i5++) {
            consumer.accept(this.curChunk[i5]);
        }
    }

    public Object get(long j4) {
        if (this.spineIndex == 0) {
            if (j4 < this.elementIndex) {
                return this.curChunk[(int) j4];
            }
            throw new IndexOutOfBoundsException(Long.toString(j4));
        }
        if (j4 >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j4));
        }
        for (int i4 = 0; i4 <= this.spineIndex; i4++) {
            long j5 = this.priorElementCount[i4];
            Object[] objArr = this.spine[i4];
            if (j4 < ((long) objArr.length) + j5) {
                return objArr[(int) (j4 - j5)];
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j4));
    }

    protected void increaseCapacity() {
        ensureCapacity(capacity() + 1);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return Spliterators.iterator(spliterator());
    }

    public Spliterator spliterator() {
        return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
    }

    @Override // java.lang.Iterable
    public /* synthetic */ java.util.Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    public String toString() {
        final ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new Consumer() { // from class: j$.util.stream.SpinedBuffer$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add(obj);
            }

            public /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return "SpinedBuffer:" + arrayList.toString();
    }
}
