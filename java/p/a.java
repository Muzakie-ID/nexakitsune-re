package p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3964e;

    public a(int i4, Object obj) {
        this.f3963d = i4;
        this.f3964e = obj;
    }

    @Override // j.d
    public final void c() {
        int i4 = this.f3963d;
        Object obj = this.f3964e;
        switch (i4) {
            case 0:
                ((b) obj).clear();
                break;
            default:
                ((c) obj).clear();
                break;
        }
    }

    @Override // j.d
    public final Object d(int i4, int i5) {
        int i6 = this.f3963d;
        Object obj = this.f3964e;
        switch (i6) {
            case 0:
                return ((b) obj).f4005d[(i4 << 1) + i5];
            default:
                return ((c) obj).f3973d[i4];
        }
    }

    @Override // j.d
    public final b e() {
        switch (this.f3963d) {
            case 0:
                return (b) this.f3964e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // j.d
    public final int f() {
        int i4 = this.f3963d;
        Object obj = this.f3964e;
        switch (i4) {
            case 0:
                return ((b) obj).f4006e;
            default:
                return ((c) obj).f3974e;
        }
    }

    @Override // j.d
    public final int g(Object obj) {
        int i4 = this.f3963d;
        Object obj2 = this.f3964e;
        switch (i4) {
            case 0:
                return ((b) obj2).e(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // j.d
    public final int h(Object obj) {
        int i4 = this.f3963d;
        Object obj2 = this.f3964e;
        switch (i4) {
            case 0:
                return ((b) obj2).g(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // j.d
    public final void i(Object obj, Object obj2) {
        int i4 = this.f3963d;
        Object obj3 = this.f3964e;
        switch (i4) {
            case 0:
                ((b) obj3).put(obj, obj2);
                break;
            default:
                ((c) obj3).add(obj);
                break;
        }
    }

    @Override // j.d
    public final void j(int i4) {
        int i5 = this.f3963d;
        Object obj = this.f3964e;
        switch (i5) {
            case 0:
                ((b) obj).i(i4);
                break;
            default:
                ((c) obj).e(i4);
                break;
        }
    }

    @Override // j.d
    public final Object k(int i4, Object obj) {
        switch (this.f3963d) {
            case 0:
                int i5 = (i4 << 1) + 1;
                Object[] objArr = ((b) this.f3964e).f4005d;
                Object obj2 = objArr[i5];
                objArr[i5] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
