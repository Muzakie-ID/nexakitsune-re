package j$.util;

import java.util.AbstractCollection;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractList extends AbstractCollection implements List {

    static final class RandomAccessSpliterator implements Spliterator {
        private int expectedModCount;
        private int fence;
        private int index;
        private final List list;

        private RandomAccessSpliterator(RandomAccessSpliterator randomAccessSpliterator, int i4, int i5) {
            this.list = randomAccessSpliterator.list;
            this.index = i4;
            this.fence = i5;
            this.expectedModCount = randomAccessSpliterator.expectedModCount;
        }

        RandomAccessSpliterator(List list) {
            this.list = list;
            this.index = 0;
            this.fence = -1;
            this.expectedModCount = 0;
        }

        static void checkAbstractListModCount(AbstractList abstractList, int i4) {
        }

        private static Object get(List list, int i4) {
            try {
                return list.get(i4);
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        private int getFence() {
            List list = this.list;
            int i4 = this.fence;
            if (i4 >= 0) {
                return i4;
            }
            int size = list.size();
            this.fence = size;
            return size;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 16464;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return getFence() - this.index;
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            Objects.requireNonNull(consumer);
            List list = this.list;
            int fence = getFence();
            this.index = fence;
            for (int i4 = this.index; i4 < fence; i4++) {
                consumer.accept(get(list, i4));
            }
            checkAbstractListModCount(null, this.expectedModCount);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ java.util.Comparator getComparator() {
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
            consumer.getClass();
            int fence = getFence();
            int i4 = this.index;
            if (i4 >= fence) {
                return false;
            }
            this.index = i4 + 1;
            consumer.accept(get(this.list, i4));
            checkAbstractListModCount(null, this.expectedModCount);
            return true;
        }

        @Override // j$.util.Spliterator
        public Spliterator trySplit() {
            int fence = getFence();
            int i4 = this.index;
            int i5 = (fence + i4) >>> 1;
            if (i4 >= i5) {
                return null;
            }
            this.index = i5;
            return new RandomAccessSpliterator(this, i4, i5);
        }
    }
}
