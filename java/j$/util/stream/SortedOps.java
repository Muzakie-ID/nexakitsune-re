package j$.util.stream;

import j$.util.Collection;
import j$.util.List$CC;
import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes2.dex */
abstract class SortedOps {

    private static abstract class AbstractDoubleSortingSink extends Sink.ChainedDouble {
        protected boolean cancellationRequestedCalled;

        AbstractDoubleSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.ChainedDouble, j$.util.stream.Sink
        public final boolean cancellationRequested() {
            this.cancellationRequestedCalled = true;
            return false;
        }
    }

    private static abstract class AbstractIntSortingSink extends Sink.ChainedInt {
        protected boolean cancellationRequestedCalled;

        AbstractIntSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.ChainedInt, j$.util.stream.Sink
        public final boolean cancellationRequested() {
            this.cancellationRequestedCalled = true;
            return false;
        }
    }

    private static abstract class AbstractLongSortingSink extends Sink.ChainedLong {
        protected boolean cancellationRequestedCalled;

        AbstractLongSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.ChainedLong, j$.util.stream.Sink
        public final boolean cancellationRequested() {
            this.cancellationRequestedCalled = true;
            return false;
        }
    }

    private static abstract class AbstractRefSortingSink extends Sink.ChainedReference {
        protected boolean cancellationRequestedCalled;
        protected final Comparator comparator;

        AbstractRefSortingSink(Sink sink, Comparator comparator) {
            super(sink);
            this.comparator = comparator;
        }

        @Override // j$.util.stream.Sink.ChainedReference, j$.util.stream.Sink
        public final boolean cancellationRequested() {
            this.cancellationRequestedCalled = true;
            return false;
        }
    }

    private static final class DoubleSortingSink extends AbstractDoubleSortingSink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SpinedBuffer.OfDouble f2313b;

        DoubleSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfDouble, j$.util.stream.Sink, java.util.function.DoubleConsumer
        public void accept(double d4) {
            this.f2313b.accept(d4);
        }

