package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import j$.util.function.DoubleConsumer$CC;
import j$.util.function.IntConsumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
interface Node {

    /* JADX INFO: renamed from: j$.util.stream.Node$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        public static Node $default$getChild(Node node, int i4) {
            throw new IndexOutOfBoundsException();
        }

        public static int $default$getChildCount(Node node) {
            return 0;
        }

        public static Node $default$truncate(Node node, long j4, long j5, IntFunction intFunction) {
            if (j4 == 0 && j5 == node.count()) {
                return node;
            }
            Spliterator spliterator = node.spliterator();
            long j6 = j5 - j4;
            Builder builder = Nodes.builder(j6, intFunction);
            builder.begin(j6);
            for (int i4 = 0; i4 < j4 && spliterator.tryAdvance(new Consumer() { // from class: j$.util.stream.Node$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Node.CC.lambda$truncate$0(obj);
                }

                public /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            }); i4++) {
            }
            if (j5 == node.count()) {
                spliterator.forEachRemaining(builder);
            } else {
                for (int i5 = 0; i5 < j6 && spliterator.tryAdvance(builder); i5++) {
                }
            }
            builder.end();
            return builder.build();
        }

        public static /* synthetic */ void lambda$truncate$0(Object obj) {
        }
    }

    public interface Builder extends Sink {

        public interface OfDouble extends Builder, Sink.OfDouble {
            @Override // j$.util.stream.Node.Builder
            OfDouble build();
        }

        public interface OfInt extends Builder, Sink.OfInt {
            @Override // j$.util.stream.Node.Builder
            OfInt build();
        }

        public interface OfLong extends Builder, Sink.OfLong {
            @Override // j$.util.stream.Node.Builder
            OfLong build();
        }

        Node build();
    }

    public interface OfDouble extends OfPrimitive {

        /* JADX INFO: renamed from: j$.util.stream.Node$OfDouble$-CC, reason: invalid class name */
        public abstract /* synthetic */ class CC {
            public static void $default$copyInto(OfDouble ofDouble, Double[] dArr, int i4) {
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofDouble.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
                }
                double[] dArr2 = (double[]) ofDouble.asPrimitiveArray();
                for (int i5 = 0; i5 < dArr2.length; i5++) {
                    dArr[i4 + i5] = Double.valueOf(dArr2[i5]);
                }
            }

            public static void $default$forEach(OfDouble ofDouble, Consumer consumer) {
                if (consumer instanceof DoubleConsumer) {
                    ofDouble.forEach((DoubleConsumer) consumer);
                    return;
                }
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofDouble.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                }
                ((Spliterator.OfDouble) ofDouble.spliterator()).forEachRemaining(consumer);
            }

            /* JADX INFO: renamed from: $default$newArray, reason: collision with other method in class */
            public static double[] m22$default$newArray(OfDouble ofDouble, int i4) {
                return new double[i4];
            }

            public static OfDouble $default$truncate(OfDouble ofDouble, long j4, long j5, IntFunction intFunction) {
                if (j4 == 0 && j5 == ofDouble.count()) {
                    return ofDouble;
                }
                long j6 = j5 - j4;
                Spliterator.OfDouble ofDouble2 = (Spliterator.OfDouble) ofDouble.spliterator();
                Builder.OfDouble ofDoubleDoubleBuilder = Nodes.doubleBuilder(j6);
                ofDoubleDoubleBuilder.begin(j6);
                for (int i4 = 0; i4 < j4 && ofDouble2.tryAdvance(new DoubleConsumer() { // from class: j$.util.stream.Node$OfDouble$$ExternalSyntheticLambda0
                    @Override // java.util.function.DoubleConsumer
                    public final void accept(double d4) {
                        Node.OfDouble.CC.lambda$truncate$0(d4);
                    }

                    public /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
                        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
                    }
                }); i4++) {
                }
                if (j5 == ofDouble.count()) {
                    ofDouble2.forEachRemaining((DoubleConsumer) ofDoubleDoubleBuilder);
                } else {
                    for (int i5 = 0; i5 < j6 && ofDouble2.tryAdvance((DoubleConsumer) ofDoubleDoubleBuilder); i5++) {
                    }
                }
                ofDoubleDoubleBuilder.end();
                return ofDoubleDoubleBuilder.build();
            }

            public static /* synthetic */ void lambda$truncate$0(double d4) {
            }
        }

        void copyInto(Double[] dArr, int i4);

        @Override // j$.util.stream.Node.OfPrimitive
        double[] newArray(int i4);

        @Override // j$.util.stream.Node
        OfDouble truncate(long j4, long j5, IntFunction intFunction);
    }

    public interface OfInt extends OfPrimitive {

        /* JADX INFO: renamed from: j$.util.stream.Node$OfInt$-CC, reason: invalid class name */
        public abstract /* synthetic */ class CC {
            public static void $default$copyInto(OfInt ofInt, Integer[] numArr, int i4) {
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofInt.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
                }
                int[] iArr = (int[]) ofInt.asPrimitiveArray();
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    numArr[i4 + i5] = Integer.valueOf(iArr[i5]);
                }
            }

            public static void $default$forEach(OfInt ofInt, Consumer consumer) {
                if (consumer instanceof IntConsumer) {
                    ofInt.forEach((IntConsumer) consumer);
                    return;
                }
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofInt.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                }
                ((Spliterator.OfInt) ofInt.spliterator()).forEachRemaining(consumer);
            }

            /* JADX INFO: renamed from: $default$newArray, reason: collision with other method in class */
            public static int[] m24$default$newArray(OfInt ofInt, int i4) {
                return new int[i4];
            }

            public static OfInt $default$truncate(OfInt ofInt, long j4, long j5, IntFunction intFunction) {
                if (j4 == 0 && j5 == ofInt.count()) {
                    return ofInt;
                }
                long j6 = j5 - j4;
                Spliterator.OfInt ofInt2 = (Spliterator.OfInt) ofInt.spliterator();
                Builder.OfInt ofIntIntBuilder = Nodes.intBuilder(j6);
                ofIntIntBuilder.begin(j6);
                for (int i4 = 0; i4 < j4 && ofInt2.tryAdvance(new IntConsumer() { // from class: j$.util.stream.Node$OfInt$$ExternalSyntheticLambda0
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i5) {
                        Node.OfInt.CC.lambda$truncate$0(i5);
                    }

                    public /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                    }
                }); i4++) {
                }
                if (j5 == ofInt.count()) {
                    ofInt2.forEachRemaining((IntConsumer) ofIntIntBuilder);
                } else {
                    for (int i5 = 0; i5 < j6 && ofInt2.tryAdvance((IntConsumer) ofIntIntBuilder); i5++) {
                    }
                }
                ofIntIntBuilder.end();
                return ofIntIntBuilder.build();
            }

            public static /* synthetic */ void lambda$truncate$0(int i4) {
            }
        }

        void copyInto(Integer[] numArr, int i4);

        @Override // j$.util.stream.Node.OfPrimitive
        int[] newArray(int i4);

        @Override // j$.util.stream.Node
        OfInt truncate(long j4, long j5, IntFunction intFunction);
    }

    public interface OfLong extends OfPrimitive {

        /* JADX INFO: renamed from: j$.util.stream.Node$OfLong$-CC, reason: invalid class name */
        public abstract /* synthetic */ class CC {
            public static void $default$copyInto(OfLong ofLong, Long[] lArr, int i4) {
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofLong.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
                }
                long[] jArr = (long[]) ofLong.asPrimitiveArray();
                for (int i5 = 0; i5 < jArr.length; i5++) {
                    lArr[i4 + i5] = Long.valueOf(jArr[i5]);
                }
            }

            public static void $default$forEach(OfLong ofLong, Consumer consumer) {
                if (consumer instanceof LongConsumer) {
                    ofLong.forEach((LongConsumer) consumer);
                    return;
                }
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofLong.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                }
                ((Spliterator.OfLong) ofLong.spliterator()).forEachRemaining(consumer);
            }

            /* JADX INFO: renamed from: $default$newArray, reason: collision with other method in class */
            public static long[] m26$default$newArray(OfLong ofLong, int i4) {
                return new long[i4];
            }

            public static OfLong $default$truncate(OfLong ofLong, long j4, long j5, IntFunction intFunction) {
                if (j4 == 0 && j5 == ofLong.count()) {
                    return ofLong;
                }
                long j6 = j5 - j4;
                Spliterator.OfLong ofLong2 = (Spliterator.OfLong) ofLong.spliterator();
                Builder.OfLong ofLongLongBuilder = Nodes.longBuilder(j6);
                ofLongLongBuilder.begin(j6);
                for (int i4 = 0; i4 < j4 && ofLong2.tryAdvance(new LongConsumer() { // from class: j$.util.stream.Node$OfLong$$ExternalSyntheticLambda0
                    @Override // java.util.function.LongConsumer
                    public final void accept(long j7) {
                        Node.OfLong.CC.lambda$truncate$0(j7);
                    }

                    public /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
                        return LongConsumer$CC.$default$andThen(this, longConsumer);
                    }
                }); i4++) {
                }
                if (j5 == ofLong.count()) {
                    ofLong2.forEachRemaining((LongConsumer) ofLongLongBuilder);
                } else {
                    for (int i5 = 0; i5 < j6 && ofLong2.tryAdvance((LongConsumer) ofLongLongBuilder); i5++) {
                    }
                }
                ofLongLongBuilder.end();
                return ofLongLongBuilder.build();
            }

            public static /* synthetic */ void lambda$truncate$0(long j4) {
            }
        }

        void copyInto(Long[] lArr, int i4);

        @Override // j$.util.stream.Node.OfPrimitive
        long[] newArray(int i4);

        @Override // j$.util.stream.Node
        OfLong truncate(long j4, long j5, IntFunction intFunction);
    }

    public interface OfPrimitive extends Node {

        /* JADX INFO: renamed from: j$.util.stream.Node$OfPrimitive$-CC, reason: invalid class name */
        public abstract /* synthetic */ class CC {
            public static Object[] $default$asArray(OfPrimitive ofPrimitive, IntFunction intFunction) {
                if (Tripwire.ENABLED) {
                    Tripwire.trip(ofPrimitive.getClass(), "{0} calling Node.OfPrimitive.asArray");
                }
                if (ofPrimitive.count() >= 2147483639) {
                    throw new IllegalArgumentException("Stream size exceeds max array size");
                }
                Object[] objArr = (Object[]) intFunction.apply((int) ofPrimitive.count());
                ofPrimitive.copyInto(objArr, 0);
                return objArr;
            }

            public static OfPrimitive $default$getChild(OfPrimitive ofPrimitive, int i4) {
                throw new IndexOutOfBoundsException();
            }
        }

        Object asPrimitiveArray();

        void copyInto(Object obj, int i4);

        void forEach(Object obj);

        @Override // j$.util.stream.Node
        OfPrimitive getChild(int i4);

        Object newArray(int i4);

        @Override // j$.util.stream.Node
        Spliterator.OfPrimitive spliterator();
    }

    Object[] asArray(IntFunction intFunction);

    void copyInto(Object[] objArr, int i4);

    long count();

    void forEach(Consumer consumer);

    Node getChild(int i4);

    int getChildCount();

    Spliterator spliterator();

    Node truncate(long j4, long j5, IntFunction intFunction);
}
