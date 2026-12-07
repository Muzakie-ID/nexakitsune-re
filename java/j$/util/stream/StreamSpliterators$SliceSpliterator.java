package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import j$.util.function.DoubleConsumer$CC;
import j$.util.function.IntConsumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
abstract class StreamSpliterators$SliceSpliterator {
    long fence;
    long index;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Spliterator f2318s;
    final long sliceFence;
    final long sliceOrigin;

    static final class OfDouble extends OfPrimitive implements Spliterator.OfDouble {
        OfDouble(Spliterator.OfDouble ofDouble, long j4, long j5) {
            super(ofDouble, j4, j5);
        }

        OfDouble(Spliterator.OfDouble ofDouble, long j4, long j5, long j6, long j7) {
            super(ofDouble, j4, j5, j6, j7);
        }

        static /* synthetic */ void lambda$emptyConsumer$0(double d4) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive
        public DoubleConsumer emptyConsumer() {
            return new DoubleConsumer() { // from class: j$.util.stream.StreamSpliterators$SliceSpliterator$OfDouble$$ExternalSyntheticLambda0
                @Override // java.util.function.DoubleConsumer
                public final void accept(double d4) {
                    StreamSpliterators$SliceSpliterator.OfDouble.lambda$emptyConsumer$0(d4);
                }

                public /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
                    return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
                }
            };
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfDouble.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfDouble
        public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
            super.forEachRemaining((Object) doubleConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator
        public Spliterator.OfDouble makeSpliterator(Spliterator.OfDouble ofDouble, long j4, long j5, long j6, long j7) {
            return new OfDouble(ofDouble, j4, j5, j6, j7);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfDouble.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfDouble
        public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
            return super.tryAdvance((Object) doubleConsumer);
        }

        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive, j$.util.stream.StreamSpliterators$SliceSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
        public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
            return (Spliterator.OfDouble) super.trySplit();
        }
    }

    static final class OfInt extends OfPrimitive implements Spliterator.OfInt {
        OfInt(Spliterator.OfInt ofInt, long j4, long j5) {
            super(ofInt, j4, j5);
        }

        OfInt(Spliterator.OfInt ofInt, long j4, long j5, long j6, long j7) {
            super(ofInt, j4, j5, j6, j7);
        }

        static /* synthetic */ void lambda$emptyConsumer$0(int i4) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive
        public IntConsumer emptyConsumer() {
            return new IntConsumer() { // from class: j$.util.stream.StreamSpliterators$SliceSpliterator$OfInt$$ExternalSyntheticLambda0
                @Override // java.util.function.IntConsumer
                public final void accept(int i4) {
                    StreamSpliterators$SliceSpliterator.OfInt.lambda$emptyConsumer$0(i4);
                }

                public /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                }
            };
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfInt.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfInt
        public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
            super.forEachRemaining((Object) intConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator
        public Spliterator.OfInt makeSpliterator(Spliterator.OfInt ofInt, long j4, long j5, long j6, long j7) {
            return new OfInt(ofInt, j4, j5, j6, j7);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfInt.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfInt
        public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
            return super.tryAdvance((Object) intConsumer);
        }

        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive, j$.util.stream.StreamSpliterators$SliceSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
        public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
            return (Spliterator.OfInt) super.trySplit();
        }
    }

    static final class OfLong extends OfPrimitive implements Spliterator.OfLong {
        OfLong(Spliterator.OfLong ofLong, long j4, long j5) {
            super(ofLong, j4, j5);
        }

        OfLong(Spliterator.OfLong ofLong, long j4, long j5, long j6, long j7) {
            super(ofLong, j4, j5, j6, j7);
        }

        static /* synthetic */ void lambda$emptyConsumer$0(long j4) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive
        public LongConsumer emptyConsumer() {
            return new LongConsumer() { // from class: j$.util.stream.StreamSpliterators$SliceSpliterator$OfLong$$ExternalSyntheticLambda0
                @Override // java.util.function.LongConsumer
                public final void accept(long j4) {
                    StreamSpliterators$SliceSpliterator.OfLong.lambda$emptyConsumer$0(j4);
                }

                public /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
                    return LongConsumer$CC.$default$andThen(this, longConsumer);
                }
            };
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfLong.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfLong
        public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
            super.forEachRemaining((Object) longConsumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator
        public Spliterator.OfLong makeSpliterator(Spliterator.OfLong ofLong, long j4, long j5, long j6, long j7) {
            return new OfLong(ofLong, j4, j5, j6, j7);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfLong.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfLong
        public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
            return super.tryAdvance((Object) longConsumer);
        }

        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator.OfPrimitive, j$.util.stream.StreamSpliterators$SliceSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
        public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
            return (Spliterator.OfLong) super.trySplit();
        }
    }

    static abstract class OfPrimitive extends StreamSpliterators$SliceSpliterator implements Spliterator.OfPrimitive {
        OfPrimitive(Spliterator.OfPrimitive ofPrimitive, long j4, long j5) {
            this(ofPrimitive, j4, j5, 0L, Math.min(ofPrimitive.estimateSize(), j5));
        }

        private OfPrimitive(Spliterator.OfPrimitive ofPrimitive, long j4, long j5, long j6, long j7) {
            super(ofPrimitive, j4, j5, j6, j7);
        }

        protected abstract Object emptyConsumer();