        @Override // j$.util.stream.Sink.ChainedDouble, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.f2313b = j4 > 0 ? new SpinedBuffer.OfDouble((int) j4) : new SpinedBuffer.OfDouble();
        }

        @Override // j$.util.stream.Sink.ChainedDouble, j$.util.stream.Sink
        public void end() {
            double[] dArr = (double[]) this.f2313b.asPrimitiveArray();
            Arrays.sort(dArr);
            this.downstream.begin(dArr.length);
            int i4 = 0;
            if (this.cancellationRequestedCalled) {
                int length = dArr.length;
                while (i4 < length) {
                    double d4 = dArr[i4];
                    if (this.downstream.cancellationRequested()) {
                        break;
                    }
                    this.downstream.accept(d4);
                    i4++;
                }
            } else {
                int length2 = dArr.length;
                while (i4 < length2) {
                    this.downstream.accept(dArr[i4]);
                    i4++;
                }
            }
            this.downstream.end();
        }
    }

    private static final class IntSortingSink extends AbstractIntSortingSink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SpinedBuffer.OfInt f2314b;

        IntSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfInt, j$.util.stream.Sink
        public void accept(int i4) {
            this.f2314b.accept(i4);
        }

        @Override // j$.util.stream.Sink.ChainedInt, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.f2314b = j4 > 0 ? new SpinedBuffer.OfInt((int) j4) : new SpinedBuffer.OfInt();
        }

        @Override // j$.util.stream.Sink.ChainedInt, j$.util.stream.Sink
        public void end() {
            int[] iArr = (int[]) this.f2314b.asPrimitiveArray();
            Arrays.sort(iArr);
            this.downstream.begin(iArr.length);
            int i4 = 0;
            if (this.cancellationRequestedCalled) {
                int length = iArr.length;
                while (i4 < length) {
                    int i5 = iArr[i4];
                    if (this.downstream.cancellationRequested()) {
                        break;
                    }
                    this.downstream.accept(i5);
                    i4++;
                }
            } else {
                int length2 = iArr.length;
                while (i4 < length2) {
                    this.downstream.accept(iArr[i4]);
                    i4++;
                }
            }
            this.downstream.end();
        }
    }

    private static final class LongSortingSink extends AbstractLongSortingSink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SpinedBuffer.OfLong f2315b;

        LongSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfLong, j$.util.stream.Sink
        public void accept(long j4) {
            this.f2315b.accept(j4);
        }

        @Override // j$.util.stream.Sink.ChainedLong, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.f2315b = j4 > 0 ? new SpinedBuffer.OfLong((int) j4) : new SpinedBuffer.OfLong();
        }

        @Override // j$.util.stream.Sink.ChainedLong, j$.util.stream.Sink
        public void end() {
            long[] jArr = (long[]) this.f2315b.asPrimitiveArray();
            Arrays.sort(jArr);
            this.downstream.begin(jArr.length);
            int i4 = 0;
            if (this.cancellationRequestedCalled) {
                int length = jArr.length;
                while (i4 < length) {
                    long j4 = jArr[i4];
                    if (this.downstream.cancellationRequested()) {
                        break;
                    }
                    this.downstream.accept(j4);
                    i4++;
                }
            } else {
                int length2 = jArr.length;
                while (i4 < length2) {
                    this.downstream.accept(jArr[i4]);
                    i4++;
                }
            }
            this.downstream.end();
        }
    }

    private static final class OfDouble extends DoublePipeline.StatefulOp {
        OfDouble(AbstractPipeline abstractPipeline) {
            super(abstractPipeline, StreamShape.DOUBLE_VALUE, StreamOpFlag.IS_ORDERED | StreamOpFlag.IS_SORTED);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Node opEvaluateParallel(PipelineHelper pipelineHelper, Spliterator spliterator, IntFunction intFunction) {
            if (StreamOpFlag.SORTED.isKnown(pipelineHelper.getStreamAndOpFlags())) {
                return pipelineHelper.evaluate(spliterator, false, intFunction);
            }
            double[] dArr = (double[]) ((Node.OfDouble) pipelineHelper.evaluate(spliterator, true, intFunction)).asPrimitiveArray();
            Arrays.sort(dArr);
            return Nodes.node(dArr);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Sink opWrapSink(int i4, Sink sink) {
            Objects.requireNonNull(sink);
            if (StreamOpFlag.SORTED.isKnown(i4)) {
                return sink;
            }
            return StreamOpFlag.SIZED.isKnown(i4) ? new SizedDoubleSortingSink(sink) : new DoubleSortingSink(sink);
        }
    }

    private static final class OfInt extends IntPipeline.StatefulOp {
        OfInt(AbstractPipeline abstractPipeline) {
            super(abstractPipeline, StreamShape.INT_VALUE, StreamOpFlag.IS_ORDERED | StreamOpFlag.IS_SORTED);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Node opEvaluateParallel(PipelineHelper pipelineHelper, Spliterator spliterator, IntFunction intFunction) {
            if (StreamOpFlag.SORTED.isKnown(pipelineHelper.getStreamAndOpFlags())) {
                return pipelineHelper.evaluate(spliterator, false, intFunction);
            }
            int[] iArr = (int[]) ((Node.OfInt) pipelineHelper.evaluate(spliterator, true, intFunction)).asPrimitiveArray();
            Arrays.sort(iArr);
            return Nodes.node(iArr);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Sink opWrapSink(int i4, Sink sink) {
            Objects.requireNonNull(sink);
            if (StreamOpFlag.SORTED.isKnown(i4)) {
                return sink;
            }
            return StreamOpFlag.SIZED.isKnown(i4) ? new SizedIntSortingSink(sink) : new IntSortingSink(sink);
        }
    }

    private static final class OfLong extends LongPipeline.StatefulOp {
        OfLong(AbstractPipeline abstractPipeline) {
            super(abstractPipeline, StreamShape.LONG_VALUE, StreamOpFlag.IS_ORDERED | StreamOpFlag.IS_SORTED);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Node opEvaluateParallel(PipelineHelper pipelineHelper, Spliterator spliterator, IntFunction intFunction) {
            if (StreamOpFlag.SORTED.isKnown(pipelineHelper.getStreamAndOpFlags())) {
                return pipelineHelper.evaluate(spliterator, false, intFunction);
            }
            long[] jArr = (long[]) ((Node.OfLong) pipelineHelper.evaluate(spliterator, true, intFunction)).asPrimitiveArray();
            Arrays.sort(jArr);
            return Nodes.node(jArr);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Sink opWrapSink(int i4, Sink sink) {
            Objects.requireNonNull(sink);
            if (StreamOpFlag.SORTED.isKnown(i4)) {
                return sink;
            }
            return StreamOpFlag.SIZED.isKnown(i4) ? new SizedLongSortingSink(sink) : new LongSortingSink(sink);
        }
    }

    private static final class OfRef extends ReferencePipeline.StatefulOp {
        private final Comparator comparator;
        private final boolean isNaturalSort;

        OfRef(AbstractPipeline abstractPipeline) {
            super(abstractPipeline, StreamShape.REFERENCE, StreamOpFlag.IS_ORDERED | StreamOpFlag.IS_SORTED);
            this.isNaturalSort = true;
            this.comparator = j$.util.Comparator.CC.naturalOrder();
        }

        OfRef(AbstractPipeline abstractPipeline, Comparator comparator) {
            super(abstractPipeline, StreamShape.REFERENCE, StreamOpFlag.IS_ORDERED | StreamOpFlag.NOT_SORTED);
            this.isNaturalSort = false;
            this.comparator = (Comparator) Objects.requireNonNull(comparator);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Node opEvaluateParallel(PipelineHelper pipelineHelper, Spliterator spliterator, IntFunction intFunction) {
            if (StreamOpFlag.SORTED.isKnown(pipelineHelper.getStreamAndOpFlags()) && this.isNaturalSort) {
                return pipelineHelper.evaluate(spliterator, false, intFunction);
            }
            Object[] objArrAsArray = pipelineHelper.evaluate(spliterator, true, intFunction).asArray(intFunction);
            Arrays.sort(objArrAsArray, this.comparator);
            return Nodes.node(objArrAsArray);
        }

        @Override // j$.util.stream.AbstractPipeline
        public Sink opWrapSink(int i4, Sink sink) {
            Objects.requireNonNull(sink);
            if (StreamOpFlag.SORTED.isKnown(i4) && this.isNaturalSort) {
                return sink;
            }
            return StreamOpFlag.SIZED.isKnown(i4) ? new SizedRefSortingSink(sink, this.comparator) : new RefSortingSink(sink, this.comparator);
        }
    }

    private static final class RefSortingSink extends AbstractRefSortingSink {
        private ArrayList list;

        RefSortingSink(Sink sink, Comparator comparator) {
            super(sink, comparator);
        }

        @Override // java.util.function.Consumer
        public void accept(Object obj) {
            this.list.add(obj);
        }

        @Override // j$.util.stream.Sink.ChainedReference, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.list = j4 >= 0 ? new ArrayList((int) j4) : new ArrayList();
        }

        @Override // j$.util.stream.Sink.ChainedReference, j$.util.stream.Sink
        public void end() {
            List$CC.$default$sort(this.list, this.comparator);
            this.downstream.begin(this.list.size());
            if (this.cancellationRequestedCalled) {
                for (Object obj : this.list) {
                    if (this.downstream.cancellationRequested()) {
                        break;
                    } else {
                        this.downstream.accept(obj);
                    }
                }
            } else {
                ArrayList arrayList = this.list;
                final Sink sink = this.downstream;
                Objects.requireNonNull(sink);
                Collection.EL.forEach(arrayList, new Consumer() { // from class: j$.util.stream.SortedOps$RefSortingSink$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        sink.accept(obj2);
                    }

                    public /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            this.downstream.end();
            this.list = null;
        }
    }

    private static final class SizedDoubleSortingSink extends AbstractDoubleSortingSink {
        private double[] array;
        private int offset;

        SizedDoubleSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfDouble, j$.util.stream.Sink, java.util.function.DoubleConsumer
        public void accept(double d4) {
            double[] dArr = this.array;
            int i4 = this.offset;
            this.offset = i4 + 1;
            dArr[i4] = d4;
        }

        @Override // j$.util.stream.Sink.ChainedDouble, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.array = new double[(int) j4];
        }

        @Override // j$.util.stream.Sink.ChainedDouble, j$.util.stream.Sink
        public void end() {
            int i4 = 0;
            Arrays.sort(this.array, 0, this.offset);
            this.downstream.begin(this.offset);
            if (this.cancellationRequestedCalled) {
                while (i4 < this.offset && !this.downstream.cancellationRequested()) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            } else {
                while (i4 < this.offset) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            }
            this.downstream.end();
            this.array = null;
        }
    }

    private static final class SizedIntSortingSink extends AbstractIntSortingSink {
        private int[] array;
        private int offset;

        SizedIntSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfInt, j$.util.stream.Sink
        public void accept(int i4) {
            int[] iArr = this.array;
            int i5 = this.offset;
            this.offset = i5 + 1;
            iArr[i5] = i4;
        }

        @Override // j$.util.stream.Sink.ChainedInt, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.array = new int[(int) j4];
        }

        @Override // j$.util.stream.Sink.ChainedInt, j$.util.stream.Sink
        public void end() {
            int i4 = 0;
            Arrays.sort(this.array, 0, this.offset);
            this.downstream.begin(this.offset);
            if (this.cancellationRequestedCalled) {
                while (i4 < this.offset && !this.downstream.cancellationRequested()) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            } else {
                while (i4 < this.offset) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            }
            this.downstream.end();
            this.array = null;
        }
    }

    private static final class SizedLongSortingSink extends AbstractLongSortingSink {
        private long[] array;
        private int offset;

        SizedLongSortingSink(Sink sink) {
            super(sink);
        }

        @Override // j$.util.stream.Sink.OfLong, j$.util.stream.Sink
        public void accept(long j4) {
            long[] jArr = this.array;
            int i4 = this.offset;
            this.offset = i4 + 1;
            jArr[i4] = j4;
        }

        @Override // j$.util.stream.Sink.ChainedLong, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.array = new long[(int) j4];
        }

        @Override // j$.util.stream.Sink.ChainedLong, j$.util.stream.Sink
        public void end() {
            int i4 = 0;
            Arrays.sort(this.array, 0, this.offset);
            this.downstream.begin(this.offset);
            if (this.cancellationRequestedCalled) {
                while (i4 < this.offset && !this.downstream.cancellationRequested()) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            } else {
                while (i4 < this.offset) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            }
            this.downstream.end();
            this.array = null;
        }
    }

    private static final class SizedRefSortingSink extends AbstractRefSortingSink {
        private Object[] array;
        private int offset;

        SizedRefSortingSink(Sink sink, Comparator comparator) {
            super(sink, comparator);
        }

        @Override // java.util.function.Consumer
        public void accept(Object obj) {
            Object[] objArr = this.array;
            int i4 = this.offset;
            this.offset = i4 + 1;
            objArr[i4] = obj;
        }

        @Override // j$.util.stream.Sink.ChainedReference, j$.util.stream.Sink
        public void begin(long j4) {
            if (j4 >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            this.array = new Object[(int) j4];
        }

        @Override // j$.util.stream.Sink.ChainedReference, j$.util.stream.Sink
        public void end() {
            int i4 = 0;
            Arrays.sort(this.array, 0, this.offset, this.comparator);
            this.downstream.begin(this.offset);
            if (this.cancellationRequestedCalled) {
                while (i4 < this.offset && !this.downstream.cancellationRequested()) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            } else {
                while (i4 < this.offset) {
                    this.downstream.accept(this.array[i4]);
                    i4++;
                }
            }
            this.downstream.end();
            this.array = null;
        }
    }

    static DoubleStream makeDouble(AbstractPipeline abstractPipeline) {
        return new OfDouble(abstractPipeline);
    }

    static IntStream makeInt(AbstractPipeline abstractPipeline) {
        return new OfInt(abstractPipeline);
    }

    static LongStream makeLong(AbstractPipeline abstractPipeline) {
        return new OfLong(abstractPipeline);
    }

    static Stream makeRef(AbstractPipeline abstractPipeline) {
        return new OfRef(abstractPipeline);
    }

    static Stream makeRef(AbstractPipeline abstractPipeline, Comparator comparator) {
        return new OfRef(abstractPipeline, comparator);
    }
}
