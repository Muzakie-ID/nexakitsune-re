package v0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f4708i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile l f4709j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f4710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p.c f4711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f4712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f4713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f4714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f4715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f4717h;

    public l(v vVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f4710a = reentrantReadWriteLock;
        this.f4712c = 3;
        this.f4715f = vVar.f4705a;
        int i4 = vVar.f4706b;
        this.f4716g = i4;
        this.f4717h = vVar.f4707c;
        this.f4713d = new Handler(Looper.getMainLooper());
        this.f4711b = new p.c(0);
        g gVar = new g(19, this);
        this.f4714e = gVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i4 == 0) {
            try {
                this.f4712c = 0;
            } catch (Throwable th) {
                this.f4710a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            gVar.z();
        }
    }

    public static l a() {
        l lVar;
        synchronized (f4708i) {
            try {
                lVar = f4709j;
                if (!(lVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public final int b() {
        this.f4710a.readLock().lock();
        try {
            return this.f4712c;
        } finally {
            this.f4710a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f4716g == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f4710a.writeLock().lock();
        try {
            if (this.f4712c == 0) {
                this.f4710a.writeLock().unlock();
                return;
            }
            this.f4712c = 0;
            this.f4710a.writeLock().unlock();
            this.f4714e.z();
        } catch (Throwable th) {
            this.f4710a.writeLock().unlock();
            throw th;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f4710a.writeLock().lock();
        try {
            this.f4712c = 2;
            arrayList.addAll(this.f4711b);
            this.f4711b.clear();
            this.f4710a.writeLock().unlock();
            this.f4713d.post(new a.h(arrayList, this.f4712c, th));
        } catch (Throwable th2) {
            this.f4710a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        this.f4710a.writeLock().lock();
        try {
            this.f4712c = 1;
            arrayList.addAll(this.f4711b);
            this.f4711b.clear();
            this.f4710a.writeLock().unlock();
            this.f4713d.post(new a.h(this.f4712c, arrayList));
        } catch (Throwable th) {
            this.f4710a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence f(int i4, int i5, CharSequence charSequence) {
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        d3.g.a("start should be <= than end", i4 <= i5);
        if (charSequence == null) {
            return null;
        }
        d3.g.a("start should be < than charSequence length", i4 <= charSequence.length());
        d3.g.a("end should be < than charSequence length", i5 <= charSequence.length());
        return (charSequence.length() == 0 || i4 == i5) ? charSequence : this.f4714e.A(charSequence, i4, i5, false);
    }

    public final void g(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("initCallback cannot be null");
        }
        this.f4710a.writeLock().lock();
        try {
            if (this.f4712c == 1 || this.f4712c == 2) {
                this.f4713d.post(new a.h(jVar, this.f4712c));
            } else {
                this.f4711b.add(jVar);
            }
        } finally {
            this.f4710a.writeLock().unlock();
        }
    }
}
