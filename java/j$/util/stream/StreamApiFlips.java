package j$.util.stream;

import j$.util.ConversionRuntimeException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StreamApiFlips {
    public static RuntimeException exceptionCharacteristics(Object obj) {
        throw ConversionRuntimeException.exception("java.util.stream.Collector.Characteristics", obj);
    }

    public static Set flipCharacteristicSet(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof Collector.Characteristics) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(Collector.Characteristics.EnumConversion.convert((Collector.Characteristics) it.next()));
                } catch (ClassCastException e4) {
                    throw exceptionCharacteristics(e4);
                }
            }
            return hashSet;
        }
        if (!(next instanceof java.util.stream.Collector.Characteristics)) {
            throw exceptionCharacteristics(next.getClass());
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            try {
                hashSet.add(Collector.Characteristics.EnumConversion.convert((java.util.stream.Collector.Characteristics) it2.next()));
            } catch (ClassCastException e5) {
                throw exceptionCharacteristics(e5);
            }
        }
        return hashSet;
    }
}
