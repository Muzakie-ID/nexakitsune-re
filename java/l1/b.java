package l1;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f3477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f3478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3484k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p.b(), new p.b(), new p.b());
    }

    @Override // l1.a
    public final b a() {
        Parcel parcel = this.f3478e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.f3483j;
        if (i4 == this.f3479f) {
            i4 = this.f3480g;
        }
        return new b(parcel, iDataPosition, i4, x.h(new StringBuilder(), this.f3481h, "  "), this.f3474a, this.f3475b, this.f3476c);
    }

    @Override // l1.a
    public final boolean e(int i4) {
        while (this.f3483j < this.f3480g) {
            int i5 = this.f3484k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f3483j;
            Parcel parcel = this.f3478e;
            parcel.setDataPosition(i6);
            int i7 = parcel.readInt();
            this.f3484k = parcel.readInt();
            this.f3483j += i7;
        }
        return this.f3484k == i4;
    }

    @Override // l1.a
    public final void h(int i4) {
        int i5 = this.f3482i;
        SparseIntArray sparseIntArray = this.f3477d;
        Parcel parcel = this.f3478e;
        if (i5 >= 0) {
            int i6 = sparseIntArray.get(i5);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
        this.f3482i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public b(Parcel parcel, int i4, int i5, String str, p.b bVar, p.b bVar2, p.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f3477d = new SparseIntArray();
        this.f3482i = -1;
        this.f3484k = -1;
        this.f3478e = parcel;
        this.f3479f = i4;
        this.f3480g = i5;
        this.f3483j = i4;
        this.f3481h = str;
    }
}
