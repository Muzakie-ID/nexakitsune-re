package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f520h;

    static {
        m mVar = new m("DESTROYED", 0);
        f515c = mVar;
        m mVar2 = new m("INITIALIZED", 1);
        f516d = mVar2;
        m mVar3 = new m("CREATED", 2);
        f517e = mVar3;
        m mVar4 = new m("STARTED", 3);
        f518f = mVar4;
        m mVar5 = new m("RESUMED", 4);
        f519g = mVar5;
        f520h = new m[]{mVar, mVar2, mVar3, mVar4, mVar5};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f520h.clone();
    }
}
