package p3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4197b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4198c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4199d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4200e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f4201a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    public final h a(h hVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4198c;
        if (atomicIntegerFieldUpdater.get(this) - f4199d.get(this) == 127) {
            return hVar;
        }
        if (hVar.f4186d.f2016a == 1) {
            f4200e.incrementAndGet(this);
        }
        int i4 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f4201a;
            if (atomicReferenceArray.get(i4) == null) {
                atomicReferenceArray.lazySet(i4, hVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final h b() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4199d;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 - f4198c.get(this) == 0) {
                return null;
            }
            int i5 = i4 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i4, i4 + 1) && (hVar = (h) this.f4201a.getAndSet(i5, null)) != null) {
                if (hVar.f4186d.f2016a == 1) {
                    f4200e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final h c(int i4, boolean z3) {
        int i5 = i4 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f4201a;
        h hVar = (h) atomicReferenceArray.get(i5);
        if (hVar != null) {
            if ((hVar.f4186d.f2016a == 1) == z3) {
                while (!atomicReferenceArray.compareAndSet(i5, hVar, null)) {
                    if (atomicReferenceArray.get(i5) != hVar) {
                    }
                }
                if (z3) {
                    f4200e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }
}
