package j$.util.concurrent;

import j$.sun.misc.DesugarUnsafe;
import j$.util.Spliterator;
import j$.util.stream.Stream;
import j$.util.stream.StreamSupport;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ConcurrentHashMap<K, V> extends AbstractMap<K, V> implements java.util.concurrent.ConcurrentMap<K, V>, Serializable, ConcurrentMap {
    private static final int ABASE;
    private static final int ASHIFT;
    private static final long BASECOUNT;
    private static final long CELLSBUSY;
    private static final long CELLVALUE;
    static final int NCPU = Runtime.getRuntime().availableProcessors();
    private static final long SIZECTL;
    private static final long TRANSFERINDEX;
    private static final DesugarUnsafe U;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;
    private volatile transient long baseCount;
    private volatile transient int cellsBusy;
    private volatile transient CounterCell[] counterCells;
    private transient EntrySetView entrySet;
    private transient KeySetView keySet;
    private volatile transient Node[] nextTable;
    private volatile transient int sizeCtl;
    volatile transient Node[] table;
    private volatile transient int transferIndex;
    private transient ValuesView values;

    static class BaseIterator extends Traverser {
        Node lastReturned;
        final ConcurrentHashMap map;

        BaseIterator(Node[] nodeArr, int i4, int i5, int i6, ConcurrentHashMap concurrentHashMap) {
            super(nodeArr, i4, i5, i6);
            this.map = concurrentHashMap;
            advance();
        }

        public final boolean hasMoreElements() {
            return this.next != null;
        }

        public final boolean hasNext() {
            return this.next != null;
        }

        public final void remove() {
            Node node = this.lastReturned;
            if (node == null) {
                throw new IllegalStateException();
            }
            this.lastReturned = null;
            this.map.replaceNode(node.key, null, null);
        }
    }

    static abstract class CollectionView implements Collection, Serializable {
        private static final long serialVersionUID = 7249069246763182397L;
        final ConcurrentHashMap map;

        CollectionView(ConcurrentHashMap concurrentHashMap) {
            this.map = concurrentHashMap;
        }

        @Override // java.util.Collection
        public final void clear() {
            this.map.clear();
        }

        @Override // java.util.Collection
        public abstract boolean contains(Object obj);

        @Override // java.util.Collection
        public final boolean containsAll(Collection collection) {
            if (collection == this) {
                return true;
            }
            for (Object obj : collection) {
                if (obj == null || !contains(obj)) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return this.map.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public abstract Iterator iterator();

        @Override // java.util.Collection
        public abstract boolean remove(Object obj);

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            collection.getClass();
            Node[] nodeArr = this.map.table;
            boolean zRemove = false;
            if (nodeArr == null) {
                return false;
            }
            if (!(collection instanceof Set) || collection.size() <= nodeArr.length) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    zRemove |= remove(it.next());
                }
            } else {
                Iterator it2 = iterator();
                while (it2.hasNext()) {
                    if (collection.contains(it2.next())) {
                        it2.remove();
                        zRemove = true;
                    }
                }
            }
            return zRemove;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection collection) {
            collection.getClass();
            Iterator it = iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                if (!collection.contains(it.next())) {
                    it.remove();
                    z3 = true;
                }
            }
            return z3;
        }

        @Override // java.util.Collection
        public final int size() {
            return this.map.size();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            long jMappingCount = this.map.mappingCount();
            if (jMappingCount > 2147483639) {
                throw new OutOfMemoryError("Required array size too large");
            }
            int i4 = (int) jMappingCount;
            Object[] objArrCopyOf = new Object[i4];
            int i5 = 0;
            for (Object obj : this) {
                if (i5 == i4) {
                    if (i4 >= 2147483639) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    int i6 = i4 < 1073741819 ? (i4 >>> 1) + 1 + i4 : 2147483639;
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i6);
                    i4 = i6;
                }
                objArrCopyOf[i5] = obj;
                i5++;
            }
            return i5 == i4 ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i5);
        }

        @Override // java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            long jMappingCount = this.map.mappingCount();
            if (jMappingCount > 2147483639) {
                throw new OutOfMemoryError("Required array size too large");
            }
            int i4 = (int) jMappingCount;
            Object[] objArrCopyOf = objArr.length >= i4 ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
            int length = objArrCopyOf.length;
            int i5 = 0;
            for (Object obj : this) {
                if (i5 == length) {
                    if (length >= 2147483639) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    int i6 = length < 1073741819 ? (length >>> 1) + 1 + length : 2147483639;
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i6);
                    length = i6;
                }
                objArrCopyOf[i5] = obj;
                i5++;
            }
            if (objArr != objArrCopyOf || i5 >= length) {
                return i5 == length ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i5);
            }
            objArrCopyOf[i5] = null;
            return objArrCopyOf;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            Iterator it = iterator();
            if (it.hasNext()) {
                while (true) {
                    Object next = it.next();
                    if (next == this) {
                        next = "(this Collection)";
                    }
                    sb.append(next);
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append(',');
                    sb.append(' ');
                }
            }
            sb.append(']');
            return sb.toString();
        }
    }

    static final class CounterCell {
        volatile long value;

        CounterCell(long j4) {
            this.value = j4;
        }
    }

    static final class EntryIterator extends BaseIterator implements Iterator {
        EntryIterator(Node[] nodeArr, int i4, int i5, int i6, ConcurrentHashMap concurrentHashMap) {
            super(nodeArr, i4, i5, i6, concurrentHashMap);
        }

        @Override // java.util.Iterator
        public final Map.Entry next() {
            Node node = this.next;
            if (node == null) {
                throw new NoSuchElementException();
            }
            Object obj = node.key;
            Object obj2 = node.val;
            this.lastReturned = node;
            advance();
            return new MapEntry(obj, obj2, this.map);
        }
    }

    static final class EntrySetView extends CollectionView implements Set, Serializable, j$.util.Collection {
        private static final long serialVersionUID = 2249069246763182397L;

        EntrySetView(ConcurrentHashMap concurrentHashMap) {
            super(concurrentHashMap);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean add(Map.Entry entry) {
            return this.map.putVal(entry.getKey(), entry.getValue(), false) == null;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                if (add((Map.Entry) it.next())) {
                    z3 = true;
                }
            }
            return z3;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            Object value;
            return (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.map.get(key)) == null || (value = entry.getValue()) == null || (value != obj2 && !value.equals(obj2))) ? false : true;
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            Set set;
            return (obj instanceof Set) && ((set = (Set) obj) == this || (containsAll(set) && set.containsAll(this)));
        }

        @Override // java.lang.Iterable, j$.util.Collection
        public void forEach(Consumer consumer) {
            consumer.getClass();
            Node[] nodeArr = this.map.table;
            if (nodeArr == null) {
                return;
            }
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(new MapEntry(nodeAdvance.key, nodeAdvance.val, this.map));
                }
            }
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            Node[] nodeArr = this.map.table;
            int iHashCode = 0;
            if (nodeArr != null) {
                Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
                while (true) {
                    Node nodeAdvance = traverser.advance();
                    if (nodeAdvance == null) {
                        break;
                    }
                    iHashCode += nodeAdvance.hashCode();
                }
            }
            return iHashCode;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new EntryIterator(nodeArr, length, 0, length, concurrentHashMap);
        }

        @Override // java.util.Collection
        public /* synthetic */ Stream parallelStream() {
            return StreamSupport.stream(j$.util.Collection.EL.spliterator(this), true);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream parallelStream() {
            return Stream.Wrapper.convert(parallelStream());
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            Object value;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && this.map.remove(key, value);
        }

        @Override // java.util.Collection, j$.util.Collection
        public boolean removeIf(Predicate predicate) {
            return this.map.removeEntryIf(predicate);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set, j$.util.Collection
        public Spliterator spliterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            long jSumCount = concurrentHashMap.sumCount();
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new EntrySpliterator(nodeArr, length, 0, length, jSumCount >= 0 ? jSumCount : 0L, concurrentHashMap);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set
        public /* synthetic */ java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(spliterator());
        }

        @Override // java.util.Collection, j$.util.Collection
        public /* synthetic */ Stream stream() {
            return j$.util.Collection.CC.$default$stream(this);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream stream() {
            return Stream.Wrapper.convert(stream());
        }

        @Override // java.util.Collection
        public /* synthetic */ Object[] toArray(IntFunction intFunction) {
            return toArray((Object[]) intFunction.apply(0));
        }
    }

    static final class EntrySpliterator extends Traverser implements Spliterator {
        long est;
        final ConcurrentHashMap map;

        EntrySpliterator(Node[] nodeArr, int i4, int i5, int i6, long j4, ConcurrentHashMap concurrentHashMap) {
            super(nodeArr, i4, i5, i6);
            this.map = concurrentHashMap;
            this.est = j4;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 4353;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.est;
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            consumer.getClass();
            while (true) {
                Node nodeAdvance = advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(new MapEntry(nodeAdvance.key, nodeAdvance.val, this.map));
                }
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
            consumer.getClass();
            Node nodeAdvance = advance();
            if (nodeAdvance == null) {
                return false;
            }
            consumer.accept(new MapEntry(nodeAdvance.key, nodeAdvance.val, this.map));
            return true;
        }

        @Override // j$.util.Spliterator
        public EntrySpliterator trySplit() {
            int i4 = this.baseIndex;
            int i5 = this.baseLimit;
            int i6 = (i4 + i5) >>> 1;
            if (i6 <= i4) {
                return null;
            }
            Node[] nodeArr = this.tab;
            int i7 = this.baseSize;
            this.baseLimit = i6;
            long j4 = this.est >>> 1;
            this.est = j4;
            return new EntrySpliterator(nodeArr, i7, i6, i5, j4, this.map);
        }
    }

    static final class ForwardingNode extends Node {
        final Node[] nextTable;

        ForwardingNode(Node[] nodeArr) {
            super(-1, null, null);
            this.nextTable = nodeArr;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.Node
        Node find(int i4, Object obj) {
            int length;
            Node nodeTabAt;
            Object obj2;
            Node[] nodeArr = this.nextTable;
            loop0: while (obj != null && nodeArr != null && (length = nodeArr.length) != 0 && (nodeTabAt = ConcurrentHashMap.tabAt(nodeArr, (length - 1) & i4)) != null) {
                do {
                    int i5 = nodeTabAt.hash;
                    if (i5 == i4 && ((obj2 = nodeTabAt.key) == obj || (obj2 != null && obj.equals(obj2)))) {
                        return nodeTabAt;
                    }
                    if (i5 >= 0) {
                        nodeTabAt = nodeTabAt.next;
                    } else {
                        if (!(nodeTabAt instanceof ForwardingNode)) {
                            return nodeTabAt.find(i4, obj);
                        }
                        nodeArr = ((ForwardingNode) nodeTabAt).nextTable;
                    }
                } while (nodeTabAt != null);
            }
            return null;
        }
    }

    static final class KeyIterator extends BaseIterator implements Iterator, Enumeration {
        KeyIterator(Node[] nodeArr, int i4, int i5, int i6, ConcurrentHashMap concurrentHashMap) {
            super(nodeArr, i4, i5, i6, concurrentHashMap);
        }

        @Override // java.util.Iterator
        public final Object next() {
            Node node = this.next;
            if (node == null) {
                throw new NoSuchElementException();
            }
            Object obj = node.key;
            this.lastReturned = node;
            advance();
            return obj;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            return next();
        }
    }

    public static class KeySetView extends CollectionView implements Set, Serializable, j$.util.Collection {
        private static final long serialVersionUID = 7249069246763182397L;
        private final Object value;

        KeySetView(ConcurrentHashMap concurrentHashMap, Object obj) {
            super(concurrentHashMap);
            this.value = obj;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            Object obj2 = this.value;
            if (obj2 != null) {
                return this.map.putVal(obj, obj2, true) == null;
            }
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean addAll(Collection collection) {
            Object obj = this.value;
            if (obj == null) {
                throw new UnsupportedOperationException();
            }
            Iterator it = collection.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                if (this.map.putVal(it.next(), obj, true) == null) {
                    z3 = true;
                }
            }
            return z3;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public boolean contains(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            Set set;
            return (obj instanceof Set) && ((set = (Set) obj) == this || (containsAll(set) && set.containsAll(this)));
        }

        @Override // java.lang.Iterable, j$.util.Collection
        public void forEach(Consumer consumer) {
            consumer.getClass();
            Node[] nodeArr = this.map.table;
            if (nodeArr == null) {
                return;
            }
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(nodeAdvance.key);
                }
            }
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            Iterator it = iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            return iHashCode;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new KeyIterator(nodeArr, length, 0, length, concurrentHashMap);
        }

        @Override // java.util.Collection
        public /* synthetic */ Stream parallelStream() {
            return StreamSupport.stream(j$.util.Collection.EL.spliterator(this), true);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream parallelStream() {
            return Stream.Wrapper.convert(parallelStream());
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public boolean remove(Object obj) {
            return this.map.remove(obj) != null;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
            return super.removeAll(collection);
        }

        @Override // java.util.Collection, j$.util.Collection
        public /* synthetic */ boolean removeIf(Predicate predicate) {
            return j$.util.Collection.CC.$default$removeIf(this, predicate);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set, j$.util.Collection
        public Spliterator spliterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            long jSumCount = concurrentHashMap.sumCount();
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new KeySpliterator(nodeArr, length, 0, length, jSumCount >= 0 ? jSumCount : 0L);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set
        public /* synthetic */ java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(spliterator());
        }

        @Override // java.util.Collection, j$.util.Collection
        public /* synthetic */ Stream stream() {
            return j$.util.Collection.CC.$default$stream(this);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream stream() {
            return Stream.Wrapper.convert(stream());
        }

        @Override // java.util.Collection
        public /* synthetic */ Object[] toArray(IntFunction intFunction) {
            return toArray((Object[]) intFunction.apply(0));
        }
    }

    static final class KeySpliterator extends Traverser implements Spliterator {
        long est;

        KeySpliterator(Node[] nodeArr, int i4, int i5, int i6, long j4) {
            super(nodeArr, i4, i5, i6);
            this.est = j4;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 4353;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.est;
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            consumer.getClass();
            while (true) {
                Node nodeAdvance = advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(nodeAdvance.key);
                }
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
            consumer.getClass();
            Node nodeAdvance = advance();
            if (nodeAdvance == null) {
                return false;
            }
            consumer.accept(nodeAdvance.key);
            return true;
        }

        @Override // j$.util.Spliterator
        public KeySpliterator trySplit() {
            int i4 = this.baseIndex;
            int i5 = this.baseLimit;
            int i6 = (i4 + i5) >>> 1;
            if (i6 <= i4) {
                return null;
            }
            Node[] nodeArr = this.tab;
            int i7 = this.baseSize;
            this.baseLimit = i6;
            long j4 = this.est >>> 1;
            this.est = j4;
            return new KeySpliterator(nodeArr, i7, i6, i5, j4);
        }
    }

    static final class MapEntry implements Map.Entry {
        final Object key;
        final ConcurrentHashMap map;
        Object val;

        MapEntry(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
            this.key = obj;
            this.val = obj2;
            this.map = concurrentHashMap;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            Map.Entry entry;
            Object key;
            Object value;
            Object obj2;
            Object obj3;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && (key == (obj2 = this.key) || key.equals(obj2)) && (value == (obj3 = this.val) || value.equals(obj3));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.val;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.key.hashCode() ^ this.val.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            obj.getClass();
            Object obj2 = this.val;
            this.val = obj;
            this.map.put(this.key, obj);
            return obj2;
        }

        public String toString() {
            return Helpers.mapEntryToString(this.key, this.val);
        }
    }

    static class Node implements Map.Entry {
        final int hash;
        final Object key;
        volatile Node next;
        volatile Object val;

        Node(int i4, Object obj, Object obj2) {
            this.hash = i4;
            this.key = obj;
            this.val = obj2;
        }

        Node(int i4, Object obj, Object obj2, Node node) {
            this(i4, obj, obj2);
            this.next = node;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            Map.Entry entry;
            Object key;
            Object value;
            Object obj2;
            Object obj3;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && (key == (obj2 = this.key) || key.equals(obj2)) && (value == (obj3 = this.val) || value.equals(obj3));
        }

        Node find(int i4, Object obj) {
            Object obj2;
            if (obj == null) {
                return null;
            }
            Node node = this;
            do {
                if (node.hash == i4 && ((obj2 = node.key) == obj || (obj2 != null && obj.equals(obj2)))) {
                    return node;
                }
                node = node.next;
            } while (node != null);
            return null;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.val;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.key.hashCode() ^ this.val.hashCode();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            throw new UnsupportedOperationException();
        }

        public final String toString() {
            return Helpers.mapEntryToString(this.key, this.val);
        }
    }

    static final class ReservationNode extends Node {
        ReservationNode() {
            super(-3, null, null);
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.Node
        Node find(int i4, Object obj) {
            return null;
        }
    }

    static class Segment extends ReentrantLock implements Serializable {
        private static final long serialVersionUID = 2249069246763182397L;
        final float loadFactor;

        Segment(float f4) {
            this.loadFactor = f4;
        }
    }

    static final class TableStack {
        int index;
        int length;
        TableStack next;
        Node[] tab;

        TableStack() {
        }
    }

    static class Traverser {
        int baseIndex;
        int baseLimit;
        final int baseSize;
        int index;
        Node next = null;
        TableStack spare;
        TableStack stack;
        Node[] tab;

        Traverser(Node[] nodeArr, int i4, int i5, int i6) {
            this.tab = nodeArr;
            this.baseSize = i4;
            this.index = i5;
            this.baseIndex = i5;
            this.baseLimit = i6;
        }

        private void pushState(Node[] nodeArr, int i4, int i5) {
            TableStack tableStack = this.spare;
            if (tableStack != null) {
                this.spare = tableStack.next;
            } else {
                tableStack = new TableStack();
            }
            tableStack.tab = nodeArr;
            tableStack.length = i5;
            tableStack.index = i4;
            tableStack.next = this.stack;
            this.stack = tableStack;
        }

        private void recoverState(int i4) {
            TableStack tableStack;
            while (true) {
                tableStack = this.stack;
                if (tableStack == null) {
                    break;
                }
                int i5 = this.index;
                int i6 = tableStack.length;
                int i7 = i5 + i6;
                this.index = i7;
                if (i7 < i4) {
                    break;
                }
                this.index = tableStack.index;
                this.tab = tableStack.tab;
                tableStack.tab = null;
                TableStack tableStack2 = tableStack.next;
                tableStack.next = this.spare;
                this.stack = tableStack2;
                this.spare = tableStack;
                i4 = i6;
            }
            if (tableStack == null) {
                int i8 = this.index + this.baseSize;
                this.index = i8;
                if (i8 >= i4) {
                    int i9 = this.baseIndex + 1;
                    this.baseIndex = i9;
                    this.index = i9;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:45:0x004b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:0x0047 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x0052 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x0006 A[SYNTHETIC] */
        final Node advance() {
            Node[] nodeArr;
            int length;
            int i4;
            int i5;
            Node node = this.next;
            if (node != null) {
                node = node.next;
            }
            while (node == null) {
                if (this.baseIndex >= this.baseLimit || (nodeArr = this.tab) == null || (length = nodeArr.length) <= (i4 = this.index) || i4 < 0) {
                    this.next = null;
                    return null;
                }
                Node nodeTabAt = ConcurrentHashMap.tabAt(nodeArr, i4);
                if (nodeTabAt == null || nodeTabAt.hash >= 0) {
                    node = nodeTabAt;
                    if (this.stack != null) {
                        recoverState(length);
                    } else {
                        i5 = i4 + this.baseSize;
                        this.index = i5;
                        if (i5 >= length) {
                            int i6 = this.baseIndex + 1;
                            this.baseIndex = i6;
                            this.index = i6;
                        }
                    }
                } else if (nodeTabAt instanceof ForwardingNode) {
                    this.tab = ((ForwardingNode) nodeTabAt).nextTable;
                    pushState(nodeArr, i4, length);
                    node = null;
                } else {
                    node = nodeTabAt instanceof TreeBin ? ((TreeBin) nodeTabAt).first : null;
                    if (this.stack != null) {
                        recoverState(length);
                    } else {
                        i5 = i4 + this.baseSize;
                        this.index = i5;
                        if (i5 >= length) {
                            int i7 = this.baseIndex + 1;
                            this.baseIndex = i7;
                            this.index = i7;
                        }
                    }
                }
            }
            this.next = node;
            return node;
        }
    }

    static final class TreeBin extends Node {
        private static final long LOCKSTATE;
        private static final DesugarUnsafe U;
        volatile TreeNode first;
        volatile int lockState;
        TreeNode root;
        volatile Thread waiter;

        static {
            DesugarUnsafe unsafe = DesugarUnsafe.getUnsafe();
            U = unsafe;
            LOCKSTATE = unsafe.objectFieldOffset(TreeBin.class, "lockState");
        }

        TreeBin(TreeNode treeNode) {
            int iCompareComparables;
            int iTieBreakOrder;
            super(-2, null, null);
            this.first = treeNode;
            TreeNode treeNode2 = null;
            while (treeNode != null) {
                TreeNode treeNode3 = (TreeNode) treeNode.next;
                treeNode.right = null;
                treeNode.left = null;
                if (treeNode2 == null) {
                    treeNode.parent = null;
                    treeNode.red = false;
                } else {
                    Object obj = treeNode.key;
                    int i4 = treeNode.hash;
                    TreeNode treeNode4 = treeNode2;
                    Class clsComparableClassFor = null;
                    while (true) {
                        Object obj2 = treeNode4.key;
                        int i5 = treeNode4.hash;
                        iTieBreakOrder = i5 > i4 ? -1 : i5 < i4 ? 1 : ((clsComparableClassFor == null && (clsComparableClassFor = ConcurrentHashMap.comparableClassFor(obj)) == null) || (iCompareComparables = ConcurrentHashMap.compareComparables(clsComparableClassFor, obj, obj2)) == 0) ? tieBreakOrder(obj, obj2) : iCompareComparables;
                        TreeNode treeNode5 = iTieBreakOrder <= 0 ? treeNode4.left : treeNode4.right;
                        if (treeNode5 == null) {
                            break;
                        } else {
                            treeNode4 = treeNode5;
                        }
                    }
                    treeNode.parent = treeNode4;
                    if (iTieBreakOrder <= 0) {
                        treeNode4.left = treeNode;
                    } else {
                        treeNode4.right = treeNode;
                    }
                    treeNode = balanceInsertion(treeNode2, treeNode);
                }
                treeNode2 = treeNode;
                treeNode = treeNode3;
            }
            this.root = treeNode2;
        }

        static TreeNode balanceDeletion(TreeNode treeNode, TreeNode treeNode2) {
            while (treeNode2 != null && treeNode2 != treeNode) {
                TreeNode treeNode3 = treeNode2.parent;
                if (treeNode3 == null) {
                    treeNode2.red = false;
                    return treeNode2;
                }
                if (treeNode2.red) {
                    treeNode2.red = false;
                    return treeNode;
                }
                TreeNode treeNode4 = treeNode3.left;
                if (treeNode4 == treeNode2) {
                    treeNode4 = treeNode3.right;
                    if (treeNode4 != null && treeNode4.red) {
                        treeNode4.red = false;
                        treeNode3.red = true;
                        treeNode = rotateLeft(treeNode, treeNode3);
                        treeNode3 = treeNode2.parent;
                        treeNode4 = treeNode3 == null ? null : treeNode3.right;
                    }
                    if (treeNode4 != null) {
                        TreeNode treeNode5 = treeNode4.left;
                        TreeNode treeNode6 = treeNode4.right;
                        if ((treeNode6 == null || !treeNode6.red) && (treeNode5 == null || !treeNode5.red)) {
                            treeNode4.red = true;
                        } else {
                            if (treeNode6 == null || !treeNode6.red) {
                                if (treeNode5 != null) {
                                    treeNode5.red = false;
                                }
                                treeNode4.red = true;
                                treeNode = rotateRight(treeNode, treeNode4);
                                treeNode3 = treeNode2.parent;
                                treeNode4 = treeNode3 != null ? treeNode3.right : null;
                            }
                            if (treeNode4 != null) {
                                treeNode4.red = treeNode3 == null ? false : treeNode3.red;
                                TreeNode treeNode7 = treeNode4.right;
                                if (treeNode7 != null) {
                                    treeNode7.red = false;
                                }
                            }
                            if (treeNode3 != null) {
                                treeNode3.red = false;
                                treeNode = rotateLeft(treeNode, treeNode3);
                            }
                            treeNode2 = treeNode;
                        }
                    }
                    treeNode2 = treeNode3;
                } else {
                    if (treeNode4 != null && treeNode4.red) {
                        treeNode4.red = false;
                        treeNode3.red = true;
                        treeNode = rotateRight(treeNode, treeNode3);
                        treeNode3 = treeNode2.parent;
                        treeNode4 = treeNode3 == null ? null : treeNode3.left;
                    }
                    if (treeNode4 != null) {
                        TreeNode treeNode8 = treeNode4.left;
                        TreeNode treeNode9 = treeNode4.right;
                        if ((treeNode8 == null || !treeNode8.red) && (treeNode9 == null || !treeNode9.red)) {
                            treeNode4.red = true;
                        } else {
                            if (treeNode8 == null || !treeNode8.red) {
                                if (treeNode9 != null) {
                                    treeNode9.red = false;
                                }
                                treeNode4.red = true;
                                treeNode = rotateLeft(treeNode, treeNode4);
                                treeNode3 = treeNode2.parent;
                                treeNode4 = treeNode3 != null ? treeNode3.left : null;
                            }
                            if (treeNode4 != null) {
                                treeNode4.red = treeNode3 == null ? false : treeNode3.red;
                                TreeNode treeNode10 = treeNode4.left;
                                if (treeNode10 != null) {
                                    treeNode10.red = false;
                                }
                            }
                            if (treeNode3 != null) {
                                treeNode3.red = false;
                                treeNode = rotateRight(treeNode, treeNode3);
                            }
                            treeNode2 = treeNode;
                        }
                    }
                    treeNode2 = treeNode3;
                }
            }
            return treeNode;
        }

        static TreeNode balanceInsertion(TreeNode treeNode, TreeNode treeNode2) {
            TreeNode treeNode3;
            treeNode2.red = true;
            while (true) {
                TreeNode treeNode4 = treeNode2.parent;
                if (treeNode4 == null) {
                    treeNode2.red = false;
                    return treeNode2;
                }
                if (!treeNode4.red || (treeNode3 = treeNode4.parent) == null) {
                    return treeNode;
                }
                TreeNode treeNode5 = treeNode3.left;
                if (treeNode4 == treeNode5) {
                    treeNode5 = treeNode3.right;
                    if (treeNode5 == null || !treeNode5.red) {
                        if (treeNode2 == treeNode4.right) {
                            treeNode = rotateLeft(treeNode, treeNode4);
                            TreeNode treeNode6 = treeNode4.parent;
                            treeNode3 = treeNode6 == null ? null : treeNode6.parent;
                            treeNode4 = treeNode6;
                            treeNode2 = treeNode4;
                        }
                        if (treeNode4 != null) {
                            treeNode4.red = false;
                            if (treeNode3 != null) {
                                treeNode3.red = true;
                                treeNode = rotateRight(treeNode, treeNode3);
                            }
                        }
                    } else {
                        treeNode5.red = false;
                        treeNode4.red = false;
                        treeNode3.red = true;
                        treeNode2 = treeNode3;
                    }
                } else if (treeNode5 == null || !treeNode5.red) {
                    if (treeNode2 == treeNode4.left) {
                        treeNode = rotateRight(treeNode, treeNode4);
                        TreeNode treeNode7 = treeNode4.parent;
                        treeNode3 = treeNode7 == null ? null : treeNode7.parent;
                        treeNode4 = treeNode7;
                        treeNode2 = treeNode4;
                    }
                    if (treeNode4 != null) {
                        treeNode4.red = false;
                        if (treeNode3 != null) {
                            treeNode3.red = true;
                            treeNode = rotateLeft(treeNode, treeNode3);
                        }
                    }
                } else {
                    treeNode5.red = false;
                    treeNode4.red = false;
                    treeNode3.red = true;
                    treeNode2 = treeNode3;
                }
            }
        }

        private final void contendedLock() {
            boolean z3 = false;
            while (true) {
                int i4 = this.lockState;
                if ((i4 & (-3)) == 0) {
                    if (U.compareAndSetInt(this, LOCKSTATE, i4, 1)) {
                        break;
                    }
                } else if ((i4 & 2) == 0) {
                    if (U.compareAndSetInt(this, LOCKSTATE, i4, i4 | 2)) {
                        this.waiter = Thread.currentThread();
                        z3 = true;
                    }
                } else if (z3) {
                    LockSupport.park(this);
                }
            }
            if (z3) {
                this.waiter = null;
            }
        }

        private final void lockRoot() {
            if (U.compareAndSetInt(this, LOCKSTATE, 0, 1)) {
                return;
            }
            contendedLock();
        }

        static TreeNode rotateLeft(TreeNode treeNode, TreeNode treeNode2) {
            TreeNode treeNode3;
            if (treeNode2 != null && (treeNode3 = treeNode2.right) != null) {
                TreeNode treeNode4 = treeNode3.left;
                treeNode2.right = treeNode4;
                if (treeNode4 != null) {
                    treeNode4.parent = treeNode2;
                }
                TreeNode treeNode5 = treeNode2.parent;
                treeNode3.parent = treeNode5;
                if (treeNode5 == null) {
                    treeNode3.red = false;
                    treeNode = treeNode3;
                } else if (treeNode5.left == treeNode2) {
                    treeNode5.left = treeNode3;
                } else {
                    treeNode5.right = treeNode3;
                }
                treeNode3.left = treeNode2;
                treeNode2.parent = treeNode3;
            }
            return treeNode;
        }

        static TreeNode rotateRight(TreeNode treeNode, TreeNode treeNode2) {
            TreeNode treeNode3;
            if (treeNode2 != null && (treeNode3 = treeNode2.left) != null) {
                TreeNode treeNode4 = treeNode3.right;
                treeNode2.left = treeNode4;
                if (treeNode4 != null) {
                    treeNode4.parent = treeNode2;
                }
                TreeNode treeNode5 = treeNode2.parent;
                treeNode3.parent = treeNode5;
                if (treeNode5 == null) {
                    treeNode3.red = false;
                    treeNode = treeNode3;
                } else if (treeNode5.right == treeNode2) {
                    treeNode5.right = treeNode3;
                } else {
                    treeNode5.left = treeNode3;
                }
                treeNode3.right = treeNode2;
                treeNode2.parent = treeNode3;
            }
            return treeNode;
        }

        static int tieBreakOrder(Object obj, Object obj2) {
            int iCompareTo;
            if (obj == null || obj2 == null || (iCompareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) {
                return System.identityHashCode(obj) <= System.identityHashCode(obj2) ? -1 : 1;
            }
            return iCompareTo;
        }

        private final void unlockRoot() {
            this.lockState = 0;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.Node
        final Node find(int i4, Object obj) {
            Object obj2;
            Thread thread;
            TreeNode treeNodeFindTreeNode = null;
            if (obj != null) {
                Node node = this.first;
                while (node != null) {
                    int i5 = this.lockState;
                    if ((i5 & 3) != 0) {
                        if (node.hash == i4 && ((obj2 = node.key) == obj || (obj2 != null && obj.equals(obj2)))) {
                            return node;
                        }
                        node = node.next;
                    } else if (U.compareAndSetInt(this, LOCKSTATE, i5, i5 + 4)) {
                        try {
                            TreeNode treeNode = this.root;
                            if (treeNode != null) {
                                treeNodeFindTreeNode = treeNode.findTreeNode(i4, obj, null);
                            }
                            return treeNodeFindTreeNode;
                        } finally {
                            if (U.getAndAddInt(this, LOCKSTATE, -4) == 6 && (thread = this.waiter) != null) {
                                LockSupport.unpark(thread);
                            }
                        }
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0060  */
        /* JADX WARN: Code duplicated, block: B:37:0x0063  */
        /* JADX WARN: Code duplicated, block: B:41:0x0078  */
        /* JADX WARN: Code duplicated, block: B:43:0x007c  */
        /* JADX WARN: Code duplicated, block: B:44:0x007f  */
        /* JADX WARN: Code duplicated, block: B:47:0x0085  */
        /* JADX WARN: Code duplicated, block: B:48:0x0088  */
        /* JADX WARN: Code duplicated, block: B:55:0x009c A[LOOP:0: B:3:0x0005->B:55:0x009c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:64:0x0067 A[SYNTHETIC] */
        final TreeNode putTreeVal(int i4, Object obj, Object obj2) {
            int iCompareComparables;
            int i5;
            int iTieBreakOrder;
            TreeNode treeNode;
            TreeNode treeNodeFindTreeNode;
            TreeNode treeNode2;
            TreeNode treeNode3;
            TreeNode treeNode4;
            TreeNode treeNode5 = this.root;
            boolean z3 = false;
            Class clsComparableClassFor = null;
            while (treeNode5 != null) {
                int i6 = treeNode5.hash;
                if (i6 > i4) {
                    iTieBreakOrder = -1;
                } else {
                    if (i6 < i4) {
                        i5 = 1;
                    } else {
                        Object obj3 = treeNode5.key;
                        if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                            return treeNode5;
                        }
                        if ((clsComparableClassFor == null && (clsComparableClassFor = ConcurrentHashMap.comparableClassFor(obj)) == null) || (iCompareComparables = ConcurrentHashMap.compareComparables(clsComparableClassFor, obj, obj3)) == 0) {
                            if (!z3) {
                                TreeNode treeNode6 = treeNode5.left;
                                if ((treeNode6 != null && (treeNodeFindTreeNode = treeNode6.findTreeNode(i4, obj, clsComparableClassFor)) != null) || ((treeNode = treeNode5.right) != null && (treeNodeFindTreeNode = treeNode.findTreeNode(i4, obj, clsComparableClassFor)) != null)) {
                                    return treeNodeFindTreeNode;
                                }
                                z3 = true;
                            }
                            iTieBreakOrder = tieBreakOrder(obj, obj3);
                        } else {
                            i5 = iCompareComparables;
                        }
                    }
                    if (i5 <= 0) {
                        treeNode2 = treeNode5.left;
                    } else {
                        treeNode2 = treeNode5.right;
                    }
                    if (treeNode2 == null) {
                        treeNode3 = this.first;
                        treeNode4 = new TreeNode(i4, obj, obj2, treeNode3, treeNode5);
                        this.first = treeNode4;
                        if (treeNode3 != null) {
                            treeNode3.prev = treeNode4;
                        }
                        if (i5 <= 0) {
                            treeNode5.left = treeNode4;
                        } else {
                            treeNode5.right = treeNode4;
                        }
                        if (treeNode5.red) {
                            lockRoot();
                            try {
                                this.root = balanceInsertion(this.root, treeNode4);
                            } finally {
                                unlockRoot();
                            }
                        } else {
                            treeNode4.red = true;
                        }
                        return null;
                    }
                    treeNode5 = treeNode2;
                }
                i5 = iTieBreakOrder;
                if (i5 <= 0) {
                    treeNode2 = treeNode5.left;
                } else {
                    treeNode2 = treeNode5.right;
                }
                if (treeNode2 == null) {
                    treeNode3 = this.first;
                    treeNode4 = new TreeNode(i4, obj, obj2, treeNode3, treeNode5);
                    this.first = treeNode4;
                    if (treeNode3 != null) {
                        treeNode3.prev = treeNode4;
                    }
                    if (i5 <= 0) {
                        treeNode5.left = treeNode4;
                    } else {
                        treeNode5.right = treeNode4;
                    }
                    if (treeNode5.red) {
                        treeNode4.red = true;
                    } else {
                        lockRoot();
                        this.root = balanceInsertion(this.root, treeNode4);
                    }
                    return null;
                }
                treeNode5 = treeNode2;
            }
            TreeNode treeNode7 = new TreeNode(i4, obj, obj2, null, null);
            this.root = treeNode7;
            this.first = treeNode7;
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:57:0x008d A[PHI: r0
  0x008d: PHI (r0v4 j$.util.concurrent.ConcurrentHashMap$TreeNode) = (r0v3 j$.util.concurrent.ConcurrentHashMap$TreeNode), (r0v12 j$.util.concurrent.ConcurrentHashMap$TreeNode) binds: [B:55:0x0089, B:51:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
        final boolean removeTreeNode(TreeNode treeNode) {
            TreeNode treeNode2;
            TreeNode treeNode3;
            TreeNode treeNode4 = (TreeNode) treeNode.next;
            TreeNode treeNode5 = treeNode.prev;
            if (treeNode5 == null) {
                this.first = treeNode4;
            } else {
                treeNode5.next = treeNode4;
            }
            if (treeNode4 != null) {
                treeNode4.prev = treeNode5;
            }
            if (this.first == null) {
                this.root = null;
                return true;
            }
            TreeNode treeNodeBalanceDeletion = this.root;
            if (treeNodeBalanceDeletion == null || treeNodeBalanceDeletion.right == null || (treeNode2 = treeNodeBalanceDeletion.left) == null || treeNode2.left == null) {
                return true;
            }
            lockRoot();
            try {
                TreeNode treeNode6 = treeNode.left;
                TreeNode treeNode7 = treeNode.right;
                if (treeNode6 != null && treeNode7 != null) {
                    TreeNode treeNode8 = treeNode7;
                    while (true) {
                        TreeNode treeNode9 = treeNode8.left;
                        if (treeNode9 == null) {
                            break;
                        }
                        treeNode8 = treeNode9;
                    }
                    boolean z3 = treeNode8.red;
                    treeNode8.red = treeNode.red;
                    treeNode.red = z3;
                    TreeNode treeNode10 = treeNode8.right;
                    TreeNode treeNode11 = treeNode.parent;
                    if (treeNode8 == treeNode7) {
                        treeNode.parent = treeNode8;
                        treeNode8.right = treeNode;
                    } else {
                        TreeNode treeNode12 = treeNode8.parent;
                        treeNode.parent = treeNode12;
                        if (treeNode12 != null) {
                            if (treeNode8 == treeNode12.left) {
                                treeNode12.left = treeNode;
                            } else {
                                treeNode12.right = treeNode;
                            }
                        }
                        treeNode8.right = treeNode7;
                        treeNode7.parent = treeNode8;
                    }
                    treeNode.left = null;
                    treeNode.right = treeNode10;
                    if (treeNode10 != null) {
                        treeNode10.parent = treeNode;
                    }
                    treeNode8.left = treeNode6;
                    treeNode6.parent = treeNode8;
                    treeNode8.parent = treeNode11;
                    if (treeNode11 == null) {
                        treeNodeBalanceDeletion = treeNode8;
                    } else if (treeNode == treeNode11.left) {
                        treeNode11.left = treeNode8;
                    } else {
                        treeNode11.right = treeNode8;
                    }
                    if (treeNode10 != null) {
                        treeNode6 = treeNode10;
                    } else {
                        treeNode6 = treeNode;
                    }
                } else if (treeNode6 == null) {
                    if (treeNode7 != null) {
                        treeNode6 = treeNode7;
                    } else {
                        treeNode6 = treeNode;
                    }
                }
                if (treeNode6 != treeNode) {
                    TreeNode treeNode13 = treeNode.parent;
                    treeNode6.parent = treeNode13;
                    if (treeNode13 == null) {
                        treeNodeBalanceDeletion = treeNode6;
                    } else if (treeNode == treeNode13.left) {
                        treeNode13.left = treeNode6;
                    } else {
                        treeNode13.right = treeNode6;
                    }
                    treeNode.parent = null;
                    treeNode.right = null;
                    treeNode.left = null;
                }
                if (!treeNode.red) {
                    treeNodeBalanceDeletion = balanceDeletion(treeNodeBalanceDeletion, treeNode6);
                }
                this.root = treeNodeBalanceDeletion;
                if (treeNode == treeNode6 && (treeNode3 = treeNode.parent) != null) {
                    if (treeNode == treeNode3.left) {
                        treeNode3.left = null;
                    } else if (treeNode == treeNode3.right) {
                        treeNode3.right = null;
                    }
                    treeNode.parent = null;
                }
                return false;
            } finally {
                unlockRoot();
            }
        }
    }

    static final class TreeNode extends Node {
        TreeNode left;
        TreeNode parent;
        TreeNode prev;
        boolean red;
        TreeNode right;

        TreeNode(int i4, Object obj, Object obj2, Node node, TreeNode treeNode) {
            super(i4, obj, obj2, node);
            this.parent = treeNode;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.Node
        Node find(int i4, Object obj) {
            return findTreeNode(i4, obj, null);
        }

        final TreeNode findTreeNode(int i4, Object obj, Class cls) {
            int iCompareComparables;
            if (obj == null) {
                return null;
            }
            TreeNode treeNode = this;
            do {
                TreeNode treeNode2 = treeNode.left;
                TreeNode treeNode3 = treeNode.right;
                int i5 = treeNode.hash;
                if (i5 <= i4) {
                    if (i5 >= i4) {
                        Object obj2 = treeNode.key;
                        if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                            return treeNode;
                        }
                        if (treeNode2 != null) {
                            if (treeNode3 != null) {
                                if ((cls == null && (cls = ConcurrentHashMap.comparableClassFor(obj)) == null) || (iCompareComparables = ConcurrentHashMap.compareComparables(cls, obj, obj2)) == 0) {
                                    TreeNode treeNodeFindTreeNode = treeNode3.findTreeNode(i4, obj, cls);
                                    if (treeNodeFindTreeNode != null) {
                                        return treeNodeFindTreeNode;
                                    }
                                } else if (iCompareComparables >= 0) {
                                    treeNode2 = treeNode3;
                                }
                            }
                            treeNode = treeNode2;
                        }
                    }
                    treeNode = treeNode3;
                } else {
                    treeNode = treeNode2;
                }
            } while (treeNode != null);
            return null;
        }
    }

    static final class ValueIterator extends BaseIterator implements Iterator, Enumeration {
        ValueIterator(Node[] nodeArr, int i4, int i5, int i6, ConcurrentHashMap concurrentHashMap) {
            super(nodeArr, i4, i5, i6, concurrentHashMap);
        }

        @Override // java.util.Iterator
        public final Object next() {
            Node node = this.next;
            if (node == null) {
                throw new NoSuchElementException();
            }
            Object obj = node.val;
            this.lastReturned = node;
            advance();
            return obj;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            return next();
        }
    }

    static final class ValueSpliterator extends Traverser implements Spliterator {
        long est;

        ValueSpliterator(Node[] nodeArr, int i4, int i5, int i6, long j4) {
            super(nodeArr, i4, i5, i6);
            this.est = j4;
        }

        @Override // j$.util.Spliterator
        public int characteristics() {
            return 4352;
        }

        @Override // j$.util.Spliterator
        public long estimateSize() {
            return this.est;
        }

        @Override // j$.util.Spliterator
        public void forEachRemaining(Consumer consumer) {
            consumer.getClass();
            while (true) {
                Node nodeAdvance = advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(nodeAdvance.val);
                }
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
            consumer.getClass();
            Node nodeAdvance = advance();
            if (nodeAdvance == null) {
                return false;
            }
            consumer.accept(nodeAdvance.val);
            return true;
        }

        @Override // j$.util.Spliterator
        public ValueSpliterator trySplit() {
            int i4 = this.baseIndex;
            int i5 = this.baseLimit;
            int i6 = (i4 + i5) >>> 1;
            if (i6 <= i4) {
                return null;
            }
            Node[] nodeArr = this.tab;
            int i7 = this.baseSize;
            this.baseLimit = i6;
            long j4 = this.est >>> 1;
            this.est = j4;
            return new ValueSpliterator(nodeArr, i7, i6, i5, j4);
        }
    }

    static final class ValuesView extends CollectionView implements Collection, Serializable, j$.util.Collection {
        private static final long serialVersionUID = 2249069246763182397L;

        ValuesView(ConcurrentHashMap concurrentHashMap) {
            super(concurrentHashMap);
        }

        @Override // java.util.Collection
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public final boolean contains(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // java.lang.Iterable, j$.util.Collection
        public void forEach(Consumer consumer) {
            consumer.getClass();
            Node[] nodeArr = this.map.table;
            if (nodeArr == null) {
                return;
            }
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    return;
                } else {
                    consumer.accept(nodeAdvance.val);
                }
            }
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new ValueIterator(nodeArr, length, 0, length, concurrentHashMap);
        }

        @Override // java.util.Collection
        public /* synthetic */ Stream parallelStream() {
            return StreamSupport.stream(j$.util.Collection.EL.spliterator(this), true);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream parallelStream() {
            return Stream.Wrapper.convert(parallelStream());
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public final boolean remove(Object obj) {
            if (obj == null) {
                return false;
            }
            Iterator it = iterator();
            while (it.hasNext()) {
                if (obj.equals(it.next())) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // j$.util.concurrent.ConcurrentHashMap.CollectionView, java.util.Collection
        public boolean removeAll(Collection collection) {
            collection.getClass();
            Iterator it = iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z3 = true;
                }
            }
            return z3;
        }

        @Override // java.util.Collection, j$.util.Collection
        public boolean removeIf(Predicate predicate) {
            return this.map.removeValueIf(predicate);
        }

        @Override // java.util.Collection, java.lang.Iterable, j$.util.Collection, java.util.Set
        public Spliterator spliterator() {
            ConcurrentHashMap concurrentHashMap = this.map;
            long jSumCount = concurrentHashMap.sumCount();
            Node[] nodeArr = concurrentHashMap.table;
            int length = nodeArr == null ? 0 : nodeArr.length;
            return new ValueSpliterator(nodeArr, length, 0, length, jSumCount >= 0 ? jSumCount : 0L);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public /* synthetic */ java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(spliterator());
        }

        @Override // java.util.Collection, j$.util.Collection
        public /* synthetic */ Stream stream() {
            return j$.util.Collection.CC.$default$stream(this);
        }

        @Override // java.util.Collection
        public /* synthetic */ java.util.stream.Stream stream() {
            return Stream.Wrapper.convert(stream());
        }

        @Override // java.util.Collection
        public /* synthetic */ Object[] toArray(IntFunction intFunction) {
            return toArray((Object[]) intFunction.apply(0));
        }
    }

    static {
        Class cls = Integer.TYPE;
        serialPersistentFields = new ObjectStreamField[]{new ObjectStreamField("segments", Segment[].class), new ObjectStreamField("segmentMask", cls), new ObjectStreamField("segmentShift", cls)};
        DesugarUnsafe unsafe = DesugarUnsafe.getUnsafe();
        U = unsafe;
        SIZECTL = unsafe.objectFieldOffset(ConcurrentHashMap.class, "sizeCtl");
        TRANSFERINDEX = unsafe.objectFieldOffset(ConcurrentHashMap.class, "transferIndex");
        BASECOUNT = unsafe.objectFieldOffset(ConcurrentHashMap.class, "baseCount");
        CELLSBUSY = unsafe.objectFieldOffset(ConcurrentHashMap.class, "cellsBusy");
        CELLVALUE = unsafe.objectFieldOffset(CounterCell.class, "value");
        ABASE = unsafe.arrayBaseOffset(Node[].class);
        int iArrayIndexScale = unsafe.arrayIndexScale(Node[].class);
        if (((iArrayIndexScale - 1) & iArrayIndexScale) != 0) {
            throw new ExceptionInInitializerError("array index scale not a power of two");
        }
        ASHIFT = 31 - Integer.numberOfLeadingZeros(iArrayIndexScale);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i4) {
        this(i4, 0.75f, 1);
    }

    public ConcurrentHashMap(int i4, float f4, int i5) {
        if (f4 <= 0.0f || i4 < 0 || i5 <= 0) {
            throw new IllegalArgumentException();
        }
        long j4 = (long) (((double) ((i4 < i5 ? i5 : i4) / f4)) + 1.0d);
        this.sizeCtl = j4 >= 1073741824 ? 1073741824 : tableSizeFor((int) j4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    private final void addCount(long j4, int i4) {
        boolean z3;
        int length;
        CounterCell counterCell;
        boolean zCompareAndSetLong;
        long jSumCount;
        Node[] nodeArr;
        int length2;
        Node[] nodeArr2;
        CounterCell[] counterCellArr = this.counterCells;
        if (counterCellArr != null) {
            z3 = true;
            if (counterCellArr != null) {
                DesugarUnsafe desugarUnsafe = U;
                long j5 = CELLVALUE;
                long j6 = counterCell.value;
                zCompareAndSetLong = desugarUnsafe.compareAndSetLong(counterCell, j5, j6, j6 + j4);
                if (!zCompareAndSetLong) {
                    z3 = zCompareAndSetLong;
                } else if (i4 <= 1) {
                    return;
                } else {
                    jSumCount = sumCount();
                }
            }
            fullAddCount(j4, z3);
            return;
        }
        DesugarUnsafe desugarUnsafe2 = U;
        long j7 = BASECOUNT;
        long j8 = this.baseCount;
        jSumCount = j8 + j4;
        if (!desugarUnsafe2.compareAndSetLong(this, j7, j8, jSumCount)) {
            z3 = true;
            if (counterCellArr != null && (length = counterCellArr.length - 1) >= 0 && (counterCell = counterCellArr[length & ThreadLocalRandom.getProbe()]) != null) {
                DesugarUnsafe desugarUnsafe3 = U;
                long j9 = CELLVALUE;
                long j10 = counterCell.value;
                zCompareAndSetLong = desugarUnsafe3.compareAndSetLong(counterCell, j9, j10, j10 + j4);
                if (!zCompareAndSetLong) {
                    z3 = zCompareAndSetLong;
                } else if (i4 <= 1) {
                    return;
                } else {
                    jSumCount = sumCount();
                }
            }
            fullAddCount(j4, z3);
            return;
        }
        if (i4 < 0) {
            return;
        }
        while (true) {
            int i5 = this.sizeCtl;
            if (jSumCount < i5 || (nodeArr = this.table) == null || (length2 = nodeArr.length) >= 1073741824) {
                return;
            }
            int iResizeStamp = resizeStamp(length2);
            if (i5 < 0) {
                if ((i5 >>> 16) != iResizeStamp || i5 == iResizeStamp + 1 || i5 == iResizeStamp + 65535 || (nodeArr2 = this.nextTable) == null || this.transferIndex <= 0) {
                    return;
                }
                if (U.compareAndSetInt(this, SIZECTL, i5, i5 + 1)) {
                    transfer(nodeArr, nodeArr2);
                }
            } else if (U.compareAndSetInt(this, SIZECTL, i5, (iResizeStamp << 16) + 2)) {
                transfer(nodeArr, null);
            }
            jSumCount = sumCount();
        }
    }

    static final boolean casTabAt(Node[] nodeArr, int i4, Node node, Node node2) {
        return U.compareAndSetObject(nodeArr, (((long) i4) << ASHIFT) + ((long) ABASE), node, node2);
    }

    static Class comparableClassFor(Object obj) {
        Type[] actualTypeArguments;
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls == String.class) {
            return cls;
        }
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces == null) {
            return null;
        }
        for (Type type : genericInterfaces) {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                if (parameterizedType.getRawType() == Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                    return cls;
                }
            }
        }
        return null;
    }

    static int compareComparables(Class cls, Object obj, Object obj2) {
        if (obj2 == null || obj2.getClass() != cls) {
            return 0;
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    private final void fullAddCount(long j4, boolean z3) {
        int probe;
        boolean z4;
        CounterCell[] counterCellArr;
        boolean z5;
        int length;
        boolean z6;
        int length2;
        int probe2 = ThreadLocalRandom.getProbe();
        if (probe2 == 0) {
            ThreadLocalRandom.localInit();
            probe = ThreadLocalRandom.getProbe();
            z4 = true;
        } else {
            probe = probe2;
            z4 = z3;
        }
        int iAdvanceProbe = probe;
        while (true) {
            boolean z7 = false;
            while (true) {
                counterCellArr = this.counterCells;
                if (counterCellArr != null && (length = counterCellArr.length) > 0) {
                    CounterCell counterCell = counterCellArr[(length - 1) & iAdvanceProbe];
                    if (counterCell != null) {
                        if (z4) {
                            DesugarUnsafe desugarUnsafe = U;
                            long j5 = CELLVALUE;
                            long j6 = counterCell.value;
                            if (!desugarUnsafe.compareAndSetLong(counterCell, j5, j6, j6 + j4)) {
                                if (this.counterCells == counterCellArr && length < NCPU) {
                                    if (!z7) {
                                        z7 = true;
                                    } else if (this.cellsBusy == 0 && desugarUnsafe.compareAndSetInt(this, CELLSBUSY, 0, 1)) {
                                        break;
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            z4 = true;
                        }
                        iAdvanceProbe = ThreadLocalRandom.advanceProbe(iAdvanceProbe);
                    } else if (this.cellsBusy == 0) {
                        CounterCell counterCell2 = new CounterCell(j4);
                        if (this.cellsBusy == 0 && U.compareAndSetInt(this, CELLSBUSY, 0, 1)) {
                            try {
                                CounterCell[] counterCellArr2 = this.counterCells;
                                if (counterCellArr2 == null || (length2 = counterCellArr2.length) <= 0) {
                                    z6 = false;
                                } else {
                                    int i4 = (length2 - 1) & iAdvanceProbe;
                                    if (counterCellArr2[i4] == null) {
                                        counterCellArr2[i4] = counterCell2;
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                }
                                this.cellsBusy = 0;
                                if (z6) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.cellsBusy = 0;
                                throw th;
                            }
                        }
                    }
                    z7 = false;
                    iAdvanceProbe = ThreadLocalRandom.advanceProbe(iAdvanceProbe);
                } else if (this.cellsBusy == 0 && this.counterCells == counterCellArr && U.compareAndSetInt(this, CELLSBUSY, 0, 1)) {
                    try {
                        if (this.counterCells == counterCellArr) {
                            CounterCell[] counterCellArr3 = new CounterCell[2];
                            counterCellArr3[iAdvanceProbe & 1] = new CounterCell(j4);
                            this.counterCells = counterCellArr3;
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        this.cellsBusy = 0;
                        if (z5) {
                            return;
                        }
                    } catch (Throwable th2) {
                        this.cellsBusy = 0;
                        throw th2;
                    }
                } else {
                    DesugarUnsafe desugarUnsafe2 = U;
                    long j7 = BASECOUNT;
                    long j8 = this.baseCount;
                    if (desugarUnsafe2.compareAndSetLong(this, j7, j8, j8 + j4)) {
                        return;
                    }
                }
            }
            try {
                if (this.counterCells == counterCellArr) {
                    this.counterCells = (CounterCell[]) Arrays.copyOf(counterCellArr, length << 1);
                }
                this.cellsBusy = 0;
            } catch (Throwable th3) {
                this.cellsBusy = 0;
                throw th3;
            }
        }
    }

    private final Node[] initTable() {
        while (true) {
            Node[] nodeArr = this.table;
            if (nodeArr != null && nodeArr.length != 0) {
                return nodeArr;
            }
            int i4 = this.sizeCtl;
            if (i4 < 0) {
                Thread.yield();
            } else if (U.compareAndSetInt(this, SIZECTL, i4, -1)) {
                try {
                    Node[] nodeArr2 = this.table;
                    if (nodeArr2 == null || nodeArr2.length == 0) {
                        int i5 = i4 > 0 ? i4 : 16;
                        Node[] nodeArr3 = new Node[i5];
                        this.table = nodeArr3;
                        i4 = i5 - (i5 >>> 2);
                        nodeArr2 = nodeArr3;
                    }
                    return nodeArr2;
                } finally {
                    this.sizeCtl = i4;
                }
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        long j4;
        boolean z3;
        boolean z4;
        Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j5 = 0;
        long j6 = 0;
        Node node = null;
        while (true) {
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            j4 = 1;
            if (object == null || object2 == null) {
                break;
            }
            j6++;
            node = new Node(spread(object.hashCode()), object, object2, node);
        }
        if (j6 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j7 = (long) (((double) (j6 / 0.75f)) + 1.0d);
        int iTableSizeFor = j7 >= 1073741824 ? 1073741824 : tableSizeFor((int) j7);
        Node[] nodeArr = new Node[iTableSizeFor];
        int i4 = iTableSizeFor - 1;
        while (node != null) {
            Node node2 = node.next;
            int i5 = node.hash;
            int i6 = i5 & i4;
            Node nodeTabAt = tabAt(nodeArr, i6);
            if (nodeTabAt == null) {
                z4 = true;
            } else {
                Object obj2 = node.key;
                if (nodeTabAt.hash >= 0) {
                    Node node3 = nodeTabAt;
                    int i7 = 0;
                    while (true) {
                        if (node3 == null) {
                            z3 = true;
                            break;
                        }
                        if (node3.hash == i5 && ((obj = node3.key) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z3 = false;
                            break;
                        } else {
                            i7++;
                            node3 = node3.next;
                        }
                    }
                    if (!z3 || i7 < 8) {
                        z4 = z3;
                    } else {
                        long j8 = j5 + 1;
                        node.next = nodeTabAt;
                        Node node4 = node;
                        TreeNode treeNode = null;
                        TreeNode treeNode2 = null;
                        while (node4 != null) {
                            long j9 = j8;
                            TreeNode treeNode3 = new TreeNode(node4.hash, node4.key, node4.val, null, null);
                            treeNode3.prev = treeNode2;
                            if (treeNode2 == null) {
                                treeNode = treeNode3;
                            } else {
                                treeNode2.next = treeNode3;
                            }
                            node4 = node4.next;
                            treeNode2 = treeNode3;
                            j8 = j9;
                        }
                        setTabAt(nodeArr, i6, new TreeBin(treeNode));
                        j5 = j8;
                    }
                } else if (((TreeBin) nodeTabAt).putTreeVal(i5, obj2, node.val) == null) {
                    j5 += j4;
                }
                z4 = false;
            }
            if (z4) {
                j5++;
                node.next = nodeTabAt;
                setTabAt(nodeArr, i6, node);
            }
            j4 = 1;
            node = node2;
        }
        this.table = nodeArr;
        this.sizeCtl = iTableSizeFor - (iTableSizeFor >>> 2);
        this.baseCount = j5;
    }

    static final int resizeStamp(int i4) {
        return Integer.numberOfLeadingZeros(i4) | JarConfig.MAX_BUFFER_SIZE;
    }

    static final void setTabAt(Node[] nodeArr, int i4, Node node) {
        U.putObjectRelease(nodeArr, (((long) i4) << ASHIFT) + ((long) ABASE), node);
    }

    static final int spread(int i4) {
        return (i4 ^ (i4 >>> 16)) & Integer.MAX_VALUE;
    }

    static final Node tabAt(Node[] nodeArr, int i4) {
        return (Node) U.getObjectAcquire(nodeArr, (((long) i4) << ASHIFT) + ((long) ABASE));
    }

    private static final int tableSizeFor(int i4) {
        int iNumberOfLeadingZeros = (-1) >>> Integer.numberOfLeadingZeros(i4 - 1);
        if (iNumberOfLeadingZeros < 0) {
            return 1;
        }
        if (iNumberOfLeadingZeros >= 1073741824) {
            return 1073741824;
        }
        return 1 + iNumberOfLeadingZeros;
    }

    private final void transfer(Node[] nodeArr, Node[] nodeArr2) {
        Node[] nodeArr3;
        ForwardingNode forwardingNode;
        boolean z3;
        int i4;
        Node node;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        Node[] nodeArr4 = nodeArr;
        int length = nodeArr4.length;
        int i5 = NCPU;
        boolean z4 = true;
        int i6 = i5 > 1 ? (length >>> 3) / i5 : length;
        char c4 = 16;
        int i7 = i6 < 16 ? 16 : i6;
        if (nodeArr2 == null) {
            try {
                Node[] nodeArr5 = new Node[length << 1];
                concurrentHashMap.nextTable = nodeArr5;
                concurrentHashMap.transferIndex = length;
                nodeArr3 = nodeArr5;
            } catch (Throwable unused) {
                concurrentHashMap.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            nodeArr3 = nodeArr2;
        }
        int length2 = nodeArr3.length;
        ForwardingNode forwardingNode2 = new ForwardingNode(nodeArr3);
        boolean zCasTabAt = true;
        int i8 = 0;
        int i9 = 0;
        boolean z5 = false;
        while (true) {
            if (zCasTabAt) {
                int i10 = i9 - 1;
                if (i10 >= i8 || z5) {
                    i8 = i8;
                    i9 = i10;
                    zCasTabAt = false;
                } else {
                    int i11 = concurrentHashMap.transferIndex;
                    if (i11 <= 0) {
                        i9 = -1;
                    } else {
                        DesugarUnsafe desugarUnsafe = U;
                        long j4 = TRANSFERINDEX;
                        int i12 = i11 > i7 ? i11 - i7 : 0;
                        int i13 = i8;
                        if (desugarUnsafe.compareAndSetInt(this, j4, i11, i12)) {
                            i9 = i11 - 1;
                            i8 = i12;
                        } else {
                            i8 = i13;
                            i9 = i10;
                        }
                    }
                    zCasTabAt = false;
                }
            } else {
                int i14 = i8;
                TreeNode treeNode = null;
                Node node2 = null;
                if (i9 < 0 || i9 >= length || (i4 = i9 + length) >= length2) {
                    i7 = i7;
                    length2 = length2;
                    forwardingNode = forwardingNode2;
                    concurrentHashMap = this;
                    if (z5) {
                        concurrentHashMap.nextTable = null;
                        concurrentHashMap.table = nodeArr3;
                        concurrentHashMap.sizeCtl = (length << 1) - (length >>> 1);
                        return;
                    }
                    z3 = true;
                    DesugarUnsafe desugarUnsafe2 = U;
                    long j5 = SIZECTL;
                    int i15 = concurrentHashMap.sizeCtl;
                    int i16 = i9;
                    if (desugarUnsafe2.compareAndSetInt(this, j5, i15, i15 - 1)) {
                        c4 = 16;
                        if (i15 - 2 != (resizeStamp(length) << 16)) {
                            return;
                        }
                        i9 = length;
                        zCasTabAt = true;
                        z5 = true;
                    } else {
                        c4 = 16;
                        i9 = i16;
                    }
                } else {
                    Node nodeTabAt = tabAt(nodeArr4, i9);
                    if (nodeTabAt == null) {
                        zCasTabAt = casTabAt(nodeArr4, i9, null, forwardingNode2);
                        z3 = z4;
                    } else {
                        int i17 = nodeTabAt.hash;
                        if (i17 == -1) {
                            zCasTabAt = z4;
                            z3 = zCasTabAt;
                        } else {
                            synchronized (nodeTabAt) {
                                try {
                                    if (tabAt(nodeArr4, i9) == nodeTabAt) {
                                        if (i17 >= 0) {
                                            int i18 = i17 & length;
                                            Node node3 = nodeTabAt;
                                            for (Node node4 = nodeTabAt.next; node4 != null; node4 = node4.next) {
                                                int i19 = node4.hash & length;
                                                if (i19 != i18) {
                                                    node3 = node4;
                                                    i18 = i19;
                                                }
                                            }
                                            if (i18 == 0) {
                                                node = null;
                                                node2 = node3;
                                            } else {
                                                node = node3;
                                            }
                                            Node node5 = nodeTabAt;
                                            while (node5 != node3) {
                                                int i20 = node5.hash;
                                                Object obj = node5.key;
                                                int i21 = i7;
                                                Object obj2 = node5.val;
                                                int i22 = length2;
                                                if ((i20 & length) == 0) {
                                                    node2 = new Node(i20, obj, obj2, node2);
                                                } else {
                                                    node = new Node(i20, obj, obj2, node);
                                                }
                                                node5 = node5.next;
                                                i7 = i21;
                                                length2 = i22;
                                            }
                                            i7 = i7;
                                            length2 = length2;
                                            setTabAt(nodeArr3, i9, node2);
                                            setTabAt(nodeArr3, i4, node);
                                            setTabAt(nodeArr4, i9, forwardingNode2);
                                            forwardingNode = forwardingNode2;
                                        } else {
                                            i7 = i7;
                                            length2 = length2;
                                            if (nodeTabAt instanceof TreeBin) {
                                                TreeBin treeBin = (TreeBin) nodeTabAt;
                                                TreeNode treeNode2 = null;
                                                TreeNode treeNode3 = null;
                                                Node node6 = treeBin.first;
                                                int i23 = 0;
                                                int i24 = 0;
                                                TreeNode treeNode4 = null;
                                                while (node6 != null) {
                                                    TreeBin treeBin2 = treeBin;
                                                    int i25 = node6.hash;
                                                    ForwardingNode forwardingNode3 = forwardingNode2;
                                                    TreeNode treeNode5 = new TreeNode(i25, node6.key, node6.val, null, null);
                                                    if ((i25 & length) == 0) {
                                                        treeNode5.prev = treeNode3;
                                                        if (treeNode3 == null) {
                                                            treeNode = treeNode5;
                                                        } else {
                                                            treeNode3.next = treeNode5;
                                                        }
                                                        i23++;
                                                        treeNode3 = treeNode5;
                                                    } else {
                                                        treeNode5.prev = treeNode2;
                                                        if (treeNode2 == null) {
                                                            treeNode4 = treeNode5;
                                                        } else {
                                                            treeNode2.next = treeNode5;
                                                        }
                                                        i24++;
                                                        treeNode2 = treeNode5;
                                                    }
                                                    node6 = node6.next;
                                                    treeBin = treeBin2;
                                                    forwardingNode2 = forwardingNode3;
                                                }
                                                TreeBin treeBin3 = treeBin;
                                                ForwardingNode forwardingNode4 = forwardingNode2;
                                                Node nodeUntreeify = i23 <= 6 ? untreeify(treeNode) : i24 != 0 ? new TreeBin(treeNode) : treeBin3;
                                                Node nodeUntreeify2 = i24 <= 6 ? untreeify(treeNode4) : i23 != 0 ? new TreeBin(treeNode4) : treeBin3;
                                                setTabAt(nodeArr3, i9, nodeUntreeify);
                                                setTabAt(nodeArr3, i4, nodeUntreeify2);
                                                nodeArr4 = nodeArr;
                                                forwardingNode = forwardingNode4;
                                                setTabAt(nodeArr4, i9, forwardingNode);
                                            }
                                        }
                                        zCasTabAt = true;
                                    } else {
                                        i7 = i7;
                                        length2 = length2;
                                    }
                                    forwardingNode = forwardingNode2;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            concurrentHashMap = this;
                            c4 = 16;
                            z3 = true;
                        }
                    }
                    forwardingNode = forwardingNode2;
                }
                forwardingNode2 = forwardingNode;
                concurrentHashMap = concurrentHashMap;
                z4 = z3;
                i8 = i14;
                i7 = i7;
                length2 = length2;
                c4 = c4;
            }
        }
    }

    private final void treeifyBin(Node[] nodeArr, int i4) {
        if (nodeArr != null) {
            int length = nodeArr.length;
            if (length < 64) {
                tryPresize(length << 1);
                return;
            }
            Node nodeTabAt = tabAt(nodeArr, i4);
            if (nodeTabAt == null || nodeTabAt.hash < 0) {
                return;
            }
            synchronized (nodeTabAt) {
                try {
                    if (tabAt(nodeArr, i4) == nodeTabAt) {
                        TreeNode treeNode = null;
                        Node node = nodeTabAt;
                        TreeNode treeNode2 = null;
                        while (node != null) {
                            TreeNode treeNode3 = new TreeNode(node.hash, node.key, node.val, null, null);
                            treeNode3.prev = treeNode2;
                            if (treeNode2 == null) {
                                treeNode = treeNode3;
                            } else {
                                treeNode2.next = treeNode3;
                            }
                            node = node.next;
                            treeNode2 = treeNode3;
                        }
                        setTabAt(nodeArr, i4, new TreeBin(treeNode));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void tryPresize(int i4) {
        int length;
        int iTableSizeFor = i4 >= 536870912 ? 1073741824 : tableSizeFor(i4 + (i4 >>> 1) + 1);
        while (true) {
            int i5 = this.sizeCtl;
            if (i5 < 0) {
                return;
            }
            Node[] nodeArr = this.table;
            if (nodeArr == null || (length = nodeArr.length) == 0) {
                int i6 = i5 > iTableSizeFor ? i5 : iTableSizeFor;
                if (U.compareAndSetInt(this, SIZECTL, i5, -1)) {
                    try {
                        if (this.table == nodeArr) {
                            this.table = new Node[i6];
                            i5 = i6 - (i6 >>> 2);
                        }
                        this.sizeCtl = i5;
                    } catch (Throwable th) {
                        this.sizeCtl = i5;
                        throw th;
                    }
                } else {
                    continue;
                }
            } else {
                if (iTableSizeFor <= i5 || length >= 1073741824) {
                    return;
                }
                if (nodeArr == this.table) {
                    if (U.compareAndSetInt(this, SIZECTL, i5, (resizeStamp(length) << 16) + 2)) {
                        transfer(nodeArr, null);
                    }
                }
            }
        }
    }

    static Node untreeify(Node node) {
        Node node2 = null;
        Node node3 = null;
        while (node != null) {
            Node node4 = new Node(node.hash, node.key, node.val);
            if (node3 == null) {
                node2 = node4;
            } else {
                node3.next = node4;
            }
            node = node.next;
            node3 = node4;
        }
        return node2;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int i4 = 0;
        int i5 = 1;
        while (i5 < 16) {
            i4++;
            i5 <<= 1;
        }
        int i6 = 32 - i4;
        int i7 = i5 - 1;
        Segment[] segmentArr = new Segment[16];
        for (int i8 = 0; i8 < 16; i8++) {
            segmentArr[i8] = new Segment(0.75f);
        }
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("segments", segmentArr);
        putFieldPutFields.put("segmentShift", i6);
        putFieldPutFields.put("segmentMask", i7);
        objectOutputStream.writeFields();
        Node[] nodeArr = this.table;
        if (nodeArr != null) {
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                objectOutputStream.writeObject(nodeAdvance.key);
                objectOutputStream.writeObject(nodeAdvance.val);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Node nodeTabAt;
        Node node;
        Node[] nodeArrHelpTransfer = this.table;
        long j4 = 0;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                if (nodeArrHelpTransfer == null || i4 >= nodeArrHelpTransfer.length) {
                    break loop0;
                }
                nodeTabAt = tabAt(nodeArrHelpTransfer, i4);
                if (nodeTabAt == null) {
                    i4++;
                } else {
                    int i5 = nodeTabAt.hash;
                    if (i5 == -1) {
                        break;
                    }
                    synchronized (nodeTabAt) {
                        try {
                            if (tabAt(nodeArrHelpTransfer, i4) == nodeTabAt) {
                                if (i5 >= 0) {
                                    node = nodeTabAt;
                                } else {
                                    node = nodeTabAt instanceof TreeBin ? ((TreeBin) nodeTabAt).first : null;
                                }
                                while (node != null) {
                                    j4--;
                                    node = node.next;
                                }
                                setTabAt(nodeArrHelpTransfer, i4, null);
                                i4++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            nodeArrHelpTransfer = helpTransfer(nodeArrHelpTransfer, nodeTabAt);
        }
        if (j4 != 0) {
            addCount(j4, -1);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0044 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object compute(java.lang.Object r14, java.util.function.BiFunction r15) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.compute(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0043 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object computeIfAbsent(java.lang.Object r12, java.util.function.Function r13) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public Object computeIfPresent(Object obj, BiFunction biFunction) {
        TreeNode treeNodeFindTreeNode;
        Object obj2;
        if (obj == null || biFunction == null) {
            throw null;
        }
        int iSpread = spread(obj.hashCode());
        Node[] nodeArrInitTable = this.table;
        int i4 = 0;
        Object objApply = null;
        int i5 = 0;
        while (true) {
            if (nodeArrInitTable != null) {
                int length = nodeArrInitTable.length;
                if (length != 0) {
                    int i6 = (length - 1) & iSpread;
                    Node nodeTabAt = tabAt(nodeArrInitTable, i6);
                    if (nodeTabAt == null) {
                        break;
                    }
                    int i7 = nodeTabAt.hash;
                    if (i7 == -1) {
                        nodeArrInitTable = helpTransfer(nodeArrInitTable, nodeTabAt);
                    } else {
                        synchronized (nodeTabAt) {
                            try {
                                if (tabAt(nodeArrInitTable, i6) == nodeTabAt) {
                                    if (i7 >= 0) {
                                        i5 = 1;
                                        Node node = null;
                                        Node node2 = nodeTabAt;
                                        while (true) {
                                            if (node2.hash == iSpread && ((obj2 = node2.key) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                objApply = biFunction.apply(obj, node2.val);
                                                if (objApply == null) {
                                                    Node node3 = node2.next;
                                                    if (node != null) {
                                                        node.next = node3;
                                                    } else {
                                                        setTabAt(nodeArrInitTable, i6, node3);
                                                    }
                                                    i4 = -1;
                                                    break;
                                                }
                                                node2.val = objApply;
                                                break;
                                            }
                                            Node node4 = node2.next;
                                            if (node4 == null) {
                                                break;
                                            }
                                            i5++;
                                            node = node2;
                                            node2 = node4;
                                        }
                                    } else if (nodeTabAt instanceof TreeBin) {
                                        TreeBin treeBin = (TreeBin) nodeTabAt;
                                        TreeNode treeNode = treeBin.root;
                                        if (treeNode != null && (treeNodeFindTreeNode = treeNode.findTreeNode(iSpread, obj, null)) != null) {
                                            objApply = biFunction.apply(obj, treeNodeFindTreeNode.val);
                                            if (objApply != null) {
                                                treeNodeFindTreeNode.val = objApply;
                                            } else {
                                                if (treeBin.removeTreeNode(treeNodeFindTreeNode)) {
                                                    setTabAt(nodeArrInitTable, i6, untreeify(treeBin.first));
                                                }
                                                i4 = -1;
                                            }
                                        }
                                        i5 = 2;
                                    } else if (nodeTabAt instanceof ReservationNode) {
                                        throw new IllegalStateException("Recursive update");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (i5 != 0) {
                            break;
                        }
                    }
                }
            }
            nodeArrInitTable = initTable();
        }
        if (i4 != 0) {
            addCount(i4, i5);
        }
        return objApply;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        obj.getClass();
        Node[] nodeArr = this.table;
        if (nodeArr != null) {
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                Object obj2 = nodeAdvance.val;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        EntrySetView entrySetView = this.entrySet;
        if (entrySetView != null) {
            return entrySetView;
        }
        EntrySetView entrySetView2 = new EntrySetView(this);
        this.entrySet = entrySetView2;
        return entrySetView2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        V value;
        V v3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        Node[] nodeArr = this.table;
        int length = nodeArr == null ? 0 : nodeArr.length;
        Traverser traverser = new Traverser(nodeArr, length, 0, length);
        while (true) {
            Node nodeAdvance = traverser.advance();
            if (nodeAdvance == null) {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (v3 = get(key)) == null || (value != v3 && !value.equals(v3))) {
                        return false;
                    }
                }
                return true;
            }
            Object obj2 = nodeAdvance.val;
            Object obj3 = map.get(nodeAdvance.key);
            if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                break;
            }
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        Node[] nodeArr = this.table;
        if (nodeArr == null) {
            return;
        }
        Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
        while (true) {
            Node nodeAdvance = traverser.advance();
            if (nodeAdvance == null) {
                return;
            } else {
                biConsumer.accept(nodeAdvance.key, nodeAdvance.val);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int length;
        Node nodeTabAt;
        Object obj2;
        int iSpread = spread(obj.hashCode());
        Node[] nodeArr = this.table;
        if (nodeArr != null && (length = nodeArr.length) > 0 && (nodeTabAt = tabAt(nodeArr, (length - 1) & iSpread)) != null) {
            int i4 = nodeTabAt.hash;
            if (i4 == iSpread) {
                Object obj3 = nodeTabAt.key;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    return (V) nodeTabAt.val;
                }
            } else if (i4 < 0) {
                Node nodeFind = nodeTabAt.find(iSpread, obj);
                if (nodeFind != null) {
                    return (V) nodeFind.val;
                }
                return null;
            }
            while (true) {
                nodeTabAt = nodeTabAt.next;
                if (nodeTabAt == null) {
                    break;
                }
                if (nodeTabAt.hash == iSpread && ((obj2 = nodeTabAt.key) == obj || (obj2 != null && obj.equals(obj2)))) {
                    return (V) nodeTabAt.val;
                }
            }
        }
        return null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        V v3 = get(obj);
        return v3 == null ? obj2 : v3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        Node[] nodeArr = this.table;
        int iHashCode = 0;
        if (nodeArr != null) {
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                iHashCode += nodeAdvance.val.hashCode() ^ nodeAdvance.key.hashCode();
            }
        }
        return iHashCode;
    }

    final Node[] helpTransfer(Node[] nodeArr, Node node) {
        Node[] nodeArr2;
        int i4;
        if (nodeArr == null || !(node instanceof ForwardingNode) || (nodeArr2 = ((ForwardingNode) node).nextTable) == null) {
            return this.table;
        }
        int iResizeStamp = resizeStamp(nodeArr.length);
        while (nodeArr2 == this.nextTable && this.table == nodeArr && (i4 = this.sizeCtl) < 0 && (i4 >>> 16) == iResizeStamp && i4 != iResizeStamp + 1 && i4 != 65535 + iResizeStamp && this.transferIndex > 0) {
            if (U.compareAndSetInt(this, SIZECTL, i4, i4 + 1)) {
                transfer(nodeArr, nodeArr2);
                break;
            }
        }
        return nodeArr2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return sumCount() <= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        KeySetView keySetView = this.keySet;
        if (keySetView != null) {
            return keySetView;
        }
        KeySetView keySetView2 = new KeySetView(this, null);
        this.keySet = keySetView2;
        return keySetView2;
    }

    public long mappingCount() {
        long jSumCount = sumCount();
        if (jSumCount < 0) {
            return 0L;
        }
        return jSumCount;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i4;
        Object obj3;
        Object obj4 = obj2;
        if (obj == null || obj4 == null || biFunction == null) {
            throw null;
        }
        int iSpread = spread(obj.hashCode());
        Node[] nodeArrInitTable = this.table;
        int i5 = 0;
        Object obj5 = null;
        int i6 = 0;
        while (true) {
            if (nodeArrInitTable != null) {
                int length = nodeArrInitTable.length;
                if (length != 0) {
                    int i7 = (length - 1) & iSpread;
                    Node nodeTabAt = tabAt(nodeArrInitTable, i7);
                    i4 = 1;
                    if (nodeTabAt != null) {
                        int i8 = nodeTabAt.hash;
                        if (i8 == -1) {
                            nodeArrInitTable = helpTransfer(nodeArrInitTable, nodeTabAt);
                        } else {
                            synchronized (nodeTabAt) {
                                try {
                                    if (tabAt(nodeArrInitTable, i7) == nodeTabAt) {
                                        if (i8 >= 0) {
                                            Node node = null;
                                            Node node2 = nodeTabAt;
                                            i5 = 1;
                                            while (true) {
                                                if (node2.hash == iSpread && ((obj3 = node2.key) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                    Object objApply = biFunction.apply(node2.val, obj4);
                                                    if (objApply == null) {
                                                        Node node3 = node2.next;
                                                        if (node != null) {
                                                            node.next = node3;
                                                        } else {
                                                            setTabAt(nodeArrInitTable, i7, node3);
                                                        }
                                                        obj5 = objApply;
                                                        i6 = -1;
                                                        break;
                                                    }
                                                    node2.val = objApply;
                                                    obj5 = objApply;
                                                    break;
                                                }
                                                Node node4 = node2.next;
                                                if (node4 == null) {
                                                    node2.next = new Node(iSpread, obj, obj4);
                                                    obj5 = obj4;
                                                    i6 = 1;
                                                    break;
                                                }
                                                i5++;
                                                node = node2;
                                                node2 = node4;
                                            }
                                        } else if (nodeTabAt instanceof TreeBin) {
                                            TreeBin treeBin = (TreeBin) nodeTabAt;
                                            TreeNode treeNode = treeBin.root;
                                            TreeNode treeNodeFindTreeNode = treeNode == null ? null : treeNode.findTreeNode(iSpread, obj, null);
                                            Object objApply2 = treeNodeFindTreeNode == null ? obj4 : biFunction.apply(treeNodeFindTreeNode.val, obj4);
                                            if (objApply2 != null) {
                                                if (treeNodeFindTreeNode != null) {
                                                    treeNodeFindTreeNode.val = objApply2;
                                                } else {
                                                    treeBin.putTreeVal(iSpread, obj, objApply2);
                                                    i6 = 1;
                                                }
                                            } else if (treeNodeFindTreeNode != null) {
                                                if (treeBin.removeTreeNode(treeNodeFindTreeNode)) {
                                                    setTabAt(nodeArrInitTable, i7, untreeify(treeBin.first));
                                                }
                                                i6 = -1;
                                            }
                                            i5 = 2;
                                            obj5 = objApply2;
                                        } else if (nodeTabAt instanceof ReservationNode) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i5 != 0) {
                                if (i5 >= 8) {
                                    treeifyBin(nodeArrInitTable, i7);
                                }
                                i4 = i6;
                                obj4 = obj5;
                                break;
                            }
                        }
                    } else if (casTabAt(nodeArrInitTable, i7, null, new Node(iSpread, obj, obj4))) {
                        break;
                    }
                }
            }
            nodeArrInitTable = initTable();
        }
        if (i4 != 0) {
            addCount(i4, i5);
        }
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k4, V v3) {
        return (V) putVal(k4, v3, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        tryPresize(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            putVal(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        return putVal(obj, obj2, true);
    }

    final Object putVal(Object obj, Object obj2, boolean z3) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        if (obj == null || obj2 == null) {
            throw null;
        }
        int iSpread = spread(obj.hashCode());
        Node[] nodeArrInitTable = this.table;
        int i4 = 0;
        while (true) {
            if (nodeArrInitTable != null) {
                int length = nodeArrInitTable.length;
                if (length != 0) {
                    int i5 = (length - 1) & iSpread;
                    Node nodeTabAt = tabAt(nodeArrInitTable, i5);
                    if (nodeTabAt != null) {
                        int i6 = nodeTabAt.hash;
                        if (i6 == -1) {
                            nodeArrInitTable = helpTransfer(nodeArrInitTable, nodeTabAt);
                        } else {
                            if (z3 && i6 == iSpread && (((obj5 = nodeTabAt.key) == obj || (obj5 != null && obj.equals(obj5))) && (obj6 = nodeTabAt.val) != null)) {
                                return obj6;
                            }
                            synchronized (nodeTabAt) {
                                try {
                                    if (tabAt(nodeArrInitTable, i5) != nodeTabAt) {
                                        obj3 = null;
                                    } else if (i6 >= 0) {
                                        i4 = 1;
                                        Node node = nodeTabAt;
                                        while (true) {
                                            if (node.hash != iSpread || ((obj4 = node.key) != obj && (obj4 == null || !obj.equals(obj4)))) {
                                                Node node2 = node.next;
                                                if (node2 == null) {
                                                    node.next = new Node(iSpread, obj, obj2);
                                                    obj3 = null;
                                                } else {
                                                    i4++;
                                                    node = node2;
                                                }
                                            } else {
                                                obj3 = node.val;
                                                if (!z3) {
                                                    node.val = obj2;
                                                }
                                            }
                                        }
                                    } else if (nodeTabAt instanceof TreeBin) {
                                        TreeNode treeNodePutTreeVal = ((TreeBin) nodeTabAt).putTreeVal(iSpread, obj, obj2);
                                        if (treeNodePutTreeVal != null) {
                                            Object obj7 = treeNodePutTreeVal.val;
                                            if (!z3) {
                                                treeNodePutTreeVal.val = obj2;
                                            }
                                            obj3 = obj7;
                                        } else {
                                            obj3 = null;
                                        }
                                        i4 = 2;
                                    } else {
                                        if (nodeTabAt instanceof ReservationNode) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                        obj3 = null;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i4 != 0) {
                                if (i4 >= 8) {
                                    treeifyBin(nodeArrInitTable, i5);
                                }
                                if (obj3 == null) {
                                    break;
                                }
                                return obj3;
                            }
                        }
                    } else if (casTabAt(nodeArrInitTable, i5, null, new Node(iSpread, obj, obj2))) {
                        break;
                    }
                }
            }
            nodeArrInitTable = initTable();
        }
        addCount(1L, i4);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return replaceNode(obj, null, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || replaceNode(obj, null, obj2) == null) ? false : true;
    }

    boolean removeEntryIf(Predicate predicate) {
        predicate.getClass();
        Node[] nodeArr = this.table;
        boolean z3 = false;
        if (nodeArr != null) {
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                Object obj = nodeAdvance.key;
                Object obj2 = nodeAdvance.val;
                if (predicate.test(new AbstractMap.SimpleImmutableEntry(obj, obj2)) && replaceNode(obj, null, obj2) != null) {
                    z3 = true;
                }
            }
        }
        return z3;
    }

    boolean removeValueIf(Predicate predicate) {
        predicate.getClass();
        Node[] nodeArr = this.table;
        boolean z3 = false;
        if (nodeArr != null) {
            Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
            while (true) {
                Node nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                Object obj = nodeAdvance.key;
                Object obj2 = nodeAdvance.val;
                if (predicate.test(obj2) && replaceNode(obj, null, obj2) != null) {
                    z3 = true;
                }
            }
        }
        return z3;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public Object replace(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        return replaceNode(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return replaceNode(obj, obj3, obj2) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        Node[] nodeArr = this.table;
        if (nodeArr == null) {
            return;
        }
        Traverser traverser = new Traverser(nodeArr, nodeArr.length, 0, nodeArr.length);
        while (true) {
            Node nodeAdvance = traverser.advance();
            if (nodeAdvance == null) {
                return;
            }
            Object obj = nodeAdvance.val;
            Object obj2 = nodeAdvance.key;
            do {
                Object objApply = biFunction.apply(obj2, obj);
                objApply.getClass();
                if (replaceNode(obj2, objApply, obj) != null) {
                    break;
                } else {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ad A[PHI: r7
  0x00ad: PHI (r7v3 boolean) = 
  (r7v1 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
  (r7v4 boolean)
 binds: [B:67:0x00ac, B:48:0x0077, B:50:0x007d, B:54:0x0085, B:56:0x008b, B:43:0x0069, B:32:0x004b, B:34:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    final Object replaceNode(Object obj, Object obj2, Object obj3) {
        int length;
        int i4;
        Node nodeTabAt;
        boolean z3;
        Object obj4;
        TreeNode treeNodeFindTreeNode;
        Node nodeUntreeify;
        Object obj5;
        int iSpread = spread(obj.hashCode());
        Node[] nodeArrHelpTransfer = this.table;
        while (nodeArrHelpTransfer != null && (length = nodeArrHelpTransfer.length) != 0 && (nodeTabAt = tabAt(nodeArrHelpTransfer, (i4 = (length - 1) & iSpread))) != null) {
            int i5 = nodeTabAt.hash;
            if (i5 == -1) {
                nodeArrHelpTransfer = helpTransfer(nodeArrHelpTransfer, nodeTabAt);
            } else {
                synchronized (nodeTabAt) {
                    try {
                        if (tabAt(nodeArrHelpTransfer, i4) == nodeTabAt) {
                            z3 = true;
                            if (i5 >= 0) {
                                Node node = null;
                                Node node2 = nodeTabAt;
                                while (true) {
                                    if (node2.hash != iSpread || ((obj5 = node2.key) != obj && (obj5 == null || !obj.equals(obj5)))) {
                                        Node node3 = node2.next;
                                        if (node3 != null) {
                                            node = node2;
                                            node2 = node3;
                                        }
                                    } else {
                                        obj4 = node2.val;
                                        if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                            if (obj2 != null) {
                                                node2.val = obj2;
                                            } else if (node != null) {
                                                node.next = node2.next;
                                            } else {
                                                nodeUntreeify = node2.next;
                                                setTabAt(nodeArrHelpTransfer, i4, nodeUntreeify);
                                            }
                                        }
                                    }
                                    obj4 = null;
                                }
                            } else if (nodeTabAt instanceof TreeBin) {
                                TreeBin treeBin = (TreeBin) nodeTabAt;
                                TreeNode treeNode = treeBin.root;
                                if (treeNode == null || (treeNodeFindTreeNode = treeNode.findTreeNode(iSpread, obj, null)) == null) {
                                    obj4 = null;
                                } else {
                                    obj4 = treeNodeFindTreeNode.val;
                                    if (obj3 != null && obj3 != obj4 && (obj4 == null || !obj3.equals(obj4))) {
                                        obj4 = null;
                                    } else if (obj2 != null) {
                                        treeNodeFindTreeNode.val = obj2;
                                    } else if (treeBin.removeTreeNode(treeNodeFindTreeNode)) {
                                        nodeUntreeify = untreeify(treeBin.first);
                                        setTabAt(nodeArrHelpTransfer, i4, nodeUntreeify);
                                    }
                                }
                            } else {
                                if (nodeTabAt instanceof ReservationNode) {
                                    throw new IllegalStateException("Recursive update");
                                }
                                z3 = false;
                                obj4 = null;
                            }
                        } else {
                            z3 = false;
                            obj4 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z3) {
                    if (obj4 == null) {
                        break;
                    }
                    if (obj2 == null) {
                        addCount(-1L, -1);
                    }
                    return obj4;
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long jSumCount = sumCount();
        if (jSumCount < 0) {
            return 0;
        }
        if (jSumCount > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jSumCount;
    }

    final long sumCount() {
        CounterCell[] counterCellArr = this.counterCells;
        long j4 = this.baseCount;
        if (counterCellArr != null) {
            for (CounterCell counterCell : counterCellArr) {
                if (counterCell != null) {
                    j4 += counterCell.value;
                }
            }
        }
        return j4;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        Node[] nodeArr = this.table;
        int length = nodeArr == null ? 0 : nodeArr.length;
        Traverser traverser = new Traverser(nodeArr, length, 0, length);
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Node nodeAdvance = traverser.advance();
        if (nodeAdvance != null) {
            while (true) {
                Object obj = nodeAdvance.key;
                Object obj2 = nodeAdvance.val;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                nodeAdvance = traverser.advance();
                if (nodeAdvance == null) {
                    break;
                }
                sb.append(',');
                sb.append(' ');
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        ValuesView valuesView = this.values;
        if (valuesView != null) {
            return valuesView;
        }
        ValuesView valuesView2 = new ValuesView(this);
        this.values = valuesView2;
        return valuesView2;
    }
}