        @Override // j$.util.Spliterator.OfPrimitive
        public void forEachRemaining(Object obj) {
            Objects.requireNonNull(obj);
            long j4 = this.sliceOrigin;
            long j5 = this.fence;
            if (j4 >= j5) {
                return;
            }
            long j6 = this.index;
            if (j6 >= j5) {
                return;
            }
            if (j6 >= j4 && j6 + ((Spliterator.OfPrimitive) this.f2318s).estimateSize() <= this.sliceFence) {
                ((Spliterator.OfPrimitive) this.f2318s).forEachRemaining(obj);
                this.index = this.fence;
                return;
            }
            while (this.sliceOrigin > this.index) {
                ((Spliterator.OfPrimitive) this.f2318s).tryAdvance(emptyConsumer());
                this.index++;
            }
            while (this.index < this.fence) {
                ((Spliterator.OfPrimitive) this.f2318s).tryAdvance(obj);
                this.index++;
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

        @Override // j$.util.Spliterator.OfPrimitive
        public boolean tryAdvance(Object obj) {
            long j4;
            Objects.requireNonNull(obj);
            if (this.sliceOrigin >= this.fence) {
                return false;
            }
            while (true) {
                long j5 = this.sliceOrigin;
                j4 = this.index;
                if (j5 <= j4) {
                    break;
                }
                ((Spliterator.OfPrimitive) this.f2318s).tryAdvance(emptyConsumer());
                this.index++;
            }
            if (j4 >= this.fence) {
                return false;
            }
            this.index = j4 + 1;
            return ((Spliterator.OfPrimitive) this.f2318s).tryAdvance(obj);
        }

        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator, j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
        public /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
            return (Spliterator.OfPrimitive) super.trySplit();
        }
    }

    static final class OfRef extends StreamSpliterators$SliceSpliterator implements Spliterator {
        OfRef(Spliterator spliterator, long j4, long j5) {
            this(spliterator, j4, j5, 0L, Math.min(spliterator.estimateSize(), j5));
        }

        private OfRef(Spliterator spliterator, long j4, long j5, long j6, long j7) {
            super(spliterator, j4, j5, j6, j7);
        }

        static /* synthetic */ void lambda$forEachRemaining$1(Object obj) {
        }

        static /* synthetic */ void lambda$tryAdvance$0(Object obj) {
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            Objects.requireNonNull(consumer);
            long j4 = this.sliceOrigin;
            long j5 = this.fence;
            if (j4 >= j5) {
                return;
            }
            long j6 = this.index;
            if (j6 >= j5) {
                return;
            }
            if (j6 >= j4 && j6 + this.f2318s.estimateSize() <= this.sliceFence) {
                this.f2318s.forEachRemaining(consumer);
                this.index = this.fence;
                return;
            }
            while (this.sliceOrigin > this.index) {
                this.f2318s.tryAdvance(new Consumer() { // from class: j$.util.stream.StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        StreamSpliterators$SliceSpliterator.OfRef.lambda$forEachRemaining$1(obj);
                    }

                    public /* synthetic */ Consumer andThen(Consumer consumer2) {
                        return Consumer$CC.$default$andThen(this, consumer2);
                    }
                });
                this.index++;
            }
            while (this.index < this.fence) {
                this.f2318s.tryAdvance(consumer);
                this.index++;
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

        @Override // j$.util.stream.StreamSpliterators$SliceSpliterator
        protected Spliterator makeSpliterator(Spliterator spliterator, long j4, long j5, long j6, long j7) {
            return new OfRef(spliterator, j4, j5, j6, j7);
        }

        @Override // j$.util.Spliterator
        public boolean tryAdvance(Consumer consumer) {
            long j4;
            Objects.requireNonNull(consumer);
            if (this.sliceOrigin >= this.fence) {
                return false;
            }
            while (true) {
                long j5 = this.sliceOrigin;
                j4 = this.index;
                if (j5 <= j4) {
                    break;
                }
                this.f2318s.tryAdvance(new Consumer() { // from class: j$.util.stream.StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        StreamSpliterators$SliceSpliterator.OfRef.lambda$tryAdvance$0(obj);
                    }

                    public /* synthetic */ Consumer andThen(Consumer consumer2) {
                        return Consumer$CC.$default$andThen(this, consumer2);
                    }
                });
                this.index++;
            }
            if (j4 >= this.fence) {
                return false;
            }
            this.index = j4 + 1;
            return this.f2318s.tryAdvance(consumer);
        }
    }

    StreamSpliterators$SliceSpliterator(Spliterator spliterator, long j4, long j5, long j6, long j7) {
        this.f2318s = spliterator;
        this.sliceOrigin = j4;
        this.sliceFence = j5;
        this.index = j6;
        this.fence = j7;
    }

    public int characteristics() {
        return this.f2318s.characteristics();
    }

    public long estimateSize() {
        long j4 = this.sliceOrigin;
        long j5 = this.fence;
        if (j4 < j5) {
            return j5 - Math.max(j4, this.index);
        }
        return 0L;
    }

    protected abstract Spliterator makeSpliterator(Spliterator spliterator, long j4, long j5, long j6, long j7);

    public Spliterator trySplit() {
        long j4 = this.sliceOrigin;
        long j5 = this.fence;
        if (j4 >= j5 || this.index >= j5) {
            return null;
        }
        while (true) {
            Spliterator spliteratorTrySplit = this.f2318s.trySplit();
            if (spliteratorTrySplit == null) {
                return null;
            }
            long jEstimateSize = this.index + spliteratorTrySplit.estimateSize();
            long jMin = Math.min(jEstimateSize, this.sliceFence);
            long j6 = this.sliceOrigin;
            if (j6 >= jMin) {
                this.index = jMin;
            } else {
                long j7 = this.sliceFence;
                if (jMin < j7) {
                    long j8 = this.index;
                    if (j8 < j6 || jEstimateSize > j7) {
                        this.index = jMin;
                        return makeSpliterator(spliteratorTrySplit, j6, j7, j8, jMin);
                    }
                    this.index = jMin;
                    return spliteratorTrySplit;
                }
                this.f2318s = spliteratorTrySplit;
                this.fence = jMin;
            }
        }
    }
}
