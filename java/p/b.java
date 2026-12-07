package p;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements Map, j$.util.Map {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f3965j;

    public b(b bVar) {
        if (bVar != null) {
            int i4 = bVar.f4006e;
            b(i4);
            if (this.f4006e != 0) {
                for (int i5 = 0; i5 < i4; i5++) {
                    put(bVar.h(i5), bVar.j(i5));
                }
            } else if (i4 > 0) {
                System.arraycopy(bVar.f4004c, 0, this.f4004c, 0, i4);
                System.arraycopy(bVar.f4005d, 0, this.f4005d, 0, i4 << 1);
                this.f4006e = i4;
            }
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return j$.util.Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return j$.util.Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return j$.util.Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        int i4 = 0;
        if (this.f3965j == null) {
            this.f3965j = new a(0, this);
        }
        a aVar = this.f3965j;
        if (((h) aVar.f2352a) == null) {
            aVar.f2352a = new h(aVar, i4);
        }
        return (h) aVar.f2352a;
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f3965j == null) {
            this.f3965j = new a(0, this);
        }
        a aVar = this.f3965j;
        if (((h) aVar.f2353b) == null) {
            aVar.f2353b = new h(aVar, 1);
        }
        return (h) aVar.f2353b;
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return j$.util.Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f4006e);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        j$.util.Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f3965j == null) {
            this.f3965j = new a(0, this);
        }
        a aVar = this.f3965j;
        if (aVar.f2354c == null) {
            aVar.f2354c = new j(aVar);
        }
        return aVar.f2354c;
    }
}
