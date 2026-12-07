package f3;

import g2.j;
import j$.util.concurrent.ThreadLocalRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e3.a {
    @Override // e3.a
    public final Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        j.p(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
