package k0;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class d1 implements Iterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3045e;

    public /* synthetic */ d1(int i4, Object obj) {
        this.f3043c = i4;
        this.f3045e = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f3043c;
        Object obj = this.f3045e;
        switch (i4) {
            case 0:
                return this.f3044d < ((ViewGroup) obj).getChildCount();
            case 1:
                return this.f3044d < ((t2.d) obj).a();
            default:
                return this.f3044d < ((Object[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f3043c;
        Object obj = this.f3045e;
        switch (i4) {
            case 0:
                int i5 = this.f3044d;
                this.f3044d = i5 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i5);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i6 = this.f3044d;
                this.f3044d = i6 + 1;
                return ((t2.d) obj).get(i6);
            default:
                try {
                    int i7 = this.f3044d;
                    this.f3044d = i7 + 1;
                    return ((Object[]) obj)[i7];
                } catch (ArrayIndexOutOfBoundsException e4) {
                    this.f3044d--;
                    throw new NoSuchElementException(e4.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3043c) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f3045e;
                int i4 = this.f3044d - 1;
                this.f3044d = i4;
                viewGroup.removeViewAt(i4);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d1(Object[] objArr) {
        this.f3043c = 2;
        this.f3045e = objArr;
    }
}
