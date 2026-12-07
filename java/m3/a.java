package m3;

import i0.k;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3534c = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3535b;

    public a(Object obj) {
        this._state = obj;
    }
}
