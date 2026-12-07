package j$.util.concurrent;

import j$.util.Spliterator;
import j$.util.stream.DoubleStream;
import j$.util.stream.IntStream;
import j$.util.stream.LongStream;
import j$.util.stream.StreamSupport;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.util.Comparator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadLocalRandom extends Random {
    private static final long serialVersionUID = -5851777807851030925L;
    boolean initialized;
    int threadLocalRandomProbe;
    long threadLocalRandomSeed;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};
    private static final ThreadLocal nextLocalGaussian = new ThreadLocal();
    private static final AtomicInteger probeGenerator = new AtomicInteger();
    private static final ThreadLocal instances = new ThreadLocal() { // from class: j$.util.concurrent.ThreadLocalRandom.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ThreadLocalRandom initialValue() {
            return new ThreadLocalRandom();
        }
    };
    private static final AtomicLong seeder = new AtomicLong(mix64(System.currentTimeMillis()) ^ mix64(System.nanoTime()));

    private static final class RandomDoublesSpliterator implements Spliterator.OfDouble {
        final double bound;
        final long fence;
        long index;
        final double origin;

        RandomDoublesSpliterator(long j4, long j5, double d4, double d5) {
            this.index = j4;
            this.fence = j5;
            this.origin = d4;
            this.bound = d5;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 17728;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // j$.util.Spliterator.OfDouble, j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfDouble.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public void forEachRemaining(DoubleConsumer doubleConsumer) {
            doubleConsumer.getClass();
            long j4 = this.index;
            long j5 = this.fence;
            if (j4 < j5) {
                this.index = j5;
                double d4 = this.origin;
                double d5 = this.bound;
                ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
                do {
                    doubleConsumer.accept(threadLocalRandomCurrent.internalNextDouble(d4, d5));
                    j4++;
                } while (j4 < j5);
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

        @Override // j$.util.Spliterator.OfDouble, j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfDouble.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public boolean tryAdvance(DoubleConsumer doubleConsumer) {
            doubleConsumer.getClass();
            long j4 = this.index;
            if (j4 >= this.fence) {
                return false;
            }
            doubleConsumer.accept(ThreadLocalRandom.current().internalNextDouble(this.origin, this.bound));
            this.index = j4 + 1;
            return true;
        }

        @Override // j$.util.Spliterator
        public RandomDoublesSpliterator trySplit() {
            long j4 = this.index;
            long j5 = (this.fence + j4) >>> 1;
            if (j5 <= j4) {
                return null;
            }
            this.index = j5;
            return new RandomDoublesSpliterator(j4, j5, this.origin, this.bound);
        }
    }

    private static final class RandomIntsSpliterator implements Spliterator.OfInt {
        final int bound;
        final long fence;
        long index;
        final int origin;

        RandomIntsSpliterator(long j4, long j5, int i4, int i5) {
            this.index = j4;
            this.fence = j5;
            this.origin = i4;
            this.bound = i5;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 17728;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // j$.util.Spliterator.OfInt, j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfInt.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer intConsumer) {
            intConsumer.getClass();
            long j4 = this.index;
            long j5 = this.fence;
            if (j4 < j5) {
                this.index = j5;
                int i4 = this.origin;
                int i5 = this.bound;
                ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
                do {
                    intConsumer.accept(threadLocalRandomCurrent.internalNextInt(i4, i5));
                    j4++;
                } while (j4 < j5);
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

        @Override // j$.util.Spliterator.OfInt, j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfInt.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer intConsumer) {
            intConsumer.getClass();
            long j4 = this.index;
            if (j4 >= this.fence) {
                return false;
            }
            intConsumer.accept(ThreadLocalRandom.current().internalNextInt(this.origin, this.bound));
            this.index = j4 + 1;
            return true;
        }

        @Override // j$.util.Spliterator
        public RandomIntsSpliterator trySplit() {
            long j4 = this.index;
            long j5 = (this.fence + j4) >>> 1;
            if (j5 <= j4) {
                return null;
            }
            this.index = j5;
            return new RandomIntsSpliterator(j4, j5, this.origin, this.bound);
        }
    }

    private static final class RandomLongsSpliterator implements Spliterator.OfLong {
        final long bound;
        final long fence;
        long index;
        final long origin;

        RandomLongsSpliterator(long j4, long j5, long j6, long j7) {
            this.index = j4;
            this.fence = j5;
            this.origin = j6;
            this.bound = j7;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 17728;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // j$.util.Spliterator.OfLong, j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.OfLong.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public void forEachRemaining(LongConsumer longConsumer) {
            longConsumer.getClass();
            long j4 = this.index;
            long j5 = this.fence;
            if (j4 < j5) {
                this.index = j5;
                long j6 = this.origin;
                long j7 = this.bound;
                ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
                do {
                    longConsumer.accept(threadLocalRandomCurrent.internalNextLong(j6, j7));
                    j4++;
                } while (j4 < j5);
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

        @Override // j$.util.Spliterator.OfLong, j$.util.Spliterator
        public /* synthetic */ boolean tryAdvance(Consumer consumer) {
            return Spliterator.OfLong.CC.$default$tryAdvance(this, consumer);
        }

        @Override // j$.util.Spliterator.OfPrimitive
        public boolean tryAdvance(LongConsumer longConsumer) {
            longConsumer.getClass();
            long j4 = this.index;
            if (j4 >= this.fence) {
                return false;
            }
            longConsumer.accept(ThreadLocalRandom.current().internalNextLong(this.origin, this.bound));
            this.index = j4 + 1;
            return true;
        }

        @Override // j$.util.Spliterator
        public RandomLongsSpliterator trySplit() {
            long j4 = this.index;
            long j5 = (this.fence + j4) >>> 1;
            if (j5 <= j4) {
                return null;
            }
            this.index = j5;
            return new RandomLongsSpliterator(j4, j5, this.origin, this.bound);
        }
    }

    static {
        if (((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: j$.util.concurrent.ThreadLocalRandom.2
            @Override // java.security.PrivilegedAction
            public Boolean run() {
                return Boolean.valueOf(Boolean.getBoolean("java.util.secureRandomSeed"));
            }
        })).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            long j4 = ((long) seed[0]) & 255;
            for (int i4 = 1; i4 < 8; i4++) {
                j4 = (j4 << 8) | (((long) seed[i4]) & 255);
            }
            seeder.set(j4);
        }
    }

    private ThreadLocalRandom() {
        this.initialized = true;
    }

    static final int advanceProbe(int i4) {
        int i5 = i4 ^ (i4 << 13);
        int i6 = i5 ^ (i5 >>> 17);
        int i7 = i6 ^ (i6 << 5);
        ((ThreadLocalRandom) instances.get()).threadLocalRandomProbe = i7;
        return i7;
    }

    public static ThreadLocalRandom current() {
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) instances.get();
        if (threadLocalRandom.threadLocalRandomProbe == 0) {
            localInit();
        }
        return threadLocalRandom;
    }

    static final int getProbe() {
        return ((ThreadLocalRandom) instances.get()).threadLocalRandomProbe;
    }

    static final void localInit() {
        int iAddAndGet = probeGenerator.addAndGet(-1640531527);
        if (iAddAndGet == 0) {
            iAddAndGet = 1;
        }
        long jMix64 = mix64(seeder.getAndAdd(-4942790177534073029L));
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) instances.get();
        threadLocalRandom.threadLocalRandomSeed = jMix64;
        threadLocalRandom.threadLocalRandomProbe = iAddAndGet;
    }

    private static int mix32(long j4) {
        long j5 = (j4 ^ (j4 >>> 33)) * (-49064778989728563L);
        return (int) (((j5 ^ (j5 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    private static long mix64(long j4) {
        long j5 = (j4 ^ (j4 >>> 33)) * (-49064778989728563L);
        long j6 = (j5 ^ (j5 >>> 33)) * (-4265267296055464877L);
        return j6 ^ (j6 >>> 33);
    }

    private Object readResolve() {
        return current();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("rnd", this.threadLocalRandomSeed);
        putFieldPutFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    @Override // java.util.Random
    public DoubleStream doubles() {
        return StreamSupport.doubleStream(new RandomDoublesSpliterator(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d), false);
    }

    @Override // java.util.Random
    public DoubleStream doubles(double d4, double d5) {
        if (d4 < d5) {
            return StreamSupport.doubleStream(new RandomDoublesSpliterator(0L, Long.MAX_VALUE, d4, d5), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public DoubleStream doubles(long j4) {
        if (j4 >= 0) {
            return StreamSupport.doubleStream(new RandomDoublesSpliterator(0L, j4, Double.MAX_VALUE, 0.0d), false);
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public DoubleStream doubles(long j4, double d4, double d5) {
        if (j4 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d4 < d5) {
            return StreamSupport.doubleStream(new RandomDoublesSpliterator(0L, j4, d4, d5), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.DoubleStream doubles() {
        return DoubleStream.Wrapper.convert(doubles());
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.DoubleStream doubles(double d4, double d5) {
        return DoubleStream.Wrapper.convert(doubles(d4, d5));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.DoubleStream doubles(long j4) {
        return DoubleStream.Wrapper.convert(doubles(j4));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.DoubleStream doubles(long j4, double d4, double d5) {
        return DoubleStream.Wrapper.convert(doubles(j4, d4, d5));
    }

    final double internalNextDouble(double d4, double d5) {
        double dNextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d4 >= d5) {
            return dNextLong;
        }
        double d6 = (dNextLong * (d5 - d4)) + d4;
        return d6 >= d5 ? Double.longBitsToDouble(Double.doubleToLongBits(d5) - 1) : d6;
    }

    final int internalNextInt(int i4, int i5) {
        int i6;
        int iMix32 = mix32(nextSeed());
        if (i4 >= i5) {
            return iMix32;
        }
        int i7 = i5 - i4;
        int i8 = i7 - 1;
        if ((i7 & i8) == 0) {
            i6 = iMix32 & i8;
        } else if (i7 > 0) {
            int iMix33 = iMix32 >>> 1;
            while (true) {
                int i9 = iMix33 + i8;
                i6 = iMix33 % i7;
                if (i9 - i6 >= 0) {
                    break;
                }
                iMix33 = mix32(nextSeed()) >>> 1;
            }
        } else {
            while (true) {
                if (iMix32 >= i4 && iMix32 < i5) {
                    return iMix32;
                }
                iMix32 = mix32(nextSeed());
            }
        }
        return i6 + i4;
    }

    final long internalNextLong(long j4, long j5) {
        long jMix64 = mix64(nextSeed());
        if (j4 >= j5) {
            return jMix64;
        }
        long j6 = j5 - j4;
        long j7 = j6 - 1;
        if ((j6 & j7) == 0) {
            return (jMix64 & j7) + j4;
        }
        if (j6 > 0) {
            while (true) {
                long j8 = jMix64 >>> 1;
                long j9 = j8 + j7;
                long j10 = j8 % j6;
                if (j9 - j10 >= 0) {
                    return j10 + j4;
                }
                jMix64 = mix64(nextSeed());
            }
        } else {
            while (true) {
                if (jMix64 >= j4 && jMix64 < j5) {
                    return jMix64;
                }
                jMix64 = mix64(nextSeed());
            }
        }
    }

    @Override // java.util.Random
    public IntStream ints() {
        return StreamSupport.intStream(new RandomIntsSpliterator(0L, Long.MAX_VALUE, Integer.MAX_VALUE, 0), false);
    }

    @Override // java.util.Random
    public IntStream ints(int i4, int i5) {
        if (i4 < i5) {
            return StreamSupport.intStream(new RandomIntsSpliterator(0L, Long.MAX_VALUE, i4, i5), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public IntStream ints(long j4) {
        if (j4 >= 0) {
            return StreamSupport.intStream(new RandomIntsSpliterator(0L, j4, Integer.MAX_VALUE, 0), false);
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public IntStream ints(long j4, int i4, int i5) {
        if (j4 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i4 < i5) {
            return StreamSupport.intStream(new RandomIntsSpliterator(0L, j4, i4, i5), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.IntStream ints() {
        return IntStream.Wrapper.convert(ints());
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.IntStream ints(int i4, int i5) {
        return IntStream.Wrapper.convert(ints(i4, i5));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.IntStream ints(long j4) {
        return IntStream.Wrapper.convert(ints(j4));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.IntStream ints(long j4, int i4, int i5) {
        return IntStream.Wrapper.convert(ints(j4, i4, i5));
    }

    @Override // java.util.Random
    public LongStream longs() {
        return StreamSupport.longStream(new RandomLongsSpliterator(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L), false);
    }

    @Override // java.util.Random
    public LongStream longs(long j4) {
        if (j4 >= 0) {
            return StreamSupport.longStream(new RandomLongsSpliterator(0L, j4, Long.MAX_VALUE, 0L), false);
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public LongStream longs(long j4, long j5) {
        if (j4 < j5) {
            return StreamSupport.longStream(new RandomLongsSpliterator(0L, Long.MAX_VALUE, j4, j5), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public LongStream longs(long j4, long j5, long j6) {
        if (j4 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j5 < j6) {
            return StreamSupport.longStream(new RandomLongsSpliterator(0L, j4, j5, j6), false);
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.LongStream longs() {
        return LongStream.Wrapper.convert(longs());
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.LongStream longs(long j4) {
        return LongStream.Wrapper.convert(longs(j4));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.LongStream longs(long j4, long j5) {
        return LongStream.Wrapper.convert(longs(j4, j5));
    }

    @Override // java.util.Random
    public /* synthetic */ java.util.stream.LongStream longs(long j4, long j5, long j6) {
        return LongStream.Wrapper.convert(longs(j4, j5, j6));
    }

    @Override // java.util.Random
    protected int next(int i4) {
        return nextInt() >>> (32 - i4);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return mix32(nextSeed()) < 0;
    }

    @Override // java.util.Random
    public double nextDouble() {
        return (mix64(nextSeed()) >>> 11) * 1.1102230246251565E-16d;
    }

    @Override // java.util.Random
    public float nextFloat() {
        return (mix32(nextSeed()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public double nextGaussian() {
        ThreadLocal threadLocal = nextLocalGaussian;
        Double d4 = (Double) threadLocal.get();
        if (d4 != null) {
            threadLocal.set(null);
            return d4.doubleValue();
        }
        while (true) {
            double dNextDouble = (nextDouble() * 2.0d) - 1.0d;
            double dNextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d5 = (dNextDouble * dNextDouble) + (dNextDouble2 * dNextDouble2);
            if (d5 < 1.0d && d5 != 0.0d) {
                double dSqrt = StrictMath.sqrt((StrictMath.log(d5) * (-2.0d)) / d5);
                nextLocalGaussian.set(Double.valueOf(dNextDouble2 * dSqrt));
                return dNextDouble * dSqrt;
            }
        }
    }

    @Override // java.util.Random
    public int nextInt() {
        return mix32(nextSeed());
    }

    @Override // java.util.Random
    public int nextInt(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        int iMix32 = mix32(nextSeed());
        int i5 = i4 - 1;
        if ((i4 & i5) == 0) {
            return iMix32 & i5;
        }
        while (true) {
            int i6 = iMix32 >>> 1;
            int i7 = i6 + i5;
            int i8 = i6 % i4;
            if (i7 - i8 >= 0) {
                return i8;
            }
            iMix32 = mix32(nextSeed());
        }
    }

    @Override // java.util.Random
    public long nextLong() {
        return mix64(nextSeed());
    }

    final long nextSeed() {
        long j4 = this.threadLocalRandomSeed - 7046029254386353131L;
        this.threadLocalRandomSeed = j4;
        return j4;
    }

    @Override // java.util.Random
    public void setSeed(long j4) {
        if (this.initialized) {
            throw new UnsupportedOperationException();
        }
    }
}
