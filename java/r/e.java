package r;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f4294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4295c;

    public e(int i4, int i5) {
        this.f4293a = i5;
        if (i5 != 1) {
            if (i4 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f4294b = new Object[i4];
        } else {
            if (i4 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f4294b = new Object[i4];
        }
    }

    public Object a() {
        int i4 = this.f4293a;
        Object[] objArr = this.f4294b;
        switch (i4) {
            case 0:
                int i5 = this.f4295c;
                if (i5 <= 0) {
                    return null;
                }
                int i6 = i5 - 1;
                Object obj = objArr[i6];
                objArr[i6] = null;
                this.f4295c = i6;
                return obj;
            default:
                int i7 = this.f4295c;
                if (i7 <= 0) {
                    return null;
                }
                int i8 = i7 - 1;
                Object obj2 = objArr[i8];
                objArr[i8] = null;
                this.f4295c = i8;
                return obj2;
        }
    }

    public boolean b(Object obj) {
        int i4 = this.f4293a;
        Object[] objArr = this.f4294b;
        switch (i4) {
            case 0:
                int i5 = this.f4295c;
                if (i5 >= objArr.length) {
                    return false;
                }
                objArr[i5] = obj;
                this.f4295c = i5 + 1;
                return true;
            default:
                int i6 = 0;
                while (true) {
                    int i7 = this.f4295c;
                    if (i6 >= i7) {
                        if (i7 >= objArr.length) {
                            return false;
                        }
                        objArr[i7] = obj;
                        this.f4295c = i7 + 1;
                        return true;
                    }
                    if (objArr[i6] == obj) {
                        throw new IllegalStateException("Already in the pool!");
                    }
                    i6++;
                }
                break;
        }
    }
}
