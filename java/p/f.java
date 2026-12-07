package p;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f3983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3987e;

    public f(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f3985c = i4;
        this.f3983a = new LinkedHashMap(0, 0.75f, true);
    }

    public final Object a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f3983a.get(obj);
                if (obj2 != null) {
                    this.f3986d++;
                    return obj2;
                }
                this.f3987e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f3984b++;
                objPut = this.f3983a.put(obj, obj2);
                if (objPut != null) {
                    this.f3984b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c(this.f3985c);
        return objPut;
    }

    public final void c(int i4) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f3984b < 0 || (this.f3983a.isEmpty() && this.f3984b != 0)) {
                        break;
                    }
                    if (this.f3984b > i4 && !this.f3983a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f3983a.entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        this.f3983a.remove(key);
                        this.f3984b--;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i4;
        int i5;
        try {
            i4 = this.f3986d;
            i5 = this.f3987e + i4;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f3985c), Integer.valueOf(this.f3986d), Integer.valueOf(this.f3987e), Integer.valueOf(i5 != 0 ? (i4 * 100) / i5 : 0));
    }
}
