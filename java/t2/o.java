package t2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f4572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f4573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f4574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f4575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o[] f4576g;

    static {
        o oVar = new o("Ready", 0);
        f4572c = oVar;
        o oVar2 = new o("NotReady", 1);
        f4573d = oVar2;
        o oVar3 = new o("Done", 2);
        f4574e = oVar3;
        o oVar4 = new o("Failed", 3);
        f4575f = oVar4;
        f4576g = new o[]{oVar, oVar2, oVar3, oVar4};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f4576g.clone();
    }
}
