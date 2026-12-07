package j3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends t2.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2602c;

    public d(e eVar) {
        this.f2602c = eVar;
    }

    @Override // t2.a
    public final int a() {
        return this.f2602c.f2603a.groupCount() + 1;
    }

    @Override // t2.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        String strGroup = this.f2602c.f2603a.group(i4);
        return strGroup == null ? "" : strGroup;
    }

    @Override // t2.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // t2.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
