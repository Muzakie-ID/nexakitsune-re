package z0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new c.a(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f5058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f5064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CharSequence f5066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f5067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f5068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5069p;

    public b(a aVar) {
        int size = aVar.f5032a.size();
        this.f5056c = new int[size * 5];
        if (!aVar.f5038g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f5057d = new ArrayList(size);
        this.f5058e = new int[size];
        this.f5059f = new int[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            q0 q0Var = (q0) aVar.f5032a.get(i5);
            int i6 = i4 + 1;
            this.f5056c[i4] = q0Var.f5218a;
            ArrayList arrayList = this.f5057d;
            r rVar = q0Var.f5219b;
            arrayList.add(rVar != null ? rVar.f5230e : null);
            int[] iArr = this.f5056c;
            iArr[i6] = q0Var.f5220c;
            iArr[i4 + 2] = q0Var.f5221d;
            int i7 = i4 + 4;
            iArr[i4 + 3] = q0Var.f5222e;
            i4 += 5;
            iArr[i7] = q0Var.f5223f;
            this.f5058e[i5] = q0Var.f5224g.ordinal();
            this.f5059f[i5] = q0Var.f5225h.ordinal();
        }
        this.f5060g = aVar.f5037f;
        this.f5061h = aVar.f5039h;
        this.f5062i = aVar.f5049r;
        this.f5063j = aVar.f5040i;
        this.f5064k = aVar.f5041j;
        this.f5065l = aVar.f5042k;
        this.f5066m = aVar.f5043l;
        this.f5067n = aVar.f5044m;
        this.f5068o = aVar.f5045n;
        this.f5069p = aVar.f5046o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeIntArray(this.f5056c);
        parcel.writeStringList(this.f5057d);
        parcel.writeIntArray(this.f5058e);
        parcel.writeIntArray(this.f5059f);
        parcel.writeInt(this.f5060g);
        parcel.writeString(this.f5061h);
        parcel.writeInt(this.f5062i);
        parcel.writeInt(this.f5063j);
        TextUtils.writeToParcel(this.f5064k, parcel, 0);
        parcel.writeInt(this.f5065l);
        TextUtils.writeToParcel(this.f5066m, parcel, 0);
        parcel.writeStringList(this.f5067n);
        parcel.writeStringList(this.f5068o);
        parcel.writeInt(this.f5069p ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f5056c = parcel.createIntArray();
        this.f5057d = parcel.createStringArrayList();
        this.f5058e = parcel.createIntArray();
        this.f5059f = parcel.createIntArray();
        this.f5060g = parcel.readInt();
        this.f5061h = parcel.readString();
        this.f5062i = parcel.readInt();
        this.f5063j = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f5064k = (CharSequence) creator.createFromParcel(parcel);
        this.f5065l = parcel.readInt();
        this.f5066m = (CharSequence) creator.createFromParcel(parcel);
        this.f5067n = parcel.createStringArrayList();
        this.f5068o = parcel.createStringArrayList();
        this.f5069p = parcel.readInt() != 0;
    }
}
